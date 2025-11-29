package com.niming.weipa.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.niming.weipa.C4800R;

/* loaded from: classes2.dex */
public class TintableImageView extends ImageView {

    /* renamed from: a */
    private ColorStateList f29332a;

    public TintableImageView(Context context) {
        super(context);
    }

    public TintableImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m6263a(context, attributeSet, 0);
    }

    public TintableImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m6263a(context, attributeSet, i);
    }

    /* renamed from: a */
    private void m6263a(Context context, AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4800R.styleable.TintableImageView, i, 0);
        this.f29332a = obtainStyledAttributes.getColorStateList(0);
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        ColorStateList colorStateList = this.f29332a;
        if (colorStateList != null && colorStateList.isStateful()) {
            m6264a();
        }
    }

    public void setColorFilter(ColorStateList colorStateList) {
        this.f29332a = colorStateList;
        super.setColorFilter(colorStateList.getColorForState(getDrawableState(), 0));
    }

    /* renamed from: a */
    private void m6264a() {
        setColorFilter(this.f29332a.getColorForState(getDrawableState(), 0));
    }
}
