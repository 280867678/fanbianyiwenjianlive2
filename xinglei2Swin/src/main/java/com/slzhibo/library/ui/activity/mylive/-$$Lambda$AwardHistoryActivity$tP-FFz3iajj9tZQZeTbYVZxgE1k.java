package com.slzhibo.library.ui.activity.mylive;

import android.view.View;
import com.slzhibo.library.ui.view.widget.pickView.interfaces.OnOptionsSelectListener;
import java.util.ArrayList;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$AwardHistoryActivity$tP-FFz3iajj9tZQZeTbYVZxgE1k implements OnOptionsSelectListener {
    private final /* synthetic */ AwardHistoryActivity f$0;
    private final /* synthetic */ ArrayList f$1;

    public /* synthetic */ -$$Lambda$AwardHistoryActivity$tP-FFz3iajj9tZQZeTbYVZxgE1k(AwardHistoryActivity awardHistoryActivity, ArrayList arrayList) {
        this.f$0 = awardHistoryActivity;
        this.f$1 = arrayList;
    }

    public final void onOptionsSelect(int i, int i2, int i3, View view) {
        this.f$0.lambda$initOptionsPickerView$5$AwardHistoryActivity(this.f$1, i, i2, i3, view);
    }
}
