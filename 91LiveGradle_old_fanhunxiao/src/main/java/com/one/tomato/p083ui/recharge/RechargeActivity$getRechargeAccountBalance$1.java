package com.one.tomato.p083ui.recharge;

import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.RechargeAccount;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.utils.FormatUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.ui.recharge.RechargeActivity$getRechargeAccountBalance$1 */
/* compiled from: RechargeActivity.kt */
public final class RechargeActivity$getRechargeAccountBalance$1 extends ApiDisposableObserver<RechargeAccount> {
    final /* synthetic */ RechargeActivity this$0;

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        Intrinsics.checkParameterIsNotNull(responseThrowable, "e");
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    RechargeActivity$getRechargeAccountBalance$1(RechargeActivity rechargeActivity) {
        this.this$0 = rechargeActivity;
    }

    public void onResult(RechargeAccount rechargeAccount) {
        Intrinsics.checkParameterIsNotNull(rechargeAccount, "bean");
        ((TextView) this.this$0._$_findCachedViewById(R$id.tv_balance)).setText(FormatUtil.formatTomato2RMB(String.valueOf(rechargeAccount.balance)));
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R$id.tv_balance_018);
        if (textView != null) {
            textView.setText(FormatUtil.formatTomato2RMB(String.valueOf(rechargeAccount.balance)));
        }
        ((TextView) this.this$0._$_findCachedViewById(R$id.tv_avail_balance)).setText(FormatUtil.formatTomato2RMB(String.valueOf(rechargeAccount.withdrawPassBalance)));
    }
}
