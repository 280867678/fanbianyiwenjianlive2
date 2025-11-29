package com.one.tomato.mvp.p080ui.feedback.view;

import android.view.View;
import com.one.tomato.dialog.CustomAlertDialog;

/* renamed from: com.one.tomato.mvp.ui.feedback.view.FeedbackOrderActivity$showCheckedDialog$1 */
/* compiled from: FeedbackOrderActivity.kt */
final class FeedbackOrderActivity$showCheckedDialog$1 implements View.OnClickListener {
    final /* synthetic */ CustomAlertDialog $dialog;

    FeedbackOrderActivity$showCheckedDialog$1(CustomAlertDialog customAlertDialog) {
        this.$dialog = customAlertDialog;
    }

    public final void onClick(View view) {
        this.$dialog.dismiss();
    }
}
