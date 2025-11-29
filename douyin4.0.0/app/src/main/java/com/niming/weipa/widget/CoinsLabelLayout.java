package com.niming.weipa.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.wechat.gogogo_0423.R;

/* loaded from: classes2.dex */
public class CoinsLabelLayout extends FrameLayout {

    /* renamed from: a */
    private TextView f32756a;

    public CoinsLabelLayout(Context context) {
        this(context, null);
    }

    public CoinsLabelLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CoinsLabelLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m6363a(context);
    }

    /* renamed from: a */
    private void m6363a(Context context) {
        this.f32756a = (TextView) LayoutInflater.from(context).inflate(R.layout.layout_coins_label, this).findViewById(R.id.tvCoinContent);
    }

    public void setContent(String str) {
        this.f32756a.setText(str);
    }
}
