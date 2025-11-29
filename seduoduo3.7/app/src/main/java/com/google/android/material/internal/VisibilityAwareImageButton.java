package com.google.android.material.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes.dex */
public class VisibilityAwareImageButton extends ImageButton {

    /* renamed from: a */
    public int f23124a;

    public VisibilityAwareImageButton(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m20470a(int i, boolean z) {
        super.setVisibility(i);
        if (z) {
            this.f23124a = i;
        }
    }

    public final int getUserSetVisibility() {
        return this.f23124a;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        m20470a(i, true);
    }

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f23124a = getVisibility();
    }
}
