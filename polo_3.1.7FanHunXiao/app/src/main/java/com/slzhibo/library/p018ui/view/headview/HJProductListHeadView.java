package com.slzhibo.library.p018ui.view.headview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;

/* renamed from: com.slzhibo.library.ui.view.headview.HJProductListHeadView */
/* loaded from: classes2.dex */
public class HJProductListHeadView extends LinearLayout {

    /* renamed from: b */
    public TextView f7825b;

    public HJProductListHeadView(Context context) {
        super(context);
        m14548a(context);
    }

    /* renamed from: a */
    public final void m14548a(Context context) {
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_hj_product_list, this);
        this.f7825b = (TextView) findViewById(R$id.tv_publication_num);
    }

    public HJProductListHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m14548a(context);
    }

    /* renamed from: a */
    public void m14549a(int i) {
        this.f7825b.setText(getContext().getString(R$string.fq_hj_anchor_publication, String.valueOf(i)));
    }
}
