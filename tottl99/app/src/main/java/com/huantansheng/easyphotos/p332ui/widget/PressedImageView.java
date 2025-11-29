package com.huantansheng.easyphotos.p332ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

/* renamed from: com.huantansheng.easyphotos.ui.widget.PressedImageView */
/* loaded from: classes.dex */
public class PressedImageView extends AppCompatImageView {

    /* renamed from: c */
    private float f20220c = 0.97f;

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
            setScaleX(this.f20220c);
            f = this.f20220c;
        } else {
            f = 1.0f;
            setScaleX(1.0f);
        }
        setScaleY(f);
    }

    public void setScaleSize(float f) {
        this.f20220c = f;
    }
}
