package com.one.tomato.mvp.p080ui.feedback.view;

import android.support.constraint.ConstraintLayout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.one.tomato.dialog.CustomAlertDialog;
import com.one.tomato.utils.AppUtil;
import com.totfq.liverr.R;

/* renamed from: com.one.tomato.mvp.ui.feedback.view.FeedbackRechargeIssuesActivity$initData$2 */
/* compiled from: FeedbackRechargeIssuesActivity.kt */
final class FeedbackRechargeIssuesActivity$initData$2 implements View.OnClickListener {
    final /* synthetic */ FeedbackRechargeIssuesActivity this$0;

    FeedbackRechargeIssuesActivity$initData$2(FeedbackRechargeIssuesActivity feedbackRechargeIssuesActivity) {
        this.this$0 = feedbackRechargeIssuesActivity;
    }

    public final void onClick(View view) {
        if (this.this$0.type != 1) {
            FeedbackActionActivity.startActivity(this.this$0.getMContext(), "cash", AppUtil.getString(R.string.feedback_cash_title));
            return;
        }
        final CustomAlertDialog customAlertDialog = new CustomAlertDialog(this.this$0);
        customAlertDialog.bottomLayoutGone();
        View inflate = LayoutInflater.from(this.this$0).inflate(R.layout.dialog_recharge_feedback, (ViewGroup) null);
        customAlertDialog.setContentView(inflate);
        ((ImageView) inflate.findViewById(R.id.iv_cancel)).setOnClickListener(new View.OnClickListener() {
            /* class com.one.tomato.mvp.p080ui.feedback.view.FeedbackRechargeIssuesActivity$initData$2.View$OnClickListenerC24521 */

            public final void onClick(View view) {
                customAlertDialog.dismiss();
            }
        });
        ((ConstraintLayout) inflate.findViewById(R.id.cl_recharge)).setOnClickListener(new View.OnClickListener(this) {
            /* class com.one.tomato.mvp.p080ui.feedback.view.FeedbackRechargeIssuesActivity$initData$2.View$OnClickListenerC24532 */
            final /* synthetic */ FeedbackRechargeIssuesActivity$initData$2 this$0;

            {
                this.this$0 = r1;
            }

            public final void onClick(View view) {
                customAlertDialog.dismiss();
                FeedbackRechargeActivity.Companion.startActivity(this.this$0.this$0);
            }
        });
        ((ConstraintLayout) inflate.findViewById(R.id.cl_other)).setOnClickListener(new View.OnClickListener(this) {
            /* class com.one.tomato.mvp.p080ui.feedback.view.FeedbackRechargeIssuesActivity$initData$2.View$OnClickListenerC24543 */
            final /* synthetic */ FeedbackRechargeIssuesActivity$initData$2 this$0;

            {
                this.this$0 = r1;
            }

            public final void onClick(View view) {
                customAlertDialog.dismiss();
                FeedbackActionActivity.startActivity(this.this$0.this$0.getMContext(), "recharge", AppUtil.getString(R.string.feedback_type_recharge));
            }
        });
    }
}
