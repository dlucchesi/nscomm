package com.dlucchesi.nscomm.catalog.controller.imp;

import com.dlucchesi.nscomm.catalog.controller.HealthCheckController;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api/healthcheck")
@RequiredArgsConstructor
@Slf4j
public class HealthCheckControllerImp implements HealthCheckController {

  @GetMapping
  @Override
  public ResponseEntity<String> perform() {
    log.debug("Health check");
    return ResponseEntity.ok().body("[ OK ]");
  }

}
