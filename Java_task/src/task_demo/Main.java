package task_demo;

public class Main {

    public static void main(String[] args) {

        // ① 创建长方体对象 cuboidA(2.5, 6.8, 8.0)
        Cuboid cuboidA = new Cuboid(2.5, 6.8, 8.0);

        // ② 计输出表面积
        System.out.printf("表面积：%.2f%n", cuboidA.getArea());

        // ③ 计算并输出体积
        System.out.printf("体积：%.2f%n", cuboidA.getCubage());

        // ④ 判断是否为正方体；如果不是，切割成最大的正方体
        if (!cuboidA.isCube()) {
            System.out.println("不是正方体，进行切割...");
            cuboidA = cuboidA.cut2Cube(); // 切割后对象被替换为最大正方体
        } else {
            System.out.println("该长方体是正方体。");
        }

        // ⑤ 输出切割后（或原）长方体的长宽高
        cuboidA.printCuboid();
    }
}
