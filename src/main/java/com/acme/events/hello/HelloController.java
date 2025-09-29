package com.acme.events.hello;

import com.acme.events.common.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HelloController {

  @GetMapping("/api/hello")
  public ApiResponse<Map<String, Object>> hello() {
    return ApiResponse.ok(Map.of(
        "service", "Smart Events API",
        "status", "up",
        "tip", "Swagger UI at /swagger-ui.html"
    ));
  }
}
