package com.amazonaws;

import e.a.n.f.b;
import e.a.n.f.c;

/* loaded from: classes.dex */
public enum ServiceNameFactory {
    ;

    public static String getServiceName(String str) {
        b a2 = c.a.a().a(str);
        if (a2 == null) {
            return null;
        }
        return a2.a();
    }
}
