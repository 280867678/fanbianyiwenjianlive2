package com.slzhibo.library.p018ui.view.headview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.slzhibo.library.R$layout;

/* renamed from: com.slzhibo.library.ui.view.headview.VipFooterView */
/* loaded from: classes2.dex */
public class VipFooterView extends LinearLayout {
    public VipFooterView(Context context) {
        super(context);
        m14461a(context);
    }

    /* renamed from: a */
    public final void m14461a(Context context) {
        LinearLayout.inflate(context, R$layout.fq_layout_footer_view_vip, this);
    }

    public VipFooterView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m14461a(context);
    }
}
