package com.one.tomato.mvp.p080ui.main;

import android.view.View;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.main.MainTabActivity$addListener$5 */
/* compiled from: MainTabActivity.kt */
public final class MainTabActivity$addListener$5 implements View.OnClickListener {
    final /* synthetic */ MainTabActivity this$0;

    MainTabActivity$addListener$5(MainTabActivity mainTabActivity) {
        this.this$0 = mainTabActivity;
    }

    public final void onClick(View view) {
        this.this$0.selectTab(MainTabActivity.Companion.getTAB_ITEM_TASK());
    }
}
