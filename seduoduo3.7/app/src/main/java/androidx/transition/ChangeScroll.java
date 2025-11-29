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

    /* renamed from: K */
    public static final String[] f5968K = {"android:changeScroll:x", "android:changeScroll:y"};

    public ChangeScroll() {
    }

    @Override // androidx.transition.Transition
    /* renamed from: a */
    public void mo7450a(@NonNull TransitionValues transitionValues) {
        m36615d(transitionValues);
    }

    @Override // androidx.transition.Transition
    /* renamed from: c */
    public void mo7449c(@NonNull TransitionValues transitionValues) {
        m36615d(transitionValues);
    }

    /* renamed from: d */
    public final void m36615d(TransitionValues transitionValues) {
        transitionValues.f6135a.put("android:changeScroll:x", Integer.valueOf(transitionValues.f6136b.getScrollX()));
        transitionValues.f6135a.put("android:changeScroll:y", Integer.valueOf(transitionValues.f6136b.getScrollY()));
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: p */
    public String[] mo7447p() {
        return f5968K;
    }

    public ChangeScroll(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.transition.Transition
    @Nullable
    /* renamed from: a */
    public Animator mo7451a(@NonNull ViewGroup viewGroup, @Nullable TransitionValues transitionValues, @Nullable TransitionValues transitionValues2) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = null;
        if (transitionValues == null || transitionValues2 == null) {
            return null;
        }
        View view = transitionValues2.f6136b;
        int intValue = ((Integer) transitionValues.f6135a.get("android:changeScroll:x")).intValue();
        int intValue2 = ((Integer) transitionValues2.f6135a.get("android:changeScroll:x")).intValue();
        int intValue3 = ((Integer) transitionValues.f6135a.get("android:changeScroll:y")).intValue();
        int intValue4 = ((Integer) transitionValues2.f6135a.get("android:changeScroll:y")).intValue();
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
        return TransitionUtils.m36465a(objectAnimator, objectAnimator2);
    }
}
