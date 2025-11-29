package com.slzhibo.library.p018ui.view.emptyview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.slzhibo.library.R$layout;

/* renamed from: com.slzhibo.library.ui.view.emptyview.HomeHotEmptyView */
/* loaded from: classes2.dex */
public class HomeHotEmptyView extends RelativeLayout {
    public HomeHotEmptyView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m14617a() {
        RelativeLayout.inflate(getContext(), R$layout.fq_layout_empty_view_warp, this);
    }

    public HomeHotEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HomeHotEmptyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m14617a();
    }
}
