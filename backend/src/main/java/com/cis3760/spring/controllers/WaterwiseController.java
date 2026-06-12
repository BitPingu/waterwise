package com.cis3760.spring.controllers;

import com.cis3760.spring.waterwise.WaterwiseService;
import com.cis3760.spring.waterwise.models.InlandWaterQuality;
import com.cis3760.spring.waterwise.models.InlandWaterQualityAverages;
import com.cis3760.spring.waterwise.models.LakeCoords;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * The backend controller for the waterwise service.
 */
@RestController
@RequestMapping(path = "/api/waterwise")
public class WaterwiseController {
  private WaterwiseService waterwiseService;

  @Autowired
  WaterwiseController(WaterwiseService waterwiseService) {
    this.waterwiseService = waterwiseService;
  }

  /**
   * RESTful api post call to add an inland water quality.
   */
  @PostMapping("/add/inland-water-quality")
  public String addInlandWaterQuality(@RequestBody InlandWaterQuality
          newInlandWaterQuality) {
    return waterwiseService.addInlandWaterQuality(newInlandWaterQuality);
  }

  /**
   * RESTful api get call to get an inland water quality.
   */
  @GetMapping("/get/inland-water-quality/{id}")
  public InlandWaterQuality getInlandWaterQuality(@PathVariable Integer id) {
    return waterwiseService.getInlandWaterQuality(id);
  }

  /**
   * RESTful api put call to update an inland water quality.
   */
  @PutMapping("/update/inland-water-quality")
  public String updateInlandWaterQuality(@RequestBody InlandWaterQuality
          updatedInlandWaterQuality) {
    return waterwiseService.updateInlandWaterQuality(updatedInlandWaterQuality);
  }

  /**
   * RESTful api delete call to delete an inland water quality.
   */
  @DeleteMapping("/delete/inland-water-quality/{id}")
  public String deleteInlandWaterQuality(@PathVariable Integer id) {
    return waterwiseService.deleteInlandWaterQuality(id);
  }

  /**
   * RESTful api get call to get all inland water qualites.
   */
  @GetMapping("/all/inland-water-quality")
  public Iterable<InlandWaterQuality> allInlandWaterQuality(
      @RequestParam(required = false) String lake) {
    if (lake != null) {
      return waterwiseService.lakeInlandWaterQuality(lake);
    }
    return waterwiseService.allInlandWaterQuality();
  }

  /**
   * RESTful api get call to get the average inland water quality values.
   */
  @GetMapping("/average/inland-water-quality")
  public InlandWaterQualityAverages averageInlandWaterQuality(
      @RequestParam(required = false) String lake) {
    if (lake != null) {
      return waterwiseService.averageLakeInlandWaterQuality(lake);
    }
    return waterwiseService.averageInlandWaterQuality();
  }

  /**
   * RESTful api get call to get the number of inland water qualities.
   */
  @GetMapping("/count/inland-water-quality")
  public Integer countInlandWaterQuality() {
    return waterwiseService.countInlandWaterQuality();
  }

  /**
   * RESTful api get call to get all the lake names from inland water quality data.
   */
  @GetMapping("/lakes/inland-water-quality")
  public Iterable<String> lakesInlandWaterQuality() {
    return waterwiseService.getLakesInlandWaterQuality();
  }

  /**
   * RESTful api get call to get all the coordinates of all the lakes.
   */
  @GetMapping("/get/coords")
  public LakeCoords getLakeCoordinates(
      @RequestParam(required = true) String lake) {
    return waterwiseService.getLakeCoordinates(lake);
  }

  /**
   * RESTful api post call to add a lake coord.
   */
  @PostMapping("/add/coords")
  public String addLakeCoordinates(@RequestBody LakeCoords
          newLakeCoords) {
    if (waterwiseService.getLakeCoordinates(newLakeCoords.getLake()) == null) {
      return waterwiseService.addLakeCoordinates(newLakeCoords);
    }
    return "Saved";
  }
}
