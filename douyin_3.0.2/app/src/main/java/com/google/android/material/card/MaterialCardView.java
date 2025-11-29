package com.google.android.material.card;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.cardview.widget.CardView;
import com.google.android.material.C3846R;
import com.google.android.material.internal.ThemeEnforcement;

/* loaded from: classes.dex */
public class MaterialCardView extends CardView {

    /* renamed from: e */
    private final MaterialCardViewHelper f22018e;

    public MaterialCardView(Context context) {
        this(context, null);
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C3846R.attr.materialCardViewStyle);
    }

    public MaterialCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray a = ThemeEnforcement.m14635a(context, attributeSet, C3846R.styleable.MaterialCardView, i, C3846R.style.Widget_MaterialComponents_CardView, new int[0]);
        this.f22018e = new MaterialCardViewHelper(this);
        this.f22018e.m15216a(a);
        a.recycle();
    }

    public void setStrokeColor(@ColorInt int i) {
        this.f22018e.m15217a(i);
    }

    @ColorInt
    public int getStrokeColor() {
        return this.f22018e.m15218a();
    }

    public void setStrokeWidth(@Dimension int i) {
        this.f22018e.m15214b(i);
    }

    @Dimension
    public int getStrokeWidth() {
        return this.f22018e.m15215b();
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f) {
        super.setRadius(f);
        this.f22018e.m15213c();
    }
}
