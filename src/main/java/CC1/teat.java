package CC1;


public class teat {
    public static void main(String[] args) throws Exception {
        // 动态加载类
        Class<?> clazz = Class.forName("java.util.Date");
//        Class<?> clazz = Class.forName("CC1.Example");

        // 通过反射创建实例
        Object obj = clazz.getDeclaredConstructor().newInstance();

        System.out.println(obj); // 打印 Date 对象



    }
}
