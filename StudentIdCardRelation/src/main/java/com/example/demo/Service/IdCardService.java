package com.example.demo.Service;

import java.util.List;

import com.example.demo.Dto.IdCarddto;
import com.example.demo.Entity.IdCard;

public interface IdCardService {
public void saveIdCard(IdCarddto idCarddto);
public IdCard getIdCard(int id);
public List<IdCard> getAllCard();
}
