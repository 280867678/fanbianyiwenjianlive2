package com.seven.movie.commonsdk.utils;

import com.jess.arms.mvp.IView;
import com.jess.arms.utils.RxLifecycleUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;

public class RxUtil {
    private RxUtil() {
        throw new IllegalStateException("you can't instantiate me!");
    }

    public static <T> ObservableTransformer<T, T> io_main() {
        return -$$Lambda$RxUtil$eaKwIuhALVpQWln8tOpVjyRqEDM.INSTANCE;
    }

    public static <T> ObservableTransformer<T, T> retry2() {
        return -$$Lambda$RxUtil$QXsxnojBT5qrXXKcISXM1PW_hSM.INSTANCE;
    }

    public static <T> ObservableTransformer<T, T> all_io() {
        return -$$Lambda$RxUtil$dL_o1NtvQNcV5RqTM781EbqqkMs.INSTANCE;
    }

    public static <T> ObservableTransformer<T, T> applySchedulers(final IView iView) {
        return new ObservableTransformer<T, T>() {
            public Observable<T> apply(Observable<T> observable) {
                return observable.subscribeOn(Schedulers.io()).doOnSubscribe(new Consumer<Disposable>() {
                    public void accept(@NonNull Disposable disposable) throws Exception {
                        iView.showLoadingView();
                    }
                }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).doFinally(new Action() {
                    public void run() {
                    }
                }).compose(RxLifecycleUtils.bindToLifecycle(iView));
            }
        };
    }
}
