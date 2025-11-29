package com.one.tomato.mvp.p080ui.vip.p081ui;

import android.view.View;
import com.one.tomato.thirdpart.p082jc.JCRechargeUtil;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.vip.ui.VipActivity$addListener$5 */
/* compiled from: VipActivity.kt */
public final class VipActivity$addListener$5 implements View.OnClickListener {
    final /* synthetic */ VipActivity this$0;

    VipActivity$addListener$5(VipActivity vipActivity) {
        this.this$0 = vipActivity;
    }

    public final void onClick(View view) {
        JCRechargeUtil.startOrderList(this.this$0);
    }
}
