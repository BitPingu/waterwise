package com.cis3760.spring.controllers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.cis3760.spring.waterwise.WaterwiseService;
import com.cis3760.spring.waterwise.models.InlandWaterQuality;
import com.cis3760.spring.waterwise.models.LakeCoords;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

/**
 * A test harness for the WaterwiseController api endpoints.
 */
@WebMvcTest
class WaterwiseControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @MockBean
  private WaterwiseService waterwiseService;

  @ParameterizedTest
  @ValueSource(strings = {"/api/waterwise/get/inland-water-quality/1",
    "/api/waterwise/all/inland-water-quality",
    "/api/waterwise/count/inland-water-quality",
    "/api/waterwise/average/inland-water-quality",
    "/api/waterwise/lakes/inland-water-quality",
    "/api/waterwise/get/coords?lake=Chub Lake"})
  void testGetInlandWaterQuality(String arg) throws Exception {
    ResultActions result = mockMvc.perform(get(arg));
    result.andExpect(status().isOk());
  }

  @Test
  void testAddInlandWaterQuality() throws Exception {
    InlandWaterQuality inlandWaterQuality = new InlandWaterQuality();
    ObjectMapper mapper = new ObjectMapper();
    String jsonContent = mapper.writeValueAsString(inlandWaterQuality);
    ResultActions result = mockMvc.perform(post("/api/waterwise/add/inland-water-quality")
            .contentType(MediaType.APPLICATION_JSON).content(jsonContent));
    result.andExpect(status().isOk());
  }

  @Test
  void testAddLakeCoords() throws Exception {
    LakeCoords lakeCoords = new LakeCoords();
    ObjectMapper mapper = new ObjectMapper();
    String jsonContent = mapper.writeValueAsString(lakeCoords);
    ResultActions result = mockMvc.perform(post("/api/waterwise/add/coords")
            .contentType(MediaType.APPLICATION_JSON).content(jsonContent));
    result.andExpect(status().isOk());
  }

  @Test
  void testUpdateInlandWaterQuality() throws Exception {
    InlandWaterQuality inlandWaterQuality = new InlandWaterQuality();
    ObjectMapper mapper = new ObjectMapper();
    String jsonContent = mapper.writeValueAsString(inlandWaterQuality);
    ResultActions result = mockMvc.perform(put("/api/waterwise/update/inland-water-quality")
            .contentType(MediaType.APPLICATION_JSON).content(jsonContent));
    result.andExpect(status().isOk());
  }

  @Test
  void testDeleteInlandWaterQuality() throws Exception {
    ResultActions result = mockMvc.perform(delete("/api/waterwise/delete/inland-water-quality/1"));
    result.andExpect(status().isOk());
  }
}
