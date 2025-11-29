package androidx.transition;

import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class AutoTransition extends TransitionSet {
    public AutoTransition() {
        m31718u();
    }

    public AutoTransition(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m31718u();
    }

    /* renamed from: u */
    private void m31718u() {
        m31606a(1);
        m31596a(new Fade(2)).m31596a(new ChangeBounds()).m31596a(new Fade(1));
    }
}
