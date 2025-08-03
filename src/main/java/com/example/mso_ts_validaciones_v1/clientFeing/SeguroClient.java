package com.example.mso_ts_validaciones_v1.clientFeing;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.mso_ts_validaciones_v1.dto.SeguroResponse;

@FeignClient(name = "SeguroService", url="http://localhost:8080")
public interface SeguroClient {

    @GetMapping("api/seguros/{id}")
    ResponseEntity<SeguroResponse> getSeguro(@PathVariable int id);
    
}
