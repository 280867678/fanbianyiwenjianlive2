package com.slzhibo.library.ui.activity.mylive;

import android.view.View;
import com.slzhibo.library.ui.view.widget.pickView.interfaces.OnTimeSelectListener;
import java.util.Date;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$AwardHistoryActivity$c_-yhORywpWh1RperilqLAT0FjQ implements OnTimeSelectListener {
    private final /* synthetic */ AwardHistoryActivity f$0;

    public /* synthetic */ -$$Lambda$AwardHistoryActivity$c_-yhORywpWh1RperilqLAT0FjQ(AwardHistoryActivity awardHistoryActivity) {
        this.f$0 = awardHistoryActivity;
    }

    public final void onTimeSelect(Date date, View view) {
        this.f$0.lambda$initTimePickerView$4$AwardHistoryActivity(date, view);
    }
}
