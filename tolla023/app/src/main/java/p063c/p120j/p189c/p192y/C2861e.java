package p063c.p120j.p189c.p192y;

/* renamed from: c.j.c.y.e */
/* loaded from: classes.dex */
public final class C2861e {

    /* renamed from: a */
    private static final int f12310a = m16950a();

    /* renamed from: a */
    private static int m16950a() {
        return m16947d(System.getProperty("java.version"));
    }

    /* renamed from: b */
    private static int m16949b(String str) {
        try {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (!Character.isDigit(charAt)) {
                    break;
                }
                sb.append(charAt);
            }
            return Integer.parseInt(sb.toString());
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    /* renamed from: c */
    public static int m16948c() {
        return f12310a;
    }

    /* renamed from: d */
    static int m16947d(String str) {
        int m16945f = m16945f(str);
        if (m16945f == -1) {
            m16945f = m16949b(str);
        }
        if (m16945f == -1) {
            return 6;
        }
        return m16945f;
    }

    /* renamed from: e */
    public static boolean m16946e() {
        return f12310a >= 9;
    }

    /* renamed from: f */
    private static int m16945f(String str) {
        try {
            String[] split = str.split("[._]");
            int parseInt = Integer.parseInt(split[0]);
            return (parseInt != 1 || split.length <= 1) ? parseInt : Integer.parseInt(split[1]);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }
}
