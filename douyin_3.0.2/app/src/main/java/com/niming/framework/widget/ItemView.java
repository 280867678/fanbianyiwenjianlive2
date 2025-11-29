package com.niming.framework.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import com.blankj.utilcode.util.ConvertUtils;
import com.niming.framework.C4728R;

/* loaded from: classes2.dex */
public class ItemView extends LinearLayout {

    /* renamed from: A */
    private TextView f26599A;

    /* renamed from: B */
    private TextView f26600B;

    /* renamed from: C */
    private View f26601C;

    /* renamed from: a */
    private Context f26602a;

    /* renamed from: b */
    private int f26603b;

    /* renamed from: c */
    private int f26604c;

    /* renamed from: d */
    private int f26605d;

    /* renamed from: e */
    private int f26606e;

    /* renamed from: f */
    private int f26607f;

    /* renamed from: g */
    private boolean f26608g;

    /* renamed from: h */
    private String f26609h;

    /* renamed from: i */
    private String f26610i;

    /* renamed from: j */
    private int f26611j;

    /* renamed from: k */
    private int f26612k;

    /* renamed from: l */
    private ColorStateList f26613l;

    /* renamed from: m */
    private ColorStateList f26614m;

    /* renamed from: n */
    private boolean f26615n;

    /* renamed from: o */
    private ColorStateList f26616o;

    /* renamed from: p */
    private int f26617p;

    /* renamed from: q */
    private int f26618q;

    /* renamed from: r */
    private boolean f26619r;

    /* renamed from: s */
    private int f26620s;

    /* renamed from: t */
    private int f26621t;

    /* renamed from: u */
    private int f26622u;

    /* renamed from: v */
    private int f26623v;

    /* renamed from: w */
    private int f26624w;

    /* renamed from: x */
    private ImageView f26625x;

    /* renamed from: y */
    private ImageView f26626y;

    /* renamed from: z */
    private SwitchCompat f26627z;

    public ItemView(Context context) {
        this(context, null);
    }

