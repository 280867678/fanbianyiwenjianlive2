package com.niming.framework.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.t;
import com.niming.framework.R;

/* loaded from: classes2.dex */
public class ItemView extends LinearLayout {
    private ColorStateList A0;
    private boolean B0;
    private ColorStateList C0;
    private int D0;
    private int E0;
    private boolean F0;
    private int G0;
    private int H0;
    private int I0;
    private int J0;
    private int K0;
    private ImageView L0;
    private ImageView M0;
    private SwitchCompat N0;
    private TextView O0;
    private TextView P0;
    private View Q0;
    private Context o0;
    private int p0;
    private int q0;
    private int r0;
    private int s0;
    private int t0;
    private boolean u0;
    private String v0;
    private String w0;
    private int x0;
    private int y0;
    private ColorStateList z0;

    public ItemView(Context context) {
        this(context, null);
    }

    private void a(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = this.o0.obtainStyledAttributes(attributeSet, R.styleable.ItemView, 0, 0);
        try {
            this.p0 = obtainStyledAttributes.getResourceId(R.styleable.ItemView_left_image_res, 0);
            this.H0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ItemView_item_padding_top, t.a(0.0f));
            this.G0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ItemView_item_padding_bottom, t.a(0.0f));
            this.I0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ItemView_item_padding_left, t.a(17.0f));
            this.J0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ItemView_item_padding_right, t.a(17.0f));
            this.K0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ItemView_item_height, t.a(70.0f));
            this.q0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ItemView_left_image_width, 0);
            this.r0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ItemView_left_image_height, 0);
            this.u0 = obtainStyledAttributes.getBoolean(R.styleable.ItemView_need_right_image, true);
            this.F0 = obtainStyledAttributes.getBoolean(R.styleable.ItemView_mode_toggle, false);
            this.v0 = obtainStyledAttributes.getString(R.styleable.ItemView_left_text);
            this.x0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ItemView_left_text_size, -1);
            this.z0 = obtainStyledAttributes.getColorStateList(R.styleable.ItemView_left_text_color);
            this.w0 = obtainStyledAttributes.getString(R.styleable.ItemView_right_text);
            this.y0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ItemView_right_text_size, -1);
            this.A0 = obtainStyledAttributes.getColorStateList(R.styleable.ItemView_right_text_color);
            this.s0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ItemView_right_image_width, 0);
            this.t0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ItemView_right_image_height, 0);
            this.B0 = obtainStyledAttributes.getBoolean(R.styleable.ItemView_need_underline, false);
            this.C0 = obtainStyledAttributes.getColorStateList(R.styleable.ItemView_underline_color);
            this.D0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ItemView_underline_marginLeft, 0);
            this.E0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ItemView_underline_marginRight, 0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    private void c() {
        LayoutInflater.from(this.o0).inflate(R.layout.view_item, this);
        this.L0 = (ImageView) findViewById(R.id.iv_left);
        this.M0 = (ImageView) findViewById(R.id.iv_right);
        this.O0 = (TextView) findViewById(R.id.tv_left);
        this.P0 = (TextView) findViewById(R.id.tv_right);
        this.Q0 = findViewById(R.id.view_line);
        this.N0 = (SwitchCompat) findViewById(R.id.sw_right);
        ((ConstraintLayout) findViewById(R.id.rl_content)).setPadding(this.I0, this.H0, this.J0, this.G0);
        int i = this.p0;
        int i2 = 8;
        if (i > 0) {
            this.L0.setImageResource(i);
        } else {
            this.L0.setVisibility(8);
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.L0.getLayoutParams();
        int i3 = this.q0;
        if (i3 > 0) {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = i3;
        }
        int i4 = this.r0;
        if (i4 > 0) {
            ((ViewGroup.MarginLayoutParams) layoutParams).height = i4;
        }
        this.O0.setText(this.v0);
        ColorStateList colorStateList = this.z0;
        if (colorStateList != null) {
            this.O0.setTextColor(colorStateList);
        }
        int i5 = this.x0;
        if (i5 > 0) {
            this.O0.setTextSize(0, i5);
        }
        if (!this.F0) {
            this.P0.setVisibility(0);
            this.M0.setVisibility(0);
            this.N0.setVisibility(8);
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.M0.getLayoutParams();
            if (this.u0) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = -2;
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = -2;
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
            }
            this.P0.setText(this.w0);
            ColorStateList colorStateList2 = this.A0;
            if (colorStateList2 != null) {
                this.P0.setTextColor(colorStateList2);
            }
            int i6 = this.y0;
            if (i6 > 0) {
                this.P0.setTextSize(0, i6);
            }
        } else {
            this.N0.setVisibility(0);
            this.P0.setVisibility(8);
            this.M0.setVisibility(8);
        }
        View view = this.Q0;
        if (this.B0) {
            i2 = 0;
        }
        view.setVisibility(i2);
        ColorStateList colorStateList3 = this.C0;
        if (colorStateList3 != null) {
            this.Q0.setBackgroundColor(colorStateList3.getDefaultColor());
        }
        ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) this.Q0.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = this.E0;
        ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = this.D0;
    }

    public void b() {
        SwitchCompat switchCompat = this.N0;
        switchCompat.setChecked(!switchCompat.isChecked());
    }

    public ImageView getIvLeft() {
        return this.L0;
    }

    public SwitchCompat getRightSwitch() {
        return this.N0;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, this.K0);
    }

    public void setChecked(boolean z) {
        this.N0.setChecked(z);
    }

    public void setLeftImageRes(int i) {
        ImageView imageView = this.L0;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
    }

    public void setLeftText(String str) {
        TextView textView = this.O0;
        if (textView != null) {
            if (str == null) {
                str = "";
            }
            textView.setText(str);
        }
    }

    public void setRightText(String str) {
        TextView textView = this.P0;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setRightTextHint(String str) {
        TextView textView = this.P0;
        if (textView != null) {
            textView.setHint(str);
        }
    }

    public ItemView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ItemView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = context;
        a(attributeSet);
        c();
    }

    public boolean a() {
        return this.N0.isChecked();
    }
}
