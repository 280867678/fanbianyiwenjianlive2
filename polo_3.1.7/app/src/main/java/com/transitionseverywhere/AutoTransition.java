package com.transitionseverywhere;

/* loaded from: classes2.dex */
public class AutoTransition extends TransitionSet {
    public AutoTransition() {
        l();
    }

    public final void l() {
        a(1);
        b(new Fade(2));
        b(new ChangeBounds());
        b(new Fade(1));
    }
}
