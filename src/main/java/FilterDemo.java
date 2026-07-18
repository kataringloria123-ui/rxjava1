import io.reactivex.rxjava3.core.Observable;

public class FilterDemo {

    public static void main(String[] args) {
        Observable<Integer> numbers = Observable.just(1, 13,32,45,21,8,98,103,55);

        Observable<Integer> filter = numbers.filter(n -> n % 2 == 0);
        filter.subscribe(i -> {
                System.out.println("i % 2 == 0: " + i);
        });
        numbers.take(4).subscribe(i -> {
            System.out.println("take(4): " + i);
        });
        numbers.takeLast(4).subscribe(i -> {
            System.out.println("takeLast(4): " + i);
        });
        numbers.skip(3).subscribe(i -> {
            System.out.println("skip(3): " + i);
        });
    }
}
