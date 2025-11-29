package com.p054pm.liquidlink.p057c;

/* renamed from: com.pm.liquidlink.c.d */
/* loaded from: classes7.dex */
public class C3591d {

    /* renamed from: a */
    private String f1497a;

    private C3591d(String str) {
        this.f1497a = str;
    }

    /* renamed from: a */
    public static C3591d m1387a(Class cls) {
        String simpleName = cls.getSimpleName();
        if (simpleName.length() > 23) {
            simpleName = simpleName.substring(0, 23);
        }
        return new C3591d(simpleName);
    }
}
