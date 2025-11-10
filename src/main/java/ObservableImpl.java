import java.util.ArrayList;
import java.util.List;


public class ObservableImpl implements Observable  {
   private int state;
   private List<Observer> observers = new ArrayList<Observer>();


    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifybservers() {
        observers.forEach(obs->{
            obs.update(state);
        });
    }

    public void setState(int state) {
        this.state = state;
        notifybservers();
    }
    public int getState() {
        return this.state;
    }
}
