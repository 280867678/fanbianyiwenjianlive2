package com.slzhibo.library.p018ui.view.headview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;

/* renamed from: com.slzhibo.library.ui.view.headview.OnlineUserHeadView */
/* loaded from: classes2.dex */
public class OnlineUserHeadView extends LinearLayout {

    /* renamed from: b */
    public TextView f7910b;

    public OnlineUserHeadView(Context context) {
        super(context);
        m14490a(context);
    }

    /* renamed from: a */
    public final void m14490a(Context context) {
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_online_user, this);
        this.f7910b = (TextView) findViewById(R$id.tv_guard_number);
    }

    public OnlineUserHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m14490a(context);
    }

    /* renamed from: a */
    public void m14489a(String str) {
        this.f7910b.setText(str);
    }
}
