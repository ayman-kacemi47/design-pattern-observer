public class ObserverImpl2 implements Observer {

    private int state;

    @Override
    public void update(int state) {
        this.state = state;
    }

    @Override
    public int getState() {
        return this.state;
    }
}
