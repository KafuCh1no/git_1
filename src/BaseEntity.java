import java.io.Serializable;

// 声明为抽象类，支持泛型，实现序列化接口
public abstract class BaseEntity<T> implements Serializable {
    protected T id; // 受保护的id字段，允许子类访问

    // 抽象方法，由子类实现具体的id获取逻辑
    public abstract T getId();

    // 抽象方法，由子类实现具体的id设置逻辑
    public abstract void setId(T id);
}
    