import java.io.Serializable;

public class Land extends BaseEntity<Integer> implements Serializable {
    private double area;        // 面积(亩)
    private String soilType;    // 土壤类型
    private String status;      // 状态(空闲/种植中)

    @Override
    public Integer getId() {
        return id;
    }

    @Override
    public void setId(Integer id) {
        this.id = id;
    }

    // Getter和Setter方法
    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public String getSoilType() {
        return soilType;
    }

    public void setSoilType(String soilType) {
        this.soilType = soilType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
    