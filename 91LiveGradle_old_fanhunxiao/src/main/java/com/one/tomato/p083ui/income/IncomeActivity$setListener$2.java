package com.one.tomato.p083ui.income;

import android.view.View;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.ui.income.IncomeActivity$setListener$2 */
/* compiled from: IncomeActivity.kt */
public final class IncomeActivity$setListener$2 implements View.OnClickListener {
    final /* synthetic */ IncomeActivity this$0;

    IncomeActivity$setListener$2(IncomeActivity incomeActivity) {
        this.this$0 = incomeActivity;
    }

    public final void onClick(View view) {
        if (this.this$0.balanceBean != null) {
            if (this.this$0.accountType == 4) {
                InspectRecordActivity.Companion.startActivity(this.this$0);
                return;
            }
            IncomeActivity incomeActivity = this.this$0;
            IncomeAndCashActivity.startActivity(incomeActivity, incomeActivity.accountType);
        }
    }
}
