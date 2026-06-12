package com.cis3760.spring.waterwise.dao;

import com.cis3760.spring.waterwise.models.LakeCoords;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

/**
 * The LakeCoordsDao class is used to perform CRUD operations.
 * for the LakeCoords table in the database.
 */
public interface LakeCoordsDao extends CrudRepository<LakeCoords, Integer> {
  /**
   * Find a lakes coords by name.
   *
   * @param lake lake name
   * @return lake coords
   */
  @Query("SELECT lc FROM LakeCoords lc WHERE lc.lake = :lake")
  LakeCoords findByLake(@Param("lake") String lake);
}
