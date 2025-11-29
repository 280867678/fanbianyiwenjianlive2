package com.niming.weipa.p274ui.search.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import com.lili.dwalulu.R;

/* renamed from: com.niming.weipa.ui.search.view.NoDataEmptyView */
/* loaded from: classes2.dex */
public class NoDataEmptyView extends RelativeLayout {

    /* renamed from: a */
    private Context f28643a;

    public NoDataEmptyView(Context context) {
        this(context, null);
    }

    public NoDataEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NoDataEmptyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28643a = context;
        m6905a();
    }

    /* renamed from: a */
    private void m6905a() {
        LayoutInflater.from(this.f28643a).inflate(R.layout.view_item_no_data, this);
    }
}
