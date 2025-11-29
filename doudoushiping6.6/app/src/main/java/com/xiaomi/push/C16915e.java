package com.xiaomi.push;

/* renamed from: com.xiaomi.push.e */
/* loaded from: classes3.dex */
public class C16915e {

    /* renamed from: a */
    public static final String f53121a;

    /* renamed from: b */
    public static final boolean f53122b;

    /* renamed from: c */
    public static final boolean f53123c;

    /* renamed from: d */
    public static final boolean f53124d;

    /* renamed from: e */
    public static final boolean f53125e;

    /* renamed from: f */
    public static boolean f53126f;

    /* renamed from: g */
    public static final boolean f53127g;

    /* renamed from: h */
    public static final boolean f53128h;

    /* renamed from: i */
    private static int f53129i;

    static {
        int i;
        f53121a = C17043i.f54039a ? "ONEBOX" : "@SHIP.TO.2A2FE0D7@";
        f53122b = f53121a.contains("2A2FE0D7");
        boolean z = false;
        f53123c = f53122b || "DEBUG".equalsIgnoreCase(f53121a);
        f53124d = "LOGABLE".equalsIgnoreCase(f53121a);
        f53125e = f53121a.contains("YY");
        f53126f = f53121a.equalsIgnoreCase("TEST");
        f53127g = "BETA".equalsIgnoreCase(f53121a);
        String str = f53121a;
        if (str != null && str.startsWith("RC")) {
            z = true;
        }
        f53128h = z;
        f53129i = 1;
        if (f53121a.equalsIgnoreCase("SANDBOX")) {
            i = 2;
        } else if (f53121a.equalsIgnoreCase("ONEBOX")) {
            i = 3;
        } else {
            f53129i = 1;
            return;
        }
        f53129i = i;
    }

    /* renamed from: a */
    public static void m20736a(int i) {
        f53129i = i;
    }

    /* renamed from: a */
    public static boolean m20737a() {
        return f53129i == 2;
    }

    /* renamed from: b */
    public static boolean m20735b() {
        return f53129i == 3;
    }

    /* renamed from: c */
    public static int m20734c() {
        return f53129i;
    }
}
