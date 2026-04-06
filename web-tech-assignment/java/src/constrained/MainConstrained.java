package constrained;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyVetoException;
import java.beans.VetoableChangeListener;

public class MainConstrained {
    public static void main(String[] args) {
        Voter voter = new Voter();

        voter.addVetoableChangeListener(new VetoableChangeListener() {
            @Override
            public void vetoableChange(PropertyChangeEvent evt) throws PropertyVetoException {
                int newAge = (int) evt.getNewValue();
                if (newAge < 18) {
                    throw new PropertyVetoException("Age cannot be less than 18", evt);
                }
            }
        });

        try {
            voter.setAge(20);
            System.out.println("Age set to: " + voter.getAge());

            voter.setAge(16);
            System.out.println("Age set to: " + voter.getAge());
        } catch (PropertyVetoException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
