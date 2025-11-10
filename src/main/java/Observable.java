

//Obserable called also Subjects ?
public interface Observable {
    void addObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifybservers();

    void setState(int state);
    int getState();
}
