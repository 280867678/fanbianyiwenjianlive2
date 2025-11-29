package androidx.transition;

import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class AutoTransition extends TransitionSet {
    public AutoTransition() {
        m36645u();
    }

    /* renamed from: u */
    public final void m36645u() {
        m36472c(1);
        m36480a(new Fade(2)).m36480a(new ChangeBounds()).m36480a(new Fade(1));
    }

    public AutoTransition(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m36645u();
    }
}
