package kotlin.text;

import kotlin.PublishedApi;
import kotlin.ranges.IntRange;

/* renamed from: kotlin.text.CharsKt__CharJVMKt */
/* loaded from: classes.dex */
public class CharJVM {
    /* renamed from: a */
    public static final boolean m3740a(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    @PublishedApi
    /* renamed from: a */
    public static final int m3739a(int i) {
        if (2 <= i && 36 >= i) {
            return i;
        }
        throw new IllegalArgumentException("radix " + i + " was not in valid range " + new IntRange(2, 36));
    }
}
