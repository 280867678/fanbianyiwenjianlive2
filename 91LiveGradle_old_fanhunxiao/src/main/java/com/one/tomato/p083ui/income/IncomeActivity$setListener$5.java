package com.one.tomato.p083ui.income;

import android.view.View;
import com.one.tomato.mvp.p080ui.feedback.view.FeedbackActionActivity;
import com.totfq.liverr.R;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.ui.income.IncomeActivity$setListener$5 */
/* compiled from: IncomeActivity.kt */
public final class IncomeActivity$setListener$5 implements View.OnClickListener {
    final /* synthetic */ IncomeActivity this$0;

    IncomeActivity$setListener$5(IncomeActivity incomeActivity) {
        this.this$0 = incomeActivity;
    }

    public final void onClick(View view) {
        IncomeActivity incomeActivity = this.this$0;
        FeedbackActionActivity.startActivity(incomeActivity, "cash", incomeActivity.getResources().getString(R.string.feedback_cash_title));
    }
}
