package com.one.tomato.p083ui.recharge;

import android.content.Context;
import android.view.View;
import com.one.tomato.mvp.p080ui.feedback.view.FeedbackRechargeIssuesActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.ui.recharge.RechargeTabFragment$initView$2 */
/* compiled from: RechargeTabFragment.kt */
final class RechargeTabFragment$initView$2 implements View.OnClickListener {
    final /* synthetic */ RechargeTabFragment this$0;

    RechargeTabFragment$initView$2(RechargeTabFragment rechargeTabFragment) {
        this.this$0 = rechargeTabFragment;
    }

    public final void onClick(View view) {
        FeedbackRechargeIssuesActivity.Companion companion = FeedbackRechargeIssuesActivity.Companion;
        Context context = this.this$0.getMContext();
        if (context != null) {
            companion.startActivity(context, 1);
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }
}
