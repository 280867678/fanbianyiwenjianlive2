package com.pm.liquidlink.c;

/* loaded from: classes3.dex */
public class d {
    private d(String str) {
    }

    public static d a(Class cls) {
        String simpleName = cls.getSimpleName();
        if (simpleName.length() > 23) {
            simpleName = simpleName.substring(0, 23);
        }
        return new d(simpleName);
    }
}
