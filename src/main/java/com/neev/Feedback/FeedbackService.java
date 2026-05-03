package com.neev.Feedback;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Service
public class FeedbackService {

	private final FeedbackDAO dao;
	
	public FeedbackService(FeedbackDAO dao){
		this.dao = dao;
	}

	public String save(Feedback f){
		try{
			dao.save(f);
			return "Thank you for your feedback!!!";
		} catch(Exception e){
			return "issue " + e;
		}
	}

	public List<Feedback> getAll(){
		return dao.getAll();
	}

}
