package project;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ProjectPsychometrieApplicationTests {
    @Autowired MockMvc mvc;
    @Test void helloIsPublic() throws Exception {
        mvc.perform(get("/api/v1/hello")).andExpect(status().isOk()).andExpect(content().string("Backend OK"));
    }
    @Test void healthIsPublicWithoutDetails() throws Exception {
        mvc.perform(get("/actuator/health")).andExpect(status().isOk()).andExpect(jsonPath("$.status").value("UP"))
            .andExpect(jsonPath("$.components").doesNotExist());
    }
    @Test void otherEndpointsAreDenied() throws Exception {
        for (String path : new String[]{"/actuator/env","/actuator","/api/v1/unknown","/error"})
            mvc.perform(get(path)).andExpect(status().isForbidden());
        mvc.perform(post("/api/v1/hello")).andExpect(status().isForbidden());
    }
    @Test void arbitraryCrossOriginIsNotAllowed() throws Exception {
        mvc.perform(get("/api/v1/hello").header("Origin","https://example.invalid"))
            .andExpect(header().doesNotExist("Access-Control-Allow-Origin"));
    }
}
