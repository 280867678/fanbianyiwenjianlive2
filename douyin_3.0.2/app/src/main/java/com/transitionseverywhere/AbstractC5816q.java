package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.view.View;

/* compiled from: VisibilityPropagation.java */
@TargetApi(14)
/* renamed from: com.transitionseverywhere.q */
/* loaded from: classes2.dex */
public abstract class AbstractC5816q extends AbstractC5809l {

    /* renamed from: a */
    private static final String f31110a = "android:visibilityPropagation:visibility";

    /* renamed from: b */
    private static final String f31111b = "android:visibilityPropagation:center";

    /* renamed from: c */
    private static final String[] f31112c = {f31110a, f31111b};

    @Override // com.transitionseverywhere.AbstractC5809l
    /* renamed from: a */
    public void mo4578a(C5811n nVar) {
        View view = nVar.f31093a;
        Integer num = (Integer) nVar.f31094b.get("android:visibility:visibility");
        if (num == null) {
            num = Integer.valueOf(view.getVisibility());
        }
        nVar.f31094b.put(f31110a, num);
        view.getLocationOnScreen(r2);
        int[] iArr = {iArr[0] + Math.round(view.getTranslationX())};
        iArr[0] = iArr[0] + (view.getWidth() / 2);
        iArr[1] = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = iArr[1] + (view.getHeight() / 2);
        nVar.f31094b.put(f31111b, iArr);
    }

    @Override // com.transitionseverywhere.AbstractC5809l
    /* renamed from: a */
    public String[] mo4579a() {
        return f31112c;
    }

    /* renamed from: b */
    public int m4576b(C5811n nVar) {
        Integer num;
        if (nVar == null || (num = (Integer) nVar.f31094b.get(f31110a)) == null) {
            return 8;
        }
        return num.intValue();
    }

    /* renamed from: c */
    public int m4575c(C5811n nVar) {
        return m4577a(nVar, 0);
    }

    /* renamed from: d */
    public int m4574d(C5811n nVar) {
        return m4577a(nVar, 1);
    }

    /* renamed from: a */
    private static int m4577a(C5811n nVar, int i) {
        int[] iArr;
        if (nVar == null || (iArr = (int[]) nVar.f31094b.get(f31111b)) == null) {
            return -1;
        }
        return iArr[i];
    }
}
