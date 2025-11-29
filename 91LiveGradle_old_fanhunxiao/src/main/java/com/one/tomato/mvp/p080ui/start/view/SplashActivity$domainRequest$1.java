package com.one.tomato.mvp.p080ui.start.view;

import com.one.tomato.utils.LogUtil;

/* renamed from: com.one.tomato.mvp.ui.start.view.SplashActivity$domainRequest$1 */
/* compiled from: SplashActivity.kt */
final class SplashActivity$domainRequest$1 implements Runnable {
    final /* synthetic */ int $status;
    final /* synthetic */ SplashActivity this$0;

    SplashActivity$domainRequest$1(SplashActivity splashActivity, int i) {
        this.this$0 = splashActivity;
        this.$status = i;
    }

    public final void run() {
        int i = this.$status;
        if (2 == i) {
            LogUtil.m2060i("Splash启动页：第一步获取域名成功");
            this.this$0.domainSuccess = true;
            this.this$0.getUserInfo();
        } else if (3 == i) {
            LogUtil.m2060i("Splash启动页：第一步获取域名失败");
            this.this$0.domainSuccess = false;
            this.this$0.showInitFailDialog();
        }
    }
}
