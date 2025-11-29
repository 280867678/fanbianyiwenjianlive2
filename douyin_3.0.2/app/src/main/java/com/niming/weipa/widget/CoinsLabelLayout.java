package com.niming.weipa.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.lili.dwalulu.R;

/* loaded from: classes2.dex */
public class CoinsLabelLayout extends FrameLayout {

    /* renamed from: a */
    private TextView f29239a;

    public CoinsLabelLayout(Context context) {
        this(context, null);
    }

    public CoinsLabelLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CoinsLabelLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m6314a(context);
    }

    /* renamed from: a */
    private void m6314a(Context context) {
        this.f29239a = (TextView) LayoutInflater.from(context).inflate(R.layout.layout_coins_label, this).findViewById(R.id.tvCoinContent);
    }

    public void setContent(String str) {
        this.f29239a.setText(str);
    }
}
