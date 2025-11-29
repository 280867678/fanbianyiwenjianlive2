package com.niming.weipa.p274ui.profile.widget;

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
import com.lili.dwalulu.R;
import com.niming.weipa.C4800R;

/* renamed from: com.niming.weipa.ui.profile.widget.SubItemView */
/* loaded from: classes2.dex */
public class SubItemView extends RelativeLayout {

    /* renamed from: a */
    private Context f28456a;

    /* renamed from: b */
    private ImageView f28457b;

    /* renamed from: c */
    private TextView f28458c;

    /* renamed from: d */
    private TextView f28459d;

    /* renamed from: e */
    private int f28460e;

    /* renamed from: f */
    private int f28461f;

    /* renamed from: g */
    private int f28462g;

    /* renamed from: h */
    private int f28463h;

    /* renamed from: i */
    private String f28464i;

    /* renamed from: j */
    private int f28465j;

    /* renamed from: k */
    private ColorStateList f28466k;

    public SubItemView(Context context) {
        this(context, null);
    }

    public SubItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SubItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28456a = context;
        m7143a(context, attributeSet);
        m7144a();
    }

    /* renamed from: a */
    private void m7143a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4800R.styleable.SubItemView);
        this.f28460e = obtainStyledAttributes.getResourceId(0, 0);
        this.f28463h = obtainStyledAttributes.getInt(3, 0);
        this.f28464i = obtainStyledAttributes.getString(4);
        this.f28465j = obtainStyledAttributes.getDimensionPixelSize(6, -1);
        this.f28466k = obtainStyledAttributes.getColorStateList(5);
        this.f28461f = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f28462g = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
    }

    public void setRedNum(int i) {
        this.f28463h = i;
        if (i > 0 && i < 10) {
            this.f28459d.setVisibility(0);
            TextView textView = this.f28459d;
            textView.setText(i + "");
        } else if (i <= 0) {
            this.f28459d.setVisibility(8);
        } else {
            this.f28459d.setVisibility(0);
            this.f28459d.setText("9+");
        }
    }

    /* renamed from: a */
    private void m7144a() {
        LayoutInflater.from(this.f28456a).inflate(R.layout.view_sub_item_view, this);
        this.f28457b = (ImageView) findViewById(R.id.iv_icon);
        this.f28458c = (TextView) findViewById(R.id.tv_name);
        this.f28459d = (TextView) findViewById(R.id.rdv_view);
        this.f28458c.setText(this.f28464i);
        this.f28457b.setImageDrawable(ContextCompat.m35941a(this.f28456a, this.f28460e));
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f28457b.getLayoutParams();
        int i = this.f28461f;
        if (i > 0) {
            layoutParams.width = i;
        }
        int i2 = this.f28462g;
        if (i2 > 0) {
            layoutParams.height = i2;
        }
        ColorStateList colorStateList = this.f28466k;
        if (colorStateList != null) {
            this.f28458c.setTextColor(colorStateList);
        }
        int i3 = this.f28465j;
        if (i3 > 0) {
            this.f28458c.setTextSize(0, i3);
        }
    }
}
