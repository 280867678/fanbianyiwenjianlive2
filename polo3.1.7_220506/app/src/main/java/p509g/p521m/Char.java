package p509g.p521m;

/* renamed from: g.m.b */
/* loaded from: classes2.dex */
public class Char extends CharJVM {
    /* renamed from: a */
    public static final boolean m341a(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        return Character.toUpperCase(c) == Character.toUpperCase(c2) || Character.toLowerCase(c) == Character.toLowerCase(c2);
    }
}
