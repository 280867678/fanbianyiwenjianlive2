package p063c.p221k.p222a.p235q.p236a;

/* renamed from: c.k.a.q.a.a */
/* loaded from: classes.dex */
public class C3157a {
    /* renamed from: a */
    public static boolean m15996a(int i) {
        return m15995b(i) > 200;
    }

    /* renamed from: b */
    public static int m15995b(int i) {
        return (((((i & 16711680) >> 16) * 38) + (((65280 & i) >> 8) * 75)) + ((i & 255) * 15)) >> 7;
    }
}
