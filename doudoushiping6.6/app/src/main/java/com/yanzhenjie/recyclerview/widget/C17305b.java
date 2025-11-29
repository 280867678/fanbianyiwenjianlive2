package com.yanzhenjie.recyclerview.widget;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* renamed from: com.yanzhenjie.recyclerview.widget.b */
/* loaded from: classes5.dex */
class C17305b {

    /* renamed from: a */
    private final Drawable f55019a;

    /* renamed from: b */
    private final int f55020b;

    /* renamed from: c */
    private final int f55021c;

    public C17305b(Drawable drawable, int i, int i2) {
        this.f55019a = drawable;
        this.f55020b = i;
        this.f55021c = i2;
    }

    /* renamed from: a */
    public void m18830a(View view, Canvas canvas) {
        int left = view.getLeft() - this.f55020b;
        int bottom = view.getBottom() + this.f55021c;
        this.f55019a.setBounds(left, view.getTop() - this.f55021c, this.f55020b + left, bottom);
        this.f55019a.draw(canvas);
    }

    /* renamed from: b */
    public void m18829b(View view, Canvas canvas) {
        int left = view.getLeft() - this.f55020b;
        int top2 = view.getTop() - this.f55021c;
        this.f55019a.setBounds(left, top2, view.getRight() + this.f55020b, this.f55021c + top2);
        this.f55019a.draw(canvas);
    }

    /* renamed from: c */
    public void m18828c(View view, Canvas canvas) {
        int right = view.getRight();
        int bottom = view.getBottom() + this.f55021c;
        this.f55019a.setBounds(right, view.getTop() - this.f55021c, this.f55020b + right, bottom);
        this.f55019a.draw(canvas);
    }

    /* renamed from: d */
    public void m18827d(View view, Canvas canvas) {
        int left = view.getLeft() - this.f55020b;
        int bottom = view.getBottom();
        this.f55019a.setBounds(left, bottom, view.getRight() + this.f55020b, this.f55021c + bottom);
        this.f55019a.draw(canvas);
    }
}
