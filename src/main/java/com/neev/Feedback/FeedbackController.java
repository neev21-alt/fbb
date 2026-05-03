package com.neev.Feedback;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@RestController
@CrossOrigin(origins="*")
public class FeedbackController {

	private final FeedbackService service;
	
	public FeedbackController(FeedbackService service){
		this.service = service;
	}
	
	@PostMapping("/save")
	public String save(@RequestBody Feedback f){
		return service.save(f);
	}

	@GetMapping("/getall")
	public List<Feedback> getAll(){
		return service.getAll();
	}

}
