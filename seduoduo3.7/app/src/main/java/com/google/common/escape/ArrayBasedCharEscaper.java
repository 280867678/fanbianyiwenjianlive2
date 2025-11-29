package com.google.common.escape;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.Map;

@Beta
@GwtCompatible
/* loaded from: classes2.dex */
public abstract class ArrayBasedCharEscaper extends CharEscaper {

    /* renamed from: b */
    public final char[][] f25676b;

    /* renamed from: c */
    public final int f25677c;

    /* renamed from: d */
    public final char f25678d;

    /* renamed from: e */
    public final char f25679e;

    public ArrayBasedCharEscaper(Map<Character, String> map, char c, char c2) {
        this(ArrayBasedEscaperMap.m17517a(map), c, c2);
    }

    @Override // com.google.common.escape.CharEscaper, com.google.common.escape.Escaper
    /* renamed from: a */
    public final String mo17203a(String str) {
        Preconditions.m19035a(str);
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if ((charAt < this.f25677c && this.f25676b[charAt] != null) || charAt > this.f25679e || charAt < this.f25678d) {
                return m17514a(str, i);
            }
        }
        return str;
    }

    /* renamed from: b */
    public abstract char[] mo17504b(char c);

    public ArrayBasedCharEscaper(ArrayBasedEscaperMap arrayBasedEscaperMap, char c, char c2) {
        Preconditions.m19035a(arrayBasedEscaperMap);
        this.f25676b = arrayBasedEscaperMap.m17518a();
        this.f25677c = this.f25676b.length;
        if (c2 < c) {
            c2 = 0;
            c = 65535;
        }
        this.f25678d = c;
        this.f25679e = c2;
    }

    @Override // com.google.common.escape.CharEscaper
    /* renamed from: a */
    public final char[] mo17510a(char c) {
        char[] cArr;
        if (c < this.f25677c && (cArr = this.f25676b[c]) != null) {
            return cArr;
        }
        if (c < this.f25678d || c > this.f25679e) {
            return mo17504b(c);
        }
        return null;
    }
}
