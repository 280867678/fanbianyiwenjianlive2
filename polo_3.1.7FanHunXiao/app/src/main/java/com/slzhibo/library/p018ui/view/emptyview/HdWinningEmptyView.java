package com.slzhibo.library.p018ui.view.emptyview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.slzhibo.library.R$layout;

/* renamed from: com.slzhibo.library.ui.view.emptyview.HdWinningEmptyView */
/* loaded from: classes2.dex */
public class HdWinningEmptyView extends LinearLayout {
    public HdWinningEmptyView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m14618a() {
        LinearLayout.inflate(getContext(), R$layout.fq_layout_hd_winning_empty_view, this);
    }

    public HdWinningEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HdWinningEmptyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m14618a();
    }
}
