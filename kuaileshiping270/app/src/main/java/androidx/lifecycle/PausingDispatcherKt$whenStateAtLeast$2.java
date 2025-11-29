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
import com.google.android.exoplayer2.util.C2018wy;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.c10;
import com.tencent.smtt.sdk.TbsListener;

@AbstractC1941uu(m952c = "androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2", m951f = "PausingDispatcher.kt", m950l = {TbsListener.ErrorCode.STARTDOWNLOAD_3}, m949m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class PausingDispatcherKt$whenStateAtLeast$2 extends AbstractC1226av implements AbstractC1227aw<AbstractC2056xz, AbstractC1476hu<? super T>, Object> {
    public final /* synthetic */ AbstractC1227aw $block;
    public final /* synthetic */ Lifecycle.State $minState;
    public final /* synthetic */ Lifecycle $this_whenStateAtLeast;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PausingDispatcherKt$whenStateAtLeast$2(Lifecycle lifecycle, Lifecycle.State state, AbstractC1227aw awVar, AbstractC1476hu huVar) {
        super(2, huVar);
        this.$this_whenStateAtLeast = lifecycle;
        this.$minState = state;
        this.$block = awVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1762pu
    public final AbstractC1476hu<C2122zs> create(Object obj, AbstractC1476hu<?> huVar) {
        C1907tw.OooO0o0(huVar, "completion");
        PausingDispatcherKt$whenStateAtLeast$2 pausingDispatcherKt$whenStateAtLeast$2 = new PausingDispatcherKt$whenStateAtLeast$2(this.$this_whenStateAtLeast, this.$minState, this.$block, huVar);
        pausingDispatcherKt$whenStateAtLeast$2.L$0 = obj;
        return pausingDispatcherKt$whenStateAtLeast$2;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1227aw
    public final Object invoke(AbstractC2056xz xzVar, Object obj) {
        return ((PausingDispatcherKt$whenStateAtLeast$2) create(xzVar, (AbstractC1476hu) obj)).invokeSuspend(C2122zs.OooO00o);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1762pu
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        LifecycleController lifecycleController;
        Object OooO0OO = C1726ou.OooO0OO();
        int i = this.label;
        if (i == 0) {
            C1868ss.OooO0O0(obj);
            c10 c10Var = (c10) ((AbstractC2056xz) this.L$0).getCoroutineContext().get(c10.OooO0OO);
            if (c10Var != null) {
                PausingDispatcher pausingDispatcher = new PausingDispatcher();
                LifecycleController lifecycleController2 = new LifecycleController(this.$this_whenStateAtLeast, this.$minState, pausingDispatcher.dispatchQueue, c10Var);
                try {
                    AbstractC1227aw awVar = this.$block;
                    this.L$0 = lifecycleController2;
                    this.label = 1;
                    obj = C2018wy.OooO0OO(pausingDispatcher, awVar, this);
                    if (obj == OooO0OO) {
                        return OooO0OO;
                    }
                    lifecycleController = lifecycleController2;
                } catch (Throwable th2) {
                    th = th2;
                    lifecycleController = lifecycleController2;
                    lifecycleController.finish();
                    throw th;
                }
            } else {
                throw new IllegalStateException("when[State] methods should have a parent job".toString());
            }
        } else if (i == 1) {
            lifecycleController = (LifecycleController) this.L$0;
            try {
                C1868ss.OooO0O0(obj);
            } catch (Throwable th3) {
                th = th3;
                lifecycleController.finish();
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        lifecycleController.finish();
        return obj;
    }
}
