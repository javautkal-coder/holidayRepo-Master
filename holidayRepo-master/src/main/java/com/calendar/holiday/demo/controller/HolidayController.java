package com.calendar.holiday.demo.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.calendar.holiday.demo.exception.UserValidationMapper;
import com.calendar.holiday.demo.model.*;
import com.calendar.holiday.demo.service.*;
import jakarta.validation.Valid;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.calendar.holiday.demo.exception.HolidayMapper;
import com.calendar.holiday.demo.exception.ValidationUtil;

@RestController
@RequestMapping("/api/holidays")
public class HolidayController {

    private static final Logger logger = LogManager.getLogger(HolidayController.class);

    private final HolidayService holidayService;
    private final CommentService commentService;

    private final WeatherService weatherService;
    private final UserServices userServices;
    private final GoogleMapsService googleMapsService;

    private ReviewsService reviewsService;

    private LocationsService locationsService;
    private BookingsService bookingsService;
    private ServicesService servicesService;

    private PaymentService paymentService;
    private CancellationRefundService cancellationRefundService;

    @Value("${weather.api.key}")
    private String apiKey;


    @Autowired
    public HolidayController(HolidayService holidayService, CommentService commentService, WeatherService weatherService, UserServices users,GoogleMapsService googleMapsService, ReviewsService reviewsService,LocationsService locationsService, BookingsService bookingsService, ServicesService servicesService, PaymentService paymentService, CancellationRefundService cancellationRefundService) {
        this.weatherService = weatherService;
        this.holidayService = holidayService;
        this.commentService = commentService;
        this.userServices = users;
        this.googleMapsService = googleMapsService;
        this.reviewsService = reviewsService;
        this.locationsService=locationsService;
        this.bookingsService=bookingsService;
        this.servicesService=servicesService;
        this.paymentService=paymentService;
        this.cancellationRefundService=cancellationRefundService;
    }
    // API to save user details
    @PostMapping("/userDetailsSave")
    public String saveUserDetail(@RequestBody Users user){
        logger.info("Inserting Controller details..");
        UserValidationMapper userValidationMapper= ValidationUtil.validateUserInput(user);
        if(userValidationMapper.getErrCode()!=null && userValidationMapper.getErrCode().equalsIgnoreCase("400")){
            return String.valueOf(new ResponseEntity(userValidationMapper, HttpStatus.BAD_REQUEST));
        }
        if(userValidationMapper.getErrCode() == null) {
            userServices.saveUserDetails(user);
            logger.info("End Controller details..");
            return ResponseEntity.status(HttpStatus.CREATED).body("User saved successfully").getBody();
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Please provide valid input").getBody();
    }


    @PutMapping("/{userId}/userDetailsUpdate")
    public ResponseEntity<Users> updatedUserDetail(@PathVariable Long userId, @RequestBody Users user) {
        logger.info("Updating Controller details..");
        UserValidationMapper userValidationMapper= ValidationUtil.validateUserInput(user);
        if(userValidationMapper.getErrCode()!=null && userValidationMapper.getErrCode().equalsIgnoreCase("400")){
            return new ResponseEntity(userValidationMapper, HttpStatus.BAD_REQUEST);
        }
        Optional<Users> updatedUser = null;
        if (userValidationMapper.getErrCode() == null) {
            updatedUser = userServices.updateUserDetails(userId, user);
            logger.info("End Controller details..");
            return updatedUser.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
        }
        return updatedUser.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());//ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Please provide valid input").getBody();
    }

