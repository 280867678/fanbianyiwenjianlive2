package com.one.tomato.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.one.fq.ad.R;
import com.one.tomato.R$styleable;
import com.one.tomato.utils.k;

/* loaded from: classes2.dex */
public class MineCustomItemLayout extends LinearLayout {
    private TextView a;
    private TextView b;
    private TextView c;
    private ImageView d;
    private ImageView e;
    private ImageView f;
    View g;
    View h;
    RelativeLayout i;
    LinearLayout j;
    private DisplayMetrics k;

    public MineCustomItemLayout(Context context) {
        this(context, null);
    }

    public ImageView getRightImg() {
        this.e.setVisibility(0);
        return this.e;
    }

    public View getRightRedPoint() {
        this.h.setVisibility(0);
        return this.h;
    }

    public ImageView getRightSubImg() {
        return this.e;
    }

    public TextView getRightSubText() {
        return this.c;
    }

    public void setHeight(int i) {
        this.j.setLayoutParams(new FrameLayout.LayoutParams(-1, i));
        this.i.setLayoutParams(new LinearLayout.LayoutParams(-1, i - 2));
        requestLayout();
    }

    public void setLeftText(SpannableString spannableString) {
        this.a.setText(spannableString);
    }

    public void setRightSubText(String str) {
        this.c.setText(str);
    }

    public void setRightSubTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setRightText(String str) {
        this.b.setText(str);
    }

    public void setRightTextColor(int i) {
        this.b.setTextColor(i);
    }

    public MineCustomItemLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setLeftText(String str) {
        this.a.setText(str);
    }

    public MineCustomItemLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int i2;
        int i3;
        this.k = getResources().getDisplayMetrics();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MineCustomLayout, i, 0);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        String string = obtainStyledAttributes.getString(1);
        String string2 = obtainStyledAttributes.getString(9);
        int color = obtainStyledAttributes.getColor(10, getResources().getColor(R.color.text_middle));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(11, (int) TypedValue.applyDimension(2, 14.0f, this.k));
        String string3 = obtainStyledAttributes.getString(6);
        int color2 = obtainStyledAttributes.getColor(7, getResources().getColor(R.color.text_middle));
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(8, (int) TypedValue.applyDimension(2, 14.0f, this.k));
        int resourceId2 = obtainStyledAttributes.getResourceId(4, R.drawable.icon_arrow_right_grey);
        int resourceId3 = obtainStyledAttributes.getResourceId(5, 0);
        int color3 = obtainStyledAttributes.getColor(3, getResources().getColor(R.color.text_middle));
        boolean z = obtainStyledAttributes.getBoolean(12, false);
        boolean z2 = obtainStyledAttributes.getBoolean(17, false);
        boolean z3 = obtainStyledAttributes.getBoolean(16, false);
        boolean z4 = obtainStyledAttributes.getBoolean(15, false);
        boolean z5 = obtainStyledAttributes.getBoolean(14, false);
        boolean z6 = obtainStyledAttributes.getBoolean(13, false);
        setClickable(true);
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(16843534, typedValue, true);
        View inflate = LayoutInflater.from(context).inflate(R.layout.layout_custom_item, (ViewGroup) this, true);
        this.j = (LinearLayout) inflate.findViewById(R.id.mine_linear);
        this.i = (RelativeLayout) inflate.findViewById(R.id.mine_relative);
        this.j.setBackgroundResource(typedValue.resourceId);
        this.d = (ImageView) inflate.findViewById(R.id.mine_left_image);
        this.a = (TextView) inflate.findViewById(R.id.mine_left_name);
        this.b = (TextView) inflate.findViewById(R.id.mine_right_name);
        this.c = (TextView) inflate.findViewById(R.id.mine_right_sub_name);
        this.e = (ImageView) inflate.findViewById(R.id.mine_right_sub_img);
        this.f = (ImageView) inflate.findViewById(R.id.mine_right_iv);
        this.g = inflate.findViewById(R.id.mine_line_view);
        this.h = inflate.findViewById(R.id.rad_point);
        this.d.setImageResource(resourceId);
        this.a.setText(string);
        this.a.setTextColor(color3);
        this.b.setText(string2);
        this.b.setTextColor(color);
        this.b.setTextSize(0, dimensionPixelSize);
        this.c.setText(string3);
        this.c.setTextColor(color2);
        this.c.setTextSize(0, dimensionPixelSize2);
        this.e.setImageResource(resourceId3);
        this.f.setImageResource(resourceId2);
        this.c.setMaxWidth(((int) k.f()) / 2);
        if (z) {
            i3 = 0;
            this.d.setVisibility(0);
            i2 = 8;
        } else {
            i3 = 0;
            i2 = 8;
            this.d.setVisibility(8);
        }
        if (z5) {
            this.f.setVisibility(i3);
        } else {
            this.f.setVisibility(i2);
        }
        if (z2) {
            this.b.setVisibility(i3);
        } else {
            this.b.setVisibility(i2);
        }
        if (z3) {
            this.c.setVisibility(i3);
        } else {
            this.c.setVisibility(i2);
        }
        if (z4) {
            this.e.setVisibility(i3);
        } else {
            this.e.setVisibility(i2);
        }
        if (z5) {
            this.f.setVisibility(i3);
        } else {
            this.f.setVisibility(i2);
        }
        if (z6) {
            this.g.setVisibility(i3);
        } else {
            this.g.setVisibility(i2);
        }
        obtainStyledAttributes.recycle();
    }
}
