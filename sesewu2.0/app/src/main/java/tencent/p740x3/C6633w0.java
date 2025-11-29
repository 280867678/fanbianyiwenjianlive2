package tencent.p740x3;

import java.util.Locale;

/* renamed from: tencent.x3.w0 */
/* loaded from: classes.dex */
public final class C6633w0 {

    /* renamed from: b */
    public static C6633w0 f24787b;

    /* renamed from: a */
    public String f24788a;

    public C6633w0() {
        String.format(Locale.getDefault(), "Flurry_Android_%d_%d.%d.%d%s%s", 330, 13, 1, 0, "", "");
    }

    /* renamed from: a */
    public static synchronized C6633w0 m1499a() {
        C6633w0 w0Var;
        synchronized (C6633w0.class) {
            if (f24787b == null) {
                f24787b = new C6633w0();
            }
            w0Var = f24787b;
        }
        return w0Var;
    }
}
