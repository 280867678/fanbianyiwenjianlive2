package com.transitionseverywhere;

import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes2.dex */
public class AutoTransition extends TransitionSet {
    public AutoTransition() {
        m4852y();
    }

    public AutoTransition(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m4852y();
    }

    /* renamed from: y */
    private void m4852y() {
        m4745a(1);
        m4722b(new Fade(2)).m4722b(new ChangeBounds()).m4722b(new Fade(1));
    }
}
