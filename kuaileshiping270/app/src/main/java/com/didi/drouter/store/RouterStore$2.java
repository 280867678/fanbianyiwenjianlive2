package com.didi.drouter.store;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.google.android.exoplayer2.util.AbstractC2064y6;
import com.google.android.exoplayer2.util.C2028x7;
import com.google.android.exoplayer2.util.C2102z7;

/* loaded from: classes6.dex */
public final class RouterStore$2 implements LifecycleObserver {
    public final /* synthetic */ C2028x7 OooO0Oo;
    public final /* synthetic */ AbstractC2064y6 OooO0o0;

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        C2102z7.OooOO0(this.OooO0Oo, this.OooO0o0);
    }
}
