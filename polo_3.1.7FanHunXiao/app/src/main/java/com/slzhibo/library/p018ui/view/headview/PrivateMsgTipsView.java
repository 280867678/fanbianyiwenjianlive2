package com.slzhibo.library.p018ui.view.headview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;

/* renamed from: com.slzhibo.library.ui.view.headview.PrivateMsgTipsView */
/* loaded from: classes2.dex */
public class PrivateMsgTipsView extends LinearLayout {

    /* renamed from: b */
    public boolean f7946b;

    public PrivateMsgTipsView(Context context, boolean z) {
        super(context);
        this.f7946b = false;
        this.f7946b = z;
        m14482a(context);
    }

    /* renamed from: a */
    public final void m14482a(Context context) {
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_private_msg_tips, this);
        TextView textView = (TextView) findViewById(R$id.tv_tips);
        if (!this.f7946b) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
    }

    public PrivateMsgTipsView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7946b = false;
        m14482a(context);
    }
}
