package re.b1ss8it210.controller;


import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.b1ss8it210.dto.AddressDto;

@RestController
@RequestMapping("/api/address")
public class UserController {

    @PostMapping("/update")
    public ResponseEntity<String> updateAddress(@Valid @RequestBody AddressDto addressDto) {

        // Giả lập lưu DB
        return ResponseEntity.ok("Cập nhật địa chỉ thành công!");
    }
}