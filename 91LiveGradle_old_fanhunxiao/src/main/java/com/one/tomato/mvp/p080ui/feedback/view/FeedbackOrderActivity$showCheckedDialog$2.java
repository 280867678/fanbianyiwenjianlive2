package com.one.tomato.mvp.p080ui.feedback.view;

import android.view.View;
import com.one.tomato.dialog.CustomAlertDialog;
import com.one.tomato.entity.p079db.SystemParam;
import com.one.tomato.utils.AppUtil;

/* renamed from: com.one.tomato.mvp.ui.feedback.view.FeedbackOrderActivity$showCheckedDialog$2 */
/* compiled from: FeedbackOrderActivity.kt */
final class FeedbackOrderActivity$showCheckedDialog$2 implements View.OnClickListener {
    final /* synthetic */ CustomAlertDialog $dialog;
    final /* synthetic */ FeedbackOrderActivity this$0;

    FeedbackOrderActivity$showCheckedDialog$2(FeedbackOrderActivity feedbackOrderActivity, CustomAlertDialog customAlertDialog) {
        this.this$0 = feedbackOrderActivity;
        this.$dialog = customAlertDialog;
    }

    public final void onClick(View view) {
        this.$dialog.dismiss();
        SystemParam access$getSystemParam$p = FeedbackOrderActivity.access$getSystemParam$p(this.this$0);
        AppUtil.startBrowseView(access$getSystemParam$p != null ? access$getSystemParam$p.potatoUrl : null);
    }
}
