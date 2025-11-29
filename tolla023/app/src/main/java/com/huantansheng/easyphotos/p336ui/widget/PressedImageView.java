package com.huantansheng.easyphotos.p336ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

/* renamed from: com.huantansheng.easyphotos.ui.widget.PressedImageView */
/* loaded from: classes.dex */
public class PressedImageView extends AppCompatImageView {

    /* renamed from: c */
    private float f20406c = 0.97f;

    public PressedImageView(Context context) {
        super(context);
    }

    public PressedImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PressedImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        float f;
        super.setPressed(z);
        if (isPressed()) {
            setScaleX(this.f20406c);
            f = this.f20406c;
        } else {
            f = 1.0f;
            setScaleX(1.0f);
        }
        setScaleY(f);
    }

    public void setScaleSize(float f) {
        this.f20406c = f;
    }
}
