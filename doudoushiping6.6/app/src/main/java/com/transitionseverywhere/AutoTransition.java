package com.transitionseverywhere;

import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes5.dex */
public class AutoTransition extends TransitionSet {
    public AutoTransition() {
        m25169y();
    }

    public AutoTransition(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m25169y();
    }

    /* renamed from: y */
    private void m25169y() {
        m25062a(1);
        m25039b(new Fade(2)).m25039b(new ChangeBounds()).m25039b(new Fade(1));
    }
}
