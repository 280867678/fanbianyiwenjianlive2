package com.ibase.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import e.n.a.c;

@SuppressLint({"CheckResult"})
/* loaded from: classes.dex */
public class GlideImageView extends AppCompatImageView {

    /* renamed from: b  reason: collision with root package name */
    public boolean f2761b;

    /* renamed from: c  reason: collision with root package name */
    public float f2762c;

    /* renamed from: d  reason: collision with root package name */
    public float f2763d;

    /* renamed from: e  reason: collision with root package name */
    public c f2764e;

    public GlideImageView(Context context) {
        this(context, null);
    }

    public final void a() {
        this.f2764e = c.a(this);
    }

    @Override // android.support.v7.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        if (!this.f2761b) {
            return;
        }
        if (isPressed()) {
            setAlpha(this.f2762c);
        } else if (!isEnabled()) {
            setAlpha(this.f2763d);
        } else {
            setAlpha(1.0f);
        }
    }

    public c getImageLoader() {
        if (this.f2764e == null) {
            this.f2764e = c.a(this);
        }
        return this.f2764e;
    }

    public GlideImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GlideImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2761b = false;
        this.f2762c = 0.4f;
        this.f2763d = 0.3f;
        a();
    }
}
