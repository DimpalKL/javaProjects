package com.emp.Emp.service;
import com.emp.Emp.entity.Employee;
//import com.management.entity.Employee;
//import com.management.repository.EmpRepo;
import com.emp.Emp.repository.EmpRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmpService {
    @Autowired
    private EmpRepo empRepo;
    public void addEmp(Employee e)
    {
        empRepo.save(e);

    }
    public List<Employee> getAllEmp()
    {
        return empRepo.findAll();
    }
    public Employee getEMpById(int id)
    {
        Optional<Employee> e =empRepo.findById(id);
        if(e.isPresent())
        {
            return e.get();
        }
        return null;
    }
    public void deleteEmp(int id)
    {
        empRepo.deleteById(id);

    }

}
