package com.pm.liquidlink.c;

/* loaded from: classes7.dex */
public class d {
    private String a;

    private d(String str) {
        this.a = str;
    }

    public static d a(Class cls) {
        String simpleName = cls.getSimpleName();
        if (simpleName.length() > 23) {
            simpleName = simpleName.substring(0, 23);
        }
        return new d(simpleName);
    }
}
