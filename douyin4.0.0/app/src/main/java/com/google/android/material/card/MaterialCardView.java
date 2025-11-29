package com.google.android.material.card;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.cardview.widget.CardView;
import com.google.android.material.C4209R;
import com.google.android.material.internal.ThemeEnforcement;

/* loaded from: classes.dex */
public class MaterialCardView extends CardView {

    /* renamed from: e */
    private final MaterialCardViewHelper f24044e;

    public MaterialCardView(Context context) {
        this(context, null);
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C4209R.attr.materialCardViewStyle);
    }

    public MaterialCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray a = ThemeEnforcement.m17220a(context, attributeSet, C4209R.styleable.MaterialCardView, i, C4209R.style.Widget_MaterialComponents_CardView, new int[0]);
        this.f24044e = new MaterialCardViewHelper(this);
        this.f24044e.m17801a(a);
        a.recycle();
    }

    public void setStrokeColor(@ColorInt int i) {
        this.f24044e.m17802a(i);
    }

    @ColorInt
    public int getStrokeColor() {
        return this.f24044e.m17803a();
    }

    public void setStrokeWidth(@Dimension int i) {
        this.f24044e.m17799b(i);
    }

    @Dimension
    public int getStrokeWidth() {
        return this.f24044e.m17800b();
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f) {
        super.setRadius(f);
        this.f24044e.m17798c();
    }
}
