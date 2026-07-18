import io.reactivex.rxjava3.core.Observable;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

public class FilterTransformExercise {
    List<String> list = Arrays.asList("11/11/13","1/3/14","4/7/15",
            "5/9/16","10/12/17","1/15/18");

//     Observable.fromIterable(list)
//            .map(s -> {
//                DateTimeFormatter dtf = DateTimeFormatter.ofPattern("M/d/yy");
//                return LocalDate.parse(s, dtf);
//            })
//            .filter(dt -> dt.getYear() > 2015)
//            .subscribe(dt -> System.out.println("ISO-8601: " + dt),
//                    error -> System.out.println(error));
}
