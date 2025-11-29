package com.google.android.material.card;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.RestrictTo;
import com.google.android.material.C3846R;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.google.android.material.card.a */
/* loaded from: classes.dex */
class MaterialCardViewHelper {

    /* renamed from: a */
    private static final int f22019a = -1;

    /* renamed from: b */
    private final MaterialCardView f22020b;

    /* renamed from: c */
    private int f22021c;

    /* renamed from: d */
    private int f22022d;

    public MaterialCardViewHelper(MaterialCardView materialCardView) {
        this.f22020b = materialCardView;
    }

    /* renamed from: a */
    public void m15216a(TypedArray typedArray) {
        this.f22021c = typedArray.getColor(C3846R.styleable.MaterialCardView_strokeColor, -1);
        this.f22022d = typedArray.getDimensionPixelSize(C3846R.styleable.MaterialCardView_strokeWidth, 0);
        m15213c();
        m15211e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m15217a(@ColorInt int i) {
        this.f22021c = i;
        m15213c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @ColorInt
    /* renamed from: a */
    public int m15218a() {
        return this.f22021c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m15214b(@Dimension int i) {
        this.f22022d = i;
        m15213c();
        m15211e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Dimension
    /* renamed from: b */
    public int m15215b() {
        return this.f22022d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m15213c() {
        this.f22020b.setForeground(m15212d());
    }

    /* renamed from: d */
    private Drawable m15212d() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.f22020b.getRadius());
        int i = this.f22021c;
        if (i != -1) {
            gradientDrawable.setStroke(this.f22022d, i);
        }
        return gradientDrawable;
    }

    /* renamed from: e */
    private void m15211e() {
        this.f22020b.m37223a(this.f22020b.getContentPaddingLeft() + this.f22022d, this.f22020b.getContentPaddingTop() + this.f22022d, this.f22020b.getContentPaddingRight() + this.f22022d, this.f22020b.getContentPaddingBottom() + this.f22022d);
    }
}
