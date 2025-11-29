package com.cxw.comment.ext.lifecycle;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.cxw.comment.ext.BooleanLiveData;

/* loaded from: classes3.dex */
public final class KtxAppLifeObserver implements LifecycleObserver {
    public static final KtxAppLifeObserver OooO0o0 = new KtxAppLifeObserver();
    public static BooleanLiveData OooO0Oo = new BooleanLiveData();

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private final void onBackground() {
        OooO0Oo.setValue(Boolean.FALSE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private final void onForeground() {
        OooO0Oo.setValue(Boolean.TRUE);
    }

    public final BooleanLiveData OooO00o() {
        return OooO0Oo;
    }
}
