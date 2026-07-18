import io.reactivex.rxjava3.core.Observable;

public class ZipDemo {

    public static void main(String[] args) {
        Observable<Integer> o1 = Observable.just(1, 2, 3);
        Observable<Integer> o2 = Observable.just(4, 5, 6);

        Observable.zip(o1, o2, (x, y) -> x + y).subscribe(System.out::println);

        Observable<String> o3 = Observable.just("1", "2", "3");
        Observable<String> o4 = Observable.just("4", "5", "6");

        Observable.zip(o3, o4, (x, y) -> x + " + " + y + " = " + (Integer.parseInt(x) + Integer.parseInt(y))).subscribe(System.out::println);
    }
}
