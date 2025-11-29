package com.one.tomato.mvp.base.view;

import com.one.tomato.entity.event.LoginInfoEvent;
import com.one.tomato.utils.DataUploadUtil;
import p114io.reactivex.functions.Consumer;

/* compiled from: MvpBaseActivity.kt */
public final class MvpBaseActivity$registerLoginRxBus$1 implements Consumer<LoginInfoEvent> {
    final /* synthetic */ MvpBaseActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    MvpBaseActivity$registerLoginRxBus$1(MvpBaseActivity mvpBaseActivity) {
        this.this$0 = mvpBaseActivity;
    }

    public void accept(LoginInfoEvent loginInfoEvent) {
        Integer valueOf = loginInfoEvent != null ? Integer.valueOf(loginInfoEvent.loginType) : null;
        if (valueOf != null && valueOf.intValue() == 1) {
            this.this$0.onLoginSuccess();
            DataUploadUtil.activateApp();
        } else if (valueOf != null && valueOf.intValue() == 2) {
            this.this$0.onLoginFail();
        } else if (valueOf != null && valueOf.intValue() == 3) {
            this.this$0.onLoginOutSuccess();
        } else if (valueOf != null && valueOf.intValue() == 4) {
            this.this$0.onLoginOutFail();
        } else if (valueOf != null && valueOf.intValue() == 5) {
            this.this$0.onLoginCancel();
        }
    }
}
