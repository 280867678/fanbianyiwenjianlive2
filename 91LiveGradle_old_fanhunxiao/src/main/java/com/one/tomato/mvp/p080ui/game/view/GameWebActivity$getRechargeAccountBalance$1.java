package com.one.tomato.mvp.p080ui.game.view;

import com.one.tomato.entity.RechargeAccount;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.game.view.GameWebActivity$getRechargeAccountBalance$1 */
/* compiled from: GameWebActivity.kt */
public final class GameWebActivity$getRechargeAccountBalance$1 extends ApiDisposableObserver<RechargeAccount> {
    final /* synthetic */ GameWebActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    GameWebActivity$getRechargeAccountBalance$1(GameWebActivity gameWebActivity) {
        this.this$0 = gameWebActivity;
    }

    public void onResult(RechargeAccount rechargeAccount) {
        Intrinsics.checkParameterIsNotNull(rechargeAccount, "bean");
        this.this$0.hideWaitingDialog();
        GameWebActivity.access$setRechargeAccount$p(this.this$0, rechargeAccount);
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        Intrinsics.checkParameterIsNotNull(responseThrowable, "e");
        this.this$0.hideWaitingDialog();
    }
}
