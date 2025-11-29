package androidx.lifecycle;

import com.google.android.exoplayer2.util.AbstractC1227aw;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1582ku;
import com.google.android.exoplayer2.util.AbstractC2056xz;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2018wy;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.c10;

/* loaded from: classes3.dex */
public abstract class LifecycleCoroutineScope implements AbstractC2056xz {
    @Override // com.google.android.exoplayer2.util.AbstractC2056xz
    public abstract /* synthetic */ AbstractC1582ku getCoroutineContext();

    public abstract Lifecycle getLifecycle$lifecycle_runtime_ktx_release();

    public final c10 launchWhenCreated(AbstractC1227aw<? super AbstractC2056xz, ? super AbstractC1476hu<? super C2122zs>, ? extends Object> awVar) {
        C1907tw.OooO0o0(awVar, "block");
        return C2018wy.OooO0O0(this, null, null, new LifecycleCoroutineScope$launchWhenCreated$1(this, awVar, null), 3, null);
    }

    public final c10 launchWhenResumed(AbstractC1227aw<? super AbstractC2056xz, ? super AbstractC1476hu<? super C2122zs>, ? extends Object> awVar) {
        C1907tw.OooO0o0(awVar, "block");
        return C2018wy.OooO0O0(this, null, null, new LifecycleCoroutineScope$launchWhenResumed$1(this, awVar, null), 3, null);
    }

    public final c10 launchWhenStarted(AbstractC1227aw<? super AbstractC2056xz, ? super AbstractC1476hu<? super C2122zs>, ? extends Object> awVar) {
        C1907tw.OooO0o0(awVar, "block");
        return C2018wy.OooO0O0(this, null, null, new LifecycleCoroutineScope$launchWhenStarted$1(this, awVar, null), 3, null);
    }
}
