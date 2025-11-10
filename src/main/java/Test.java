

public class Test {
    public static void main(String[] args) {
        Observable observable = new ObservableImpl();
        Observer observer1 = new ObserverImpl1();
        Observer observer2 = new ObserverImpl2();
        observable.addObserver(observer1);
        observable.addObserver(observer2);
        observable.setState(0);
        System.out.println("Observer 1 state: " +  observer1.getState());
        System.out.println("Observer 2 state: " + observer2.getState());
        System.out.println("-------------------------------");
        observable.setState(4);
        System.out.println("Observer 1 state: " + observer1.getState());
        System.out.println("Observer 2 state: " + observer2.getState());
        System.out.println("-------------------------------");
        observable.removeObserver(observer1);

        observable.setState(100);
        System.out.println("Observer 1 state: " + observer1.getState());
        System.out.println("Observer 2 state: " + observer2.getState());

        System.out.println();


    }
}