package com.didi.drouter.store;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.google.android.exoplayer2.util.C1204a8;
import com.google.android.exoplayer2.util.C2102z7;

/* loaded from: classes6.dex */
public final class RouterStore$3 implements LifecycleObserver {
    public final /* synthetic */ C1204a8 OooO0Oo;
    public final /* synthetic */ Object OooO0o0;

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        C2102z7.OooOO0O(this.OooO0Oo, this.OooO0o0);
    }
}
