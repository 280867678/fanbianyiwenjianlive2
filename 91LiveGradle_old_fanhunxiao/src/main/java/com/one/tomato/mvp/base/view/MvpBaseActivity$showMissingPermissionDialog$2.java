package com.one.tomato.mvp.base.view;

import android.view.View;
import com.one.tomato.dialog.CustomAlertDialog;

/* access modifiers changed from: package-private */
/* compiled from: MvpBaseActivity.kt */
public final class MvpBaseActivity$showMissingPermissionDialog$2 implements View.OnClickListener {
    final /* synthetic */ CustomAlertDialog $customDialog;
    final /* synthetic */ boolean $isFinish;
    final /* synthetic */ MvpBaseActivity this$0;

    MvpBaseActivity$showMissingPermissionDialog$2(MvpBaseActivity mvpBaseActivity, CustomAlertDialog customAlertDialog, boolean z) {
        this.this$0 = mvpBaseActivity;
        this.$customDialog = customAlertDialog;
        this.$isFinish = z;
    }

    public final void onClick(View view) {
        this.$customDialog.dismiss();
        if (this.$isFinish) {
            this.this$0.finish();
        }
    }
}
