package androidx.transition;

import android.view.View;

/* compiled from: VisibilityPropagation.java */
/* loaded from: classes.dex */
public abstract class n0 extends u {

    /* renamed from: a  reason: collision with root package name */
    private static final String f2019a = "android:visibilityPropagation:visibility";

    /* renamed from: b  reason: collision with root package name */
    private static final String f2020b = "android:visibilityPropagation:center";

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f2021c = {f2019a, f2020b};

    @Override // androidx.transition.u
    public void a(w wVar) {
        View view = wVar.f2070b;
        Integer num = (Integer) wVar.f2069a.get("android:visibility:visibility");
        if (num == null) {
            num = Integer.valueOf(view.getVisibility());
        }
        wVar.f2069a.put(f2019a, num);
        view.getLocationOnScreen(r2);
        int[] iArr = {iArr[0] + Math.round(view.getTranslationX())};
        iArr[0] = iArr[0] + (view.getWidth() / 2);
        iArr[1] = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = iArr[1] + (view.getHeight() / 2);
        wVar.f2069a.put(f2020b, iArr);
    }

    public int b(w wVar) {
        Integer num;
        if (wVar == null || (num = (Integer) wVar.f2069a.get(f2019a)) == null) {
            return 8;
        }
        return num.intValue();
    }

    public int c(w wVar) {
        return a(wVar, 0);
    }

    public int d(w wVar) {
        return a(wVar, 1);
    }

    @Override // androidx.transition.u
    public String[] a() {
        return f2021c;
    }

    private static int a(w wVar, int i) {
        int[] iArr;
        if (wVar == null || (iArr = (int[]) wVar.f2069a.get(f2020b)) == null) {
            return -1;
        }
        return iArr[i];
    }
}
