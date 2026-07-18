import io.reactivex.rxjava3.core.Observable;

public class BooleanFunctionDemo {

    public static void main(String[] args) {
        Observable<Integer> numbers = Observable.just(1, 13,32,45,21,8,98,103,55);

        numbers.any(i -> i % 11 == 0)
                .subscribe(System.out::println);
        numbers.all(i -> i > 0)
                .subscribe(System.out::println);
        numbers.contains(56)
                .subscribe(System.out::println);
        numbers.isEmpty()
                .subscribe(System.out::println);
    }
}
