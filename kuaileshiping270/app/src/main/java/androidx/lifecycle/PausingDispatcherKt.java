package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import com.google.android.exoplayer2.util.AbstractC1227aw;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC2056xz;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2018wy;
import com.google.android.exoplayer2.util.l00;

/* loaded from: classes3.dex */
public final class PausingDispatcherKt {
    public static final <T> Object whenCreated(LifecycleOwner lifecycleOwner, AbstractC1227aw<? super AbstractC2056xz, ? super AbstractC1476hu<? super T>, ? extends Object> awVar, AbstractC1476hu<? super T> huVar) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        C1907tw.OooO0Oo(lifecycle, "lifecycle");
        return whenCreated(lifecycle, awVar, huVar);
    }

    public static final <T> Object whenResumed(LifecycleOwner lifecycleOwner, AbstractC1227aw<? super AbstractC2056xz, ? super AbstractC1476hu<? super T>, ? extends Object> awVar, AbstractC1476hu<? super T> huVar) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        C1907tw.OooO0Oo(lifecycle, "lifecycle");
        return whenResumed(lifecycle, awVar, huVar);
    }

    public static final <T> Object whenStarted(LifecycleOwner lifecycleOwner, AbstractC1227aw<? super AbstractC2056xz, ? super AbstractC1476hu<? super T>, ? extends Object> awVar, AbstractC1476hu<? super T> huVar) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        C1907tw.OooO0Oo(lifecycle, "lifecycle");
        return whenStarted(lifecycle, awVar, huVar);
    }

    public static final <T> Object whenStateAtLeast(Lifecycle lifecycle, Lifecycle.State state, AbstractC1227aw<? super AbstractC2056xz, ? super AbstractC1476hu<? super T>, ? extends Object> awVar, AbstractC1476hu<? super T> huVar) {
        return C2018wy.OooO0OO(l00.OooO0O0().OooOOOo(), new PausingDispatcherKt$whenStateAtLeast$2(lifecycle, state, awVar, null), huVar);
    }

    public static final <T> Object whenCreated(Lifecycle lifecycle, AbstractC1227aw<? super AbstractC2056xz, ? super AbstractC1476hu<? super T>, ? extends Object> awVar, AbstractC1476hu<? super T> huVar) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.CREATED, awVar, huVar);
    }

    public static final <T> Object whenResumed(Lifecycle lifecycle, AbstractC1227aw<? super AbstractC2056xz, ? super AbstractC1476hu<? super T>, ? extends Object> awVar, AbstractC1476hu<? super T> huVar) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.RESUMED, awVar, huVar);
    }

    public static final <T> Object whenStarted(Lifecycle lifecycle, AbstractC1227aw<? super AbstractC2056xz, ? super AbstractC1476hu<? super T>, ? extends Object> awVar, AbstractC1476hu<? super T> huVar) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.STARTED, awVar, huVar);
    }
}
