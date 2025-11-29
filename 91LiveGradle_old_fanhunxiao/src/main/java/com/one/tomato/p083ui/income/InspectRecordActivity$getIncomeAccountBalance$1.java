package com.one.tomato.p083ui.income;

import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.RechargeAccount;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.utils.FormatUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.ui.income.InspectRecordActivity$getIncomeAccountBalance$1 */
/* compiled from: InspectRecordActivity.kt */
public final class InspectRecordActivity$getIncomeAccountBalance$1 extends ApiDisposableObserver<RechargeAccount> {
    final /* synthetic */ InspectRecordActivity this$0;

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        Intrinsics.checkParameterIsNotNull(responseThrowable, "e");
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    InspectRecordActivity$getIncomeAccountBalance$1(InspectRecordActivity inspectRecordActivity) {
        this.this$0 = inspectRecordActivity;
    }

    public void onResult(RechargeAccount rechargeAccount) {
        Intrinsics.checkParameterIsNotNull(rechargeAccount, "bean");
        ((TextView) this.this$0._$_findCachedViewById(R$id.tv_account_avail)).setText(FormatUtil.formatTomato2RMB(rechargeAccount.withdrawPassBalance));
        ((TextView) this.this$0._$_findCachedViewById(R$id.tv_account_un_avail)).setText(FormatUtil.formatTomato2RMB(rechargeAccount.withdrawNotPassBalance));
    }
}
