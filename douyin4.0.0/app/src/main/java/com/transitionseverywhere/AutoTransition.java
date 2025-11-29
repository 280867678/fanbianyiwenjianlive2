package com.transitionseverywhere;

import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes2.dex */
public class AutoTransition extends TransitionSet {
    public AutoTransition() {
        m4768y();
    }

    public AutoTransition(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m4768y();
    }

    /* renamed from: y */
    private void m4768y() {
        m4661a(1);
        m4638b(new Fade(2)).m4638b(new ChangeBounds()).m4638b(new Fade(1));
    }
}
