package com.one.tomato.mvp.p080ui.vip.p081ui;

import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.utils.UserInfoManager;

/* renamed from: com.one.tomato.mvp.ui.vip.ui.VipActivity$requestRechargeByPurse$1 */
/* compiled from: VipActivity.kt */
public final class VipActivity$requestRechargeByPurse$1 extends ApiDisposableObserver<Object> {
    final /* synthetic */ VipActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    VipActivity$requestRechargeByPurse$1(VipActivity vipActivity) {
        this.this$0 = vipActivity;
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResult(Object obj) {
        UserInfoManager.requestUserInfo(false);
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        this.this$0.hideWaitingDialog();
    }
}
