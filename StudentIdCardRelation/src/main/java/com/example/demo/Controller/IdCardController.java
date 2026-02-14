package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.IdCarddto;
import com.example.demo.Entity.IdCard;
import com.example.demo.Service.IdCardService;

@RestController
public class IdCardController {

	@Autowired
	IdCardService idCardService;

	@PostMapping("sendidcard")
	public ResponseEntity<String> saveIdCard(@RequestBody IdCarddto idCarddto) {
		idCardService.saveIdCard(idCarddto);
		return new ResponseEntity<String>("idcard created", HttpStatus.CREATED);
	}
	
	@GetMapping("idcard/{id}")
	public ResponseEntity<IdCard> getIdCard(@PathVariable int id)
	{
		IdCard idCard=idCardService.getIdCard(id);
		return new ResponseEntity<IdCard>(idCard, HttpStatus.OK);
	}

	@GetMapping("idcards")
	public ResponseEntity<List<IdCard>> getAllIdCards()
	{
		List<IdCard> list=idCardService.getAllCard();
		return new ResponseEntity<>(list, HttpStatus.OK);
	}
}
