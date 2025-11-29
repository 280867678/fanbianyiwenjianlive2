package androidx.transition;

import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class AutoTransition extends TransitionSet {
    public AutoTransition() {
        m35704u();
    }

    public AutoTransition(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m35704u();
    }

    /* renamed from: u */
    private void m35704u() {
        m35592a(1);
        m35582a(new Fade(2)).m35582a(new ChangeBounds()).m35582a(new Fade(1));
    }
}
