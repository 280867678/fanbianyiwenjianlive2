package com.google.common.escape;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;

@Beta
@GwtCompatible
/* loaded from: classes2.dex */
public abstract class ArrayBasedUnicodeEscaper extends UnicodeEscaper {

    /* renamed from: b */
    public final char[][] f25682b;

    /* renamed from: c */
    public final int f25683c;

    /* renamed from: d */
    public final int f25684d;

    /* renamed from: e */
    public final int f25685e;

    /* renamed from: f */
    public final char f25686f;

    /* renamed from: g */
    public final char f25687g;

    @Override // com.google.common.escape.UnicodeEscaper, com.google.common.escape.Escaper
    /* renamed from: a */
    public final String mo17203a(String str) {
        Preconditions.m19035a(str);
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if ((charAt < this.f25683c && this.f25682b[charAt] != null) || charAt > this.f25687g || charAt < this.f25686f) {
                return m17501a(str, i);
            }
        }
        return str;
    }

    @Override // com.google.common.escape.UnicodeEscaper
    /* renamed from: b */
    public final int mo17202b(CharSequence charSequence, int i, int i2) {
        while (i < i2) {
            char charAt = charSequence.charAt(i);
            if ((charAt < this.f25683c && this.f25682b[charAt] != null) || charAt > this.f25687g || charAt < this.f25686f) {
                break;
            }
            i++;
        }
        return i;
    }

    /* renamed from: b */
    public abstract char[] m17515b(int i);

    @Override // com.google.common.escape.UnicodeEscaper
    /* renamed from: a */
    public final char[] mo17204a(int i) {
        char[] cArr;
        if (i < this.f25683c && (cArr = this.f25682b[i]) != null) {
            return cArr;
        }
        if (i < this.f25684d || i > this.f25685e) {
            return m17515b(i);
        }
        return null;
    }
}
