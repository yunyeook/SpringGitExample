package com.example.myapp.hr.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import com.example.myapp.hr.model.Emp;

@Repository
@Mapper
public interface IEmpRepository {
	int getEmpCount();
	Map<String,Object> getEmpInfo(int empid);
	List<Emp> getAllEmpInfo();
}
