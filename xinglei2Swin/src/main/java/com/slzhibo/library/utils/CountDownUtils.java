package com.slzhibo.library.utils;

import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;

public class CountDownUtils {

    public interface OnCountDownListener {
        void onFinish();

        void onStart();

        void onTick(Long l);
    }

    public static Disposable startCountDown(long j, OnCountDownListener onCountDownListener) {
        return Flowable.intervalRange(0, j + 1, 0, 1, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new -$$Lambda$CountDownUtils$fziDGvkGHM6MJuVonIQhPGKmOzg(onCountDownListener)).doOnNext(new -$$Lambda$CountDownUtils$3TobIYi6iEa-8f14RBKezoe0DrI(onCountDownListener, j)).doOnComplete(new -$$Lambda$CountDownUtils$QErepro8qo1nG2iFD0FX6tJBXXc(onCountDownListener)).subscribe();
    }

    public static void stopCountDown(Disposable... disposableArr) {
        for (Disposable disposable : disposableArr) {
            if (!(disposable == null || disposable.isDisposed())) {
                disposable.dispose();
            }
        }
    }
}
