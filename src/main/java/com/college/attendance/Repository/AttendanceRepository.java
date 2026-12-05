package com.college.attendance.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.college.attendance.Entity.Attendance;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

}