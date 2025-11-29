package com.one.tomato.mvp.p080ui.start.view;

import com.one.tomato.utils.LogUtil;
import com.one.tomato.utils.TimerTaskUtil;

/* renamed from: com.one.tomato.mvp.ui.start.view.SplashActivity$showLoading$timerTask$1 */
/* compiled from: SplashActivity.kt */
public final class SplashActivity$showLoading$timerTask$1 implements TimerTaskUtil.TimeTask {
    final /* synthetic */ SplashActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    SplashActivity$showLoading$timerTask$1(SplashActivity splashActivity) {
        this.this$0 = splashActivity;
    }

    @Override // com.one.tomato.utils.TimerTaskUtil.TimeTask
    public void position(int i) {
        LogUtil.m2060i("Splash启动页：" + i);
    }

    @Override // com.one.tomato.utils.TimerTaskUtil.TimeTask
    public void stop() {
        LogUtil.m2060i("Splash启动页：20S时间初始化超时");
        if (!this.this$0.isDestroyed()) {
            this.this$0.showInitFailDialog();
        }
    }
}
