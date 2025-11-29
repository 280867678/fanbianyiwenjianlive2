package com.one.tomato.mvp.base.view;

import android.view.View;
import com.one.tomato.dialog.CustomAlertDialog;
import com.one.tomato.utils.AppUtil;

/* access modifiers changed from: package-private */
/* compiled from: MvpBaseActivity.kt */
public final class MvpBaseActivity$showMissingPermissionDialog$1 implements View.OnClickListener {
    final /* synthetic */ CustomAlertDialog $customDialog;

    MvpBaseActivity$showMissingPermissionDialog$1(CustomAlertDialog customAlertDialog) {
        this.$customDialog = customAlertDialog;
    }

    public final void onClick(View view) {
        this.$customDialog.dismiss();
        AppUtil.startAppSetting();
    }
}
