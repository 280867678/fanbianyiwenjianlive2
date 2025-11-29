package androidx.lifecycle;

import com.google.android.exoplayer2.util.AbstractC1226av;
import com.google.android.exoplayer2.util.AbstractC1227aw;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC2056xz;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

@AbstractC1941uu(m952c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1", m951f = "Lifecycle.kt", m950l = {99}, m949m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class LifecycleCoroutineScope$launchWhenResumed$1 extends AbstractC1226av implements AbstractC1227aw<AbstractC2056xz, AbstractC1476hu<? super C2122zs>, Object> {
    public final /* synthetic */ AbstractC1227aw $block;
    public int label;
    public final /* synthetic */ LifecycleCoroutineScope this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifecycleCoroutineScope$launchWhenResumed$1(LifecycleCoroutineScope lifecycleCoroutineScope, AbstractC1227aw awVar, AbstractC1476hu huVar) {
        super(2, huVar);
        this.this$0 = lifecycleCoroutineScope;
        this.$block = awVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1762pu
    public final AbstractC1476hu<C2122zs> create(Object obj, AbstractC1476hu<?> huVar) {
        C1907tw.OooO0o0(huVar, "completion");
        return new LifecycleCoroutineScope$launchWhenResumed$1(this.this$0, this.$block, huVar);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1227aw
    public final Object invoke(AbstractC2056xz xzVar, AbstractC1476hu<? super C2122zs> huVar) {
        return ((LifecycleCoroutineScope$launchWhenResumed$1) create(xzVar, huVar)).invokeSuspend(C2122zs.OooO00o);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1762pu
    public final Object invokeSuspend(Object obj) {
        Object OooO0OO = C1726ou.OooO0OO();
        int i = this.label;
        if (i == 0) {
            C1868ss.OooO0O0(obj);
            Lifecycle lifecycle$lifecycle_runtime_ktx_release = this.this$0.getLifecycle$lifecycle_runtime_ktx_release();
            AbstractC1227aw awVar = this.$block;
            this.label = 1;
            if (PausingDispatcherKt.whenResumed(lifecycle$lifecycle_runtime_ktx_release, awVar, this) == OooO0OO) {
                return OooO0OO;
            }
        } else if (i == 1) {
            C1868ss.OooO0O0(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return C2122zs.OooO00o;
    }
}
