package com.slzhibo.library.p018ui.view.emptyview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;

/* renamed from: com.slzhibo.library.ui.view.emptyview.HJProductListEmptyView */
/* loaded from: classes2.dex */
public class HJProductListEmptyView extends LinearLayout {

    /* renamed from: b */
    public View f7747b;

    /* renamed from: c */
    public boolean f7748c;

    public HJProductListEmptyView(Context context) {
        this(context, true);
    }

    /* renamed from: a */
    public final void m14619a() {
        LinearLayout.inflate(getContext(), R$layout.fq_layout_empty_view_hj_product, this);
        this.f7747b = findViewById(R$id.tv_add_product);
        this.f7747b.setVisibility(this.f7748c ? 0 : 8);
    }

    public void setAddProductClickListener(View.OnClickListener onClickListener) {
        this.f7747b.setOnClickListener(onClickListener);
    }

    public HJProductListEmptyView(Context context, boolean z) {
        this(context, null, z);
    }

    public HJProductListEmptyView(Context context, AttributeSet attributeSet, boolean z) {
        this(context, attributeSet, 0, z);
    }

    public HJProductListEmptyView(Context context, AttributeSet attributeSet, int i, boolean z) {
        super(context, attributeSet, i);
        this.f7748c = z;
        m14619a();
    }
}
