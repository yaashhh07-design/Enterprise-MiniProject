package MiniProject2.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import MiniProject2.demo.courseEntity;
import MiniProject2.demo.courseService;

@RestController

public class courseController {
	
	@Autowired
    courseService cs;

    // Insert
    @PostMapping("/postData")
    public String addData(@RequestBody courseEntity ce) {

        cs.addCourse(ce);

        return "Course Added Successfully";
      
    }

    // Display All
    @GetMapping("/getData")
    public List<courseEntity> showData() {

        return cs.showCourse();
    }

    // Display By Id
    @GetMapping("/getData/{id}")
    public courseEntity getData(@PathVariable int id) {

        return cs.getCourse(id);
    }

    // Update
    @PutMapping("/updateData/{id}")
    public courseEntity updateData(@PathVariable int id,
                                   @RequestBody courseEntity ce) {

        return cs.updateCourse(id, ce);
    }

    // Delete
    @DeleteMapping("/deleteData/{id}")
    public String deleteData(@PathVariable int id) {

        return cs.deleteCourse(id);
    }
    
}
