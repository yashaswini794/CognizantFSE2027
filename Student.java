import java.lang.reflect.*;

public class Student {

    public void show() {
        System.out.println("Student Method");
    }
}

class ReflectionDemo {

    public static void main(String[] args)
            throws Exception {

        Class<?> c =
                Class.forName("Student");

        Method methods[] =
                c.getDeclaredMethods();

        for(Method m : methods) {
            System.out.println(m.getName());
        }

        Object obj =
                c.getDeclaredConstructor()
                        .newInstance();

        Method m =
                c.getMethod("show");

        m.invoke(obj);
    }
}