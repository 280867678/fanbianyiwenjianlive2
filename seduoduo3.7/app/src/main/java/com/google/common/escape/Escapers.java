package com.google.common.escape;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Map;

@Beta
@GwtCompatible
/* loaded from: classes2.dex */
public final class Escapers {

    /* renamed from: a */
    public static final Escaper f25693a = new CharEscaper() { // from class: com.google.common.escape.Escapers.1
        @Override // com.google.common.escape.CharEscaper, com.google.common.escape.Escaper
        /* renamed from: a */
        public String mo17203a(String str) {
            Preconditions.m19035a(str);
            return str;
        }

        @Override // com.google.common.escape.CharEscaper
        /* renamed from: a */
        public char[] mo17510a(char c) {
            return null;
        }
    };

    /* renamed from: com.google.common.escape.Escapers$2 */
    /* loaded from: classes2.dex */
    public final class C37492 extends UnicodeEscaper {

        /* renamed from: b */
        public final /* synthetic */ CharEscaper f25694b;

        @Override // com.google.common.escape.UnicodeEscaper
        /* renamed from: a */
        public char[] mo17204a(int i) {
            if (i < 65536) {
                return this.f25694b.mo17510a((char) i);
            }
            char[] cArr = new char[2];
            Character.toChars(i, cArr, 0);
            char[] a = this.f25694b.mo17510a(cArr[0]);
            char[] a2 = this.f25694b.mo17510a(cArr[1]);
            if (a == null && a2 == null) {
                return null;
            }
            int length = a != null ? a.length : 1;
            char[] cArr2 = new char[(a2 != null ? a2.length : 1) + length];
            if (a != null) {
                for (int i2 = 0; i2 < a.length; i2++) {
                    cArr2[i2] = a[i2];
                }
            } else {
                cArr2[0] = cArr[0];
            }
            if (a2 != null) {
                for (int i3 = 0; i3 < a2.length; i3++) {
                    cArr2[length + i3] = a2[i3];
                }
            } else {
                cArr2[length] = cArr[1];
            }
            return cArr2;
        }
    }

    @Beta
    /* loaded from: classes2.dex */
    public static final class Builder {

        /* renamed from: a */
        public final Map<Character, String> f25695a;

        /* renamed from: b */
        public char f25696b;

        /* renamed from: c */
        public char f25697c;

        /* renamed from: d */
        public String f25698d;

        public Builder() {
            this.f25695a = new HashMap();
            this.f25696b = (char) 0;
            this.f25697c = (char) 65535;
            this.f25698d = null;
        }

        /* renamed from: a */
        public Builder m17508a(char c, char c2) {
            this.f25696b = c;
            this.f25697c = c2;
            return this;
        }

        /* renamed from: a */
        public Builder m17505a(String str) {
            this.f25698d = str;
            return this;
        }

        /* renamed from: a */
        public Builder m17507a(char c, String str) {
            Preconditions.m19035a(str);
            this.f25695a.put(Character.valueOf(c), str);
            return this;
        }

        /* renamed from: a */
        public Escaper m17509a() {
            return new ArrayBasedCharEscaper(this.f25695a, this.f25696b, this.f25697c) { // from class: com.google.common.escape.Escapers.Builder.1

                /* renamed from: f */
                public final char[] f25699f;

                {
                    this.f25699f = Builder.this.f25698d != null ? Builder.this.f25698d.toCharArray() : null;
                }

                @Override // com.google.common.escape.ArrayBasedCharEscaper
                /* renamed from: b */
                public char[] mo17504b(char c) {
                    return this.f25699f;
                }
            };
        }
    }

    /* renamed from: a */
    public static Builder m17511a() {
        return new Builder();
    }
}
