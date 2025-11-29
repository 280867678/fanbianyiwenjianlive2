package com.niming.framework.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.ConvertUtils;
import com.niming.framework.C5124R;

/* loaded from: classes2.dex */
public class ItemView extends LinearLayout {

    /* renamed from: A */
    private TextView f28809A;

    /* renamed from: B */
    private TextView f28810B;

    /* renamed from: C */
    private View f28811C;

    /* renamed from: a */
    private Context f28812a;

    /* renamed from: b */
    private int f28813b;

    /* renamed from: c */
    private int f28814c;

    /* renamed from: d */
    private int f28815d;

    /* renamed from: e */
    private int f28816e;

    /* renamed from: f */
    private int f28817f;

    /* renamed from: g */
    private boolean f28818g;

    /* renamed from: h */
    private String f28819h;

    /* renamed from: i */
    private String f28820i;

    /* renamed from: j */
    private int f28821j;

    /* renamed from: k */
    private int f28822k;

    /* renamed from: l */
    private ColorStateList f28823l;

    /* renamed from: m */
    private ColorStateList f28824m;

    /* renamed from: n */
    private boolean f28825n;

    /* renamed from: o */
    private ColorStateList f28826o;

    /* renamed from: p */
    private int f28827p;

    /* renamed from: q */
    private int f28828q;

    /* renamed from: r */
    private boolean f28829r;

    /* renamed from: s */
    private int f28830s;

    /* renamed from: t */
    private int f28831t;

    /* renamed from: u */
    private int f28832u;

    /* renamed from: v */
    private int f28833v;

    /* renamed from: w */
    private int f28834w;

    /* renamed from: x */
    private ImageView f28835x;

    /* renamed from: y */
    private ImageView f28836y;

    /* renamed from: z */
    private SwitchCompat f28837z;

    public ItemView(Context context) {
        this(context, null);
    }

