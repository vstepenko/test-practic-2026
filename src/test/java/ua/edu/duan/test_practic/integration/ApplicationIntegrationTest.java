package ua.edu.duan.test_practic.integration;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import ua.edu.duan.test_practic.repository.UserRepository;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("integration")

@TestPropertySource(locations = "classpath:application-integration.properties")
class ApplicationIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @BeforeEach
    void cleanDatabase() {
        userRepository.deleteAll();
    }

    @Test
    void createUserReturns200AndCallsService() throws Exception {
        mockMvc.perform(post("/users")
                        .param("login", "test_user")
                        .param("name", "Anastasia")
                        .param("email", "test@example.com"))
                .andExpect(status().isOk());

        mockMvc.perform(get("/users").param("login", "test_user"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.login").value("test_user"));

        assertTrue(userRepository.existsById("test_user"));

    }

    @Test
    void updateUserNameChangesNameInDatabase() throws Exception {
        mockMvc.perform(post("/users")
                        .param("login", "test_user")
                        .param("name", "Anastasia")
                        .param("email", "test@example.com"))
                .andExpect(status().isOk());

        mockMvc.perform(patch("/users")
                        .param("login", "test_user")
                        .param("name", "NewName"))
                .andExpect(status().isOk());

        mockMvc.perform(get("/users").param("login", "test_user"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.userName").value("NewName"));
    }

    @Test
    void deleteUserRemovesUserFromDatabase() throws Exception {
        mockMvc.perform(post("/users")
                        .param("login", "test_user")
                        .param("name", "Anastasia")
                        .param("email", "test@example.com"))
                .andExpect(status().isOk());
        assertTrue(userRepository.existsById("test_user"));

        mockMvc.perform(delete("/users")
                        .param("login", "test_user"))
                .andExpect(status().isOk());

        assertFalse(userRepository.existsById("test_user"));
    }
}


