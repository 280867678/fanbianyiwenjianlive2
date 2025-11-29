package d.i.a.a;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static int f9533a = 255;

    public static String a() {
        int i2 = f9533a;
        return i2 != 0 ? i2 != 2 ? i2 != 3 ? "" : "https://bds-va.byteoversea.com" : "https://bds-sg.byteoversea.com" : "https://bds.snssdk.com";
    }

    public static synchronized void a(int i2) {
        synchronized (a.class) {
            f9533a = i2;
        }
    }

    public static String b() {
        int i2 = f9533a;
        return i2 != 0 ? i2 != 2 ? i2 != 3 ? "" : "https://sdfp-va.byteoversea.com" : "https://sdfp-sg.byteoversea.com" : "https://sdfp.snssdk.com";
    }
}
