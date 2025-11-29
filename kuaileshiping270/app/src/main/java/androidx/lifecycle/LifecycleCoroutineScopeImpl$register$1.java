package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import com.google.android.exoplayer2.util.AbstractC1226av;
import com.google.android.exoplayer2.util.AbstractC1227aw;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC2056xz;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.h10;

@AbstractC1941uu(m952c = "androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1", m951f = "Lifecycle.kt", m950l = {}, m949m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class LifecycleCoroutineScopeImpl$register$1 extends AbstractC1226av implements AbstractC1227aw<AbstractC2056xz, AbstractC1476hu<? super C2122zs>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LifecycleCoroutineScopeImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifecycleCoroutineScopeImpl$register$1(LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl, AbstractC1476hu huVar) {
        super(2, huVar);
        this.this$0 = lifecycleCoroutineScopeImpl;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1762pu
    public final AbstractC1476hu<C2122zs> create(Object obj, AbstractC1476hu<?> huVar) {
        C1907tw.OooO0o0(huVar, "completion");
        LifecycleCoroutineScopeImpl$register$1 lifecycleCoroutineScopeImpl$register$1 = new LifecycleCoroutineScopeImpl$register$1(this.this$0, huVar);
        lifecycleCoroutineScopeImpl$register$1.L$0 = obj;
        return lifecycleCoroutineScopeImpl$register$1;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1227aw
    public final Object invoke(AbstractC2056xz xzVar, AbstractC1476hu<? super C2122zs> huVar) {
        return ((LifecycleCoroutineScopeImpl$register$1) create(xzVar, huVar)).invokeSuspend(C2122zs.OooO00o);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1762pu
    public final Object invokeSuspend(Object obj) {
        C1726ou.OooO0OO();
        if (this.label == 0) {
            C1868ss.OooO0O0(obj);
            AbstractC2056xz xzVar = (AbstractC2056xz) this.L$0;
            if (this.this$0.getLifecycle$lifecycle_runtime_ktx_release().getCurrentState().compareTo(Lifecycle.State.INITIALIZED) >= 0) {
                this.this$0.getLifecycle$lifecycle_runtime_ktx_release().addObserver(this.this$0);
            } else {
                h10.OooO0O0(xzVar.getCoroutineContext(), null, 1, null);
            }
            return C2122zs.OooO00o;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
