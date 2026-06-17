package ar.edu.unlar.prog3.tpcomparablecomparator.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class EstudianteControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void debeResponderLaListaOrdenadaPorPromedioDescendente() throws Exception {
        mockMvc.perform(get("/api/estudiantes")
                        .param("sortBy", "promedio")
                        .param("order", "desc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].legajo").value("LU-2024-004"))
                .andExpect(jsonPath("$[1].legajo").value("LU-2024-005"))
                .andExpect(jsonPath("$[9].legajo").value("LU-2024-009"));
    }

    @Test
    void debeAplicarLosValoresPorDefecto() throws Exception {
        mockMvc.perform(get("/api/estudiantes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].legajo").value("LU-2024-009"));
    }

    @Test
    void debeResponderBadRequestCuandoElCriterioNoExiste() throws Exception {
        mockMvc.perform(get("/api/estudiantes")
                        .param("sortBy", "colorFavorito"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error")
                        .value("Criterio de ordenamiento no válido"))
                .andExpect(jsonPath("$.criterioRecibido")
                        .value("colorFavorito"))
                .andExpect(jsonPath("$.criteriosAceptados[0]")
                        .value("promedio"))
                .andExpect(jsonPath("$.criteriosAceptados[4]")
                        .value("legajo"));
    }
}
