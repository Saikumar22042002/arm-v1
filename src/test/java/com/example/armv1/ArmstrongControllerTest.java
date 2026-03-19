package com.example.armv1;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ArmstrongControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void healthCheckShouldBeOk() throws Exception {
        mockMvc.perform(get("/actuator/health"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.status", is("UP")));
    }

    @Test
    void shouldReturnTrueForArmstrongNumber153() throws Exception {
        mockMvc.perform(get("/is-armstrong/153"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.number", is(153)))
               .andExpect(jsonPath("$.isArmstrong", is(true)));
    }

    @Test
    void shouldReturnFalseForNonArmstrongNumber154() throws Exception {
        mockMvc.perform(get("/is-armstrong/154"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.number", is(154)))
               .andExpect(jsonPath("$.isArmstrong", is(false)));
    }

    @Test
    void shouldReturnTrueForZero() throws Exception {
        mockMvc.perform(get("/is-armstrong/0"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.number", is(0)))
               .andExpect(jsonPath("$.isArmstrong", is(true)));
    }

    @Test
    void shouldReturnTrueForSingleDigitNumbers() throws Exception {
        mockMvc.perform(get("/is-armstrong/9"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.number", is(9)))
               .andExpect(jsonPath("$.isArmstrong", is(true)));
    }

    @Test
    void shouldReturnFalseForNegativeNumbers() throws Exception {
        mockMvc.perform(get("/is-armstrong/-153"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.number", is(-153)))
               .andExpect(jsonPath("$.isArmstrong", is(false)));
    }
}
