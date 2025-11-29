package com.slzhibo.library.p115ui.view.emptyview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.slzhibo.library.C6128R;

/* renamed from: com.slzhibo.library.ui.view.emptyview.HomeHotEmptyView */
/* loaded from: classes11.dex */
public class HomeHotEmptyView extends RelativeLayout {
    public HomeHotEmptyView(Context context) {
        this(context, null);
    }

    public HomeHotEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HomeHotEmptyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    private void initView() {
        RelativeLayout.inflate(getContext(), C6128R.C6135layout.fq_layout_empty_view_warp, this);
    }
}
