package constrained;

import java.beans.PropertyChangeSupport;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;
import java.beans.VetoableChangeSupport;

public class Voter {
    private int age;
    private final VetoableChangeSupport vetoSupport;
    private final PropertyChangeSupport propertySupport;

    public Voter() {
        vetoSupport = new VetoableChangeSupport(this);
        propertySupport = new PropertyChangeSupport(this);
    }

    public int getAge() {
        return age;
    }

    public void setAge(int newAge) throws PropertyVetoException {
        int oldAge = this.age;
        vetoSupport.fireVetoableChange("age", oldAge, newAge);
        this.age = newAge;
        propertySupport.firePropertyChange("age", oldAge, newAge);
    }

    public void addVetoableChangeListener(VetoableChangeListener listener) {
        vetoSupport.addVetoableChangeListener(listener);
    }
}
