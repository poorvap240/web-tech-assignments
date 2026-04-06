package beaninfo;

import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.beans.SimpleBeanInfo;

public class StudentBeanInfo extends SimpleBeanInfo {

    @Override
    public PropertyDescriptor[] getPropertyDescriptors() {
        try {
            PropertyDescriptor nameDescriptor = new PropertyDescriptor("name", Student.class);
            PropertyDescriptor ageDescriptor = new PropertyDescriptor("age", Student.class);

            return new PropertyDescriptor[]{nameDescriptor, ageDescriptor};
        } catch (IntrospectionException e) {
            e.printStackTrace();
            return null;
        }
    }
}
