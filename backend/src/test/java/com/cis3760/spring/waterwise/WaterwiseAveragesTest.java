package com.cis3760.spring.waterwise;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import com.cis3760.spring.waterwise.dao.InlandWaterQualityDao;
import com.cis3760.spring.waterwise.models.InlandWaterQualityAverages;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * A test harness for the InlandWaterQualityAverages service.
 */
@ExtendWith(MockitoExtension.class)
class WaterwiseAveragesTest {

  @Mock
  private InlandWaterQualityDao inlandWaterQualityDao;

  @InjectMocks
  private WaterwiseServiceImpl waterwiseService;

  private InlandWaterQualityAverages mockAverages;

  /**
   * A function to initialize mocks for all tests.
   */
  @BeforeEach
  public void setup() {
    // Initialize mockAverages with sample data
    mockAverages = new InlandWaterQualityAverages();
    mockAverages.setAverageGranAlkalinity(20.5);
    mockAverages.setAverageCa(15.0);
    mockAverages.setAverageCl(25.5);
    mockAverages.setAverageSpecificConductance(300.0);
    mockAverages.setAverageDic(10.5);
    mockAverages.setAverageDoc(5.0);
    mockAverages.setAverageFe(0.3);
    mockAverages.setAveragePotassium(2.0);
    mockAverages.setAverageMg(8.5);
    mockAverages.setAverageNa(12.3);
    mockAverages.setAverageNh4Nh3(0.1);
    mockAverages.setAverageNo3No2(0.4);
    mockAverages.setAverageTkn(2.5);
    mockAverages.setAverageTn(3.0);
    mockAverages.setAveragePh(7.2);
    mockAverages.setAverageTp(0.02);
    mockAverages.setAverageSio3(4.5);
    mockAverages.setAverageSo4(20.0);
    mockAverages.setAverageHardness(150.0);
  }

  @Test
  void testWaterQualityAveragesConstructor() {
    // Instance with sample data
    InlandWaterQualityAverages averages = new InlandWaterQualityAverages(
        1.0, 2.0, 3.0, 4.0, 5.0, 6.0, 7.0, 8.0, 9.0, 10.0, 
        11.0, 12.0, 13.0, 14.0, 15.0, 16.0, 17.0, 18.0, 19.0
    );

    assertEquals(1.0, averages.getAverageGranAlkalinity());
    assertEquals(2.0, averages.getAverageCa());
    assertEquals(3.0, averages.getAverageCl());
    assertEquals(4.0, averages.getAverageSpecificConductance());
    assertEquals(5.0, averages.getAverageDic());
    assertEquals(6.0, averages.getAverageDoc());
    assertEquals(7.0, averages.getAverageFe());
    assertEquals(8.0, averages.getAveragePotassium());
    assertEquals(9.0, averages.getAverageMg());
    assertEquals(10.0, averages.getAverageNa());
    assertEquals(11.0, averages.getAverageNh4Nh3());
    assertEquals(12.0, averages.getAverageNo3No2());
    assertEquals(13.0, averages.getAverageTkn());
    assertEquals(14.0, averages.getAverageTn());
    assertEquals(15.0, averages.getAveragePh());
    assertEquals(16.0, averages.getAverageTp());
    assertEquals(17.0, averages.getAverageSio3());
    assertEquals(18.0, averages.getAverageSo4());
    assertEquals(19.0, averages.getAverageHardness());
  }

  @Test
  void testWaterQualityAverages() {
    InlandWaterQualityAverages averages = new InlandWaterQualityAverages();

    averages.setAverageGranAlkalinity(5.0);
    averages.setAverageCa(15.0);
    averages.setAverageCl(25.0);
    averages.setAverageSpecificConductance(35.0);
    averages.setAverageDic(45.0);
    averages.setAverageDoc(55.0);
    averages.setAverageFe(65.0);
    averages.setAveragePotassium(75.0);
    averages.setAverageMg(85.0);
    averages.setAverageNa(95.0);
    averages.setAverageNh4Nh3(105.0);
    averages.setAverageNo3No2(115.0);
    averages.setAverageTkn(125.0);
    averages.setAverageTn(135.0);
    averages.setAveragePh(7.5);
    averages.setAverageTp(145.0);
    averages.setAverageSio3(155.0);
    averages.setAverageSo4(165.0);
    averages.setAverageHardness(175.0);

    assertEquals(5.0, averages.getAverageGranAlkalinity());
    assertEquals(15.0, averages.getAverageCa());
    assertEquals(25.0, averages.getAverageCl());
    assertEquals(35.0, averages.getAverageSpecificConductance());
    assertEquals(45.0, averages.getAverageDic());
    assertEquals(55.0, averages.getAverageDoc());
    assertEquals(65.0, averages.getAverageFe());
    assertEquals(75.0, averages.getAveragePotassium());
    assertEquals(85.0, averages.getAverageMg());
    assertEquals(95.0, averages.getAverageNa());
    assertEquals(105.0, averages.getAverageNh4Nh3());
    assertEquals(115.0, averages.getAverageNo3No2());
    assertEquals(125.0, averages.getAverageTkn());
    assertEquals(135.0, averages.getAverageTn());
    assertEquals(7.5, averages.getAveragePh());
    assertEquals(145.0, averages.getAverageTp());
    assertEquals(155.0, averages.getAverageSio3());
    assertEquals(165.0, averages.getAverageSo4());
    assertEquals(175.0, averages.getAverageHardness());
  }

  @Test
  void testAverageInlandWaterQuality() {
    when(inlandWaterQualityDao.findAverages()).thenReturn(mockAverages);

    InlandWaterQualityAverages result = waterwiseService.averageInlandWaterQuality();

    assertEquals(mockAverages, result, "The returned averages should match the mock data");
  }

  @Test
  void testAverageLakeInlandWaterQuality() {
    String lake = "Lake Ontario";
    when(inlandWaterQualityDao.findAveragesByLake(anyString())).thenReturn(mockAverages);

    InlandWaterQualityAverages result = 
        waterwiseService.averageLakeInlandWaterQuality(lake);

    assertEquals(mockAverages, result, 
        "The returned averages for the lake should match the mock data");
  }
}
