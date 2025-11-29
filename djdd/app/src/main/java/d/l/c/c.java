package d.l.c;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static final String f10099a;

    /* renamed from: a  reason: collision with other field name */
    public static final boolean f42a;

    /* renamed from: b  reason: collision with root package name */
    public static final boolean f10100b;

    /* renamed from: c  reason: collision with root package name */
    public static final boolean f10101c;

    /* renamed from: d  reason: collision with root package name */
    public static final boolean f10102d;

    /* renamed from: e  reason: collision with root package name */
    public static boolean f10103e;

    /* renamed from: f  reason: collision with root package name */
    public static final boolean f10104f;

    /* renamed from: g  reason: collision with root package name */
    public static final boolean f10105g;

    /* renamed from: h  reason: collision with root package name */
    private static int f10106h;

    static {
        int i2;
        f10099a = f.f43a ? "ONEBOX" : "@SHIP.TO.2A2FE0D7@";
        f42a = f10099a.contains("2A2FE0D7");
        boolean z = false;
        f10100b = f42a || "DEBUG".equalsIgnoreCase(f10099a);
        f10101c = "LOGABLE".equalsIgnoreCase(f10099a);
        f10102d = f10099a.contains("YY");
        f10103e = f10099a.equalsIgnoreCase("TEST");
        f10104f = "BETA".equalsIgnoreCase(f10099a);
        String str = f10099a;
        if (str != null && str.startsWith("RC")) {
            z = true;
        }
        f10105g = z;
        f10106h = 1;
        if (f10099a.equalsIgnoreCase("SANDBOX")) {
            i2 = 2;
        } else if (f10099a.equalsIgnoreCase("ONEBOX")) {
            i2 = 3;
        } else {
            f10106h = 1;
            return;
        }
        f10106h = i2;
    }

    public static int a() {
        return f10106h;
    }

    public static void a(int i2) {
        f10106h = i2;
    }

    /* renamed from: a  reason: collision with other method in class */
    public static boolean m5654a() {
        return f10106h == 2;
    }

    public static boolean b() {
        return f10106h == 3;
    }
}
