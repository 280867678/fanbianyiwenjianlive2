package com.one.tomato.p083ui.income;

import android.support.constraint.ConstraintLayout;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.IncomeCenterAccount;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.utils.FormatUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.ui.income.IncomeCenterActivity$requestAccountAll$2 */
/* compiled from: IncomeCenterActivity.kt */
public final class IncomeCenterActivity$requestAccountAll$2 extends ApiDisposableObserver<IncomeCenterAccount> {
    final /* synthetic */ IncomeCenterActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    IncomeCenterActivity$requestAccountAll$2(IncomeCenterActivity incomeCenterActivity) {
        this.this$0 = incomeCenterActivity;
    }

    public void onResult(IncomeCenterAccount incomeCenterAccount) {
        Intrinsics.checkParameterIsNotNull(incomeCenterAccount, "bean");
        this.this$0.hideWaitingDialog();
        double d = incomeCenterAccount.walletBalance + 0.0d;
        ((TextView) this.this$0._$_findCachedViewById(R$id.tv_account_purse)).setText(FormatUtil.formatTomato2RMB(incomeCenterAccount.walletBalance));
        if (incomeCenterAccount.anchorType) {
            ConstraintLayout constraintLayout = (ConstraintLayout) this.this$0._$_findCachedViewById(R$id.cl_live);
            Intrinsics.checkExpressionValueIsNotNull(constraintLayout, "cl_live");
            constraintLayout.setVisibility(0);
            d += incomeCenterAccount.anchorBalance;
            ((TextView) this.this$0._$_findCachedViewById(R$id.tv_account_live)).setText(FormatUtil.formatTomato2RMB(incomeCenterAccount.anchorBalance));
        }
        double d2 = d + incomeCenterAccount.vipAgentBalance;
        ((TextView) this.this$0._$_findCachedViewById(R$id.tv_account_spread)).setText(FormatUtil.formatTomato2RMB(incomeCenterAccount.vipAgentBalance));
        ((TextView) this.this$0._$_findCachedViewById(R$id.tv_account_all)).setText(FormatUtil.formatTomato2RMB(d2));
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        Intrinsics.checkParameterIsNotNull(responseThrowable, "e");
        this.this$0.hideWaitingDialog();
    }
}
