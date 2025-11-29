package com.pm.liquidlink.p089c;

/* renamed from: com.pm.liquidlink.c.d */
public class C2719d {
    private C2719d(String str) {
    }

    /* renamed from: a */
    public static C2719d m2095a(Class cls) {
        String simpleName = cls.getSimpleName();
        if (simpleName.length() > 23) {
            simpleName = simpleName.substring(0, 23);
        }
        return new C2719d(simpleName);
    }
}
