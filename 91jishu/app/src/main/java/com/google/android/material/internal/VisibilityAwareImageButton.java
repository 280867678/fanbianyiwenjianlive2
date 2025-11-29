package com.google.android.material.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: classes.dex */
public class VisibilityAwareImageButton extends ImageButton {

    /* renamed from: a */
    private int f18818a;

    public VisibilityAwareImageButton(Context context) {
        this(context, null);
    }

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VisibilityAwareImageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f18818a = getVisibility();
    }

    /* renamed from: a */
    public final void m9468a(int i, boolean z) {
        super.setVisibility(i);
        if (z) {
            this.f18818a = i;
        }
    }

    public final int getUserSetVisibility() {
        return this.f18818a;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        m9468a(i, true);
    }
}
