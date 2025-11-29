package com.umeng.commonsdk.framework;

import android.content.Context;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class UMModuleRegister {

    /* renamed from: a */
    public static HashMap<String, UMLogDataProtocol> f34422a;

    /* renamed from: b */
    public static Context f34423b;

    /* renamed from: a */
    public static String m7072a(int i) {
        String str = (i < 16385 || i > 20480) ? "analytics" : "push";
        if (i >= 24577 && i <= 28672) {
            str = "share";
        }
        if (i >= 32769 && i <= 36864) {
            str = "internal";
        }
        return (i < 36945 || i > 37120) ? str : "process";
    }

    /* renamed from: a */
    public static boolean m7071a(int i, UMLogDataProtocol uMLogDataProtocol) {
        if (f34422a == null) {
            f34422a = new HashMap<>();
        }
        String a = m7072a(i);
        if (f34422a.containsKey(a)) {
            return true;
        }
        f34422a.put(a, uMLogDataProtocol);
        return true;
    }

    /* renamed from: a */
    public static void m7070a(Context context) {
        if (f34423b == null) {
            f34423b = context.getApplicationContext();
        }
    }

    /* renamed from: a */
    public static UMLogDataProtocol m7069a(String str) {
        if (f34422a.containsKey(str)) {
            return f34422a.get(str);
        }
        return null;
    }

    /* renamed from: a */
    public static Context m7073a() {
        return f34423b;
    }
}
