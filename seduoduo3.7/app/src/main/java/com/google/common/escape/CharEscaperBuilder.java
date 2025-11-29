package com.google.common.escape;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import java.util.HashMap;
import java.util.Map;

@Beta
@GwtCompatible
/* loaded from: classes2.dex */
public final class CharEscaperBuilder {

    /* renamed from: b */
    public int f25689b = -1;

    /* renamed from: a */
    public final Map<Character, String> f25688a = new HashMap();

    /* loaded from: classes2.dex */
    private static class CharArrayDecorator extends CharEscaper {

        /* renamed from: b */
        public final char[][] f25690b;

        /* renamed from: c */
        public final int f25691c;

        @Override // com.google.common.escape.CharEscaper, com.google.common.escape.Escaper
        /* renamed from: a */
        public String mo17203a(String str) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                char[][] cArr = this.f25690b;
                if (charAt < cArr.length && cArr[charAt] != null) {
                    return m17514a(str, i);
                }
            }
            return str;
        }

        @Override // com.google.common.escape.CharEscaper
        /* renamed from: a */
        public char[] mo17510a(char c) {
            if (c < this.f25691c) {
                return this.f25690b[c];
            }
            return null;
        }
    }
}
