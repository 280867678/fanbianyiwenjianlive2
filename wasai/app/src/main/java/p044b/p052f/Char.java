package p044b.p052f;

/* renamed from: b.f.c */
/* loaded from: classes.dex */
class Char extends CharJVM {
    /* renamed from: a */
    public static final boolean m21601a(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        return Character.toUpperCase(c) == Character.toUpperCase(c2) || Character.toLowerCase(c) == Character.toLowerCase(c2);
    }
}
