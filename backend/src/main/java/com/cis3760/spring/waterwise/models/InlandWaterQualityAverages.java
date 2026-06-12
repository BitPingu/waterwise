package com.cis3760.spring.waterwise.models;


/**
 
 * The Waterwise class contains the water data point averages.
 */
public class InlandWaterQualityAverages {
  private double averageGranAlkalinity;
  private double averageCa;
  private double averageCl;
  private double averageSpecificConductance;
  private double averageDic;
  private double averageDoc;
  private double averageFe;
  private double averagePotassium;
  private double averageMg;
  private double averageNa;
  private double averageNh4Nh3;
  private double averageNo3No2;
  private double averageTkn;
  private double averageTn;
  private double averagePh;
  private double averageTp;
  private double averageSio3;
  private double averageSo4;
  private double averageHardness;


  /**
   * Creates empty water data without initializing any values.
   */
  public InlandWaterQualityAverages() {
    
  }

  /**
   * Creates a water data point and initializes it's values.
   *
   * @param averageGranAlkalinity (mg/L) Average alkalinity level in the water, indicating its 
     ability to neutralize acids.
   * @param averageCa (mg/L) Average calcium concentration in milligrams per liter.
   * @param averageCl (mg/L) Average chloride concentration in milligrams per liter.
   * @param averageSpecificConductance (μS/cm at 25°C) Average water’s ability to conduct 
     electricity, related to the amount of dissolved salts.
   * @param averageDic (mg/L) Average dissolved Inorganic Carbon in the water.
   * @param averageDoc (mg/L) Average dissolved Organic Carbon in the water.
   * @param averageFe (μg/L) Average iron concentration in micrograms per liter.
   * @param averagePotassium (mg/L) Average potassium concentration.
   * @param averageMg (mg/L) Average magnesium concentration.
   * @param averageNa (mg/L) Average sodium concentration.
   * @param averageNh4Nh3 (mg/L) Average ammonium and ammonia concentration.
   * @param averageNo3No2 (μg/L) Average nitrate and nitrite concentration in micrograms per liter.
   * @param averageTkn (mg/L) Average total Kjeldahl Nitrogen.
   * @param averageTn (mg/L) Average total Nitrogen.
   * @param averagePh Average acidity or basicity of the water.
   * @param averageTp (μg/L) Average total Phosphorus concentration.
   * @param averageSio3 (mg/L) Average silicate concentration.
   * @param averageSo4 (mg/L) Average sulfate concentration.
   * @param averageHardness (mg/L) Average total water hardness
   */
  public InlandWaterQualityAverages(double averageGranAlkalinity, double averageCa,
      double averageCl, double averageSpecificConductance, double averageDic, double averageDoc,
      double averageFe, double averagePotassium, double averageMg, double averageNa,
      double averageNh4Nh3, double averageNo3No2, double averageTkn, double averageTn,
      double averagePh, double averageTp, double averageSio3, double averageSo4,
      double averageHardness) {
    this.averageGranAlkalinity = averageGranAlkalinity;
    this.averageCa = averageCa;
    this.averageCl = averageCl;
    this.averageSpecificConductance = averageSpecificConductance;
    this.averageDic = averageDic;
    this.averageDoc = averageDoc;
    this.averageFe = averageFe;
    this.averagePotassium = averagePotassium;
    this.averageMg = averageMg;
    this.averageNa = averageNa;
    this.averageNh4Nh3 = averageNh4Nh3;
    this.averageNo3No2 = averageNo3No2;
    this.averageTkn = averageTkn;
    this.averageTn = averageTn;
    this.averagePh = averagePh;
    this.averageTp = averageTp;
    this.averageSio3 = averageSio3;
    this.averageSo4 = averageSo4;
    this.averageHardness = averageHardness;
  }

  public double getAverageGranAlkalinity() {
    return averageGranAlkalinity;
  }

  public void setAverageGranAlkalinity(double averageGranAlkalinity) {
    this.averageGranAlkalinity = averageGranAlkalinity;
  }

  public double getAverageCa() {
    return averageCa;
  }

  public void setAverageCa(double averageCa) {
    this.averageCa = averageCa;
  }

  public double getAverageCl() {
    return averageCl;
  }

  public void setAverageCl(double averageCl) {
    this.averageCl = averageCl;
  }

  public double getAverageSpecificConductance() {
    return averageSpecificConductance;
  }

  public void setAverageSpecificConductance(double averageSpecificConductance) {
    this.averageSpecificConductance = averageSpecificConductance;
  }

  public double getAverageDic() {
    return averageDic;
  }

  public void setAverageDic(double averageDic) {
    this.averageDic = averageDic;
  }

  public double getAverageDoc() {
    return averageDoc;
  }

  public void setAverageDoc(double averageDoc) {
    this.averageDoc = averageDoc;
  }

  public double getAverageFe() {
    return averageFe;
  }

  public void setAverageFe(double averageFe) {
    this.averageFe = averageFe;
  }

  public double getAveragePotassium() {
    return averagePotassium;
  }

  public void setAveragePotassium(double averagePotassium) {
    this.averagePotassium = averagePotassium;
  }

  public double getAverageMg() {
    return averageMg;
  }

  public void setAverageMg(double averageMg) {
    this.averageMg = averageMg;
  }

  public double getAverageNa() {
    return averageNa;
  }

  public void setAverageNa(double averageNa) {
    this.averageNa = averageNa;
  }

  public double getAverageNh4Nh3() {
    return averageNh4Nh3;
  }

  public void setAverageNh4Nh3(double averageNh4Nh3) {
    this.averageNh4Nh3 = averageNh4Nh3;
  }

  public double getAverageNo3No2() {
    return averageNo3No2;
  }

  public void setAverageNo3No2(double averageNo3No2) {
    this.averageNo3No2 = averageNo3No2;
  }

  public double getAverageTkn() {
    return averageTkn;
  }

  public void setAverageTkn(double averageTkn) {
    this.averageTkn = averageTkn;
  }

  public double getAverageTn() {
    return averageTn;
  }

  public void setAverageTn(double averageTn) {
    this.averageTn = averageTn;
  }

  public double getAveragePh() {
    return averagePh;
  }

  public void setAveragePh(double averagePh) {
    this.averagePh = averagePh;
  }

  public double getAverageTp() {
    return averageTp;
  }

  public void setAverageTp(double averageTp) {
    this.averageTp = averageTp;
  }

  public double getAverageSio3() {
    return averageSio3;
  }

  public void setAverageSio3(double averageSio3) {
    this.averageSio3 = averageSio3;
  }

  public double getAverageSo4() {
    return averageSo4;
  }

  public void setAverageSo4(double averageSo4) {
    this.averageSo4 = averageSo4;
  }

  public double getAverageHardness() {
    return averageHardness;
  }

  public void setAverageHardness(double averageHardness) {
    this.averageHardness = averageHardness;
  }
}
