package com.one.tomato.mvp.p080ui.game.view;

import com.one.tomato.entity.GameBalance;
import com.one.tomato.entity.RechargeExGame;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.game.view.GameWebActivity$getRechargeExGameBalance$1 */
/* compiled from: GameWebActivity.kt */
public final class GameWebActivity$getRechargeExGameBalance$1 extends ApiDisposableObserver<GameBalance> {
    final /* synthetic */ GameWebActivity this$0;

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        Intrinsics.checkParameterIsNotNull(responseThrowable, "e");
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    GameWebActivity$getRechargeExGameBalance$1(GameWebActivity gameWebActivity) {
        this.this$0 = gameWebActivity;
    }

    public void onResult(GameBalance gameBalance) {
        Intrinsics.checkParameterIsNotNull(gameBalance, "bean");
        RechargeExGame access$getRechargeExGame$p = GameWebActivity.access$getRechargeExGame$p(this.this$0);
        if (access$getRechargeExGame$p != null) {
            access$getRechargeExGame$p.balance = gameBalance.balance;
        }
    }
}