    public ItemView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ItemView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f26602a = context;
        m9373a(attributeSet);
        m9371c();
    }

    /* renamed from: a */
    private void m9373a(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = this.f26602a.obtainStyledAttributes(attributeSet, C4728R.styleable.ItemView, 0, 0);
        try {
            this.f26603b = obtainStyledAttributes.getResourceId(C4728R.styleable.ItemView_left_image_res, 0);
            this.f26621t = obtainStyledAttributes.getDimensionPixelSize(C4728R.styleable.ItemView_item_padding_top, ConvertUtils.m26054a(0.0f));
            this.f26620s = obtainStyledAttributes.getDimensionPixelSize(C4728R.styleable.ItemView_item_padding_bottom, ConvertUtils.m26054a(0.0f));
            this.f26622u = obtainStyledAttributes.getDimensionPixelSize(C4728R.styleable.ItemView_item_padding_left, ConvertUtils.m26054a(17.0f));
            this.f26623v = obtainStyledAttributes.getDimensionPixelSize(C4728R.styleable.ItemView_item_padding_right, ConvertUtils.m26054a(17.0f));
            this.f26624w = obtainStyledAttributes.getDimensionPixelSize(C4728R.styleable.ItemView_item_height, ConvertUtils.m26054a(70.0f));
            this.f26604c = obtainStyledAttributes.getDimensionPixelSize(C4728R.styleable.ItemView_left_image_width, 0);
            this.f26605d = obtainStyledAttributes.getDimensionPixelSize(C4728R.styleable.ItemView_left_image_height, 0);
            this.f26608g = obtainStyledAttributes.getBoolean(C4728R.styleable.ItemView_need_right_image, true);
            this.f26619r = obtainStyledAttributes.getBoolean(C4728R.styleable.ItemView_mode_toggle, false);
            this.f26609h = obtainStyledAttributes.getString(C4728R.styleable.ItemView_left_text);
            this.f26611j = obtainStyledAttributes.getDimensionPixelSize(C4728R.styleable.ItemView_left_text_size, -1);
            this.f26613l = obtainStyledAttributes.getColorStateList(C4728R.styleable.ItemView_left_text_color);
            this.f26610i = obtainStyledAttributes.getString(C4728R.styleable.ItemView_right_text);
            this.f26612k = obtainStyledAttributes.getDimensionPixelSize(C4728R.styleable.ItemView_right_text_size, -1);
            this.f26614m = obtainStyledAttributes.getColorStateList(C4728R.styleable.ItemView_right_text_color);
            this.f26606e = obtainStyledAttributes.getDimensionPixelSize(C4728R.styleable.ItemView_right_image_width, 0);
            this.f26607f = obtainStyledAttributes.getDimensionPixelSize(C4728R.styleable.ItemView_right_image_height, 0);
            this.f26615n = obtainStyledAttributes.getBoolean(C4728R.styleable.ItemView_need_underline, true);
            this.f26616o = obtainStyledAttributes.getColorStateList(C4728R.styleable.ItemView_underline_color);
            this.f26617p = obtainStyledAttributes.getDimensionPixelSize(C4728R.styleable.ItemView_underline_marginLeft, 0);
            this.f26618q = obtainStyledAttributes.getDimensionPixelSize(C4728R.styleable.ItemView_underline_marginRight, 0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: a */
    public void m9374a() {
        SwitchCompat switchCompat = this.f26627z;
        switchCompat.setChecked(!switchCompat.isChecked());
    }

    public void setChecked(boolean z) {
        this.f26627z.setChecked(z);
    }

    /* renamed from: b */
    public boolean m9372b() {
        return this.f26627z.isChecked();
    }

    public SwitchCompat getRightSwitch() {
        return this.f26627z;
    }

    /* renamed from: c */
    private void m9371c() {
        LayoutInflater.from(this.f26602a).inflate(C4728R.C4731layout.view_item, this);
        this.f26625x = (ImageView) findViewById(C4728R.C4730id.iv_left);
        this.f26626y = (ImageView) findViewById(C4728R.C4730id.iv_right);
        this.f26599A = (TextView) findViewById(C4728R.C4730id.tv_left);
        this.f26600B = (TextView) findViewById(C4728R.C4730id.tv_right);
        this.f26601C = findViewById(C4728R.C4730id.view_line);
        this.f26627z = (SwitchCompat) findViewById(C4728R.C4730id.sw_right);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C4728R.C4730id.rl_content);
        relativeLayout.setPadding(this.f26622u, this.f26621t, this.f26623v, this.f26620s);
        relativeLayout.getLayoutParams().height = this.f26624w;
        int i = this.f26603b;
        if (i > 0) {
            this.f26625x.setImageResource(i);
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f26625x.getLayoutParams();
        int i2 = this.f26604c;
        if (i2 > 0) {
            layoutParams.width = i2;
        }
        int i3 = this.f26605d;
        if (i3 > 0) {
            layoutParams.height = i3;
        }
        this.f26599A.setText(this.f26609h);
        ColorStateList colorStateList = this.f26613l;
        if (colorStateList != null) {
            this.f26599A.setTextColor(colorStateList);
        }
        int i4 = this.f26611j;
        int i5 = 0;
        if (i4 > 0) {
            this.f26599A.setTextSize(0, i4);
        }
        if (!this.f26619r) {
            this.f26600B.setVisibility(0);
            this.f26626y.setVisibility(0);
            this.f26627z.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f26626y.getLayoutParams();
            if (this.f26608g) {
                layoutParams2.height = -2;
                layoutParams2.width = -2;
            } else {
                layoutParams2.height = 0;
                layoutParams2.width = 0;
            }
            this.f26600B.setText(this.f26610i);
            ColorStateList colorStateList2 = this.f26614m;
            if (colorStateList2 != null) {
                this.f26600B.setTextColor(colorStateList2);
            }
            int i6 = this.f26612k;
            if (i6 > 0) {
                this.f26600B.setTextSize(0, i6);
            }
        } else {
            this.f26627z.setVisibility(0);
            this.f26600B.setVisibility(8);
            this.f26626y.setVisibility(8);
        }
        View view = this.f26601C;
        if (!this.f26615n) {
            i5 = 8;
        }
        view.setVisibility(i5);
        ColorStateList colorStateList3 = this.f26616o;
        if (colorStateList3 != null) {
            this.f26601C.setBackgroundColor(colorStateList3.getDefaultColor());
        }
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.f26601C.getLayoutParams();
        layoutParams3.rightMargin = this.f26618q;
        layoutParams3.leftMargin = this.f26617p;
    }

    public void setRightText(String str) {
        TextView textView = this.f26600B;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setRightTextHint(String str) {
        TextView textView = this.f26600B;
        if (textView != null) {
            textView.setHint(str);
        }
    }

    public void setLeftText(String str) {
        TextView textView = this.f26599A;
        if (textView != null) {
            if (str == null) {
                str = "";
            }
            textView.setText(str);
        }
    }
}
