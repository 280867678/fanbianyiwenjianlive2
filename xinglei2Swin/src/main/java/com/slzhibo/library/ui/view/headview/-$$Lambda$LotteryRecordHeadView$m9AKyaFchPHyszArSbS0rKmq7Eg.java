package com.slzhibo.library.ui.view.headview;

import android.view.View;
import com.slzhibo.library.ui.view.widget.pickView.interfaces.OnTimeSelectListener;
import java.util.Date;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$LotteryRecordHeadView$m9AKyaFchPHyszArSbS0rKmq7Eg implements OnTimeSelectListener {
    private final /* synthetic */ LotteryRecordHeadView f$0;

    public /* synthetic */ -$$Lambda$LotteryRecordHeadView$m9AKyaFchPHyszArSbS0rKmq7Eg(LotteryRecordHeadView lotteryRecordHeadView) {
        this.f$0 = lotteryRecordHeadView;
    }

    public final void onTimeSelect(Date date, View view) {
        this.f$0.lambda$initTimePickerView$0$LotteryRecordHeadView(date, view);
    }
}
