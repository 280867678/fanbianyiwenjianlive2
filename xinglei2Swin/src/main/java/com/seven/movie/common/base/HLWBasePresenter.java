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
import io.reactivex.ObservableTransformer;
import javax.inject.Inject;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;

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

    protected void initParameter(Intent intent) {
    }

    protected void initParameter(@Nullable Bundle bundle) {
    }

    public HLWBasePresenter(M m, V v) {
        super(m, v);
    }

    public HLWBasePresenter(V v) {
        super(v);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        initParameter(bundle);
        init();
    }

    public void init(Intent intent) {
        super.init(intent);
        initParameter(intent);
        init();
    }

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

    public <T> ObservableTransformer<T, T> composeObserver(Context context, IView iView, String str, boolean z, int i) {
        return new HLWBasePresenter$1(this, i, z, iView);
    }

    public <T> ObservableTransformer<T, T> composeNewIO() {
        return -$$Lambda$HLWBasePresenter$ESDkbTpPPvqvWQofpnsGP0EJhZI.INSTANCE;
    }

    public <T> ObservableTransformer<T, T> composeHasLoading(IView iView) {
        return composeObserver(null, iView, "", true, 2);
    }

    public <T> ObservableTransformer<T, T> composeNoLoading() {
        return composeObserver(null, null, "", false, 2);
    }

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
