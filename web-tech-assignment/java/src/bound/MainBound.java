package bound;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class MainBound {
    public static void main(String[] args) {
        Employee emp = new Employee();

        emp.addPropertyChangeListener(new PropertyChangeListener() {
            @Override
            public void propertyChange(PropertyChangeEvent evt) {
                System.out.println("Property changed: " + evt.getPropertyName());
                System.out.println("Old value: " + evt.getOldValue());
                System.out.println("New value: " + evt.getNewValue());
            }
        });

        emp.setName("Rahul");
        emp.setName("Poorva");
    }
}
