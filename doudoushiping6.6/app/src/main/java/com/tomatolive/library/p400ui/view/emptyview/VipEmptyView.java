package com.tomatolive.library.p400ui.view.emptyview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.tomatolive.library.C14375R;

/* renamed from: com.tomatolive.library.ui.view.emptyview.VipEmptyView */
/* loaded from: classes5.dex */
public class VipEmptyView extends LinearLayout {
    public VipEmptyView(Context context) {
        this(context, null);
    }

    public VipEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VipEmptyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    private void initView() {
        inflate(getContext(), C14375R.C14379layout.fq_layout_empty_view_vip, this);
    }
}
