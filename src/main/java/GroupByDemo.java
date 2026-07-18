import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.observables.GroupedObservable;

import java.util.Arrays;
import java.util.List;

public class GroupByDemo {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10,11,12,13,14,15,16,17,18,19,20,21);
        Observable<Integer> ids = Observable.fromIterable(numbers);

        Observable<GroupedObservable<Integer,Integer>> partiotioned = ids.groupBy(i -> i %3);
        partiotioned.flatMapSingle(i -> i.toList())
                .subscribe(System.out::println);
    }
}
