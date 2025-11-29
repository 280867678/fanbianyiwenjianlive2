package com.niming.weipa.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class CoinsLabelLayout extends FrameLayout {
    private TextView o0;

    public CoinsLabelLayout(Context context) {
        this(context, null);
    }

    private void a(Context context) {
        this.o0 = (TextView) LayoutInflater.from(context).inflate(R.layout.layout_coins_label, this).findViewById(R.id.tvCoinContent);
    }

    public void setContent(String str) {
        this.o0.setText(str);
    }

    public CoinsLabelLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CoinsLabelLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }
}
