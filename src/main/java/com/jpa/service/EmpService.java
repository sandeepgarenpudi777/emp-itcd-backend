package com.jpa.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jpa.entity.Emp;
import com.jpa.repository.EmpRepository;

@Service
public class EmpService {
	
	@Autowired
	private EmpRepository repo;
	
	public Emp addEmp(Emp e) {
		return repo.save(e);
	}

	public List<Emp> getAllEmps() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	public Emp getById(long id) {
		// TODO Auto-generated method stub
		return repo.getById(id);
	}

	public Emp updateEmp(long id, Emp e) {
		// TODO Auto-generated method stub
		Emp ue=getById(id);
		ue.setName(e.getName());
		ue.setDesg(e.getDesg());
		ue.setSalary(e.getSalary());
		return repo.save(ue);
	}
	
	
	public void deleteEmp(long id) {
		repo.deleteById(id);
	}
	
	
	
}