    @GetMapping("/getUserById/{userId}")
    public ResponseEntity<Users> getUserById(Long userId) {
        return userServices.getUserById(userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @DeleteMapping("/deleteUserById/{userId}")
    public ResponseEntity<String> deleteUserById(@RequestParam Long userId) {
        logger.info("Deleting User list..");
        if (userServices.getUserById(userId).isPresent()) {
            // Assuming you have a delete method in UserServices
             userServices.deleteUser(userId);
            return ResponseEntity.ok("Record Deleted successfully.");
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Record doesn't Exist in System.");
    }



    @GetMapping("/getHolidays")
    public List<Holiday> getHolidays(@RequestParam String country) {
        logger.info("Getting Holidays list..");
        return holidayService.listHolidaysByCountry(country);
    }

    @PostMapping("/addHoliday")
    public ResponseEntity<Object> addHoliday(@RequestBody Holiday holiday) {
        logger.info("Inserting holidays details..");

        HolidayMapper error = ValidationUtil.validateInput(holiday);

        if (error.getErrCode() != null && error.getErrCode().equalsIgnoreCase("400")) {
            return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
        }
        List<Holiday> holidayListByDate = holidayService.listHolidaysDates(holiday.getDate());

        if (holidayListByDate.size() > 0) {
            HolidayMapper dupError = ValidationUtil.checkDuplicate(holidayListByDate, holiday);
            if (dupError.getErrCode() != null && dupError.getErrCode().equalsIgnoreCase("400")) {
                return new ResponseEntity<>(dupError, HttpStatus.BAD_REQUEST);
            }
        }

        Holiday savedHoliday = holidayService.addHoliday(holiday);
        return new ResponseEntity<>(savedHoliday, HttpStatus.CREATED);
    }

    @PutMapping("updateHolidate/{id}")
    public ResponseEntity<Holiday> updateHoliday(@PathVariable Long id, @RequestBody Holiday holiday) {
        logger.info("Updating holiday details...");

        Optional<Holiday> updatedHoliday = holidayService.updateHoliday(id, holiday);
        return updatedHoliday.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }


    @DeleteMapping("deleteHoliday/{id}")
    public ResponseEntity<String> deleteHoliday(@PathVariable Long id) {
        logger.info("Deleting Holidays list..");
        if (holidayService.deleteHoliday(id)) {
            return ResponseEntity.ok("Record Deleted successfully.");
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Record doesn't Exist in System.");
    }

    @PostMapping("/comments")
    public ResponseEntity<Comment> addComment(@RequestBody Comment comment) {
        logger.info("Adding comment for traveler with ID: " + comment.getId());
        Comment commentSaved = commentService.addComment(comment);
        return new ResponseEntity<>(commentSaved, HttpStatus.CREATED);
    }

    @GetMapping("/{id}/comments")
    public ResponseEntity<List<String>> getCommentsByPlaceId(@PathVariable Long id) {
        logger.info("Getting comments for traveler with ID: " + id);

        List<String> commentDescriptions = commentService.getCommentsByPlaceId(id)
                .stream()
                .map(Comment::getCommentDescrtiption)
                .toList();
        if (commentDescriptions.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(commentDescriptions);
    }

    @SuppressWarnings("deprecation")
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
        logger.info("File uploading for  Holidays list..");

        if (file.isEmpty() || !file.getOriginalFilename().endsWith(".csv")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Please upload a valid CSV file.");
        }
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            List<Holiday> holidays = new ArrayList<>();
            Iterable<CSVRecord> records = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(reader);
            for (CSVRecord record : records) {
                String country = record.get("country");
                String holidayName = record.get("holidayName");
                String dayOfWeek = record.get("dayOfWeek");
                String date = record.get("date");
                if (country.isEmpty() || holidayName.isEmpty() || dayOfWeek.isEmpty() || date.isEmpty()) {
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                            .body("Please upload valid input inside file..");
                }
                Holiday holiday = new Holiday();
                holiday.setCountry(country);
                holiday.setHolidayName(holidayName);
                holiday.setDayOfWeek(dayOfWeek);
                holiday.setDate(date);
                holidays.add(holiday);
                holidayService.addHoliday(holiday);
            }
            if (holidays.size() < 0) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Please upload valid input inside file.");
            }
            return ResponseEntity.ok("File processed successfully. No of records inserted are:" + holidays.size());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }

    }

    @GetMapping("/weather")
    public String getWeatherDetailsOfCity(@RequestParam String city) {
        // Placeholder for actual weather fetching logic
        return weatherService.getWeatherOfCity(city, apiKey);
    }
    @GetMapping("/locationTracking")
    public String getUseGoogleMap(String origin, String destination) {
        // Placeholder for actual weather fetching logic


        return googleMapsService.getTrackLocation(origin,destination);

    }

    // Reviews service added

    @GetMapping("/reviews/getAllReviews")
    public List<Reviews> getAllReviews() {
        return reviewsService.getAllReviews();
    }

    @GetMapping("/getReviewsById/{id}")
    public ResponseEntity<Reviews> getReviewById(@PathVariable Long id) {
        return reviewsService.getReviewById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/addReviews")
    public Reviews addReview(@RequestBody Reviews review) {
        return reviewsService.addReview(review);
    }

    @PutMapping("/updatedReviews/{id}")
    public ResponseEntity<Reviews> updateReview(@PathVariable Long id, @RequestBody Reviews updatedReview) {
        try {
            return ResponseEntity.ok(reviewsService.updateReview(id, updatedReview));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/deleteReviews/{id}")
    public ResponseEntity<Void> deleteReview(@PathVariable Long id) {
        reviewsService.deleteReview(id);
        return ResponseEntity.noContent().build();
    }

    //Location APIs Started

    @GetMapping("/getAllLocations")
    public List<Locations> getAllLocations() {
        return locationsService.getAllLocations();
    }

    @GetMapping("/getLocationById/{id}")
    public ResponseEntity<Locations> getLocationById(@PathVariable Long id) {
        return locationsService.getLocationById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/getLocation/{city}")
    public ResponseEntity<List<Locations>> getLocation(@RequestParam(required = false) String city) {
        if(city!=null && city.isEmpty()){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        List<Locations> locations = locationsService.getLocationByCity(city);
        if (locations.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(locations);
    }

    @PostMapping("/addLocation")
    public ResponseEntity<Locations> createLocation(@RequestBody Locations location) {
        Locations savedLocation = locationsService.saveLocation(location);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedLocation);
    }

    @PostMapping(value = "/uploadBulkLocation", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> addBulkUploadLocation(@RequestParam("file") MultipartFile file) throws IOException {
        logger.info("File uploading for  Location list..");

        if (file.isEmpty() || !file.getOriginalFilename().endsWith(".xlsx") && !file.getOriginalFilename().endsWith(".csv")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Please upload a valid location CSV file.");
        }
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            List<Locations> location = new ArrayList<>();
            Iterable<CSVRecord> records = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(reader);
            for (CSVRecord record : records) {
                String country = record.get("country");
                String name = record.get("name");
                String address = record.get("address");
                String city = record.get("city");
                if (country.isEmpty() || name.isEmpty() || address.isEmpty() || city.isEmpty()) {
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                            .body("Please upload valid input inside file..");
                }
                Locations locationDetails = new Locations();
                locationDetails.setCountry(country);
                locationDetails.setName(name);
                locationDetails.setAddress(address);
                locationDetails.setCity(city);
                location.add(locationDetails);
                locationsService.saveLocation(locationDetails);
            }
            if (location.size() < 0) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Please upload valid input inside file.");
            }
            return ResponseEntity.ok("File processed successfully. No of records inserted are:" + location.size());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }

    }

    @PutMapping("/updateLocation/{id}")
    public ResponseEntity<Locations> updateLocation(@PathVariable Long id, @RequestBody Locations location) {
        return locationsService.getLocationById(id)
                .map(existingLocation -> {
                    location.setLocationId(existingLocation.getLocationId());
                    return ResponseEntity.ok(locationsService.saveLocation(location));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/deleteLocation/{id}")
    public ResponseEntity<Void> deleteLocation(@PathVariable Long id) {
        if (locationsService.getLocationById(id).isPresent()) {
            locationsService.deleteLocation(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    //Booking Details APIs Started

    @GetMapping("/getAllBookings")
    public List<Bookings> getAllBookings() {
        return bookingsService.getAllBookings();
    }

    @GetMapping("/getBookingById/{id}")
    public ResponseEntity<Bookings> getBookingById(@PathVariable Long id) {
        return bookingsService.getBookingById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/createBooking")
    public ResponseEntity<Bookings> createBooking(@RequestBody Bookings booking) {
        if (userServices.getUserById(booking.getUser().getUserId()).isEmpty()){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
        Bookings savedBooking = bookingsService.saveBooking(booking);
        return ResponseEntity.status(201).body(savedBooking);
    }

    @PutMapping("/updateBooking/{id}")
    public ResponseEntity<Bookings> updateBooking(@PathVariable Long id, @RequestBody Bookings booking) {
        return bookingsService.updateBooking(id, booking)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/deletBooking/{id}")
    public ResponseEntity<Void> deleteBooking(@PathVariable Long id) {
        if (bookingsService.deleteBooking(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    //Service APIs Started

    @GetMapping("/getAllServices")
    public List<Services> getAllServices() {
        return servicesService.getAllServices();
    }

    @GetMapping("/getServiceById/{id}")
    public ResponseEntity<Services> getServiceById(@PathVariable Long id) {
        Optional<Services> service = servicesService.getServiceById(id);
        return service.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/createService")
    public Services createService(@RequestBody Services service) {
        return servicesService.saveService(service);
    }

    @PutMapping("/updateService/{id}")
    public ResponseEntity<Services> updateService(@PathVariable Long id, @RequestBody Services serviceDetails) {
        Optional<Services> updatedService = servicesService.updateService(id, serviceDetails);
        return updatedService.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/deleteService/{id}")
    public ResponseEntity<Void> deleteService(@PathVariable Long id) {
        if (servicesService.deleteService(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    //Payment services APIs Started

    @GetMapping("/getAllPayments")
    public List<Payment> getAllPayments() {
        return paymentService.getAllPayments();
    }

    @GetMapping("/getPaymentById/{id}")
    public ResponseEntity<Payment> getPaymentById(@PathVariable Long id) {
        return paymentService.getPaymentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/createPayment")
    public ResponseEntity<Payment> createPayment(@RequestBody Payment payment) {
        Payment savedPayment = paymentService.createPayment(payment);
        return ResponseEntity.status(201).body(savedPayment);
    }

    @PutMapping("/updatePayment/{id}")
    public ResponseEntity<Payment> updatePayment(@PathVariable Long id, @RequestBody Payment payment) {
        return paymentService.updatePayment(id, payment)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/deletePayment/{id}")
    public ResponseEntity<Void> deletePayment(@PathVariable Long id) {
        if (paymentService.deletePayment(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    //Cancellation Refund Services APIs Started

    @GetMapping("/getAllCancellationRefunds")
    public List<CancellationRefund> getAllCancellationRefunds() {
        return cancellationRefundService.getAllCancellationRefunds();
    }

    @GetMapping("/getCancellationRefundById/{id}")
    public ResponseEntity<CancellationRefund> getCancellationRefundById(@PathVariable Long id) {
        return cancellationRefundService.getCancellationRefundById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/createCancellationRefund")
    public CancellationRefund createCancellationRefund(@RequestBody CancellationRefund cancellationRefund) {
        return cancellationRefundService.createCancellationRefund(cancellationRefund);
    }

   /* @PutMapping("/{id}")
    public ResponseEntity<CancellationRefund> updateCancellationRefund(@PathVariable Long id, @RequestBody CancellationRefund updatedCancellationRefund) {
        try {
            return ResponseEntity.ok(cancellationRefundService.updateCancellationRefund(id, updatedCancellationRefund));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }*/

    @DeleteMapping("/deleteCancellationRefund/{id}")
    public ResponseEntity<Void> deleteCancellationRefund(@PathVariable Long id) {
        cancellationRefundService.deleteCancellationRefund(id);
        return ResponseEntity.noContent().build();
    }





}
