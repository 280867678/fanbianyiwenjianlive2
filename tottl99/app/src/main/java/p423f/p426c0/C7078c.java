package p423f.p426c0;

/* renamed from: f.c0.c */
/* loaded from: classes2.dex */
class C7078c extends C7077b {
    /* renamed from: d */
    public static final boolean m30259d(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c2);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }
}
