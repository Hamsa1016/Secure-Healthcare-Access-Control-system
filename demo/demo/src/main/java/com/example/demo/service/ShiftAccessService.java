package com.example.demo.service;

import com.example.demo.entity.UserShift;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.UserShiftRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class ShiftAccessService {

    private final UserShiftRepository userShiftRepository;
    private final UserRepository userRepository;

    public ShiftAccessService(UserShiftRepository userShiftRepository,
                              UserRepository userRepository) {
        this.userShiftRepository = userShiftRepository;
        this.userRepository = userRepository;
    }

    // ✅ HEAD_NURSE bypasses shift check
    private boolean isHeadNurse(Long userId) {
        return userRepository.findById(userId)
                .map(u -> "HEAD_NURSE".equalsIgnoreCase(u.getSubRole()))
                .orElse(false);
    }

    public boolean isUserWithinShift(Long userId) {
        if (isHeadNurse(userId)) return true; // ✅ HEAD_NURSE always allowed

        Optional<UserShift> shiftOpt =
                userShiftRepository.findTopByUserIdOrderByIdDesc(userId);

        if (shiftOpt.isEmpty()) return false;

        UserShift shift = shiftOpt.get();
        LocalDate today = LocalDate.now();

        if (today.isBefore(shift.getStartDate()) ||
                today.isAfter(shift.getEndDate())) return false;

        return isWithinShiftTime(shift.getShiftName(), LocalTime.now());
    }

    public boolean isUserAllowedToLogin(Long userId) {
        if (isHeadNurse(userId)) return true; // ✅ HEAD_NURSE always allowed

        LocalDate today = LocalDate.now();
        LocalTime now   = LocalTime.now();

        List<UserShift> shifts =
                userShiftRepository
                        .findByUserIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                                userId, today, today);

        if (shifts == null || shifts.isEmpty()) return false;

        for (UserShift shift : shifts) {
            if (isWithinShiftTime(shift.getShiftName(), now)) return true;
        }

        return false;
    }

    public String getActiveShiftName(Long userId) {
        if (isHeadNurse(userId)) return "Head Nurse"; // ✅ HEAD_NURSE label

        Optional<UserShift> shiftOpt =
                userShiftRepository.findTopByUserIdOrderByIdDesc(userId);

        if (shiftOpt.isEmpty()) return "No Shift";

        UserShift shift = shiftOpt.get();
        LocalTime now   = LocalTime.now();

        return isWithinShiftTime(shift.getShiftName(), now)
                ? shift.getShiftName()
                : "Outside Shift";
    }

    private boolean isWithinShiftTime(String shiftName, LocalTime now) {
        if (shiftName == null) return false;
        switch (shiftName.toUpperCase()) {
            case "MORNING": return !now.isBefore(LocalTime.of(6, 0))  && now.isBefore(LocalTime.of(14, 0));
            case "EVENING": return !now.isBefore(LocalTime.of(14, 0)) && now.isBefore(LocalTime.of(22, 0));
            case "NIGHT":   return now.isAfter(LocalTime.of(22, 0))   || now.isBefore(LocalTime.of(6, 0));
            default:        return false;
        }
    }
}