package com.seven.movie.common;

import com.jess.arms.mvp.IView;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

class Transformer$1 implements ObservableTransformer {
    final /* synthetic */ Transformer this$0;
    final /* synthetic */ boolean val$hasLoading;
    final /* synthetic */ int val$retryCount;
    final /* synthetic */ IView val$view;

    Transformer$1(Transformer transformer, int i, boolean z, IView iView) {
        this.this$0 = transformer;
        this.val$retryCount = i;
        this.val$hasLoading = z;
        this.val$view = iView;
    }

    public ObservableSource apply(Observable observable) {
        return observable.subscribeOn(Schedulers.io()).retryWhen(new RetryWithDelay(this.val$retryCount, 2)).doOnSubscribe(new -$$Lambda$Transformer$1$XWr0B-zU1aC0i43rYo8lZb714SU(this.val$hasLoading, this.val$view)).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).doFinally(new -$$Lambda$Transformer$1$_blFplKZOz48T3NHK-lNPQwR1Ak(this.val$hasLoading, this.val$view)).subscribeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new Consumer<Disposable>() {
            public void accept(Disposable disposable) throws Exception {
                Transformer$1.this.this$0.addDispose(disposable);
            }
        }).observeOn(AndroidSchedulers.mainThread());
    }

    static /* synthetic */ void lambda$apply$0(boolean z, IView iView, Object obj) throws Exception {
        if (z && iView != null) {
            iView.showLoadingView();
        }
    }

    static /* synthetic */ void lambda$apply$1(boolean z, IView iView) throws Exception {
        if (z && iView != null) {
            iView.hiddenLoading();
        }
    }
}
