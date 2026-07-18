import io.reactivex.rxjava3.core.Observable;

class X {
    public int x;
    X() {
        x = 1;
    }

    public String toString() {
        return "("+ x +")";
    }
}

class Y extends X {
    public int y;
    Y(){
        x = 2;
        y = 1;
    }
}
public class CastDemo {

    public static void main(String[] args) {
        Observable<X> s = Observable.just(new  X(), new Y(),new X(), new Y()).cast(X.class);
        s.subscribe(System.out::println);
    }
}
