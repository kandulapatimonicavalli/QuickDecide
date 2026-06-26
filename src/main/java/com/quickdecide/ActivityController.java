package com.quickdecide;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/api/activities")

public class ActivityController{

    private final ActivityRepository activityRepo;
    private final Random random = new Random();

    public ActivityController(ActivityRepository Repo){
        this.activityRepo = Repo;
    }

    //POST/api/activities

    @PostMapping
    public ResponseEntity<Activity> createActivity(@RequestBody Activity activity){
        Activity saved = activityRepo.save(activity);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    //GET/api/activities

    @GetMapping

    public List<Activity> getAllActivities(@RequestParam(required = false) String type) {
        if (type != null && !type.isBlank()){
            return activityRepo.findByType(type);
        }
        return activityRepo.findAll();
    }

    //GET/api/activities/spin
    @GetMapping("/spin")
    public ResponseEntity<?> spin(@RequestParam(required=false) String type){
        List<Activity> activities;
        if (type != null && !type.isBlank()){
            activities = activityRepo.findByType(type);
        }else{
            activities = activityRepo.findAll();
        }
        if (activities.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No activities found to spin");
        }
        int randomIndex = random.nextInt(activities.size());
        Activity picked = activities.get(randomIndex);
        return ResponseEntity.ok(picked);
    }

    

}