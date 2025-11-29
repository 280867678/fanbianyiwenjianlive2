package com.google.android.material.card;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.RestrictTo;
import com.google.android.material.C4209R;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.google.android.material.card.a */
/* loaded from: classes.dex */
class MaterialCardViewHelper {

    /* renamed from: a */
    private static final int f24045a = -1;

    /* renamed from: b */
    private final MaterialCardView f24046b;

    /* renamed from: c */
    private int f24047c;

    /* renamed from: d */
    private int f24048d;

    public MaterialCardViewHelper(MaterialCardView materialCardView) {
        this.f24046b = materialCardView;
    }

    /* renamed from: a */
    public void m17801a(TypedArray typedArray) {
        this.f24047c = typedArray.getColor(C4209R.styleable.MaterialCardView_strokeColor, -1);
        this.f24048d = typedArray.getDimensionPixelSize(C4209R.styleable.MaterialCardView_strokeWidth, 0);
        m17798c();
        m17796e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m17802a(@ColorInt int i) {
        this.f24047c = i;
        m17798c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @ColorInt
    /* renamed from: a */
    public int m17803a() {
        return this.f24047c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m17799b(@Dimension int i) {
        this.f24048d = i;
        m17798c();
        m17796e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Dimension
    /* renamed from: b */
    public int m17800b() {
        return this.f24048d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m17798c() {
        this.f24046b.setForeground(m17797d());
    }

    /* renamed from: d */
    private Drawable m17797d() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.f24046b.getRadius());
        int i = this.f24047c;
        if (i != -1) {
            gradientDrawable.setStroke(this.f24048d, i);
        }
        return gradientDrawable;
    }

    /* renamed from: e */
    private void m17796e() {
        this.f24046b.m42145a(this.f24046b.getContentPaddingLeft() + this.f24048d, this.f24046b.getContentPaddingTop() + this.f24048d, this.f24046b.getContentPaddingRight() + this.f24048d, this.f24046b.getContentPaddingBottom() + this.f24048d);
    }
}
