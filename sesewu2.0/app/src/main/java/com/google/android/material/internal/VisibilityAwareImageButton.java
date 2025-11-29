package com.google.android.material.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes.dex */
public class VisibilityAwareImageButton extends ImageButton {

    /* renamed from: a */
    public int f2283a;

    public VisibilityAwareImageButton(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public final void m11753b(int i, boolean z) {
        super.setVisibility(i);
        if (z) {
            this.f2283a = i;
        }
    }

    public final int getUserSetVisibility() {
        return this.f2283a;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.f2283a = i;
    }

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2283a = getVisibility();
    }
}
