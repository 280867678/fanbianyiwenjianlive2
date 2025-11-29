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

/* loaded from: classes10.dex */
public class RxUtil {
    private RxUtil() {
        throw new IllegalStateException("you can't instantiate me!");
    }

    public static <T> ObservableTransformer<T, T> io_main() {
        return $$Lambda$RxUtil$eaKwIuhALVpQWln8tOpVjyRqEDM.INSTANCE;
    }

    public static <T> ObservableTransformer<T, T> retry2() {
        return $$Lambda$RxUtil$QXsxnojBT5qrXXKcISXM1PW_hSM.INSTANCE;
    }

    public static <T> ObservableTransformer<T, T> all_io() {
        return $$Lambda$RxUtil$dL_o1NtvQNcV5RqTM781EbqqkMs.INSTANCE;
    }

    public static <T> ObservableTransformer<T, T> applySchedulers(final IView iView) {
        return new ObservableTransformer<T, T>() { // from class: com.seven.movie.commonsdk.utils.RxUtil.1
            @Override // io.reactivex.ObservableTransformer
            public Observable<T> apply(Observable<T> observable) {
                return observable.subscribeOn(Schedulers.m107io()).doOnSubscribe(new Consumer<Disposable>() { // from class: com.seven.movie.commonsdk.utils.RxUtil.1.2
                    public void accept(@NonNull Disposable disposable) throws Exception {
                        IView.this.showLoadingView();
                    }
                }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).doFinally(new Action() { // from class: com.seven.movie.commonsdk.utils.RxUtil.1.1
                    @Override // io.reactivex.functions.Action
                    public void run() {
                    }
                }).compose(RxLifecycleUtils.bindToLifecycle(IView.this));
            }
        };
    }
}
