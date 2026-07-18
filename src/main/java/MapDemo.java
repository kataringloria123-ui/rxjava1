import io.reactivex.rxjava3.core.Observable;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

public class MapDemo {

    public static void main(String[] args) {
        List<String> list = Arrays.asList("1/3/14","5/9/16","2017/01/01","10/12/17");

        Observable.fromIterable(list)
                .map(s -> {
                    DateTimeFormatter date_formatter = DateTimeFormatter.ofPattern("M/d/yy");
                    return LocalDate.parse(s, date_formatter);
                })
                .subscribe(dt -> System.out.println("ISO-8601: " + dt),
                        error -> System.out.println("Error: " + error));
    }
}
