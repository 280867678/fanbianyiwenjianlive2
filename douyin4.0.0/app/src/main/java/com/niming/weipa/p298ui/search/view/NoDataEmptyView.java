package com.niming.weipa.p298ui.search.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.search.view.NoDataEmptyView */
/* loaded from: classes2.dex */
public class NoDataEmptyView extends RelativeLayout {

    /* renamed from: a */
    private Context f32099a;

    public NoDataEmptyView(Context context) {
        this(context, null);
    }

    public NoDataEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NoDataEmptyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f32099a = context;
        m7174a();
    }

    /* renamed from: a */
    private void m7174a() {
        LayoutInflater.from(this.f32099a).inflate(R.layout.view_item_no_data, this);
    }
}
