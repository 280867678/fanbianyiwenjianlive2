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

    /* renamed from: a */
    private static final String f8573a = "android:changeScroll:x";

    /* renamed from: b */
    private static final String f8574b = "android:changeScroll:y";

    /* renamed from: o */
    private static final String[] f8575o = {f8573a, f8574b};

    public ChangeScroll() {
    }

    public ChangeScroll(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo17225a(@NonNull TransitionValues xVar) {
        m35674d(xVar);
    }

    @Override // androidx.transition.Transition
    /* renamed from: b */
    public void mo17224b(@NonNull TransitionValues xVar) {
        m35674d(xVar);
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: a */
    public String[] mo35540a() {
        return f8575o;
    }

    /* renamed from: d */
    private void m35674d(TransitionValues xVar) {
        xVar.f8885a.put(f8573a, Integer.valueOf(xVar.f8886b.getScrollX()));
        xVar.f8885a.put(f8574b, Integer.valueOf(xVar.f8886b.getScrollY()));
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: a */
    public Animator mo17226a(@NonNull ViewGroup viewGroup, @Nullable TransitionValues xVar, @Nullable TransitionValues xVar2) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = null;
        if (xVar == null || xVar2 == null) {
            return null;
        }
        View view = xVar2.f8886b;
        int intValue = ((Integer) xVar.f8885a.get(f8573a)).intValue();
        int intValue2 = ((Integer) xVar2.f8885a.get(f8573a)).intValue();
        int intValue3 = ((Integer) xVar.f8885a.get(f8574b)).intValue();
        int intValue4 = ((Integer) xVar2.f8885a.get(f8574b)).intValue();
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
        return TransitionUtils.m35379a(objectAnimator, objectAnimator2);
    }
}
