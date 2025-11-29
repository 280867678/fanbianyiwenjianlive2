package com.niming.weipa.p298ui.profile.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.niming.weipa.C5205R;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.profile.widget.SubItemView */
/* loaded from: classes2.dex */
public class SubItemView extends RelativeLayout {

    /* renamed from: a */
    private Context f31590a;

    /* renamed from: b */
    private ImageView f31591b;

    /* renamed from: c */
    private TextView f31592c;

    /* renamed from: d */
    private TextView f31593d;

    /* renamed from: e */
    private int f31594e;

    /* renamed from: f */
    private int f31595f;

    /* renamed from: g */
    private int f31596g;

    /* renamed from: h */
    private int f31597h;

    /* renamed from: i */
    private String f31598i;

    /* renamed from: j */
    private int f31599j;

    /* renamed from: k */
    private ColorStateList f31600k;

    public SubItemView(Context context) {
        this(context, null);
    }

    public SubItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SubItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f31590a = context;
        m7923a(context, attributeSet);
        m7924a();
    }

    /* renamed from: a */
    private void m7923a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5205R.styleable.SubItemView);
        this.f31594e = obtainStyledAttributes.getResourceId(0, 0);
        this.f31597h = obtainStyledAttributes.getInt(3, 0);
        this.f31598i = obtainStyledAttributes.getString(4);
        this.f31599j = obtainStyledAttributes.getDimensionPixelSize(6, -1);
        this.f31600k = obtainStyledAttributes.getColorStateList(5);
        this.f31595f = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f31596g = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
    }

    public void setRedNum(int i) {
        this.f31597h = i;
        if (i > 0 && i < 10) {
            this.f31593d.setVisibility(0);
            TextView textView = this.f31593d;
            textView.setText(i + "");
        } else if (i <= 0) {
            this.f31593d.setVisibility(8);
        } else {
            this.f31593d.setVisibility(0);
            this.f31593d.setText("9+");
        }
    }

    /* renamed from: a */
    private void m7924a() {
        LayoutInflater.from(this.f31590a).inflate(R.layout.view_sub_item_view, this);
        this.f31591b = (ImageView) findViewById(R.id.iv_icon);
        this.f31592c = (TextView) findViewById(R.id.tv_name);
        this.f31593d = (TextView) findViewById(R.id.rdv_view);
        this.f31592c.setText(this.f31598i);
        this.f31591b.setImageDrawable(ContextCompat.m39737a(this.f31590a, this.f31594e));
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f31591b.getLayoutParams();
        int i = this.f31595f;
        if (i > 0) {
            layoutParams.width = i;
        }
        int i2 = this.f31596g;
        if (i2 > 0) {
            layoutParams.height = i2;
        }
        ColorStateList colorStateList = this.f31600k;
        if (colorStateList != null) {
            this.f31592c.setTextColor(colorStateList);
        }
        int i3 = this.f31599j;
        if (i3 > 0) {
            this.f31592c.setTextSize(0, i3);
        }
    }
}
