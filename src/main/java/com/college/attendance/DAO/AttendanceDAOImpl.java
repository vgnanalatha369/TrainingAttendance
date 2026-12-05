package com.college.attendance.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.college.attendance.Entity.Attendance;
import com.college.attendance.Repository.AttendanceRepository;

@Repository
public class AttendanceDAOImpl implements AttendanceDAO {

    @Autowired
    private AttendanceRepository repository;

    @Override
    public Attendance save(Attendance attendance) {
        return repository.save(attendance);
    }

    @Override
    public List<Attendance> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Attendance> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}