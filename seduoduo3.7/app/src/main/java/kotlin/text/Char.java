package kotlin.text;

/* renamed from: kotlin.text.CharsKt__CharKt */
/* loaded from: classes.dex */
public class Char extends CharJVM {
    /* renamed from: a */
    public static final boolean m3738a(char c, char c2, boolean z) {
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
