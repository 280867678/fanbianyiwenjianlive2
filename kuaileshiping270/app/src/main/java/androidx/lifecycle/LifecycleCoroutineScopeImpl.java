package androidx.lifecycle;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.google.android.exoplayer2.util.AbstractC1582ku;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2018wy;
import com.google.android.exoplayer2.util.h10;
import com.google.android.exoplayer2.util.l00;

/* loaded from: classes3.dex */
public final class LifecycleCoroutineScopeImpl extends LifecycleCoroutineScope implements LifecycleEventObserver {
    public final AbstractC1582ku coroutineContext;
    public final Lifecycle lifecycle;

    public LifecycleCoroutineScopeImpl(Lifecycle lifecycle, AbstractC1582ku kuVar) {
        C1907tw.OooO0o0(lifecycle, "lifecycle");
        C1907tw.OooO0o0(kuVar, "coroutineContext");
        this.lifecycle = lifecycle;
        this.coroutineContext = kuVar;
        if (getLifecycle$lifecycle_runtime_ktx_release().getCurrentState() == Lifecycle.State.DESTROYED) {
            h10.OooO0O0(getCoroutineContext(), null, 1, null);
        }
    }

    @Override // androidx.lifecycle.LifecycleCoroutineScope, com.google.android.exoplayer2.util.AbstractC2056xz
    public AbstractC1582ku getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // androidx.lifecycle.LifecycleCoroutineScope
    public Lifecycle getLifecycle$lifecycle_runtime_ktx_release() {
        return this.lifecycle;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C1907tw.OooO0o0(lifecycleOwner, GlideExecutor.DEFAULT_SOURCE_EXECUTOR_NAME);
        C1907tw.OooO0o0(event, NotificationCompat.CATEGORY_EVENT);
        if (getLifecycle$lifecycle_runtime_ktx_release().getCurrentState().compareTo(Lifecycle.State.DESTROYED) <= 0) {
            getLifecycle$lifecycle_runtime_ktx_release().removeObserver(this);
            h10.OooO0O0(getCoroutineContext(), null, 1, null);
        }
    }

    public final void register() {
        C2018wy.OooO0O0(this, l00.OooO0O0().OooOOOo(), null, new LifecycleCoroutineScopeImpl$register$1(this, null), 2, null);
    }
}
