package p063c.p118i.p187c.p190y;

/* renamed from: c.i.c.y.e */
/* loaded from: classes.dex */
public final class C2819e {

    /* renamed from: a */
    private static final int f12276a = m13660a();

    /* renamed from: a */
    private static int m13660a() {
        return m13663d(System.getProperty("java.version"));
    }

    /* renamed from: b */
    private static int m13661b(String str) {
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
    public static int m13662c() {
        return f12276a;
    }

    /* renamed from: d */
    static int m13663d(String str) {
        int m13665f = m13665f(str);
        if (m13665f == -1) {
            m13665f = m13661b(str);
        }
        if (m13665f == -1) {
            return 6;
        }
        return m13665f;
    }

    /* renamed from: e */
    public static boolean m13664e() {
        return f12276a >= 9;
    }

    /* renamed from: f */
    private static int m13665f(String str) {
        try {
            String[] split = str.split("[._]");
            int parseInt = Integer.parseInt(split[0]);
            return (parseInt != 1 || split.length <= 1) ? parseInt : Integer.parseInt(split[1]);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }
}
