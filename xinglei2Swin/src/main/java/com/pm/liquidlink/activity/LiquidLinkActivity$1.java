package com.pm.liquidlink.activity;

import com.pm.liquidlink.listener.AppWakeUpAdapter;
import com.pm.liquidlink.model.AppData;

class LiquidLinkActivity$1 extends AppWakeUpAdapter {
    final /* synthetic */ LiquidLinkActivity this$0;

    LiquidLinkActivity$1(LiquidLinkActivity liquidLinkActivity) {
        this.this$0 = liquidLinkActivity;
    }

    public void onWakeUp(AppData appData) {
        this.this$0.wakeup(appData);
    }
}
