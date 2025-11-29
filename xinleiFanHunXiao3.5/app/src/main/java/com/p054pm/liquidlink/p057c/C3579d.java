package com.p054pm.liquidlink.p057c;

/* renamed from: com.pm.liquidlink.c.d */
/* loaded from: classes8.dex */
public class C3579d {

    /* renamed from: a */
    private String f1496a;

    private C3579d(String str) {
        this.f1496a = str;
    }

    /* renamed from: a */
    public static C3579d m1260a(Class cls) {
        String simpleName = cls.getSimpleName();
        if (simpleName.length() > 23) {
            simpleName = simpleName.substring(0, 23);
        }
        return new C3579d(simpleName);
    }
}
