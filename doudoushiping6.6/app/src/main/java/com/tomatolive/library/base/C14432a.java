package com.tomatolive.library.base;

import android.content.Context;
import com.tomatolive.library.http.ApiRetrofit;
import com.tomatolive.library.http.ApiService;
import com.tomatolive.library.http.HttpRxObservable;
import com.trello.rxlifecycle2.LifecycleProvider;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import java.lang.ref.WeakReference;

/* renamed from: com.tomatolive.library.base.a */
/* loaded from: classes5.dex */
public class C14432a<V> {
    protected ApiService mApiService = ApiRetrofit.getInstance().getApiService();
    protected WeakReference<Context> mContextRef;
    protected WeakReference<V> mViewRef;

    public C14432a(Context context, V v) {
        attachView(context, v);
    }

    public void attachView(Context context, V v) {
        this.mContextRef = new WeakReference<>(context);
        this.mViewRef = new WeakReference<>(v);
    }

    public void detachView() {
        WeakReference<Context> weakReference = this.mContextRef;
        if (weakReference != null) {
            weakReference.clear();
            this.mContextRef = null;
        }
        WeakReference<V> weakReference2 = this.mViewRef;
        if (weakReference2 != null) {
            weakReference2.clear();
            this.mViewRef = null;
        }
    }

    public boolean isAttached() {
        WeakReference<V> weakReference = this.mViewRef;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Context getContext() {
        WeakReference<Context> weakReference = this.mContextRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public V getView() {
        WeakReference<V> weakReference = this.mViewRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public LifecycleProvider getLifecycleProvider() {
        V view = getView();
        if (view == null || !(view instanceof LifecycleProvider)) {
            return null;
        }
        return (LifecycleProvider) view;
    }

    public boolean isApiService() {
        return this.mApiService != null;
    }

    public void addMapSubscription(AbstractC18590z zVar, AbstractC17742ag agVar) {
        if (isAttached()) {
            HttpRxObservable.getObservable(zVar, getLifecycleProvider()).subscribe(agVar);
        }
    }

    public void addMapSubscription(AbstractC18590z zVar, AbstractC17742ag agVar, int i, int i2) {
        if (isAttached()) {
            HttpRxObservable.getObservable(zVar, getLifecycleProvider(), i, i2).subscribe(agVar);
        }
    }
}
