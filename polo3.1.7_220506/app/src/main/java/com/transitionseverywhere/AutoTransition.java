package com.transitionseverywhere;

/* loaded from: classes2.dex */
public class AutoTransition extends TransitionSet {
    public AutoTransition() {
        m11177l();
    }

    /* renamed from: l */
    public final void m11177l() {
        m11134a(1);
        m11125b(new Fade(2));
        m11125b(new ChangeBounds());
        m11125b(new Fade(1));
    }
}
