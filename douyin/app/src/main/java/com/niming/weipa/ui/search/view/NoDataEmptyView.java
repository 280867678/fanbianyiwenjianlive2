package com.niming.weipa.ui.search.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class NoDataEmptyView extends RelativeLayout {
    private Context o0;

    public NoDataEmptyView(Context context) {
        this(context, null);
    }

    private void a() {
        LayoutInflater.from(this.o0).inflate(R.layout.view_item_no_data, this);
    }

    public NoDataEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NoDataEmptyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = context;
        a();
    }
}
