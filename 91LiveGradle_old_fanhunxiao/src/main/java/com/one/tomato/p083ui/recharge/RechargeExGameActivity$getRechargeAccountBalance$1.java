package com.one.tomato.p083ui.recharge;

import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.adapter.RechargeExGameAdapter;
import com.one.tomato.entity.RechargeAccount;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.utils.FormatUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.ui.recharge.RechargeExGameActivity$getRechargeAccountBalance$1 */
/* compiled from: RechargeExGameActivity.kt */
public final class RechargeExGameActivity$getRechargeAccountBalance$1 extends ApiDisposableObserver<RechargeAccount> {
    final /* synthetic */ RechargeExGameActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    RechargeExGameActivity$getRechargeAccountBalance$1(RechargeExGameActivity rechargeExGameActivity) {
        this.this$0 = rechargeExGameActivity;
    }

    public void onResult(RechargeAccount rechargeAccount) {
        Intrinsics.checkParameterIsNotNull(rechargeAccount, "bean");
        this.this$0.hideWaitingDialog();
        this.this$0.rechargeAccount = rechargeAccount;
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R$id.tv_balance);
        RechargeAccount rechargeAccount2 = this.this$0.rechargeAccount;
        if (rechargeAccount2 != null) {
            textView.setText(FormatUtil.formatTomato2RMB(rechargeAccount2.balance));
            RechargeExGameAdapter access$getAdapter$p = RechargeExGameActivity.access$getAdapter$p(this.this$0);
            if (access$getAdapter$p != null) {
                access$getAdapter$p.setRechargeAccount(this.this$0.rechargeAccount);
                return;
            }
            return;
        }
        Intrinsics.throwNpe();
        throw null;
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        Intrinsics.checkParameterIsNotNull(responseThrowable, "e");
        this.this$0.hideWaitingDialog();
    }
}
