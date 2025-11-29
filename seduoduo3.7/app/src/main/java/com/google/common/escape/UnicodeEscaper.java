package com.google.common.escape;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;

@Beta
@GwtCompatible
/* loaded from: classes2.dex */
public abstract class UnicodeEscaper extends Escaper {
    @Override // com.google.common.escape.Escaper
    /* renamed from: a */
    public String mo17203a(String str) {
        Preconditions.m19035a(str);
        int length = str.length();
        int b = mo17202b(str, 0, length);
        return b == length ? str : m17501a(str, b);
    }

    /* renamed from: a */
    public abstract char[] mo17204a(int i);

    /* renamed from: b */
    public int mo17202b(CharSequence charSequence, int i, int i2) {
        while (i < i2) {
            int a = m17502a(charSequence, i, i2);
            if (a < 0 || mo17204a(a) != null) {
                break;
            }
            i += Character.isSupplementaryCodePoint(a) ? 2 : 1;
        }
        return i;
    }

    /* renamed from: a */
    public final String m17501a(String str, int i) {
        int i2;
        int length = str.length();
        char[] a = Platform.m17503a();
        int i3 = 0;
        int i4 = 0;
        while (i < length) {
            int a2 = m17502a(str, i, length);
            if (a2 >= 0) {
                char[] a3 = mo17204a(a2);
                int i5 = (Character.isSupplementaryCodePoint(a2) ? 2 : 1) + i;
                if (a3 != null) {
                    int i6 = i - i3;
                    int i7 = i4 + i6;
                    int length2 = a3.length + i7;
                    if (a.length < length2) {
                        a = m17500a(a, i4, length2 + (length - i) + 32);
                    }
                    if (i6 > 0) {
                        str.getChars(i3, i, a, i4);
                        i4 = i7;
                    }
                    if (a3.length > 0) {
                        System.arraycopy(a3, 0, a, i4, a3.length);
                        i4 += a3.length;
                    }
                    i3 = i5;
                }
                i = mo17202b(str, i5, length);
            } else {
                throw new IllegalArgumentException("Trailing high surrogate at end of input");
            }
        }
        int i8 = length - i3;
        if (i8 > 0) {
            i2 = i8 + i4;
            if (a.length < i2) {
                a = m17500a(a, i4, i2);
            }
            str.getChars(i3, length, a, i4);
        } else {
            i2 = i4;
        }
        return new String(a, 0, i2);
    }

    /* renamed from: a */
    public static int m17502a(CharSequence charSequence, int i, int i2) {
        Preconditions.m19035a(charSequence);
        if (i < i2) {
            int i3 = i + 1;
            char charAt = charSequence.charAt(i);
            if (charAt < 55296 || charAt > 57343) {
                return charAt;
            }
            if (charAt > 56319) {
                StringBuilder sb = new StringBuilder();
                sb.append("Unexpected low surrogate character '");
                sb.append(charAt);
                sb.append("' with value ");
                sb.append((int) charAt);
                sb.append(" at index ");
                sb.append(i3 - 1);
                sb.append(" in '");
                sb.append((Object) charSequence);
                sb.append("'");
                throw new IllegalArgumentException(sb.toString());
            } else if (i3 == i2) {
                return -charAt;
            } else {
                char charAt2 = charSequence.charAt(i3);
                if (Character.isLowSurrogate(charAt2)) {
                    return Character.toCodePoint(charAt, charAt2);
                }
                throw new IllegalArgumentException("Expected low surrogate but got char '" + charAt2 + "' with value " + ((int) charAt2) + " at index " + i3 + " in '" + ((Object) charSequence) + "'");
            }
        } else {
            throw new IndexOutOfBoundsException("Index exceeds specified range");
        }
    }

    /* renamed from: a */
    public static char[] m17500a(char[] cArr, int i, int i2) {
        if (i2 >= 0) {
            char[] cArr2 = new char[i2];
            if (i > 0) {
                System.arraycopy(cArr, 0, cArr2, 0, i);
            }
            return cArr2;
        }
        throw new AssertionError("Cannot increase internal buffer any further");
    }
}
