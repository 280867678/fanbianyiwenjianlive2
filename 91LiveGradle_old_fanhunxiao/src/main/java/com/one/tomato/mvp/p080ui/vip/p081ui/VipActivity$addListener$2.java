package com.one.tomato.mvp.p080ui.vip.p081ui;

import android.view.View;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.vip.ui.VipActivity$addListener$2 */
/* compiled from: VipActivity.kt */
public final class VipActivity$addListener$2 implements View.OnClickListener {
    final /* synthetic */ VipActivity this$0;

    VipActivity$addListener$2(VipActivity vipActivity) {
        this.this$0 = vipActivity;
    }

    public final void onClick(View view) {
        VipHistoryActivity.Companion.startActivity(this.this$0);
    }
}
