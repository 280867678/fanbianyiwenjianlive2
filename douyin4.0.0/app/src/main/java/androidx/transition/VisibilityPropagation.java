package androidx.transition;

import android.view.View;

/* renamed from: androidx.transition.ao */
/* loaded from: classes.dex */
public abstract class VisibilityPropagation extends TransitionPropagation {

    /* renamed from: a */
    private static final String f8771a = "android:visibilityPropagation:visibility";

    /* renamed from: b */
    private static final String f8772b = "android:visibilityPropagation:center";

    /* renamed from: c */
    private static final String[] f8773c = {f8771a, f8772b};

    @Override // androidx.transition.TransitionPropagation
    /* renamed from: a */
    public void mo35380a(TransitionValues xVar) {
        View view = xVar.f8886b;
        Integer num = (Integer) xVar.f8885a.get("android:visibility:visibility");
        if (num == null) {
            num = Integer.valueOf(view.getVisibility());
        }
        xVar.f8885a.put(f8771a, num);
        view.getLocationOnScreen(r2);
        int[] iArr = {iArr[0] + Math.round(view.getTranslationX())};
        iArr[0] = iArr[0] + (view.getWidth() / 2);
        iArr[1] = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = iArr[1] + (view.getHeight() / 2);
        xVar.f8885a.put(f8772b, iArr);
    }

    @Override // androidx.transition.TransitionPropagation
    /* renamed from: a */
    public String[] mo35382a() {
        return f8773c;
    }

    /* renamed from: b */
    public int m35468b(TransitionValues xVar) {
        Integer num;
        if (xVar == null || (num = (Integer) xVar.f8885a.get(f8771a)) == null) {
            return 8;
        }
        return num.intValue();
    }

    /* renamed from: c */
    public int m35467c(TransitionValues xVar) {
        return m35469a(xVar, 0);
    }

    /* renamed from: d */
    public int m35466d(TransitionValues xVar) {
        return m35469a(xVar, 1);
    }

    /* renamed from: a */
    private static int m35469a(TransitionValues xVar, int i) {
        int[] iArr;
        if (xVar == null || (iArr = (int[]) xVar.f8885a.get(f8772b)) == null) {
            return -1;
        }
        return iArr[i];
    }
}
