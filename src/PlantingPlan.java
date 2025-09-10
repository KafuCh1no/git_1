import java.io.Serializable;
import java.util.Date; // 导入Date类

public class PlantingPlan extends BaseEntity<Integer> implements Serializable {
    private Integer cropId;             // 作物ID
    private Integer landId;             // 土地ID
    private Integer employeeId;         // 负责员工ID
    private Date planDate;              // 计划日期
    private Date estimatedHarvestDate;  // 预计收获日期
    private Date actualHarvestDate;     // 实际收获日期

    @Override
    public Integer getId() {
        return id;
    }

    @Override
    public void setId(Integer id) {
        this.id = id;
    }

    // Getter和Setter方法
    public Integer getCropId() {
        return cropId;
    }

    public void setCropId(Integer cropId) {
        this.cropId = cropId;
    }

    public Integer getLandId() {
        return landId;
    }

    public void setLandId(Integer landId) {
        this.landId = landId;
    }

    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public Date getPlanDate() {
        return planDate;
    }

    public void setPlanDate(Date planDate) {
        this.planDate = planDate;
    }

    public Date getEstimatedHarvestDate() {
        return estimatedHarvestDate;
    }

    public void setEstimatedHarvestDate(Date estimatedHarvestDate) {
        this.estimatedHarvestDate = estimatedHarvestDate;
    }

    public Date getActualHarvestDate() {
        return actualHarvestDate;
    }

    public void setActualHarvestDate(Date actualHarvestDate) {
        this.actualHarvestDate = actualHarvestDate;
    }
}
    