    public ItemView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ItemView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28812a = context;
        m11753a(attributeSet);
        m11751c();
    }

    /* renamed from: a */
    private void m11753a(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = this.f28812a.obtainStyledAttributes(attributeSet, C5124R.styleable.ItemView, 0, 0);
        try {
            this.f28813b = obtainStyledAttributes.getResourceId(C5124R.styleable.ItemView_left_image_res, 0);
            this.f28831t = obtainStyledAttributes.getDimensionPixelSize(C5124R.styleable.ItemView_item_padding_top, ConvertUtils.m29091a(0.0f));
            this.f28830s = obtainStyledAttributes.getDimensionPixelSize(C5124R.styleable.ItemView_item_padding_bottom, ConvertUtils.m29091a(0.0f));
            this.f28832u = obtainStyledAttributes.getDimensionPixelSize(C5124R.styleable.ItemView_item_padding_left, ConvertUtils.m29091a(17.0f));
            this.f28833v = obtainStyledAttributes.getDimensionPixelSize(C5124R.styleable.ItemView_item_padding_right, ConvertUtils.m29091a(17.0f));
            this.f28834w = obtainStyledAttributes.getDimensionPixelSize(C5124R.styleable.ItemView_item_height, ConvertUtils.m29091a(70.0f));
            this.f28814c = obtainStyledAttributes.getDimensionPixelSize(C5124R.styleable.ItemView_left_image_width, 0);
            this.f28815d = obtainStyledAttributes.getDimensionPixelSize(C5124R.styleable.ItemView_left_image_height, 0);
            this.f28818g = obtainStyledAttributes.getBoolean(C5124R.styleable.ItemView_need_right_image, true);
            this.f28829r = obtainStyledAttributes.getBoolean(C5124R.styleable.ItemView_mode_toggle, false);
            this.f28819h = obtainStyledAttributes.getString(C5124R.styleable.ItemView_left_text);
            this.f28821j = obtainStyledAttributes.getDimensionPixelSize(C5124R.styleable.ItemView_left_text_size, -1);
            this.f28823l = obtainStyledAttributes.getColorStateList(C5124R.styleable.ItemView_left_text_color);
            this.f28820i = obtainStyledAttributes.getString(C5124R.styleable.ItemView_right_text);
            this.f28822k = obtainStyledAttributes.getDimensionPixelSize(C5124R.styleable.ItemView_right_text_size, -1);
            this.f28824m = obtainStyledAttributes.getColorStateList(C5124R.styleable.ItemView_right_text_color);
            this.f28816e = obtainStyledAttributes.getDimensionPixelSize(C5124R.styleable.ItemView_right_image_width, 0);
            this.f28817f = obtainStyledAttributes.getDimensionPixelSize(C5124R.styleable.ItemView_right_image_height, 0);
            this.f28825n = obtainStyledAttributes.getBoolean(C5124R.styleable.ItemView_need_underline, false);
            this.f28826o = obtainStyledAttributes.getColorStateList(C5124R.styleable.ItemView_underline_color);
            this.f28827p = obtainStyledAttributes.getDimensionPixelSize(C5124R.styleable.ItemView_underline_marginLeft, 0);
            this.f28828q = obtainStyledAttributes.getDimensionPixelSize(C5124R.styleable.ItemView_underline_marginRight, 0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: a */
    public void m11754a() {
        SwitchCompat switchCompat = this.f28837z;
        switchCompat.setChecked(!switchCompat.isChecked());
    }

    public void setChecked(boolean z) {
        this.f28837z.setChecked(z);
    }

    /* renamed from: b */
    public boolean m11752b() {
        return this.f28837z.isChecked();
    }

    public SwitchCompat getRightSwitch() {
        return this.f28837z;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, this.f28834w);
    }

    /* renamed from: c */
    private void m11751c() {
        LayoutInflater.from(this.f28812a).inflate(C5124R.C5127layout.view_item, this);
        this.f28835x = (ImageView) findViewById(C5124R.C5126id.iv_left);
        this.f28836y = (ImageView) findViewById(C5124R.C5126id.iv_right);
        this.f28809A = (TextView) findViewById(C5124R.C5126id.tv_left);
        this.f28810B = (TextView) findViewById(C5124R.C5126id.tv_right);
        this.f28811C = findViewById(C5124R.C5126id.view_line);
        this.f28837z = (SwitchCompat) findViewById(C5124R.C5126id.sw_right);
        ((ConstraintLayout) findViewById(C5124R.C5126id.rl_content)).setPadding(this.f28832u, this.f28831t, this.f28833v, this.f28830s);
        int i = this.f28813b;
        int i2 = 8;
        if (i > 0) {
            this.f28835x.setImageResource(i);
        } else {
            this.f28835x.setVisibility(8);
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f28835x.getLayoutParams();
        int i3 = this.f28814c;
        if (i3 > 0) {
            layoutParams.width = i3;
        }
        int i4 = this.f28815d;
        if (i4 > 0) {
            layoutParams.height = i4;
        }
        this.f28809A.setText(this.f28819h);
        ColorStateList colorStateList = this.f28823l;
        if (colorStateList != null) {
            this.f28809A.setTextColor(colorStateList);
        }
        int i5 = this.f28821j;
        if (i5 > 0) {
            this.f28809A.setTextSize(0, i5);
        }
        if (!this.f28829r) {
            this.f28810B.setVisibility(0);
            this.f28836y.setVisibility(0);
            this.f28837z.setVisibility(8);
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.f28836y.getLayoutParams();
            if (this.f28818g) {
                layoutParams2.height = -2;
                layoutParams2.width = -2;
            } else {
                layoutParams2.height = 0;
                layoutParams2.width = 0;
            }
            this.f28810B.setText(this.f28820i);
            ColorStateList colorStateList2 = this.f28824m;
            if (colorStateList2 != null) {
                this.f28810B.setTextColor(colorStateList2);
            }
            int i6 = this.f28822k;
            if (i6 > 0) {
                this.f28810B.setTextSize(0, i6);
            }
        } else {
            this.f28837z.setVisibility(0);
            this.f28810B.setVisibility(8);
            this.f28836y.setVisibility(8);
        }
        View view = this.f28811C;
        if (this.f28825n) {
            i2 = 0;
        }
        view.setVisibility(i2);
        ColorStateList colorStateList3 = this.f28826o;
        if (colorStateList3 != null) {
            this.f28811C.setBackgroundColor(colorStateList3.getDefaultColor());
        }
        ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) this.f28811C.getLayoutParams();
        layoutParams3.rightMargin = this.f28828q;
        layoutParams3.leftMargin = this.f28827p;
    }

    public void setRightText(String str) {
        TextView textView = this.f28810B;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setRightTextHint(String str) {
        TextView textView = this.f28810B;
        if (textView != null) {
            textView.setHint(str);
        }
    }

    public void setLeftText(String str) {
        TextView textView = this.f28809A;
        if (textView != null) {
            if (str == null) {
                str = "";
            }
            textView.setText(str);
        }
    }

    public void setLeftImageRes(int i) {
        ImageView imageView = this.f28835x;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
    }

    public ImageView getIvLeft() {
        return this.f28835x;
    }
}
