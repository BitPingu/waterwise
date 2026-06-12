package com.cis3760.spring.waterwise.models;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.util.Date;

/**
 * The Waterwise class contains the water data points text, and id to be stored in the database.
 */
@Entity // This tells Hibernate to make a table out of this class
public class InlandWaterQuality {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;
  private String lake;
  private String stationCode;
  private String station;
  private Date sampleDate;
  private double granAlkalinity;
  private double ca;
  private double cl;
  private double specificConductance;
  private double dic;
  private double doc;
  private double fe;
  private double potassium;
  private double mg;
  private double na;
  private double nh4Nh3;
  private double no3No2;
  private double tkn;
  private double tn;
  private double ph;
  private double tp;
  private double sio3;
  private double so4;
  private double hardness;


  /**
   * Creates empty water data without initializing any values.
   */
  public InlandWaterQuality() {
    
  }

  /**
   * Creates a water data point and initializes it's values.
   *
   * @param id The id of the water data point in the waterwise table.
   * @param lake Name of the lake where the sample was taken.
   * @param stationCode Station code for the sampling point.
   * @param station Specific name or details of the station.
   * @param sampleDate Sample date in YYYYMMDD format.
   * @param granAlkalinity (mg/L) Alkalinity level in the water, indicating its ability to 
   *        neutralize acids.
   * @param ca (mg/L) Calcium concentration in milligrams per liter.
   * @param cl (mg/L) Chloride concentration in milligrams per liter.
   * @param specificConductance (μS/cm at 25°C) Water’s ability to conduct electricity, 
   *        related to the amount of dissolved salts.
   * @param dic (mg/L) Dissolved Inorganic Carbon in the water.
   * @param doc (mg/L) Dissolved Organic Carbon in the water.
   * @param fe (μg/L) Iron concentration in micrograms per liter.
   * @param potassium (mg/L) Potassium concentration.
   * @param mg (mg/L) Magnesium concentration.
   * @param na (mg/L) Sodium concentration.
   * @param nh4Nh3 (mg/L) Ammonium and ammonia concentration.
   * @param no3No2 (μg/L) Nitrate and nitrite concentration in micrograms per liter.
   * @param tkn (mg/L) Total Kjeldahl Nitrogen.
   * @param tn (mg/L) Total Nitrogen.
   * @param ph Acidity or basicity of the water.
   * @param tp (μg/L) Total Phosphorus concentration.
   * @param sio3 (mg/L) Silicate concentration.
   * @param so4 (mg/L) Sulfate concentration.
   * @param hardness (mg/L) total water hardness
   */
  public InlandWaterQuality(Integer id, String lake, String stationCode, String station,
          Date sampleDate, double granAlkalinity, double ca, double cl,
          double specificConductance, double dic, double doc, double fe, double potassium,
          double mg, double na, double nh4Nh3, double no3No2, double tkn, double tn, double ph,
          double tp, double sio3, double so4, double hardness) {
    this.id = id;
    this.lake = lake;
    this.stationCode = stationCode;
    this.station = station;
    this.sampleDate = sampleDate;
    this.granAlkalinity = granAlkalinity;
    this.ca = ca;
    this.cl = cl;
    this.specificConductance = specificConductance;
    this.dic = dic;
    this.doc = doc;
    this.fe = fe;
    this.potassium = potassium;
    this.mg = mg;
    this.na = na;
    this.nh4Nh3 = nh4Nh3;
    this.no3No2 = no3No2;
    this.tkn = tkn;
    this.tn = tn;
    this.ph = ph;
    this.tp = tp;
    this.sio3 = sio3;
    this.so4 = so4;
    this.hardness = hardness;
  }

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public String getLake() {
    return lake;
  }

  public void setLake(String lake) {
    this.lake = lake;
  }

  public String getStationCode() {
    return stationCode;
  }

  public void setStationCode(String stationCode) {
    this.stationCode = stationCode;
  }

  public String getStation() {
    return station;
  }

  public void setStation(String station) {
    this.station = station;
  }

  public Date getSampleDate() {
    return sampleDate;
  }

  public void setSampleDate(Date sampleDate) {
    this.sampleDate = sampleDate;
  }

  public double getGranAlkalinity() {
    return granAlkalinity;
  }

  public void setGranAlkalinity(double granAlkalinity) {
    this.granAlkalinity = granAlkalinity;
  }

  public double getCa() {
    return ca;
  }

  public void setCa(double ca) {
    this.ca = ca;
  }

  public double getCl() {
    return cl;
  }

  public void setCl(double cl) {
    this.cl = cl;
  }

  public double getSpecificConductance() {
    return specificConductance;
  }

  public void setSpecificConductance(double specificConductance) {
    this.specificConductance = specificConductance;
  }

  public double getDic() {
    return dic;
  }

  public void setDic(double dic) {
    this.dic = dic;
  }

  public double getDoc() {
    return doc;
  }

  public void setDoc(double doc) {
    this.doc = doc;
  }

  public double getFe() {
    return fe;
  }

  public void setFe(double fe) {
    this.fe = fe;
  }

  public double getPotassium() {
    return potassium;
  }

  public void setPotassium(double potassium) {
    this.potassium = potassium;
  }

  public double getMg() {
    return mg;
  }

  public void setMg(double mg) {
    this.mg = mg;
  }

  public double getNa() {
    return na;
  }

  public void setNa(double na) {
    this.na = na;
  }

  public double getNh4Nh3() {
    return nh4Nh3;
  }

  public void setNh4Nh3(double nh4Nh3) {
    this.nh4Nh3 = nh4Nh3;
  }

  public double getNo3No2() {
    return no3No2;
  }

  public void setNo3No2(double no3No2) {
    this.no3No2 = no3No2;
  }

  public double getTkn() {
    return tkn;
  }

  public void setTkn(double tkn) {
    this.tkn = tkn;
  }

  public double getTn() {
    return tn;
  }

  public void setTn(double tn) {
    this.tn = tn;
  }

  public double getPh() {
    return ph;
  }

  public void setPh(double ph) {
    this.ph = ph;
  }

  public double getTp() {
    return tp;
  }

  public void setTp(double tp) {
    this.tp = tp;
  }

  public double getSio3() {
    return sio3;
  }

  public void setSio3(double sio3) {
    this.sio3 = sio3;
  }

  public double getSo4() {
    return so4;
  }

  public void setSo4(double so4) {
    this.so4 = so4;
  }

  public double getHardness() {
    return hardness;
  }

  /**
   * Sets the total water hardness based on the concentrations of magnesium and calcium.
   * The hardness is calculated using the formula: (2.5 * ca) + (4.1 * mg),
   * then rounded to two decimal places.
   *
   * @param hardness calculated water hardness (mg/L)
   * @param mg magnesium concentration (mg/L)
   * @param ca calcium concentration (mg/L)
   */
  public void setHardness(double hardness, double mg, double ca) {
    this.hardness = Math.round(((2.5 * ca) + (4.1 * mg)) * 100.0) / 100.0;
  }
}