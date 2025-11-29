package com.one.tomato.mvp.base.view;

import android.view.View;

/* access modifiers changed from: package-private */
/* compiled from: MvpBaseActivity.kt */
public final class MvpBaseActivity$initTitleBar$1 implements View.OnClickListener {
    final /* synthetic */ MvpBaseActivity this$0;

    MvpBaseActivity$initTitleBar$1(MvpBaseActivity mvpBaseActivity) {
        this.this$0 = mvpBaseActivity;
    }

    public final void onClick(View view) {
        this.this$0.onBackPressed();
    }
}
