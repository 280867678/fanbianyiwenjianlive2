package com.niming.weipa.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.niming.weipa.C5205R;

/* loaded from: classes2.dex */
public class TintableImageView extends ImageView {

    /* renamed from: a */
    private ColorStateList f32913a;

    public TintableImageView(Context context) {
        super(context);
    }

    public TintableImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m6238a(context, attributeSet, 0);
    }

    public TintableImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m6238a(context, attributeSet, i);
    }

    /* renamed from: a */
    private void m6238a(Context context, AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5205R.styleable.TintableImageView, i, 0);
        this.f32913a = obtainStyledAttributes.getColorStateList(0);
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        ColorStateList colorStateList = this.f32913a;
        if (colorStateList != null && colorStateList.isStateful()) {
            m6239a();
        }
    }

    public void setColorFilter(ColorStateList colorStateList) {
        this.f32913a = colorStateList;
        super.setColorFilter(colorStateList.getColorForState(getDrawableState(), 0));
    }

    /* renamed from: a */
    private void m6239a() {
        setColorFilter(this.f32913a.getColorForState(getDrawableState(), 0));
    }
}
