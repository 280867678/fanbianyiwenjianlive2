package com.youth.banner.util;

import tencent.p052b1.Lifecycle;
import tencent.p052b1.LifecycleObserver;
import tencent.p052b1.LifecycleOwner;
import tencent.p052b1.OnLifecycleEvent;

/* loaded from: classes.dex */
public class BannerLifecycleObserverAdapter implements LifecycleObserver {
    private final LifecycleOwner mLifecycleOwner;
    private final BannerLifecycleObserver mObserver;

    public BannerLifecycleObserverAdapter(LifecycleOwner gVar, BannerLifecycleObserver bannerLifecycleObserver) {
        this.mLifecycleOwner = gVar;
        this.mObserver = bannerLifecycleObserver;
    }

    @OnLifecycleEvent(Lifecycle.EnumC0983a.ON_DESTROY)
    public void onDestroy() {
        LogUtils.m10005i("onDestroy");
        this.mObserver.onDestroy(this.mLifecycleOwner);
    }

    @OnLifecycleEvent(Lifecycle.EnumC0983a.ON_START)
    public void onStart() {
        LogUtils.m10005i("onStart");
        this.mObserver.onStart(this.mLifecycleOwner);
    }

    @OnLifecycleEvent(Lifecycle.EnumC0983a.ON_STOP)
    public void onStop() {
        LogUtils.m10005i("onStop");
        this.mObserver.onStop(this.mLifecycleOwner);
    }
}
