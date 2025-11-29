package com.google.common.escape;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;

@Beta
@GwtCompatible
/* loaded from: classes2.dex */
public abstract class CharEscaper extends Escaper {
    @Override // com.google.common.escape.Escaper
    /* renamed from: a */
    public String mo17203a(String str) {
        Preconditions.m19035a(str);
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (mo17510a(str.charAt(i)) != null) {
                return m17514a(str, i);
            }
        }
        return str;
    }

    /* renamed from: a */
    public abstract char[] mo17510a(char c);

    /* renamed from: a */
    public final String m17514a(String str, int i) {
        int i2;
        int length = str.length();
        char[] a = Platform.m17503a();
        char[] cArr = a;
        int length2 = a.length;
        int i3 = 0;
        int i4 = 0;
        while (i < length) {
            char[] a2 = mo17510a(str.charAt(i));
            if (a2 != null) {
                int length3 = a2.length;
                int i5 = i - i3;
                int i6 = i4 + i5;
                int i7 = i6 + length3;
                if (length2 < i7) {
                    length2 = ((length - i) * 2) + i7;
                    cArr = m17513a(cArr, i4, length2);
                }
                if (i5 > 0) {
                    str.getChars(i3, i, cArr, i4);
                    i4 = i6;
                }
                if (length3 > 0) {
                    System.arraycopy(a2, 0, cArr, i4, length3);
                    i4 += length3;
                }
                i3 = i + 1;
            }
            i++;
        }
        int i8 = length - i3;
        if (i8 > 0) {
            i2 = i8 + i4;
            if (length2 < i2) {
                cArr = m17513a(cArr, i4, i2);
            }
            str.getChars(i3, length, cArr, i4);
        } else {
            i2 = i4;
        }
        return new String(cArr, 0, i2);
    }

    /* renamed from: a */
    public static char[] m17513a(char[] cArr, int i, int i2) {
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
