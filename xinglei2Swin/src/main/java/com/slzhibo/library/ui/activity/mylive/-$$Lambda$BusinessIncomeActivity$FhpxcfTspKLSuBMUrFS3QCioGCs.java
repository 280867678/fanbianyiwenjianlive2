package com.slzhibo.library.ui.activity.mylive;

import android.view.View;
import com.slzhibo.library.ui.view.widget.pickView.interfaces.OnTimeSelectListener;
import java.util.Date;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$BusinessIncomeActivity$FhpxcfTspKLSuBMUrFS3QCioGCs implements OnTimeSelectListener {
    private final /* synthetic */ BusinessIncomeActivity f$0;

    public /* synthetic */ -$$Lambda$BusinessIncomeActivity$FhpxcfTspKLSuBMUrFS3QCioGCs(BusinessIncomeActivity businessIncomeActivity) {
        this.f$0 = businessIncomeActivity;
    }

    public final void onTimeSelect(Date date, View view) {
        this.f$0.lambda$initEndDatePickerView$3$BusinessIncomeActivity(date, view);
    }
}
