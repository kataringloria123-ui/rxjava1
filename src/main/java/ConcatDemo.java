import io.reactivex.rxjava3.core.Observable;

import java.util.Arrays;
import java.util.List;

public class ConcatDemo {
    public  static void main(String[] args) {
        List<String> list = Arrays.asList("Fireweed","Western Red Lily","Blue Flag Iris",
                "Lady's Slipper","White Trillium","Purple Saxifrage","Maryflower",
                "Mountain Avens","Purple Pitcher Plant","Purple Violet",
                "Prairie Crocus","Wild Rose");

        Observable<String> flowers = Observable.fromIterable(list);

        Observable<String> moreFlowers = Observable.just("Oak-leaf hydrangea",
                "Azalea","Black-eyed susan","Wood violet");

        Observable<String> eventMoreFlowers = Observable.just("Red Carter");

        Observable.concat(flowers, moreFlowers,eventMoreFlowers).sorted()
                .subscribe(System.out::println);
    }
}
