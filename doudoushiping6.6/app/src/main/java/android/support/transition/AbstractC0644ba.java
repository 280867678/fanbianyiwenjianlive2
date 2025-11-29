package android.support.transition;

import android.view.View;

/* renamed from: android.support.transition.ba */
/* loaded from: classes3.dex */
public abstract class AbstractC0644ba extends AbstractC0615af {

    /* renamed from: a */
    private static final String f2695a = "android:visibilityPropagation:visibility";

    /* renamed from: b */
    private static final String f2696b = "android:visibilityPropagation:center";

    /* renamed from: c */
    private static final String[] f2697c = {f2695a, f2696b};

    @Override // android.support.transition.AbstractC0615af
    /* renamed from: a */
    public void mo70580a(C0618ah ahVar) {
        View view = ahVar.f2643b;
        Integer num = (Integer) ahVar.f2642a.get("android:visibility:visibility");
        if (num == null) {
            num = Integer.valueOf(view.getVisibility());
        }
        ahVar.f2642a.put(f2695a, num);
        view.getLocationOnScreen(r2);
        int[] iArr = {iArr[0] + Math.round(view.getTranslationX())};
        iArr[0] = iArr[0] + (view.getWidth() / 2);
        iArr[1] = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = iArr[1] + (view.getHeight() / 2);
        ahVar.f2642a.put(f2696b, iArr);
    }

    @Override // android.support.transition.AbstractC0615af
    /* renamed from: a */
    public String[] mo70581a() {
        return f2697c;
    }

    /* renamed from: b */
    public int m70578b(C0618ah ahVar) {
        Integer num;
        if (ahVar == null || (num = (Integer) ahVar.f2642a.get(f2695a)) == null) {
            return 8;
        }
        return num.intValue();
    }

    /* renamed from: c */
    public int m70577c(C0618ah ahVar) {
        return m70579a(ahVar, 0);
    }

    /* renamed from: d */
    public int m70576d(C0618ah ahVar) {
        return m70579a(ahVar, 1);
    }

    /* renamed from: a */
    private static int m70579a(C0618ah ahVar, int i) {
        int[] iArr;
        if (ahVar == null || (iArr = (int[]) ahVar.f2642a.get(f2696b)) == null) {
            return -1;
        }
        return iArr[i];
    }
}
