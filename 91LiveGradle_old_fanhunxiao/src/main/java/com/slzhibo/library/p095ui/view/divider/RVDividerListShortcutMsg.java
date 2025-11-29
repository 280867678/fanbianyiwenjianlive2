package com.slzhibo.library.p095ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.p002v4.content.ContextCompat;
import com.slzhibo.library.p095ui.view.divider.decoration.Y_Divider;
import com.slzhibo.library.p095ui.view.divider.decoration.Y_DividerBuilder;
import com.slzhibo.library.p095ui.view.divider.decoration.Y_DividerItemDecoration;

/* renamed from: com.slzhibo.library.ui.view.divider.RVDividerListShortcutMsg */
public class RVDividerListShortcutMsg extends Y_DividerItemDecoration {
    private int colorRes;
    private Context context;
    private float heightDp = 1.0f;

    public RVDividerListShortcutMsg(Context context2, @ColorRes int i) {
        super(context2);
        this.context = context2;
        this.colorRes = i;
    }

    @Override // com.slzhibo.library.p095ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        if (i == 0) {
            Y_DividerBuilder y_DividerBuilder = new Y_DividerBuilder();
            y_DividerBuilder.setBottomSideLine(false, ContextCompat.getColor(this.context, this.colorRes), 0.0f, 0.0f, 0.0f);
            return y_DividerBuilder.create();
        }
        Y_DividerBuilder y_DividerBuilder2 = new Y_DividerBuilder();
        y_DividerBuilder2.setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.heightDp, 0.0f, 0.0f);
        return y_DividerBuilder2.create();
    }
}
