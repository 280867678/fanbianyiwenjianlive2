package com.one.tomato.p083ui.income;

import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.BalanceBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.ui.income.IncomeActivity$getIncomeAccountBalance$2 */
/* compiled from: IncomeActivity.kt */
public final class IncomeActivity$getIncomeAccountBalance$2 extends ApiDisposableObserver<BalanceBean> {
    final /* synthetic */ IncomeActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    IncomeActivity$getIncomeAccountBalance$2(IncomeActivity incomeActivity) {
        this.this$0 = incomeActivity;
    }

    public void onResult(BalanceBean balanceBean) {
        Intrinsics.checkParameterIsNotNull(balanceBean, "balanceBean");
        this.this$0.hideWaitingDialog();
        this.this$0.setEmptyViewState(false);
        this.this$0.updateViews(balanceBean);
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        Intrinsics.checkParameterIsNotNull(responseThrowable, "e");
        this.this$0.hideWaitingDialog();
        this.this$0.setEmptyViewState(true);
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R$id.tv_income_submit);
        if (textView != null) {
            textView.setEnabled(false);
            TextView textView2 = (TextView) this.this$0._$_findCachedViewById(R$id.tv_income_safe_center);
            if (textView2 != null) {
                textView2.setEnabled(false);
            } else {
                Intrinsics.throwNpe();
                throw null;
            }
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }
}
