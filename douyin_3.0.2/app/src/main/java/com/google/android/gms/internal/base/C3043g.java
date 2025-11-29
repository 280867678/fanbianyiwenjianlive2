package com.google.android.gms.internal.base;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* renamed from: com.google.android.gms.internal.base.g */
/* loaded from: classes.dex */
final class C3043g extends Drawable {

    /* renamed from: a */
    private static final C3043g f19890a = new C3043g();

    /* renamed from: b */
    private static final C3044h f19891b = new C3044h(null);

    private C3043g() {
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return f19891b;
    }
}
