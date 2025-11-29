package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.exoplayer2.util.AbstractC1227aw;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC1944ux;
import com.google.android.exoplayer2.util.AbstractC2017wx;
import com.google.android.exoplayer2.util.AbstractC2124zu;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1868ss;
import com.google.android.exoplayer2.util.C2122zs;
import com.tencent.smtt.sdk.TbsListener;

@AbstractC1941uu(m952c = "androidx.core.view.ViewKt$allViews$1", m951f = "View.kt", m950l = {TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_OLD, TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH}, m949m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class ViewKt$allViews$1 extends AbstractC2124zu implements AbstractC1227aw<AbstractC2017wx<? super View>, AbstractC1476hu<? super C2122zs>, Object> {
    public final /* synthetic */ View $this_allViews;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewKt$allViews$1(View view, AbstractC1476hu<? super ViewKt$allViews$1> huVar) {
        super(2, huVar);
        this.$this_allViews = view;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1762pu
    public final AbstractC1476hu<C2122zs> create(Object obj, AbstractC1476hu<?> huVar) {
        ViewKt$allViews$1 viewKt$allViews$1 = new ViewKt$allViews$1(this.$this_allViews, huVar);
        viewKt$allViews$1.L$0 = obj;
        return viewKt$allViews$1;
    }

    public final Object invoke(AbstractC2017wx<? super View> wxVar, AbstractC1476hu<? super C2122zs> huVar) {
        return ((ViewKt$allViews$1) create(wxVar, huVar)).invokeSuspend(C2122zs.OooO00o);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1762pu
    public final Object invokeSuspend(Object obj) {
        Object OooO0OO = C1726ou.OooO0OO();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                AbstractC2017wx wxVar = (AbstractC2017wx) this.L$0;
                C1868ss.OooO0O0(obj);
                View view = this.$this_allViews;
                if (view instanceof ViewGroup) {
                    AbstractC1944ux<View> descendants = ViewGroupKt.getDescendants((ViewGroup) view);
                    this.L$0 = null;
                    this.label = 2;
                    if (wxVar.OooO0Oo(descendants, this) == OooO0OO) {
                        return OooO0OO;
                    }
                }
            } else if (i == 2) {
                C1868ss.OooO0O0(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return C2122zs.OooO00o;
        }
        C1868ss.OooO0O0(obj);
        AbstractC2017wx wxVar2 = (AbstractC2017wx) this.L$0;
        View view2 = this.$this_allViews;
        this.L$0 = wxVar2;
        this.label = 1;
        wxVar2.OooO00o(view2, this);
        return OooO0OO;
    }
}
