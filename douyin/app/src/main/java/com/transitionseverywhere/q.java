package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.view.View;

/* compiled from: VisibilityPropagation.java */
@TargetApi(14)
/* loaded from: classes2.dex */
public abstract class q extends l {

    /* renamed from: a  reason: collision with root package name */
    private static final String f9687a = "android:visibilityPropagation:visibility";

    /* renamed from: b  reason: collision with root package name */
    private static final String f9688b = "android:visibilityPropagation:center";

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f9689c = {f9687a, f9688b};

    @Override // com.transitionseverywhere.l
    public void a(n nVar) {
        View view = nVar.f9679a;
        Integer num = (Integer) nVar.f9680b.get("android:visibility:visibility");
        if (num == null) {
            num = Integer.valueOf(view.getVisibility());
        }
        nVar.f9680b.put(f9687a, num);
        view.getLocationOnScreen(r2);
        int[] iArr = {iArr[0] + Math.round(view.getTranslationX())};
        iArr[0] = iArr[0] + (view.getWidth() / 2);
        iArr[1] = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = iArr[1] + (view.getHeight() / 2);
        nVar.f9680b.put(f9688b, iArr);
    }

    public int b(n nVar) {
        Integer num;
        if (nVar == null || (num = (Integer) nVar.f9680b.get(f9687a)) == null) {
            return 8;
        }
        return num.intValue();
    }

    public int c(n nVar) {
        return a(nVar, 0);
    }

    public int d(n nVar) {
        return a(nVar, 1);
    }

    @Override // com.transitionseverywhere.l
    public String[] a() {
        return f9689c;
    }

    private static int a(n nVar, int i) {
        int[] iArr;
        if (nVar == null || (iArr = (int[]) nVar.f9680b.get(f9688b)) == null) {
            return -1;
        }
        return iArr[i];
    }
}
