package com.jude.rollviewpager.hintview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.jude.rollviewpager.HintView;

/* loaded from: classes2.dex */
public abstract class ShapeHintView extends LinearLayout implements HintView {

    /* renamed from: a */
    public ImageView[] f32507a;

    /* renamed from: b */
    public int f32508b = 0;

    /* renamed from: c */
    public int f32509c = 0;

    /* renamed from: d */
    public Drawable f32510d;

    /* renamed from: e */
    public Drawable f32511e;

    public ShapeHintView(Context context) {
        super(context);
    }

    /* renamed from: a */
    public abstract Drawable mo8659a();

    @Override // com.jude.rollviewpager.HintView
    /* renamed from: a */
    public void mo8657a(int i, int i2) {
        removeAllViews();
        this.f32509c = 0;
        setOrientation(0);
        if (i2 == 0) {
            setGravity(19);
        } else if (i2 == 1) {
            setGravity(17);
        } else if (i2 == 2) {
            setGravity(21);
        }
        this.f32508b = i;
        this.f32507a = new ImageView[i];
        this.f32511e = mo8659a();
        this.f32510d = mo8658b();
        for (int i3 = 0; i3 < i; i3++) {
            this.f32507a[i3] = new ImageView(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(10, 0, 10, 0);
            this.f32507a[i3].setLayoutParams(layoutParams);
            this.f32507a[i3].setBackgroundDrawable(this.f32510d);
            addView(this.f32507a[i3]);
        }
        setCurrent(0);
    }

    /* renamed from: b */
    public abstract Drawable mo8658b();

    @Override // com.jude.rollviewpager.HintView
    public void setCurrent(int i) {
        if (i >= 0 && i <= this.f32508b - 1) {
            this.f32507a[this.f32509c].setBackgroundDrawable(this.f32510d);
            this.f32507a[i].setBackgroundDrawable(this.f32511e);
            this.f32509c = i;
        }
    }

    public ShapeHintView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
