import io.reactivex.rxjava3.core.Observable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FlatMapDemo {

    public static void main(String[] args) {

        List<String> list = Arrays.asList("Hello World","Goodbye Stranger",
                "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor indididunt ut labore et dolore magna aliqua.");

        Observable.fromIterable(list)
                .flatMap(s -> Observable.fromArray(s.split("\\W+")))
                .subscribe(System.out::println);
    }
}
