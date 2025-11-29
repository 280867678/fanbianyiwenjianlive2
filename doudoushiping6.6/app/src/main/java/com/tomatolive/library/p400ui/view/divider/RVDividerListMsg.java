package com.tomatolive.library.p400ui.view.divider;

import android.content.Context;
import android.support.annotation.AbstractC0239m;
import android.support.p019v4.content.ContextCompat;
import com.tomatolive.library.p400ui.view.divider.decoration.Y_Divider;
import com.tomatolive.library.p400ui.view.divider.decoration.Y_DividerBuilder;
import com.tomatolive.library.p400ui.view.divider.decoration.Y_DividerItemDecoration;

/* renamed from: com.tomatolive.library.ui.view.divider.RVDividerListMsg */
/* loaded from: classes5.dex */
public class RVDividerListMsg extends Y_DividerItemDecoration {
    private int colorRes;
    private Context context;

    public RVDividerListMsg(Context context, @AbstractC0239m int i) {
        super(context);
        this.context = context;
        this.colorRes = i;
    }

    @Override // com.tomatolive.library.p400ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        return new Y_DividerBuilder().setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 6.0f, 0.0f, 0.0f).create();
    }
}
