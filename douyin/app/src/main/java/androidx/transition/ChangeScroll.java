package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public class ChangeScroll extends Transition {
    private static final String k1 = "android:changeScroll:x";
    private static final String l1 = "android:changeScroll:y";
    private static final String[] m1 = {k1, l1};

    public ChangeScroll() {
    }

    private void d(w wVar) {
        wVar.f2069a.put(k1, Integer.valueOf(wVar.f2070b.getScrollX()));
        wVar.f2069a.put(l1, Integer.valueOf(wVar.f2070b.getScrollY()));
    }

    @Override // androidx.transition.Transition
    public void a(@NonNull w wVar) {
        d(wVar);
    }

    @Override // androidx.transition.Transition
    public void c(@NonNull w wVar) {
        d(wVar);
    }

    @Override // androidx.transition.Transition
    @Nullable
    public String[] p() {
        return m1;
    }

    public ChangeScroll(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.transition.Transition
    @Nullable
    public Animator a(@NonNull ViewGroup viewGroup, @Nullable w wVar, @Nullable w wVar2) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = null;
        if (wVar == null || wVar2 == null) {
            return null;
        }
        View view = wVar2.f2070b;
        int intValue = ((Integer) wVar.f2069a.get(k1)).intValue();
        int intValue2 = ((Integer) wVar2.f2069a.get(k1)).intValue();
        int intValue3 = ((Integer) wVar.f2069a.get(l1)).intValue();
        int intValue4 = ((Integer) wVar2.f2069a.get(l1)).intValue();
        if (intValue != intValue2) {
            view.setScrollX(intValue);
            objectAnimator = ObjectAnimator.ofInt(view, "scrollX", intValue, intValue2);
        } else {
            objectAnimator = null;
        }
        if (intValue3 != intValue4) {
            view.setScrollY(intValue3);
            objectAnimator2 = ObjectAnimator.ofInt(view, "scrollY", intValue3, intValue4);
        }
        return v.a(objectAnimator, objectAnimator2);
    }
}
