package com.one.tomato.mvp.p080ui.start.view;

import com.one.tomato.entity.event.LoginLiveEvent;
import com.one.tomato.utils.LogUtil;
import p114io.reactivex.functions.Consumer;

/* renamed from: com.one.tomato.mvp.ui.start.view.SplashActivity$registerLoginLiveRxBus$1 */
/* compiled from: SplashActivity.kt */
public final class SplashActivity$registerLoginLiveRxBus$1 implements Consumer<LoginLiveEvent> {
    final /* synthetic */ SplashActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    SplashActivity$registerLoginLiveRxBus$1(SplashActivity splashActivity) {
        this.this$0 = splashActivity;
    }

    public void accept(LoginLiveEvent loginLiveEvent) {
        Integer valueOf = loginLiveEvent != null ? Integer.valueOf(loginLiveEvent.loginType) : null;
        if (valueOf != null && valueOf.intValue() == 1) {
            LogUtil.m2060i("Splash启动页：第四步登录直播成功");
            this.this$0.liveSDKSuccess = true;
            this.this$0.startActivity();
        } else if (valueOf != null && valueOf.intValue() == 2) {
            LogUtil.m2060i("Splash启动页：第四步登录直播失败");
            this.this$0.liveSDKSuccess = false;
        }
    }
}
