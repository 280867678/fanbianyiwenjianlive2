package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.exoplayer2.util.AbstractC1227aw;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC1941uu;
import com.google.android.exoplayer2.util.AbstractC2017wx;
import com.google.android.exoplayer2.util.AbstractC2124zu;
import com.google.android.exoplayer2.util.C2122zs;

@AbstractC1941uu(m952c = "androidx.core.view.ViewGroupKt$descendants$1", m951f = "ViewGroup.kt", m950l = {97, 99}, m949m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class ViewGroupKt$descendants$1 extends AbstractC2124zu implements AbstractC1227aw<AbstractC2017wx<? super View>, AbstractC1476hu<? super C2122zs>, Object> {
    public final /* synthetic */ ViewGroup $this_descendants;
    public int I$0;
    public int I$1;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewGroupKt$descendants$1(ViewGroup viewGroup, AbstractC1476hu<? super ViewGroupKt$descendants$1> huVar) {
        super(2, huVar);
        this.$this_descendants = viewGroup;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1762pu
    public final AbstractC1476hu<C2122zs> create(Object obj, AbstractC1476hu<?> huVar) {
        ViewGroupKt$descendants$1 viewGroupKt$descendants$1 = new ViewGroupKt$descendants$1(this.$this_descendants, huVar);
        viewGroupKt$descendants$1.L$0 = obj;
        return viewGroupKt$descendants$1;
    }

    public final Object invoke(AbstractC2017wx<? super View> wxVar, AbstractC1476hu<? super C2122zs> huVar) {
        return ((ViewGroupKt$descendants$1) create(wxVar, huVar)).invokeSuspend(C2122zs.OooO00o);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x009c, code lost:
        if (r4 >= r5) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0099  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0091 -> B:23:0x0093). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0099 -> B:25:0x009c). Please submit an issue!!! */
    @Override // com.google.android.exoplayer2.util.AbstractC1762pu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = com.google.android.exoplayer2.util.C1726ou.OooO0OO()
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3e
            if (r1 == r3) goto L28
            if (r1 != r2) goto L20
            int r1 = r10.I$1
            int r4 = r10.I$0
            java.lang.Object r5 = r10.L$1
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            java.lang.Object r6 = r10.L$0
            com.google.android.exoplayer2.util.wx r6 = (com.google.android.exoplayer2.util.AbstractC2017wx) r6
            com.google.android.exoplayer2.util.C1868ss.OooO0O0(r11)
            r7 = r10
            goto L93
        L20:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L28:
            int r1 = r10.I$1
            int r4 = r10.I$0
            java.lang.Object r5 = r10.L$2
            android.view.View r5 = (android.view.View) r5
            java.lang.Object r6 = r10.L$1
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            java.lang.Object r7 = r10.L$0
            com.google.android.exoplayer2.util.wx r7 = (com.google.android.exoplayer2.util.AbstractC2017wx) r7
            com.google.android.exoplayer2.util.C1868ss.OooO0O0(r11)
            r11 = r7
            r7 = r10
            goto L73
        L3e:
            com.google.android.exoplayer2.util.C1868ss.OooO0O0(r11)
            java.lang.Object r11 = r10.L$0
            com.google.android.exoplayer2.util.wx r11 = (com.google.android.exoplayer2.util.AbstractC2017wx) r11
            android.view.ViewGroup r1 = r10.$this_descendants
            r4 = 0
            int r5 = r1.getChildCount()
            if (r5 <= 0) goto L9e
            r6 = r10
        L4f:
            int r7 = r4 + 1
            android.view.View r4 = r1.getChildAt(r4)
            java.lang.String r8 = "getChildAt(index)"
            com.google.android.exoplayer2.util.C1907tw.OooO0Oo(r4, r8)
            r6.L$0 = r11
            r6.L$1 = r1
            r6.L$2 = r4
            r6.I$0 = r7
            r6.I$1 = r5
            r6.label = r3
            java.lang.Object r8 = r11.OooO00o(r4, r6)
            if (r8 != r0) goto L6d
            return r0
        L6d:
            r9 = r6
            r6 = r1
            r1 = r5
            r5 = r4
            r4 = r7
            r7 = r9
        L73:
            boolean r8 = r5 instanceof android.view.ViewGroup
            if (r8 == 0) goto L99
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            com.google.android.exoplayer2.util.ux r5 = androidx.core.view.ViewGroupKt.getDescendants(r5)
            r7.L$0 = r11
            r7.L$1 = r6
            r8 = 0
            r7.L$2 = r8
            r7.I$0 = r4
            r7.I$1 = r1
            r7.label = r2
            java.lang.Object r5 = r11.OooO0Oo(r5, r7)
            if (r5 != r0) goto L91
            return r0
        L91:
            r5 = r6
            r6 = r11
        L93:
            r11 = r6
            r6 = r7
            r9 = r5
            r5 = r1
            r1 = r9
            goto L9c
        L99:
            r5 = r1
            r1 = r6
            r6 = r7
        L9c:
            if (r4 < r5) goto L4f
        L9e:
            com.google.android.exoplayer2.util.zs r11 = com.google.android.exoplayer2.util.C2122zs.OooO00o
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.ViewGroupKt$descendants$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
