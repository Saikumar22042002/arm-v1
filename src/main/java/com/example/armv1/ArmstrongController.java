package com.example.armv1;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ArmstrongController {

    /**
     * Checks if a given number is an Armstrong number.
     * @param number The integer to check.
     * @return A ResponseEntity containing a map with the number and a boolean indicating if it's an Armstrong number.
     */
    @GetMapping("/is-armstrong/{number}")
    public ResponseEntity<Map<String, Object>> isArmstrong(@PathVariable int number) {
        boolean isArmstrong = checkArmstrong(number);
        Map<String, Object> response = Map.of(
            "number", number,
            "isArmstrong", isArmstrong
        );
        return ResponseEntity.ok(response);
    }

    private boolean checkArmstrong(int num) {
        if (num < 0) {
            return false;
        }

        String numStr = String.valueOf(num);
        int n = numStr.length();
        long sum = 0;
        int temp = num;

        while (temp > 0) {
            int digit = temp % 10;
            sum += Math.pow(digit, n);
            temp /= 10;
        }

        return sum == num;
    }
}
