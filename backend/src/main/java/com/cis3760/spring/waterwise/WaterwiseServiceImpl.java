package com.cis3760.spring.waterwise;

import com.cis3760.spring.waterwise.dao.InlandWaterQualityDao;
import com.cis3760.spring.waterwise.dao.LakeCoordsDao;
import com.cis3760.spring.waterwise.models.InlandWaterQuality;
import com.cis3760.spring.waterwise.models.InlandWaterQualityAverages;
import com.cis3760.spring.waterwise.models.LakeCoords;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * This is the implementation of the waterwise service.
 */
@Service
public class WaterwiseServiceImpl implements WaterwiseService {
  private final InlandWaterQualityDao inlandWaterQualityDao;
  private final LakeCoordsDao lakeCoordsDao;

  /**
   * WaterwiseServiceImpl constructor.
   *
   * @param inlandWaterQualityDao inlandWaterQualityDao
   */
  @Autowired
  public WaterwiseServiceImpl(InlandWaterQualityDao inlandWaterQualityDao,
        LakeCoordsDao lakeCoordsDao) {
    super();
    this.inlandWaterQualityDao = inlandWaterQualityDao;
    this.lakeCoordsDao = lakeCoordsDao;
  }

  @Override
  public String addInlandWaterQuality(InlandWaterQuality newInlandWaterQuality) {
    try {
      newInlandWaterQuality.setHardness(newInlandWaterQuality.getHardness(),
            newInlandWaterQuality.getCa(), newInlandWaterQuality.getMg());
      inlandWaterQualityDao.save(newInlandWaterQuality);
    } catch (Exception exception) {
      return exception.getMessage();
    }
    return "Saved";
  }

  @Override
  public InlandWaterQuality getInlandWaterQuality(Integer id) {
    Optional<InlandWaterQuality> optional = inlandWaterQualityDao.findById(id);
    if (optional.isEmpty()) {
      return null;
    }
    return optional.get();
  }

  @Override
  public String updateInlandWaterQuality(InlandWaterQuality updatedInlandWaterQuality) {
    try {
      inlandWaterQualityDao.save(updatedInlandWaterQuality);
    } catch (Exception exception) {
      return exception.getMessage();
    }
    return "Updated";
  }

  @Override
  public String deleteInlandWaterQuality(Integer id) {
    try {
      inlandWaterQualityDao.deleteById(id);
    } catch (Exception exception) {
      return exception.getMessage();
    }
    return "Deleted";
  }

  @Override
  public Iterable<InlandWaterQuality> allInlandWaterQuality() {
    return inlandWaterQualityDao.findAll();
  }

  @Override
  public Iterable<InlandWaterQuality> lakeInlandWaterQuality(String lake) {
    return inlandWaterQualityDao.findByLake(lake);
  }

  @Override
  public InlandWaterQualityAverages averageInlandWaterQuality() {
    return inlandWaterQualityDao.findAverages();
  }

  @Override
  public InlandWaterQualityAverages averageLakeInlandWaterQuality(String lake) {
    return inlandWaterQualityDao.findAveragesByLake(lake);
  }

  @Override
  public Integer countInlandWaterQuality() {
    return inlandWaterQualityDao.getCount();
  }

  @Override
  public Iterable<String> getLakesInlandWaterQuality() {
    return inlandWaterQualityDao.findLakes();
  }

  @Override
  public LakeCoords getLakeCoordinates(String lake) {
    return lakeCoordsDao.findByLake(lake);
  }

  @Override
  public String addLakeCoordinates(LakeCoords newLakeCoords) {
    try {
      lakeCoordsDao.save(newLakeCoords);
    } catch (Exception exception) {
      return exception.getMessage();
    }
    return "Saved";
  }
}