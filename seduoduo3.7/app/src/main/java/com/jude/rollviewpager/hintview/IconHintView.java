package com.jude.rollviewpager.hintview;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* loaded from: classes2.dex */
public class IconHintView extends ShapeHintView {

    /* renamed from: f */
    public int f32504f;

    /* renamed from: g */
    public int f32505g;

    /* renamed from: h */
    public int f32506h;

    @Override // com.jude.rollviewpager.hintview.ShapeHintView
    /* renamed from: a */
    public Drawable mo8659a() {
        Drawable drawable = getContext().getResources().getDrawable(this.f32504f);
        int i = this.f32506h;
        return i > 0 ? m8660a(drawable, i, i) : drawable;
    }

    @Override // com.jude.rollviewpager.hintview.ShapeHintView
    /* renamed from: b */
    public Drawable mo8658b() {
        Drawable drawable = getContext().getResources().getDrawable(this.f32505g);
        int i = this.f32506h;
        return i > 0 ? m8660a(drawable, i, i) : drawable;
    }

    /* renamed from: a */
    public final Drawable m8660a(Drawable drawable, int i, int i2) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap a = m8661a(drawable);
        Matrix matrix = new Matrix();
        matrix.postScale(i / intrinsicWidth, i2 / intrinsicHeight);
        return new BitmapDrawable((Resources) null, Bitmap.createBitmap(a, 0, 0, intrinsicWidth, intrinsicHeight, matrix, true));
    }

    /* renamed from: a */
    public final Bitmap m8661a(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return createBitmap;
    }
}
