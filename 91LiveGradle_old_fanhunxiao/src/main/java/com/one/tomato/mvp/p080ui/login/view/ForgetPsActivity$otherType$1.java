package com.one.tomato.mvp.p080ui.login.view;

import android.view.View;
import com.one.tomato.dialog.CustomAlertDialog;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;

/* renamed from: com.one.tomato.mvp.ui.login.view.ForgetPsActivity$otherType$1 */
/* compiled from: ForgetPsActivity.kt */
public final class ForgetPsActivity$otherType$1 implements View.OnClickListener {
    final /* synthetic */ CustomAlertDialog $dialog;

    ForgetPsActivity$otherType$1(CustomAlertDialog customAlertDialog) {
        this.$dialog = customAlertDialog;
    }

    public void onClick(View view) {
        this.$dialog.dismiss();
        AppUtil.startBrowseView(DBUtil.getSystemParam().potatoUrl);
    }
}
