package com.slzhibo.library.p095ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.p002v4.content.ContextCompat;
import com.slzhibo.library.p095ui.view.divider.decoration.Y_Divider;
import com.slzhibo.library.p095ui.view.divider.decoration.Y_DividerBuilder;
import com.slzhibo.library.p095ui.view.divider.decoration.Y_DividerItemDecoration;

/* renamed from: com.slzhibo.library.ui.view.divider.RVDividerNobilityOpenRecord */
public class RVDividerNobilityOpenRecord extends Y_DividerItemDecoration {
    private int colorRes;
    private Context context;
    private float widthDp = 15.0f;

    private float getPaddingWidthDp() {
        return 0.0f;
    }

    public RVDividerNobilityOpenRecord(Context context2, @ColorRes int i) {
        super(context2);
        this.context = context2;
        this.colorRes = i;
    }

    @Override // com.slzhibo.library.p095ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        Y_DividerBuilder y_DividerBuilder = new Y_DividerBuilder();
        y_DividerBuilder.setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, getPaddingWidthDp(), getPaddingWidthDp());
        return y_DividerBuilder.create();
    }
}
