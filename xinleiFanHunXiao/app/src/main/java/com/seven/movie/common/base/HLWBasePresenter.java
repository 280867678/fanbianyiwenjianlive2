package com.seven.movie.common.base;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.base.HLWBasePresenter;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import javax.inject.Inject;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;
import me.jessyan.rxerrorhandler.handler.RetryWithDelay;

/* loaded from: classes.dex */
public abstract class HLWBasePresenter<M extends IModel, V extends IView> extends BasePresenter<M, V> {
    public static final int NET_REQUEST_RETRY_COUNT_ONE = 1;
    public static final int NET_REQUEST_RETRY_COUNT_TWO = 2;
    protected String TAG = getClass().getSimpleName();
    @Inject
    protected AppManager mAppManager;
    @Inject
    protected Application mApplication;
    @Inject
    protected RxErrorHandler mErrorHandler;
    @Inject
    protected ImageLoader mImageLoader;
    @Inject
    protected IRepositoryManager mRepositoryManager;

    /* JADX INFO: Access modifiers changed from: protected */
    public void initParameter(Intent intent) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initParameter(@Nullable Bundle bundle) {
    }

    public HLWBasePresenter(M m, V v) {
        super(m, v);
    }

    public HLWBasePresenter(V v) {
        super(v);
    }

    @Override // com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        initParameter(bundle);
        init();
    }

    @Override // com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        initParameter(intent);
        init();
    }

    @Override // com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init() {
        super.init();
    }

    public <T> ObservableTransformer<T, T> compose(Context context, IView iView) {
        return composeObserver(context, iView, "", false, 2);
    }

    public <T> ObservableTransformer<T, T> compose(Context context, IView iView, int i) {
        return composeObserver(context, iView, "", false, i);
    }

    public <T> ObservableTransformer<T, T> composeHasLoading(Context context, IView iView) {
        return composeObserver(context, iView, "", true, 2);
    }

    public <T> ObservableTransformer<T, T> composeHasLoading(Context context, IView iView, int i) {
        return composeObserver(context, iView, "", true, i);
    }

    public <T> ObservableTransformer<T, T> compose(Context context, IView iView, String str) {
        return composeObserver(context, iView, str, false, 2);
    }

    public <T> ObservableTransformer<T, T> composeHasLoading(Context context, IView iView, boolean z) {
        return composeObserver(context, iView, "", z, 2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.seven.movie.common.base.HLWBasePresenter$1  reason: invalid class name */
    /* loaded from: classes10.dex */
    public class AnonymousClass1 implements ObservableTransformer<T, T> {
        final /* synthetic */ boolean val$hasLoading;
        final /* synthetic */ int val$retryCount;
        final /* synthetic */ IView val$view;

        AnonymousClass1(int i, boolean z, IView iView) {
            this.val$retryCount = i;
            this.val$hasLoading = z;
            this.val$view = iView;
        }

        /* JADX WARN: Unknown type variable: T in type: io.reactivex.Observable<T> */
        /* JADX WARN: Unknown type variable: T in type: io.reactivex.ObservableSource<T> */
        @Override // io.reactivex.ObservableTransformer
        public ObservableSource<T> apply(Observable<T> observable) {
            Observable retryWhen = observable.subscribeOn(Schedulers.io()).retryWhen(new RetryWithDelay(this.val$retryCount, 2));
            final boolean z = this.val$hasLoading;
            final IView iView = this.val$view;
            Observable observeOn = retryWhen.doOnSubscribe(new Consumer() { // from class: com.seven.movie.common.base.-$$Lambda$HLWBasePresenter$1$GD6Kja4hUm-H8N0RRoHzJF7ngiw
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    HLWBasePresenter.AnonymousClass1.lambda$apply$0(z, iView, (Disposable) obj);
                }
            }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread());
            final boolean z2 = this.val$hasLoading;
            final IView iView2 = this.val$view;
            return observeOn.doFinally(new Action() { // from class: com.seven.movie.common.base.-$$Lambda$HLWBasePresenter$1$AzF8ErTpTPrxOZIMywKpe5AZAug
                @Override // io.reactivex.functions.Action
                public final void run() {
                    HLWBasePresenter.AnonymousClass1.lambda$apply$1(z2, iView2);
                }
            }).subscribeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new Consumer<Disposable>() { // from class: com.seven.movie.common.base.HLWBasePresenter.1.1
                public void accept(Disposable disposable) throws Exception {
                    HLWBasePresenter.this.addDispose(disposable);
                }
            }).observeOn(AndroidSchedulers.mainThread());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$apply$0(boolean z, IView iView, Disposable disposable) throws Exception {
            if (z && iView != null) {
                iView.showLoadingView();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$apply$1(boolean z, IView iView) throws Exception {
            if (z && iView != null) {
                iView.hiddenLoading();
            }
        }
    }

    public <T> ObservableTransformer<T, T> composeObserver(Context context, IView iView, String str, boolean z, int i) {
        return new AnonymousClass1(i, z, iView);
    }

    public <T> ObservableTransformer<T, T> composeNewIO() {
        return $$Lambda$HLWBasePresenter$ESDkbTpPPvqvWQofpnsGP0EJhZI.INSTANCE;
    }

    public <T> ObservableTransformer<T, T> composeHasLoading(IView iView) {
        return composeObserver(null, iView, "", true, 2);
    }

    public <T> ObservableTransformer<T, T> composeNoLoading() {
        return composeObserver(null, null, "", false, 2);
    }

    @Override // com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        super.onDestroy();
        unDispose();
        this.mErrorHandler = null;
        this.mAppManager = null;
        this.mImageLoader = null;
        this.mApplication = null;
        this.mRepositoryManager = null;
    }
}
