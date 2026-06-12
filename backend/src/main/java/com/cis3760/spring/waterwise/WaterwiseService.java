package com.cis3760.spring.waterwise;

import com.cis3760.spring.waterwise.models.InlandWaterQuality;
import com.cis3760.spring.waterwise.models.InlandWaterQualityAverages;
import com.cis3760.spring.waterwise.models.LakeCoords;

/**
 * The Waterwise service which performs CRUD operations on the InlandWaterQuality table.
 */
public interface WaterwiseService {
  /**
   * Adds a new water data point to the database.
   *
   * @param newInlandWaterQuality The water data point being added
   * @return "Saved" on success and an error message on exception.
   */
  public String addInlandWaterQuality(InlandWaterQuality newInlandWaterQuality);

  /**
   * Gets an existing note from the database by id.
   *
   * @param id The id of the water data point to be retrieved.
   * @return A InlandWaterQuality object.
   */
  public InlandWaterQuality getInlandWaterQuality(Integer id);

  /**
   * Updates an existing water data point from the database by matching id.
   *
   * @param updatedInlandWaterQuality The updated water data point to save.
   * @return "Updated" on success and an error message on exception.
   */
  public String updateInlandWaterQuality(InlandWaterQuality updatedInlandWaterQuality);

  /**
   * Deletes an existing water data point from the database by id.
   *
   * @param id The id of the water data point to delete.
   * @return "Deleted" on success and an error message on exception.
   */
  public String deleteInlandWaterQuality(Integer id);

  /**
   * Gets an iterable object of all of the water data points in the waterwise table.
   *
   * @return The iterable of water data.
   */
  public Iterable<InlandWaterQuality> allInlandWaterQuality();

  /**
   * Gets an iterable object of all of the water data points in the
     waterwise table for a specific lake.
   *
   * @param lake The lake to get data points from.
   * @return The iterable of water data.
   */
  public Iterable<InlandWaterQuality> lakeInlandWaterQuality(String lake);

  /**
   * Gets an iterable object of all the average water data points in the waterwise table.
   *
   * @return The iterable of water data.
   */
  public InlandWaterQualityAverages averageInlandWaterQuality();

  /**
   * Gets an iterable object of all the average water data points in the waterwise table 
     for a specific lake.
   *
   * @param lake The lake to get data points from.
   * @return The iterable of water data.
   */
  public InlandWaterQualityAverages averageLakeInlandWaterQuality(String lake);

  /**
   * Gets the number of water data points in the waterwise table.
   *
   * @return The number of water data points in the waterwise table.
   */
  public Integer countInlandWaterQuality();

  /**
   * Gets the list of lakes in the waterwise table.
   *
   * @return The list of lakes in the waterwise table.
   */
  public Iterable<String> getLakesInlandWaterQuality();

  /**
   * Gets the lake coordinates.
   *
   * @return lake coordinate.
   */
  public LakeCoords getLakeCoordinates(String lake);

  /**
   * Sets the lake coordinates.
   *
   * @return "Saved" on success and an error message on exception.
   */
  public String addLakeCoordinates(LakeCoords newLakeCoords);
}
