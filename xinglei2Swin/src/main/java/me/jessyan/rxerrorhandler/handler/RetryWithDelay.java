package me.jessyan.rxerrorhandler.handler;

import android.util.Log;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.annotations.NonNull;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;

public class RetryWithDelay implements Function<Observable<Throwable>, ObservableSource<?>> {
    public final String TAG = RetryWithDelay.class.getSimpleName();
    private final int maxRetries;
    private int retryCount;
    private final int retryDelaySecond;

    static /* synthetic */ int access$004(RetryWithDelay retryWithDelay) {
        int i = retryWithDelay.retryCount + 1;
        retryWithDelay.retryCount = i;
        return i;
    }

    public RetryWithDelay(int i, int i2) {
        this.maxRetries = i;
        this.retryDelaySecond = i2;
    }

    public ObservableSource<?> apply(@NonNull Observable<Throwable> observable) throws Exception {
        return observable.flatMap(new Function<Throwable, ObservableSource<?>>() {
            public ObservableSource<?> apply(@NonNull Throwable th) throws Exception {
                if (RetryWithDelay.access$004(RetryWithDelay.this) > RetryWithDelay.this.maxRetries) {
                    return Observable.error(th);
                }
                th = RetryWithDelay.this.TAG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Observable get error, it will try after ");
                stringBuilder.append(RetryWithDelay.this.retryDelaySecond);
                stringBuilder.append(" second, retry count ");
                stringBuilder.append(RetryWithDelay.this.retryCount);
                Log.d(th, stringBuilder.toString());
                return Observable.timer((long) RetryWithDelay.this.retryDelaySecond, TimeUnit.SECONDS);
            }
        });
    }
}
