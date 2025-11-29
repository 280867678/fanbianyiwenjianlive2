package com.niming.weipa.ui.profile.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.c;
import com.niming.weipa.R;

/* loaded from: classes2.dex */
public class SubItemView extends RelativeLayout {
    private Context o0;
    private ImageView p0;
    private TextView q0;
    private TextView r0;
    private int s0;
    private int t0;
    private int u0;
    private int v0;
    private String w0;
    private int x0;
    private ColorStateList y0;

    public SubItemView(Context context) {
        this(context, null);
    }

    private void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SubItemView);
        this.s0 = obtainStyledAttributes.getResourceId(0, 0);
        this.v0 = obtainStyledAttributes.getInt(3, 0);
        this.w0 = obtainStyledAttributes.getString(4);
        this.x0 = obtainStyledAttributes.getDimensionPixelSize(6, -1);
        this.y0 = obtainStyledAttributes.getColorStateList(5);
        this.t0 = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.u0 = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
    }

    public void setRedNum(int i) {
        this.v0 = i;
        if (i > 0 && i < 10) {
            this.r0.setVisibility(0);
            TextView textView = this.r0;
            textView.setText(i + "");
        } else if (i <= 0) {
            this.r0.setVisibility(8);
        } else {
            this.r0.setVisibility(0);
            this.r0.setText("9+");
        }
    }

    public SubItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SubItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = context;
        a(context, attributeSet);
        a();
    }

    private void a() {
        LayoutInflater.from(this.o0).inflate(com.wechat.zeroone_twenty_five_0125.R.layout.view_sub_item_view, this);
        this.p0 = (ImageView) findViewById(com.wechat.zeroone_twenty_five_0125.R.id.iv_icon);
        this.q0 = (TextView) findViewById(com.wechat.zeroone_twenty_five_0125.R.id.tv_name);
        this.r0 = (TextView) findViewById(com.wechat.zeroone_twenty_five_0125.R.id.rdv_view);
        this.q0.setText(this.w0);
        this.p0.setImageDrawable(c.c(this.o0, this.s0));
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.p0.getLayoutParams();
        int i = this.t0;
        if (i > 0) {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = i;
        }
        int i2 = this.u0;
        if (i2 > 0) {
            ((ViewGroup.MarginLayoutParams) layoutParams).height = i2;
        }
        ColorStateList colorStateList = this.y0;
        if (colorStateList != null) {
            this.q0.setTextColor(colorStateList);
        }
        int i3 = this.x0;
        if (i3 > 0) {
            this.q0.setTextSize(0, i3);
        }
    }
}
