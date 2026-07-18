import io.reactivex.rxjava3.core.Observable;

import java.util.Arrays;
import java.util.List;

public class ScanDemo {

    public static void main(String[] args) {
        List<String> list = Arrays.asList("Fireweed","Western Red Lily","Blue Flag Iris",
                "Lady's Slipper","White Trillium","Purple Saxifrage","Maryflower",
                "Mountain Avens","Purple Pitcher Plant","Purple Violet",
                "Prairie Crocus","Wild Rose");

        Observable<String> flowers = Observable.fromIterable(list);

        flowers.scan(0, (length,next) -> length + next.length())
                .subscribe(i -> System.out.println("Incremental length: " + i));

        Observable.just(1,1,2,3,5,8,13)
                .scan(100,(inc,next) -> inc + next)
                .subscribe(i -> System.out.println("Incremented sum: " + i));
    }
}
