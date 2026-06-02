package com.ss10.hospital_system.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {

    private String status;
    private int code;
    private T data;
    private MetaData meta;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MetaData {
        private long totalRecords;
        private int currentPage;
        private int totalPages;
        private int pageSize;
    }
}