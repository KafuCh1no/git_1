import java.io.Serializable;
import java.util.Date; // 导入Date类

// 正确继承BaseEntity，指定泛型为Integer
public class Employee extends BaseEntity<Integer> implements Serializable {
    private String name;        // 员工姓名
    private String gender;      // 性别
    private Date birthday;      // 生日
    private String position;    // 职位
    private double salary;      // 薪资

    // 实现父类的抽象方法
    @Override
    public Integer getId() {
        return id;
    }

    @Override
    public void setId(Integer id) {
        this.id = id;
    }

    // Getter和Setter方法
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Date getBirthday() {
        return birthday;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
    