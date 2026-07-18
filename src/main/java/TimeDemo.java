import io.reactivex.rxjava3.core.Observable;

import java.util.concurrent.TimeUnit;

public class TimeDemo {

    public static void main(String[] args) {
        Observable.interval(1000L, TimeUnit.MILLISECONDS)
                .timeInterval()
                .subscribe(System.out::println);

        try {
            Thread.sleep(3000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }

        Observable.just("Hello","World","Goodbye, World!")
                .timestamp()
                .subscribe(next -> {
                    System.out.println(next);
                    System.out.println("Value: " + next.value());
                },
                        System.out::println,
                        () -> System.out.println("Completed!")
                );

        try{
            Thread.sleep(5000);
        }catch (InterruptedException e){

        }
        System.out.println("END");
    }
}
