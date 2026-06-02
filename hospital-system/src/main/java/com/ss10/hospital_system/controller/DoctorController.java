package com.ss10.hospital_system.controller;

import com.ss10.hospital_system.dto.ApiResponse;
import com.ss10.hospital_system.dto.DoctorDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {

    @GetMapping
    public ResponseEntity<ApiResponse<List<DoctorDTO>>> getAllDoctors() {
        //  Tạo dữ liệu giả lập
        List<DoctorDTO> doctors = Arrays.asList(
                new DoctorDTO(1L, "Nguyễn Văn A", "Tim mạch"),
                new DoctorDTO(2L, "Trần Thị B", "Nhi khoa")
        );

        //  Tạo thông tin phân trang giả lập
        ApiResponse.MetaData meta = new ApiResponse.MetaData(50, 1, 5, 10);

        ApiResponse<List<DoctorDTO>> response = new ApiResponse<>(
                "success",
                200,
                doctors,
                meta
        );


        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}