package task_demo;

public class Cuboid {
    // 1) 私有成员变量
    private double length;   // 长
    private double width;    // 宽
    private double height;   // 高

    // 2) 构造方法：初始化长、宽、高（均需 > 0）
    public Cuboid(double length, double width, double height) {
        setLength(length);
        setWidth(width);
        setHeight(height);
    }

    // 3) Getter 与 Setter（setter 含合法性校验：必须大于 0）
    public double getLength() {
        return length;
    }
    public void setLength(double length) {
        if (length <= 0) throw new IllegalArgumentException("长度必须大于 0");
        this.length = length;
    }

    public double getWidth() {
        return width;
    }
    public void setWidth(double width) {
        if (width <= 0) throw new IllegalArgumentException("宽度必须大于 0");
        this.width = width;
    }

    public double getHeight() {
        return height;
    }
    public void setHeight(double height) {
        if (height <= 0) throw new IllegalArgumentException("高度必须大于 0");
        this.height = height;
    }

    // 4) 功能方法
    // 计算表面积 S = 2*(lw + lh + wh)
    public double getArea() {
        return 2 * (length * width + length * height + width * height);
    }

    // 计算体积 V = lwh
    public double getCubage() {
        return length * width * height;
    }

    // 判断是否为正方体：长 == 宽 == 高
    public boolean isCube() {
        double eps = 1e-9;
        return Math.abs(length - width) < eps &&
                Math.abs(width - height) < eps;
    }

    // 切割成最大的正方体：返回一个新的 Cuboid，棱长 = min(长, 宽, 高)
    public Cuboid cut2Cube() {
        double side = Math.min(Math.min(length, width), height);
        return new Cuboid(side, side, side);
    }

    // 输出长宽高
    public void printCuboid() {
        System.out.printf("长方体：长=%.2f，宽=%.2f，高=%.2f%n", length, width, height);
    }
}
