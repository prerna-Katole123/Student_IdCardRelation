package com.example.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Dto.IdCarddto;
import com.example.demo.Entity.IdCard;
import com.example.demo.Entity.Student;
import com.example.demo.Repo.IdCardRepo;
import com.example.demo.Repo.StudentRepo;

@Service
public class IdCardSerImpl implements IdCardService {

	private IdCardRepo idCardRepo;

	@Autowired
	public void setIdCardRepo(IdCardRepo idCardRepo) {
		this.idCardRepo = idCardRepo;
	}

	@Autowired
	StudentRepo studentRepo;

	@Override
	public void saveIdCard(IdCarddto idCarddto) {
		IdCard idCard = new IdCard();
		idCard.setExpiryDate(idCarddto.getExpiryDate());
		idCard.setIssueDate(idCarddto.getIssueDate());

		Student student = studentRepo.findById(idCarddto.getStudentId()).get();
		student.setIdCard(idCard);
		studentRepo.save(student);

	}

	@Override
	public IdCard getIdCard(int id) {
		return idCardRepo.findById(id).get();
	}

	@Override
	public List<IdCard> getAllCard() {
		return idCardRepo.findAll();
	}

}
