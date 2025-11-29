package com.seven.movie.common.base;

import com.jess.arms.mvp.IView;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

class HLWBasePresenter$1 implements ObservableTransformer<T, T> {
    final /* synthetic */ HLWBasePresenter this$0;
    final /* synthetic */ boolean val$hasLoading;
    final /* synthetic */ int val$retryCount;
    final /* synthetic */ IView val$view;

    HLWBasePresenter$1(HLWBasePresenter hLWBasePresenter, int i, boolean z, IView iView) {
        this.this$0 = hLWBasePresenter;
        this.val$retryCount = i;
        this.val$hasLoading = z;
        this.val$view = iView;
    }

    public ObservableSource<T> apply(Observable<T> observable) {
        return observable.subscribeOn(Schedulers.io()).retryWhen(new RetryWithDelay(this.val$retryCount, 2)).doOnSubscribe(new -$$Lambda$HLWBasePresenter$1$GD6Kja4hUm-H8N0RRoHzJF7ngiw(this.val$hasLoading, this.val$view)).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).doFinally(new -$$Lambda$HLWBasePresenter$1$AzF8ErTpTPrxOZIMywKpe5AZAug(this.val$hasLoading, this.val$view)).subscribeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new Consumer<Disposable>() {
            public void accept(Disposable disposable) throws Exception {
                HLWBasePresenter$1.this.this$0.addDispose(disposable);
            }
        }).observeOn(AndroidSchedulers.mainThread());
    }

    static /* synthetic */ void lambda$apply$0(boolean z, IView iView, Disposable disposable) throws Exception {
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
