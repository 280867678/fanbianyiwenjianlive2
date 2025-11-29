package com.xiaomi.push;

/* renamed from: com.xiaomi.push.ab */
/* loaded from: classes2.dex */
public class C6295ab {

    /* renamed from: a */
    private static int f23978a;

    /* renamed from: a */
    public static final String f23979a;

    /* renamed from: a */
    public static final boolean f23980a;

    /* renamed from: b */
    public static final boolean f23981b;

    /* renamed from: c */
    public static final boolean f23982c;

    /* renamed from: d */
    public static final boolean f23983d;

    /* renamed from: e */
    public static boolean f23984e;

    /* renamed from: f */
    public static final boolean f23985f;

    /* renamed from: g */
    public static final boolean f23986g;

    static {
        int i;
        f23979a = C6298ae.f23988a ? "ONEBOX" : "@SHIP.TO.2A2FE0D7@";
        f23980a = f23979a.contains("2A2FE0D7");
        boolean z = false;
        f23981b = f23980a || "DEBUG".equalsIgnoreCase(f23979a);
        f23982c = "LOGABLE".equalsIgnoreCase(f23979a);
        f23983d = f23979a.contains("YY");
        f23984e = f23979a.equalsIgnoreCase("TEST");
        f23985f = "BETA".equalsIgnoreCase(f23979a);
        String str = f23979a;
        if (str != null && str.startsWith("RC")) {
            z = true;
        }
        f23986g = z;
        f23978a = 1;
        if (f23979a.equalsIgnoreCase("SANDBOX")) {
            i = 2;
        } else if (f23979a.equalsIgnoreCase("ONEBOX")) {
            i = 3;
        } else {
            f23978a = 1;
            return;
        }
        f23978a = i;
    }

    /* renamed from: a */
    public static int m2700a() {
        return f23978a;
    }

    /* renamed from: a */
    public static void m2698a(int i) {
        f23978a = i;
    }

    /* renamed from: a */
    public static boolean m2699a() {
        return f23978a == 2;
    }

    /* renamed from: b */
    public static boolean m2697b() {
        return f23978a == 3;
    }
}
