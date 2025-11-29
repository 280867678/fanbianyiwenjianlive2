package com.one.tomato.mvp.p080ui.vip.p081ui;

import android.content.Context;
import android.view.View;
import com.one.tomato.mvp.p080ui.vip.p081ui.VipRightActivity;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.vip.ui.VipActivity$addListener$3 */
/* compiled from: VipActivity.kt */
public final class VipActivity$addListener$3 implements View.OnClickListener {
    final /* synthetic */ VipActivity this$0;

    VipActivity$addListener$3(VipActivity vipActivity) {
        this.this$0 = vipActivity;
    }

    public final void onClick(View view) {
        VipRightActivity.Companion companion = VipRightActivity.Companion;
        Context context = this.this$0.getMContext();
        if (context != null) {
            companion.startActivity(context);
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }
}
