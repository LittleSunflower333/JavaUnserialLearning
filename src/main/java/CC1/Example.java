package CC1;

public class Example {
    // 静态变量
    private static String message;

    // 静态代码块（在类加载时执行一次）
    static {
        message = "Hello, World!";
        System.out.println("静态代码块已执行");
    }

    // 实例方法
    public void printMessage() {
        System.out.println("消息: " + message);
    }

    // 主方法（测试用）
    public static void main(String[] args) {
        Example obj1 = new Example();
        obj1.printMessage();

        // 再次创建对象时静态代码块不会重复执行
        Example obj2 = new Example();
        obj2.printMessage();
    }
}