package beaninfo;

import java.beans.BeanInfo;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;

public class MainBeanInfo {
    public static void main(String[] args) {
        try {
            BeanInfo info = Introspector.getBeanInfo(Student.class);

            System.out.println("Properties of Student bean:");
            for (PropertyDescriptor pd : info.getPropertyDescriptors()) {
                if (!pd.getName().equals("class")) {
                    System.out.println(pd.getName());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
