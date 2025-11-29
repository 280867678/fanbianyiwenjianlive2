package com.one.tomato.dialog;

import com.one.tomato.dialog.RechargeExGameDialog;
import com.one.tomato.entity.RechargeExGame;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RechargeExGameDialog.kt */
public final class RechargeExGameDialog$exChange$1 extends ApiDisposableObserver<Object> {
    final /* synthetic */ String $inputStr;
    final /* synthetic */ RechargeExGameDialog this$0;

    RechargeExGameDialog$exChange$1(RechargeExGameDialog rechargeExGameDialog, String str) {
        this.this$0 = rechargeExGameDialog;
        this.$inputStr = str;
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResult(Object obj) {
        this.this$0.dismiss();
        RechargeExGameDialog.RechargeExGameListener access$getRechargeExGameListener$p = RechargeExGameDialog.access$getRechargeExGameListener$p(this.this$0);
        RechargeExGame access$getMRechargeExGame$p = RechargeExGameDialog.access$getMRechargeExGame$p(this.this$0);
        if (access$getMRechargeExGame$p != null) {
            access$getRechargeExGameListener$p.rechargeExGameSuccess(access$getMRechargeExGame$p, RechargeExGameDialog.access$getMExType$p(this.this$0), this.$inputStr);
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        Intrinsics.checkParameterIsNotNull(responseThrowable, "e");
        this.this$0.dismiss();
        RechargeExGameDialog.access$getRechargeExGameListener$p(this.this$0).rechargeExGameFail();
    }
}
