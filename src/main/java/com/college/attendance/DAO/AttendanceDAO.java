package com.college.attendance.DAO;

import java.util.List;
import java.util.Optional;

import com.college.attendance.Entity.Attendance;

public interface AttendanceDAO {

    Attendance save(Attendance attendance);

    List<Attendance> findAll();

    Optional<Attendance> findById(Long id);

    void deleteById(Long id);
}