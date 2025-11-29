package android.support.transition;

import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes3.dex */
public class AutoTransition extends TransitionSet {
    public AutoTransition() {
        m70870u();
    }

    public AutoTransition(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m70870u();
    }

    /* renamed from: u */
    private void m70870u() {
        m70749a(1);
        m70727b(new Fade(2)).m70727b(new ChangeBounds()).m70727b(new Fade(1));
    }
}
