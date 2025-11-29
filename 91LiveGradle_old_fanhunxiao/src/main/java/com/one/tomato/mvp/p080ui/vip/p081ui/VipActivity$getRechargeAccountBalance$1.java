package com.one.tomato.mvp.p080ui.vip.p081ui;

import com.one.tomato.entity.RechargeAccount;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.vip.ui.VipActivity$getRechargeAccountBalance$1 */
/* compiled from: VipActivity.kt */
public final class VipActivity$getRechargeAccountBalance$1 extends ApiDisposableObserver<RechargeAccount> {
    final /* synthetic */ VipActivity this$0;

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        Intrinsics.checkParameterIsNotNull(responseThrowable, "e");
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    VipActivity$getRechargeAccountBalance$1(VipActivity vipActivity) {
        this.this$0 = vipActivity;
    }

    public void onResult(RechargeAccount rechargeAccount) {
        Intrinsics.checkParameterIsNotNull(rechargeAccount, "bean");
        this.this$0.rechargeAccount = rechargeAccount;
    }
}
