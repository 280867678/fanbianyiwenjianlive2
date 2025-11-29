package com.one.tomato.mvp.p080ui.main;

import com.one.tomato.utils.TimerTaskUtil;

/* renamed from: com.one.tomato.mvp.ui.main.MainTabActivity$onBackPressed$1 */
/* compiled from: MainTabActivity.kt */
public final class MainTabActivity$onBackPressed$1 implements TimerTaskUtil.TimeTask {
    final /* synthetic */ MainTabActivity this$0;

    @Override // com.one.tomato.utils.TimerTaskUtil.TimeTask
    public void position(int i) {
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    MainTabActivity$onBackPressed$1(MainTabActivity mainTabActivity) {
        this.this$0 = mainTabActivity;
    }

    @Override // com.one.tomato.utils.TimerTaskUtil.TimeTask
    public void stop() {
        this.this$0.exitApp = false;
    }
}
