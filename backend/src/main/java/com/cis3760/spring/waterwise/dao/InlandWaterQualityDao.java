package com.cis3760.spring.waterwise.dao;

import com.cis3760.spring.waterwise.models.InlandWaterQuality;
import com.cis3760.spring.waterwise.models.InlandWaterQualityAverages;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

/**
 * The InlandWaterQualityDao class is used to perform CRUD operations
 * for the InlandWaterQuality table in the database.
 */
public interface InlandWaterQualityDao extends CrudRepository<InlandWaterQuality, Integer> {
  /**
   * Queries the quantity of water data points in the InlandWaterQuality table.
   *
   * @return The quantity of water data points in the InlandWaterQuality table.
   */
  @Query("SELECT COUNT(*) FROM InlandWaterQuality")
  Integer getCount();

  /**
   * Queries all of water data points in the InlandWaterQuality table for a specific lake.
   *
   * @param lake The specific lake to filter by.
   * @return The water data points in the InlandWaterQuality table for a specific lake.
   */
  Iterable<InlandWaterQuality> findByLake(String lake);

  // Corrected the spelling of "averages" in the query constant names
  public static final String FIND_AVERAGES_QUERY = ""
      + "SELECT new com.cis3760.spring.waterwise.models.InlandWaterQualityAverages("
      + "AVG(iwq.granAlkalinity), AVG(iwq.ca), AVG(iwq.cl), AVG(iwq.specificConductance), "
      + "AVG(iwq.dic), AVG(iwq.doc), AVG(iwq.fe), AVG(iwq.potassium), AVG(iwq.mg), "
      + "AVG(iwq.na), AVG(iwq.nh4Nh3), AVG(iwq.no3No2), AVG(iwq.tkn), AVG(iwq.tn), "
      + "AVG(iwq.ph), AVG(iwq.tp), AVG(iwq.sio3), AVG(iwq.so4), AVG(iwq.hardness)) "
      + "FROM InlandWaterQuality iwq";

  /**
   * Queries the average of water data points in the InlandWaterQuality table.
   *
   * @return The average water data columns in the InlandWaterQuality table.
   */
  @Query(FIND_AVERAGES_QUERY)
  InlandWaterQualityAverages findAverages();

  public static final String FIND_AVERAGES_BY_LAKE_QUERY = ""
      + FIND_AVERAGES_QUERY
      + " WHERE iwq.lake = :lake";

  /**
   * Queries the average of water data points in the InlandWaterQuality table by lake.
   *
   * @param lake The specific lake to filter by.
   * @return The average water data columns in the InlandWaterQuality table by lake.
   */
  @Query(FIND_AVERAGES_BY_LAKE_QUERY)
  InlandWaterQualityAverages findAveragesByLake(@Param("lake") String lake);

  /**
   * Queries list of all lakes.
   *
   * @return The list of all lakes in the InlandWaterQuality table.
   */
  @Query("SELECT DISTINCT lake FROM InlandWaterQuality")
  Iterable<String> findLakes();
}
