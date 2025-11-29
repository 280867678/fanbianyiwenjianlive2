package com.seven.movie.lvideo.mvp.presenter;

import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.mvp.IView;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

class BaseLVideoPresenter$1 implements ObservableTransformer<T, T> {
    final /* synthetic */ BaseLVideoPresenter this$0;
    final /* synthetic */ boolean val$hasLoading;
    final /* synthetic */ IView val$view;

    BaseLVideoPresenter$1(BaseLVideoPresenter baseLVideoPresenter, boolean z, IView iView) {
        this.this$0 = baseLVideoPresenter;
        this.val$hasLoading = z;
        this.val$view = iView;
    }

    public ObservableSource<T> apply(Observable<T> observable) {
        return observable.subscribeOn(Schedulers.io()).retryWhen(new RetryWithDelay(3, 2)).doOnSubscribe(new -$$Lambda$BaseLVideoPresenter$1$Y_BEz13QZ0MPvSx8Nm2Xl5DFqBs(this.val$hasLoading, this.val$view)).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).doFinally(new -$$Lambda$BaseLVideoPresenter$1$mxfnTQzuNqU0ooJCosT-AIFBgpg(this.val$hasLoading, this.val$view)).subscribeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new Consumer<Disposable>() {
            public void accept(Disposable disposable) throws Exception {
                BasePresenter basePresenter = BaseLVideoPresenter$1.this.this$0;
                basePresenter.fetchVideoAddrDisposable = disposable;
                basePresenter.addDispose(disposable);
            }
        }).observeOn(AndroidSchedulers.mainThread());
    }

    static /* synthetic */ void lambda$apply$0(boolean z, IView iView, Disposable disposable) throws Exception {
        if (z) {
            iView.showLoadingView();
        }
    }

    static /* synthetic */ void lambda$apply$1(boolean z, IView iView) throws Exception {
        if (z) {
            iView.hiddenLoading();
        }
    }
}
