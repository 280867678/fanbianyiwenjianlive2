package androidx.transition;

import android.view.View;

/* loaded from: classes.dex */
public abstract class VisibilityPropagation extends TransitionPropagation {

    /* renamed from: a */
    public static final String[] f6199a = {"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};

    @Override // androidx.transition.TransitionPropagation
    /* renamed from: a */
    public void mo36405a(TransitionValues transitionValues) {
        View view = transitionValues.f6136b;
        Integer num = (Integer) transitionValues.f6135a.get("android:visibility:visibility");
        if (num == null) {
            num = Integer.valueOf(view.getVisibility());
        }
        transitionValues.f6135a.put("android:visibilityPropagation:visibility", num);
        view.getLocationOnScreen(r2);
        int[] iArr = {iArr[0] + Math.round(view.getTranslationX())};
        iArr[0] = iArr[0] + (view.getWidth() / 2);
        iArr[1] = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = iArr[1] + (view.getHeight() / 2);
        transitionValues.f6135a.put("android:visibilityPropagation:center", iArr);
    }

    /* renamed from: b */
    public int m36403b(TransitionValues transitionValues) {
        Integer num;
        if (transitionValues == null || (num = (Integer) transitionValues.f6135a.get("android:visibilityPropagation:visibility")) == null) {
            return 8;
        }
        return num.intValue();
    }

    /* renamed from: c */
    public int m36402c(TransitionValues transitionValues) {
        return m36404a(transitionValues, 0);
    }

    /* renamed from: d */
    public int m36401d(TransitionValues transitionValues) {
        return m36404a(transitionValues, 1);
    }

    @Override // androidx.transition.TransitionPropagation
    /* renamed from: a */
    public String[] mo36406a() {
        return f6199a;
    }

    /* renamed from: a */
    public static int m36404a(TransitionValues transitionValues, int i) {
        int[] iArr;
        if (transitionValues == null || (iArr = (int[]) transitionValues.f6135a.get("android:visibilityPropagation:center")) == null) {
            return -1;
        }
        return iArr[i];
    }
}
