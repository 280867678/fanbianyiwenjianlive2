package p063c.p219j.p220a.p233q.p234a;

/* renamed from: c.j.a.q.a.a */
/* loaded from: classes.dex */
public class C3115a {
    /* renamed from: a */
    public static boolean m14769a(int i) {
        return m14770b(i) > 200;
    }

    /* renamed from: b */
    public static int m14770b(int i) {
        return (((((i & 16711680) >> 16) * 38) + (((65280 & i) >> 8) * 75)) + ((i & 255) * 15)) >> 7;
    }
}
