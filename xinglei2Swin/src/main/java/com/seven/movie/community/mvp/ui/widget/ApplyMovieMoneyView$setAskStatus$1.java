package com.seven.movie.community.mvp.ui.widget;

import android.view.View.OnClickListener;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.ObjectRef;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class ApplyMovieMoneyView$setAskStatus$1 implements OnClickListener {
    final /* synthetic */ ApplyMoviePage $applyMoviePage;
    final /* synthetic */ ObjectRef $status;
    final /* synthetic */ ApplyMovieMoneyView this$0;

    ApplyMovieMoneyView$setAskStatus$1(ApplyMovieMoneyView applyMovieMoneyView, ObjectRef objectRef, ApplyMoviePage applyMoviePage) {
        this.this$0 = applyMovieMoneyView;
        this.$status = objectRef;
        this.$applyMoviePage = applyMoviePage;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onClick(android.view.View r5) {
        /*
        r4 = this;
        r5 = r4.$status;
        r5 = r5.element;
        r5 = (java.lang.Integer) r5;
        if (r5 != 0) goto L_0x0009;
    L_0x0008:
        goto L_0x0010;
    L_0x0009:
        r5 = r5.intValue();
        r0 = 4;
        if (r5 == r0) goto L_0x0020;
    L_0x0010:
        r5 = r4.$status;
        r5 = r5.element;
        r5 = (java.lang.Integer) r5;
        r0 = 2;
        if (r5 != 0) goto L_0x001a;
    L_0x0019:
        goto L_0x0044;
    L_0x001a:
        r5 = r5.intValue();
        if (r5 != r0) goto L_0x0044;
    L_0x0020:
        r5 = r4.this$0;
        r5 = r5.getPopupWindowService();
        r0 = com.jess.arms.integration.AppManager.getAppManager();
        r1 = "AppManager.getAppManager()";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1);
        r0 = r0.getTopActivity();
        r1 = r4.$applyMoviePage;
        r1 = r1.getAuditRefushMsg();
        if (r1 == 0) goto L_0x003c;
    L_0x003b:
        goto L_0x003e;
    L_0x003c:
        r1 = "";
    L_0x003e:
        r2 = 0;
        r3 = "确定";
        r5.centerPopupOneConfirm(r0, r1, r3, r2);
    L_0x0044:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.community.mvp.ui.widget.ApplyMovieMoneyView$setAskStatus$1.onClick(android.view.View):void");
    }
}
