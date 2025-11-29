package com.transitionseverywhere;

import android.annotation.TargetApi;
import android.view.View;

@TargetApi(14)
/* renamed from: com.transitionseverywhere.q */
/* loaded from: classes5.dex */
public abstract class AbstractC15896q extends AbstractC15889l {

    /* renamed from: a */
    private static final String f49414a = "android:visibilityPropagation:visibility";

    /* renamed from: b */
    private static final String f49415b = "android:visibilityPropagation:center";

    /* renamed from: c */
    private static final String[] f49416c = {f49414a, f49415b};

    @Override // com.transitionseverywhere.AbstractC15889l
    /* renamed from: a */
    public void mo24896a(C15891n nVar) {
        View view = nVar.f49397a;
        Integer num = (Integer) nVar.f49398b.get("android:visibility:visibility");
        if (num == null) {
            num = Integer.valueOf(view.getVisibility());
        }
        nVar.f49398b.put(f49414a, num);
        view.getLocationOnScreen(r2);
        int[] iArr = {iArr[0] + Math.round(view.getTranslationX())};
        iArr[0] = iArr[0] + (view.getWidth() / 2);
        iArr[1] = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = iArr[1] + (view.getHeight() / 2);
        nVar.f49398b.put(f49415b, iArr);
    }

    @Override // com.transitionseverywhere.AbstractC15889l
    /* renamed from: a */
    public String[] mo24897a() {
        return f49416c;
    }

    /* renamed from: b */
    public int m24894b(C15891n nVar) {
        Integer num;
        if (nVar == null || (num = (Integer) nVar.f49398b.get(f49414a)) == null) {
            return 8;
        }
        return num.intValue();
    }

    /* renamed from: c */
    public int m24893c(C15891n nVar) {
        return m24895a(nVar, 0);
    }

    /* renamed from: d */
    public int m24892d(C15891n nVar) {
        return m24895a(nVar, 1);
    }

    /* renamed from: a */
    private static int m24895a(C15891n nVar, int i) {
        int[] iArr;
        if (nVar == null || (iArr = (int[]) nVar.f49398b.get(f49415b)) == null) {
            return -1;
        }
        return iArr[i];
    }
}
