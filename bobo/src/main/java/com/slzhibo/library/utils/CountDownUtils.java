package com.slzhibo.library.utils;

import com.slzhibo.library.utils.CountDownUtils;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscription;

public class CountDownUtils {

    public interface OnCountDownListener {
        void onFinish();

        void onStart();

        void onTick(Long l);
    }

    public static Disposable startCountDown(long j, OnCountDownListener onCountDownListener) {
        return Flowable.intervalRange(0, j + 1, 0, 1, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new Consumer() {
            /* class com.slzhibo.library.utils.$$Lambda$CountDownUtils$fziDGvkGHM6MJuVonIQhPGKmOzg */

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                Subscription subscription = (Subscription) obj;
                CountDownUtils.OnCountDownListener.this.onStart();
            }
        }).doOnNext(new Consumer(j) {
            /* class com.slzhibo.library.utils.$$Lambda$CountDownUtils$3TobIYi6iEa8f14RBKezoe0DrI */
            private final /* synthetic */ long f$1;

            {
                this.f$1 = r2;
            }

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                CountDownUtils.OnCountDownListener.this.onTick(Long.valueOf(this.f$1 - ((Long) obj).longValue()));
            }
        }).doOnComplete(new Action() {
            /* class com.slzhibo.library.utils.$$Lambda$CountDownUtils$QErepro8qo1nG2iFD0FX6tJBXXc */

            @Override // io.reactivex.functions.Action
            public final void run() {
                CountDownUtils.OnCountDownListener.this.onFinish();
            }
        }).subscribe();
    }

    public static void stopCountDown(Disposable... disposableArr) {
        for (Disposable disposable : disposableArr) {
            if (disposable != null && !disposable.isDisposed()) {
                disposable.dispose();
            }
        }
    }
}
