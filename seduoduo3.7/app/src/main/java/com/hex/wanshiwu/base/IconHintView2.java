package com.hex.wanshiwu.base;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.DrawableRes;
import com.jude.rollviewpager.Util;
import com.jude.rollviewpager.hintview.ShapeHintView;

/* loaded from: classes2.dex */
public class IconHintView2 extends ShapeHintView {

    /* renamed from: f */
    public int f28554f;

    /* renamed from: g */
    public int f28555g;

    /* renamed from: h */
    public int f28556h;

    public IconHintView2(Context context, @DrawableRes int i, @DrawableRes int i2) {
        this(context, i, i2, Util.m8679a(context, 24.0f));
    }

    @Override // com.jude.rollviewpager.hintview.ShapeHintView
    /* renamed from: a */
    public Drawable mo8659a() {
        Drawable drawable = getContext().getResources().getDrawable(this.f28554f);
        int i = this.f28556h;
        return i > 0 ? m14956a(drawable, i, i) : drawable;
    }

    @Override // com.jude.rollviewpager.hintview.ShapeHintView
    /* renamed from: b */
    public Drawable mo8658b() {
        Drawable drawable = getContext().getResources().getDrawable(this.f28555g);
        int i = this.f28556h;
        return i > 0 ? m14956a(drawable, i, i) : drawable;
    }

    public IconHintView2(Context context, @DrawableRes int i, @DrawableRes int i2, int i3) {
        super(context);
        this.f28554f = i;
        this.f28555g = i2;
        this.f28556h = i3;
    }

    /* renamed from: a */
    public final Drawable m14956a(Drawable drawable, int i, int i2) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap a = m14957a(drawable);
        Matrix matrix = new Matrix();
        matrix.postScale(i / intrinsicWidth, i2 / intrinsicHeight);
        return new BitmapDrawable((Resources) null, Bitmap.createBitmap(a, 0, 0, intrinsicWidth, intrinsicHeight, matrix, true));
    }

    /* renamed from: a */
    public final Bitmap m14957a(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return createBitmap;
    }
}
