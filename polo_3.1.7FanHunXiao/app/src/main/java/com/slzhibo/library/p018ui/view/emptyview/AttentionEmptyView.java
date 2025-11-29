package com.slzhibo.library.p018ui.view.emptyview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;

/* renamed from: com.slzhibo.library.ui.view.emptyview.AttentionEmptyView */
/* loaded from: classes2.dex */
public class AttentionEmptyView extends LinearLayout {

    /* renamed from: b */
    public TextView f7746b;

    public AttentionEmptyView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m14622a() {
        LinearLayout.inflate(getContext(), R$layout.fq_layout_empty_view_attention, this);
        this.f7746b = (TextView) findViewById(R$id.tv_your_recommend);
    }

    public AttentionEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AttentionEmptyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m14622a();
    }

    /* renamed from: a */
    public void m14621a(boolean z) {
        this.f7746b.setVisibility(z ? 4 : 0);
    }
}
