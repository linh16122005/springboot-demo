package com.example.demo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SinhVienRepository extends JpaRepository<SinhVien, Long> {
    // Hàm hỗ trợ cho Yêu cầu 3: Tìm kiếm theo tên (chứa từ khóa)
    List<SinhVien> findByTenContainingIgnoreCase(String ten);
}