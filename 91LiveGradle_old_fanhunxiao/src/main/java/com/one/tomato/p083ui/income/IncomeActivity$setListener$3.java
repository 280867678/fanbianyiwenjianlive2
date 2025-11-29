package com.one.tomato.p083ui.income;

import android.text.TextUtils;
import android.view.View;
import com.one.tomato.entity.BalanceBean;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.ui.income.IncomeActivity$setListener$3 */
/* compiled from: IncomeActivity.kt */
public final class IncomeActivity$setListener$3 implements View.OnClickListener {
    final /* synthetic */ IncomeActivity this$0;

    IncomeActivity$setListener$3(IncomeActivity incomeActivity) {
        this.this$0 = incomeActivity;
    }

    public final void onClick(View view) {
        BalanceBean balanceBean = this.this$0.balanceBean;
        if (balanceBean == null) {
            return;
        }
        if (!TextUtils.isEmpty(balanceBean.getAlipayAccount()) || !TextUtils.isEmpty(balanceBean.getBankAccount())) {
            IncomeActivity incomeActivity = this.this$0;
            CashActivity.startActivity(incomeActivity, balanceBean, incomeActivity.accountType);
            return;
        }
        VeritifyIdentityActivity.startActivity(this.this$0, 1002);
    }
}
