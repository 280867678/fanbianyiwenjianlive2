package com.google.android.material.card;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.RestrictTo;
import com.google.android.material.R;

/* compiled from: MaterialCardViewHelper.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
class a {

    /* renamed from: d  reason: collision with root package name */
    private static final int f6825d = -1;

    /* renamed from: a  reason: collision with root package name */
    private final MaterialCardView f6826a;

    /* renamed from: b  reason: collision with root package name */
    private int f6827b;

    /* renamed from: c  reason: collision with root package name */
    private int f6828c;

    public a(MaterialCardView materialCardView) {
        this.f6826a = materialCardView;
    }

    private void d() {
        this.f6826a.a(this.f6826a.getContentPaddingLeft() + this.f6828c, this.f6826a.getContentPaddingTop() + this.f6828c, this.f6826a.getContentPaddingRight() + this.f6828c, this.f6826a.getContentPaddingBottom() + this.f6828c);
    }

    private Drawable e() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.f6826a.getRadius());
        int i = this.f6827b;
        if (i != -1) {
            gradientDrawable.setStroke(this.f6828c, i);
        }
        return gradientDrawable;
    }

    public void a(TypedArray typedArray) {
        this.f6827b = typedArray.getColor(R.styleable.MaterialCardView_strokeColor, -1);
        this.f6828c = typedArray.getDimensionPixelSize(R.styleable.MaterialCardView_strokeWidth, 0);
        c();
        d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(@Dimension int i) {
        this.f6828c = i;
        c();
        d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        this.f6826a.setForeground(e());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Dimension
    public int b() {
        return this.f6828c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@ColorInt int i) {
        this.f6827b = i;
        c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @ColorInt
    public int a() {
        return this.f6827b;
    }
}
