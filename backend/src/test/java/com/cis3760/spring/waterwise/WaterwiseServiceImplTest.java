package com.cis3760.spring.waterwise;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.cis3760.spring.waterwise.dao.InlandWaterQualityDao;
import com.cis3760.spring.waterwise.dao.LakeCoordsDao;
import com.cis3760.spring.waterwise.models.InlandWaterQuality;
import com.cis3760.spring.waterwise.models.LakeCoords;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;


/**
 * A test harness for the InlandWaterQuality service.
 */
class WaterwiseServiceImplTest {

  @Mock
  private InlandWaterQualityDao inlandWaterQualityDao;

  @Mock
  private LakeCoordsDao lakeCoordsDao;

  @InjectMocks
  private WaterwiseServiceImpl waterwiseService;

  /**
   * A function to initialize mocks for all tests.
   */
  @BeforeEach
  public void setUp() {
    MockitoAnnotations.openMocks(this);
  }

  @Test
  void testInlandWaterQualityConstructor() {
    // Sample data
    Integer id = 1;
    String lake = "Sample Lake";
    String stationCode = "S001";
    String station = "Sample Station";
    Date sampleDate = new Date();
    double granAlkalinity = 10.0;
    double ca = 20.0;
    double cl = 30.0;
    double specificConductance = 40.0;
    double dic = 50.0;
    double doc = 60.0;
    double fe = 70.0;
    double potassium = 80.0;
    double mg = 90.0;
    double na = 100.0;
    double nh4Nh3 = 110.0;
    double no3No2 = 120.0;
    double tkn = 130.0;
    double tn = 140.0;
    double ph = 7.5;
    double tp = 150.0;
    double sio3 = 160.0;
    double so4 = 170.0;
    double hardness = 180.0;

    InlandWaterQuality waterQuality = new InlandWaterQuality(
        id, lake, stationCode, station, sampleDate, granAlkalinity, ca, cl,
        specificConductance, dic, doc, fe, potassium, mg, na, nh4Nh3, no3No2,
        tkn, tn, ph, tp, sio3, so4, hardness
    );

    assertEquals(id, waterQuality.getId());
    assertEquals(lake, waterQuality.getLake());
    assertEquals(stationCode, waterQuality.getStationCode());
    assertEquals(station, waterQuality.getStation());
    assertEquals(sampleDate, waterQuality.getSampleDate());
    assertEquals(granAlkalinity, waterQuality.getGranAlkalinity());
    assertEquals(ca, waterQuality.getCa());
    assertEquals(cl, waterQuality.getCl());
    assertEquals(specificConductance, waterQuality.getSpecificConductance());
    assertEquals(dic, waterQuality.getDic());
    assertEquals(doc, waterQuality.getDoc());
    assertEquals(fe, waterQuality.getFe());
    assertEquals(potassium, waterQuality.getPotassium());
    assertEquals(mg, waterQuality.getMg());
    assertEquals(na, waterQuality.getNa());
    assertEquals(nh4Nh3, waterQuality.getNh4Nh3());
    assertEquals(no3No2, waterQuality.getNo3No2());
    assertEquals(tkn, waterQuality.getTkn());
    assertEquals(tn, waterQuality.getTn());
    assertEquals(ph, waterQuality.getPh());
    assertEquals(tp, waterQuality.getTp());
    assertEquals(sio3, waterQuality.getSio3());
    assertEquals(so4, waterQuality.getSo4());
    assertEquals(hardness, waterQuality.getHardness());
  }

  @Test
  void testInlandWaterQuality() {
    InlandWaterQuality inlandWaterQuality = new InlandWaterQuality();
    Integer id = 1;
    String lake = "Red Chalk Lake (Main Basin)";
    String stationCode = "RCM";
    String station = "03007752001";
    Date sampleDate = new Date(1462320000);
    double granAlkalinity = 3.47;
    double ca = 1.68;
    double cl = 0.24;
    double specificConductance = 20;
    double dic = 1.8;
    double doc = 3.4;
    double fe = 130;
    double potassium = 0.33;
    double mg = 0.56;
    double na = 0.63;
    double nh4Nh3 = 6;
    double no3No2 = 112;
    double tkn = 154;
    double tn = 266;
    double ph = 6.22;
    double tp = 5;
    double sio3 = 1.48;
    double so4 = 3.25;
    double hardness = 0;

    inlandWaterQuality.setId(id);
    inlandWaterQuality.setLake(lake);
    inlandWaterQuality.setStationCode(stationCode);
    inlandWaterQuality.setStation(station);
    inlandWaterQuality.setSampleDate(sampleDate);
    inlandWaterQuality.setGranAlkalinity(granAlkalinity);
    inlandWaterQuality.setCa(ca);
    inlandWaterQuality.setCl(cl);
    inlandWaterQuality.setSpecificConductance(specificConductance);
    inlandWaterQuality.setDic(dic);
    inlandWaterQuality.setDoc(doc);
    inlandWaterQuality.setFe(fe);
    inlandWaterQuality.setPotassium(potassium);
    inlandWaterQuality.setMg(mg);
    inlandWaterQuality.setNa(na);
    inlandWaterQuality.setNh4Nh3(nh4Nh3);
    inlandWaterQuality.setNo3No2(no3No2);
    inlandWaterQuality.setTkn(tkn);
    inlandWaterQuality.setTn(tn);
    inlandWaterQuality.setPh(ph);
    inlandWaterQuality.setTp(tp);
    inlandWaterQuality.setSio3(sio3);
    inlandWaterQuality.setSo4(so4);
    inlandWaterQuality.setHardness(hardness, mg, ca);

    assertEquals(id, inlandWaterQuality.getId());
    assertEquals(lake, inlandWaterQuality.getLake());
    assertEquals(stationCode, inlandWaterQuality.getStationCode());
    assertEquals(station, inlandWaterQuality.getStation());
    assertEquals(sampleDate, inlandWaterQuality.getSampleDate());
    assertEquals(granAlkalinity, inlandWaterQuality.getGranAlkalinity());
    assertEquals(ca, inlandWaterQuality.getCa());
    assertEquals(cl, inlandWaterQuality.getCl());
    assertEquals(specificConductance, inlandWaterQuality.getSpecificConductance());
    assertEquals(dic, inlandWaterQuality.getDic());
    assertEquals(doc, inlandWaterQuality.getDoc());
    assertEquals(fe, inlandWaterQuality.getFe());
    assertEquals(potassium, inlandWaterQuality.getPotassium());
    assertEquals(mg, inlandWaterQuality.getMg());
    assertEquals(na, inlandWaterQuality.getNa());
    assertEquals(nh4Nh3, inlandWaterQuality.getNh4Nh3());
    assertEquals(no3No2, inlandWaterQuality.getNo3No2());
    assertEquals(tkn, inlandWaterQuality.getTkn());
    assertEquals(tn, inlandWaterQuality.getTn());
    assertEquals(ph, inlandWaterQuality.getPh());
    assertEquals(tp, inlandWaterQuality.getTp());
    assertEquals(sio3, inlandWaterQuality.getSio3());
    assertEquals(so4, inlandWaterQuality.getSo4());
    assertEquals(6.5, inlandWaterQuality.getHardness());
  }

