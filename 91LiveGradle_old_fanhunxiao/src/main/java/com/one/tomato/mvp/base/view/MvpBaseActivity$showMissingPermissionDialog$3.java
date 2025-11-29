package com.one.tomato.mvp.base.view;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* compiled from: MvpBaseActivity.kt */
public final class MvpBaseActivity$showMissingPermissionDialog$3 implements DialogInterface.OnKeyListener {
    final /* synthetic */ boolean $isFinish;
    final /* synthetic */ MvpBaseActivity this$0;

    MvpBaseActivity$showMissingPermissionDialog$3(MvpBaseActivity mvpBaseActivity, boolean z) {
        this.this$0 = mvpBaseActivity;
        this.$isFinish = z;
    }

    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (!this.$isFinish) {
            return false;
        }
        this.this$0.finish();
        return false;
    }
}
