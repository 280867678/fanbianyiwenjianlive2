package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1875sz;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1617lu;
import com.google.android.exoplayer2.util.C2122zs;

/* renamed from: androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$$inlined$suspendCancellableCoroutine$lambda$3 */
/* loaded from: classes3.dex */
public final class C0430x3029b3a0 extends AbstractC1943uw implements AbstractC2015wv<Throwable, C2122zs> {
    public final /* synthetic */ AbstractC1618lv $block$inlined;
    public final /* synthetic */ boolean $dispatchNeeded$inlined;
    public final /* synthetic */ AbstractC1875sz $lifecycleDispatcher$inlined;
    public final /* synthetic */ C0428x3029b39e $observer;
    public final /* synthetic */ Lifecycle.State $state$inlined;
    public final /* synthetic */ Lifecycle $this_suspendWithStateAtLeastUnchecked$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0430x3029b3a0(C0428x3029b39e withLifecycleStateKt$suspendWithStateAtLeastUnchecked$$inlined$suspendCancellableCoroutine$lambda$1, Lifecycle lifecycle, Lifecycle.State state, AbstractC1618lv lvVar, boolean z, AbstractC1875sz szVar) {
        super(1);
        this.$observer = withLifecycleStateKt$suspendWithStateAtLeastUnchecked$$inlined$suspendCancellableCoroutine$lambda$1;
        this.$this_suspendWithStateAtLeastUnchecked$inlined = lifecycle;
        this.$state$inlined = state;
        this.$block$inlined = lvVar;
        this.$dispatchNeeded$inlined = z;
        this.$lifecycleDispatcher$inlined = szVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2015wv
    public /* bridge */ /* synthetic */ C2122zs invoke(Throwable th) {
        invoke2(th);
        return C2122zs.OooO00o;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable th) {
        if (this.$lifecycleDispatcher$inlined.isDispatchNeeded(C1617lu.OooO0Oo)) {
            this.$lifecycleDispatcher$inlined.dispatch(C1617lu.OooO0Oo, new Runnable() { // from class: androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$$inlined$suspendCancellableCoroutine$lambda$3.1
                @Override // java.lang.Runnable
                public final void run() {
                    C0430x3029b3a0 withLifecycleStateKt$suspendWithStateAtLeastUnchecked$$inlined$suspendCancellableCoroutine$lambda$3 = C0430x3029b3a0.this;
                    withLifecycleStateKt$suspendWithStateAtLeastUnchecked$$inlined$suspendCancellableCoroutine$lambda$3.$this_suspendWithStateAtLeastUnchecked$inlined.removeObserver(withLifecycleStateKt$suspendWithStateAtLeastUnchecked$$inlined$suspendCancellableCoroutine$lambda$3.$observer);
                }
            });
        } else {
            this.$this_suspendWithStateAtLeastUnchecked$inlined.removeObserver(this.$observer);
        }
    }
}
