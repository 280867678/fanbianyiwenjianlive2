package com.jude.rollviewpager.hintview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import tencent.p126db.HintView;

/* loaded from: classes.dex */
public abstract class ShapeHintView extends LinearLayout implements HintView {

    /* renamed from: a */
    public ImageView[] f2643a;

    /* renamed from: b */
    public int f2644b = 0;

    /* renamed from: c */
    public int f2645c = 0;

    /* renamed from: d */
    public Drawable f2646d;

    /* renamed from: e */
    public Drawable f2647e;

    public ShapeHintView(Context context) {
        super(context);
    }

    @Override // tencent.p126db.HintView
    /* renamed from: a */
    public void mo9089a(int i, int i2) {
        removeAllViews();
        this.f2645c = 0;
        setOrientation(0);
        if (i2 == 0) {
            setGravity(19);
        } else if (i2 == 1) {
            setGravity(17);
        } else if (i2 == 2) {
            setGravity(21);
        }
        this.f2644b = i;
        this.f2643a = new ImageView[i];
        this.f2647e = mo11629b();
        this.f2646d = mo11628c();
        for (int i3 = 0; i3 < i; i3++) {
            this.f2643a[i3] = new ImageView(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(10, 0, 10, 0);
            this.f2643a[i3].setLayoutParams(layoutParams);
            this.f2643a[i3].setBackgroundDrawable(this.f2646d);
            addView(this.f2643a[i3]);
        }
        setCurrent(0);
    }

    /* renamed from: b */
    public abstract Drawable mo11629b();

    /* renamed from: c */
    public abstract Drawable mo11628c();

    @Override // tencent.p126db.HintView
    public void setCurrent(int i) {
        if (i >= 0 && i <= this.f2644b - 1) {
            this.f2643a[this.f2645c].setBackgroundDrawable(this.f2646d);
            this.f2643a[i].setBackgroundDrawable(this.f2647e);
            this.f2645c = i;
        }
    }

    public ShapeHintView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
