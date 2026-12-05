package com.college.attendance.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.college.attendance.DAO.AttendanceDAO;
import com.college.attendance.Entity.Attendance;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceDAO dao;

    public Attendance createAttendance(Attendance attendance) {

        attendance.setAttendanceId(null);

        return dao.save(attendance);
    }

    public List<Attendance> getAllAttendance() {
        return dao.findAll();
    }

    public Attendance getAttendanceById(Long id) {

        return dao.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Attendance record not found"));
    }

    public Attendance updateAttendance(Long id, Attendance attendance) {

        Attendance existingAttendance = getAttendanceById(id);

        existingAttendance.setStudentName(attendance.getStudentName());
        existingAttendance.setStudentRollNumber(attendance.getStudentRollNumber());
        existingAttendance.setCourseName(attendance.getCourseName());
        existingAttendance.setSessionDate(attendance.getSessionDate());
        existingAttendance.setAttendanceStatus(attendance.getAttendanceStatus());
        existingAttendance.setSessionTopic(attendance.getSessionTopic());
        existingAttendance.setTrainerName(attendance.getTrainerName());

        return dao.save(existingAttendance);
    }

    public String deleteAttendance(Long id) {

        getAttendanceById(id);

        dao.deleteById(id);

        return "Attendance record deleted successfully";
    }
}