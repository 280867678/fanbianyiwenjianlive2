package androidx.transition;

import android.view.View;

/* renamed from: androidx.transition.ao */
/* loaded from: classes.dex */
public abstract class VisibilityPropagation extends TransitionPropagation {

    /* renamed from: a */
    private static final String f7385a = "android:visibilityPropagation:visibility";

    /* renamed from: b */
    private static final String f7386b = "android:visibilityPropagation:center";

    /* renamed from: c */
    private static final String[] f7387c = {f7385a, f7386b};

    @Override // androidx.transition.TransitionPropagation
    /* renamed from: a */
    public void mo31394a(TransitionValues xVar) {
        View view = xVar.f7500b;
        Integer num = (Integer) xVar.f7499a.get("android:visibility:visibility");
        if (num == null) {
            num = Integer.valueOf(view.getVisibility());
        }
        xVar.f7499a.put(f7385a, num);
        view.getLocationOnScreen(r2);
        int[] iArr = {iArr[0] + Math.round(view.getTranslationX())};
        iArr[0] = iArr[0] + (view.getWidth() / 2);
        iArr[1] = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = iArr[1] + (view.getHeight() / 2);
        xVar.f7499a.put(f7386b, iArr);
    }

    @Override // androidx.transition.TransitionPropagation
    /* renamed from: a */
    public String[] mo31396a() {
        return f7387c;
    }

    /* renamed from: b */
    public int m31482b(TransitionValues xVar) {
        Integer num;
        if (xVar == null || (num = (Integer) xVar.f7499a.get(f7385a)) == null) {
            return 8;
        }
        return num.intValue();
    }

    /* renamed from: c */
    public int m31481c(TransitionValues xVar) {
        return m31483a(xVar, 0);
    }

    /* renamed from: d */
    public int m31480d(TransitionValues xVar) {
        return m31483a(xVar, 1);
    }

    /* renamed from: a */
    private static int m31483a(TransitionValues xVar, int i) {
        int[] iArr;
        if (xVar == null || (iArr = (int[]) xVar.f7499a.get(f7386b)) == null) {
            return -1;
        }
        return iArr[i];
    }
}
