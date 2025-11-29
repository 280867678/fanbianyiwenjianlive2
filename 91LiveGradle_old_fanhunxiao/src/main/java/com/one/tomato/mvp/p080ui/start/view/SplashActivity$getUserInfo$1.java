package com.one.tomato.mvp.p080ui.start.view;

import com.one.tomato.mvp.p080ui.start.impl.ISplashInit;
import com.one.tomato.utils.LogUtil;

/* renamed from: com.one.tomato.mvp.ui.start.view.SplashActivity$getUserInfo$1 */
/* compiled from: SplashActivity.kt */
public final class SplashActivity$getUserInfo$1 implements ISplashInit {
    final /* synthetic */ SplashActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    SplashActivity$getUserInfo$1(SplashActivity splashActivity) {
        this.this$0 = splashActivity;
    }

    @Override // com.one.tomato.mvp.p080ui.start.impl.ISplashInit
    public void isInitSuccess() {
        LogUtil.m2060i("Splash启动页：第二步获取getUserInfo接口成功");
        this.this$0.getUserInfoSuccess = true;
    }

    @Override // com.one.tomato.mvp.p080ui.start.impl.ISplashInit
    public void isInitFail() {
        LogUtil.m2060i("Splash启动页：第二步获取getUserInfo接口失败");
        this.this$0.getUserInfoSuccess = false;
        this.this$0.showInitFailDialog();
    }
}
