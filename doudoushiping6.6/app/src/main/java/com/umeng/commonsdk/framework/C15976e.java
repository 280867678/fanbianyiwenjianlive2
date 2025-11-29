package com.umeng.commonsdk.framework;

import android.content.Context;
import java.util.HashMap;

/* renamed from: com.umeng.commonsdk.framework.e */
/* loaded from: classes3.dex */
public class C15976e {

    /* renamed from: a */
    public static final String f49579a = "analytics";

    /* renamed from: b */
    public static final String f49580b = "push";

    /* renamed from: c */
    public static final String f49581c = "share";

    /* renamed from: d */
    public static final String f49582d = "internal";

    /* renamed from: e */
    private static HashMap<String, UMLogDataProtocol> f49583e = null;

    /* renamed from: f */
    private static Context f49584f = null;

    /* renamed from: g */
    private static final int f49585g = 16385;

    /* renamed from: h */
    private static final int f49586h = 20480;

    /* renamed from: i */
    private static final int f49587i = 24577;

    /* renamed from: j */
    private static final int f49588j = 28672;

    /* renamed from: k */
    private static final int f49589k = 32769;

    /* renamed from: l */
    private static final int f49590l = 36864;

    /* renamed from: a */
    public static String m24654a(int i) {
        String str = (i < f49585g || i > 20480) ? "analytics" : "push";
        if (i >= 24577 && i <= f49588j) {
            str = "share";
        }
        return (i < 32769 || i > f49590l) ? str : f49582d;
    }

    /* renamed from: a */
    public static boolean m24653a(int i, UMLogDataProtocol uMLogDataProtocol) {
        if (f49583e == null) {
            f49583e = new HashMap<>();
        }
        String a = m24654a(i);
        if (f49583e.containsKey(a)) {
            return true;
        }
        if (!m24655a().getPackageName().equals(C15973d.m24674a(m24655a().getApplicationContext()))) {
            return false;
        }
        f49583e.put(a, uMLogDataProtocol);
        return true;
    }

    /* renamed from: a */
    public static void m24652a(Context context) {
        if (f49584f == null) {
            f49584f = context.getApplicationContext();
        }
    }

    /* renamed from: a */
    public static UMLogDataProtocol m24651a(String str) {
        if (f49583e.containsKey(str)) {
            return f49583e.get(str);
        }
        return null;
    }

    /* renamed from: a */
    public static Context m24655a() {
        return f49584f;
    }
}
