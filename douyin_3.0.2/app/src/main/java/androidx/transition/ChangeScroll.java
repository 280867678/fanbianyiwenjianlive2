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
    private static final String f7187a = "android:changeScroll:x";

    /* renamed from: b */
    private static final String f7188b = "android:changeScroll:y";

    /* renamed from: o */
    private static final String[] f7189o = {f7187a, f7188b};

    public ChangeScroll() {
    }

    public ChangeScroll(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo14640a(@NonNull TransitionValues xVar) {
        m31688d(xVar);
    }

    @Override // androidx.transition.Transition
    /* renamed from: b */
    public void mo14639b(@NonNull TransitionValues xVar) {
        m31688d(xVar);
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: a */
    public String[] mo31554a() {
        return f7189o;
    }

    /* renamed from: d */
    private void m31688d(TransitionValues xVar) {
        xVar.f7499a.put(f7187a, Integer.valueOf(xVar.f7500b.getScrollX()));
        xVar.f7499a.put(f7188b, Integer.valueOf(xVar.f7500b.getScrollY()));
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: a */
    public Animator mo14641a(@NonNull ViewGroup viewGroup, @Nullable TransitionValues xVar, @Nullable TransitionValues xVar2) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = null;
        if (xVar == null || xVar2 == null) {
            return null;
        }
        View view = xVar2.f7500b;
        int intValue = ((Integer) xVar.f7499a.get(f7187a)).intValue();
        int intValue2 = ((Integer) xVar2.f7499a.get(f7187a)).intValue();
        int intValue3 = ((Integer) xVar.f7499a.get(f7188b)).intValue();
        int intValue4 = ((Integer) xVar2.f7499a.get(f7188b)).intValue();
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
        return TransitionUtils.m31393a(objectAnimator, objectAnimator2);
    }
}
