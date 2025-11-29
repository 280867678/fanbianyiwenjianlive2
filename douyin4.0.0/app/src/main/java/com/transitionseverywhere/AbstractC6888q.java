package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.view.View;

/* compiled from: VisibilityPropagation.java */
@TargetApi(14)
/* renamed from: com.transitionseverywhere.q */
/* loaded from: classes2.dex */
public abstract class AbstractC6888q extends AbstractC6881l {

    /* renamed from: a */
    private static final String f34743a = "android:visibilityPropagation:visibility";

    /* renamed from: b */
    private static final String f34744b = "android:visibilityPropagation:center";

    /* renamed from: c */
    private static final String[] f34745c = {f34743a, f34744b};

    @Override // com.transitionseverywhere.AbstractC6881l
    /* renamed from: a */
    public void mo4494a(C6883n nVar) {
        View view = nVar.f34726a;
        Integer num = (Integer) nVar.f34727b.get("android:visibility:visibility");
        if (num == null) {
            num = Integer.valueOf(view.getVisibility());
        }
        nVar.f34727b.put(f34743a, num);
        view.getLocationOnScreen(r2);
        int[] iArr = {iArr[0] + Math.round(view.getTranslationX())};
        iArr[0] = iArr[0] + (view.getWidth() / 2);
        iArr[1] = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = iArr[1] + (view.getHeight() / 2);
        nVar.f34727b.put(f34744b, iArr);
    }

    @Override // com.transitionseverywhere.AbstractC6881l
    /* renamed from: a */
    public String[] mo4495a() {
        return f34745c;
    }

    /* renamed from: b */
    public int m4492b(C6883n nVar) {
        Integer num;
        if (nVar == null || (num = (Integer) nVar.f34727b.get(f34743a)) == null) {
            return 8;
        }
        return num.intValue();
    }

    /* renamed from: c */
    public int m4491c(C6883n nVar) {
        return m4493a(nVar, 0);
    }

    /* renamed from: d */
    public int m4490d(C6883n nVar) {
        return m4493a(nVar, 1);
    }

    /* renamed from: a */
    private static int m4493a(C6883n nVar, int i) {
        int[] iArr;
        if (nVar == null || (iArr = (int[]) nVar.f34727b.get(f34744b)) == null) {
            return -1;
        }
        return iArr[i];
    }
}