  @Test
  void testAddInlandWaterQuality() {
    InlandWaterQuality newInlandWaterQuality = new InlandWaterQuality();
    when(inlandWaterQualityDao.save(newInlandWaterQuality)).thenReturn(newInlandWaterQuality);

    String result = waterwiseService.addInlandWaterQuality(newInlandWaterQuality);

    assertEquals("Saved", result);
    verify(inlandWaterQualityDao, times(1)).save(newInlandWaterQuality);
  }

  @Test
  void testGetInlandWaterQuality() {
    InlandWaterQuality expectedInlandWaterQuality = new InlandWaterQuality();
    when(inlandWaterQualityDao.findById(1)).thenReturn(Optional.of(expectedInlandWaterQuality));

    InlandWaterQuality result = waterwiseService.getInlandWaterQuality(1);

    assertEquals(expectedInlandWaterQuality, result);
    verify(inlandWaterQualityDao, times(1)).findById(1);
  }

  @Test
  void testUpdateInlandWaterQuality() {
    InlandWaterQuality updatedInlandWaterQuality = new InlandWaterQuality();
    when(inlandWaterQualityDao.save(updatedInlandWaterQuality)).thenReturn(
          updatedInlandWaterQuality);

    String result = waterwiseService.updateInlandWaterQuality(updatedInlandWaterQuality);

    assertEquals("Updated", result);
    verify(inlandWaterQualityDao, times(1)).save(updatedInlandWaterQuality);
  }

  @Test
  void testDeleteInlandWaterQuality() {
    Integer id = 1;

    String result = waterwiseService.deleteInlandWaterQuality(id);

    assertEquals("Deleted", result);
    verify(inlandWaterQualityDao, times(1)).deleteById(id);
  }

  @Test
  void testAllInlandWaterQuality() {
    List<InlandWaterQuality> expectedInlandWaterQuality = new ArrayList<>();
    when(inlandWaterQualityDao.findAll()).thenReturn(expectedInlandWaterQuality);

    Iterable<InlandWaterQuality> result = waterwiseService.allInlandWaterQuality();

    assertNotNull(result);
    assertEquals(expectedInlandWaterQuality, result);
    verify(inlandWaterQualityDao, times(1)).findAll();
  }

  @Test
  void testCountInlandWaterQuality() {
    Integer expectedCountInlandWaterQuality = 5;
    when(inlandWaterQualityDao.getCount()).thenReturn(expectedCountInlandWaterQuality);

    Integer result = waterwiseService.countInlandWaterQuality();

    assertNotNull(result);
    assertEquals(expectedCountInlandWaterQuality, result);
    verify(inlandWaterQualityDao, times(1)).getCount();
  }

  @Test
  void testWaterHardness() {
    InlandWaterQuality newInlandWaterQuality = new InlandWaterQuality();

    // Test data
    double ca = 40.0;
    double mg = 30.0;

    newInlandWaterQuality.setHardness(0.0, mg, ca);
    double result = newInlandWaterQuality.getHardness();

    double expectedHardness = Math.round(((2.5 * ca) + (4.1 * mg)) * 100.0) / 100.0;

    assertEquals(expectedHardness, result);
  }

  @Test
  void testGetLakeCoordinates() {
    String lake = "Chub Lake";
    LakeCoords expectedLakeCoords = new LakeCoords();
    when(lakeCoordsDao.findByLake(lake)).thenReturn(expectedLakeCoords);

    LakeCoords result = waterwiseService.getLakeCoordinates(lake);

    assertEquals(expectedLakeCoords, result);
    verify(lakeCoordsDao, times(1)).findByLake(lake);
  }

  @Test
  void testAddLakeCoordinates() {
    LakeCoords newLakeCoords = new LakeCoords();
    when(lakeCoordsDao.save(newLakeCoords)).thenReturn(newLakeCoords);

    String result = waterwiseService.addLakeCoordinates(newLakeCoords);

    assertEquals("Saved", result);
    verify(lakeCoordsDao, times(1)).save(newLakeCoords);
  }
}
