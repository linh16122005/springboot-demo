package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/sinhvien")
public class SinhVienController {

    @Autowired
    private SinhVienRepository sinhVienRepository;

    // Yêu cầu 1: (1,0 điểm) API CONTROLLER - API THÊM sinh viên
    @PostMapping
    public ResponseEntity<SinhVien> themSinhVien(@RequestBody SinhVien sinhVien) {
        SinhVien svMoi = sinhVienRepository.save(sinhVien);
        return ResponseEntity.ok(svMoi);
    }

    // Yêu cầu 2: (1,0 điểm) API CONTROLLER - API Xóa sinh viên
    @PostMapping("/delete/{id}")
    public ResponseEntity<String> xoaSinhVien(@PathVariable Long id) {
        if (sinhVienRepository.existsById(id)) {
            sinhVienRepository.deleteById(id);
            return ResponseEntity.ok("Đã xóa sinh viên có ID: " + id);
        }
        return ResponseEntity.badRequest().body("Không tìm thấy sinh viên có ID: " + id);
    }

    // Yêu cầu 3: (1,0 điểm) API CONTROLLER - API tìm kiếm sinh viên theo tên
    @GetMapping("/search")
    public ResponseEntity<List<SinhVien>> timKiemSinhVienTheoTen(@RequestParam String ten) {
        List<SinhVien> danhSach = sinhVienRepository.findByTenContainingIgnoreCase(ten);
        return ResponseEntity.ok(danhSach);
    }

    // Yêu cầu 4: (1,0 điểm) API CONTROLLER - API lấy sinh viên theo ID
    @GetMapping("/{id}")
    public ResponseEntity<SinhVien> laySinhVienTheoId(@PathVariable Long id) {
        Optional<SinhVien> sinhVien = sinhVienRepository.findById(id);
        if (sinhVien.isPresent()) {
            return ResponseEntity.ok(sinhVien.get());
        }
        return ResponseEntity.notFound().build();
    }

    // Yêu cầu 5: (1,0 điểm) API CONTROLLER - API lấy danh sách sinh viên - Get All
    @GetMapping
    public ResponseEntity<List<SinhVien>> layDanhSachSinhVien() {
        List<SinhVien> danhSach = sinhVienRepository.findAll();
        return ResponseEntity.ok(danhSach);
    }

    // Yêu cầu 6: (1,0 điểm) API CONTROLLER - API cập nhật sinh viên
    @PostMapping("/update/{id}")
    public ResponseEntity<SinhVien> capNhatSinhVien(@PathVariable Long id, @RequestBody SinhVien chiTietSinhVien) {
        Optional<SinhVien> sinhVienCu = sinhVienRepository.findById(id);

        if (sinhVienCu.isPresent()) {
            SinhVien sv = sinhVienCu.get();
            // Cập nhật thông tin
            sv.setTen(chiTietSinhVien.getTen());
            sv.setTuoi(chiTietSinhVien.getTuoi());
            sv.setLop(chiTietSinhVien.getLop());

            SinhVien svDaCapNhat = sinhVienRepository.save(sv);
            return ResponseEntity.ok(svDaCapNhat);
        }
        return ResponseEntity.notFound().build();
    }
}