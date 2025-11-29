package com.one.tomato.mvp.p080ui.main;

import android.view.View;
import com.one.tomato.entity.event.GameTabCilckEvent;
import com.one.tomato.mvp.base.bus.RxBus;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.main.MainTabActivity$addListener$6 */
/* compiled from: MainTabActivity.kt */
public final class MainTabActivity$addListener$6 implements View.OnClickListener {
    final /* synthetic */ MainTabActivity this$0;

    MainTabActivity$addListener$6(MainTabActivity mainTabActivity) {
        this.this$0 = mainTabActivity;
    }

    public final void onClick(View view) {
        this.this$0.selectTab(MainTabActivity.Companion.getTAB_ITEM_GAME());
        RxBus.getDefault().post(new GameTabCilckEvent());
    }
}
