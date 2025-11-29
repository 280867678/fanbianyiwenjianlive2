package com.tencent.qmsp.sdk.g.g;

import android.content.Context;

/* loaded from: classes2.dex */
public class b {
    public static String a(Context context) {
        if (a.f6684a) {
            return e.f6690f.a(a.a(context), "AUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    public static boolean a() {
        if (a.f6684a) {
            return a.f6685b;
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    public static String b(Context context) {
        if (a.f6684a) {
            return e.f6690f.a(a.a(context), "OUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    public static void c(Context context) {
        a.f6685b = e.f6690f.a(a.a(context));
        a.f6684a = true;
    }
}
