package com.one.tomato.mvp.p080ui.main;

import android.view.View;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.main.MainTabActivity$addListener$3 */
/* compiled from: MainTabActivity.kt */
public final class MainTabActivity$addListener$3 implements View.OnClickListener {
    final /* synthetic */ MainTabActivity this$0;

    MainTabActivity$addListener$3(MainTabActivity mainTabActivity) {
        this.this$0 = mainTabActivity;
    }

    public final void onClick(View view) {
        this.this$0.selectTab(MainTabActivity.Companion.getTAB_ITEM_RECHARGE());
    }
}
