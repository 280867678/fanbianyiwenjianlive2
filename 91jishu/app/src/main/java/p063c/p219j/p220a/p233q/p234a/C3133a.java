package p063c.p219j.p220a.p233q.p234a;

/* renamed from: c.j.a.q.a.a */
/* loaded from: classes.dex */
public class C3133a {
    /* renamed from: a */
    public static boolean m14995a(int i) {
        return m14994b(i) > 200;
    }

    /* renamed from: b */
    public static int m14994b(int i) {
        return (((((i & 16711680) >> 16) * 38) + (((65280 & i) >> 8) * 75)) + ((i & 255) * 15)) >> 7;
    }
}
