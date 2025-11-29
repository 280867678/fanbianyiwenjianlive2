package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

@GwtCompatible
/* loaded from: classes.dex */
public enum CaseFormat {
    LOWER_HYPHEN(CharMatcher.m19122b('-'), "-") { // from class: com.google.common.base.CaseFormat.1
        @Override // com.google.common.base.CaseFormat
        /* renamed from: a */
        public String mo19131a(CaseFormat caseFormat, String str) {
            if (caseFormat == CaseFormat.LOWER_UNDERSCORE) {
                return str.replace('-', '_');
            }
            if (caseFormat == CaseFormat.UPPER_UNDERSCORE) {
                return Ascii.m19138b(str.replace('-', '_'));
            }
            return CaseFormat.super.mo19131a(caseFormat, str);
        }

        @Override // com.google.common.base.CaseFormat
        /* renamed from: d */
        public String mo19130d(String str) {
            return Ascii.m19140a(str);
        }
    },
    LOWER_UNDERSCORE(CharMatcher.m19122b('_'), "_") { // from class: com.google.common.base.CaseFormat.2
        @Override // com.google.common.base.CaseFormat
        /* renamed from: a */
        public String mo19131a(CaseFormat caseFormat, String str) {
            if (caseFormat == CaseFormat.LOWER_HYPHEN) {
                return str.replace('_', '-');
            }
            if (caseFormat == CaseFormat.UPPER_UNDERSCORE) {
                return Ascii.m19138b(str);
            }
            return CaseFormat.super.mo19131a(caseFormat, str);
        }

        @Override // com.google.common.base.CaseFormat
        /* renamed from: d */
        public String mo19130d(String str) {
            return Ascii.m19140a(str);
        }
    },
    LOWER_CAMEL(CharMatcher.m19125a('A', 'Z'), "") { // from class: com.google.common.base.CaseFormat.3
        @Override // com.google.common.base.CaseFormat
        /* renamed from: d */
        public String mo19130d(String str) {
            return CaseFormat.m19133b(str);
        }
    },
    UPPER_CAMEL(CharMatcher.m19125a('A', 'Z'), "") { // from class: com.google.common.base.CaseFormat.4
        @Override // com.google.common.base.CaseFormat
        /* renamed from: d */
        public String mo19130d(String str) {
            return CaseFormat.m19133b(str);
        }
    },
    UPPER_UNDERSCORE(CharMatcher.m19122b('_'), "_") { // from class: com.google.common.base.CaseFormat.5
        @Override // com.google.common.base.CaseFormat
        /* renamed from: a */
        public String mo19131a(CaseFormat caseFormat, String str) {
            if (caseFormat == CaseFormat.LOWER_HYPHEN) {
                return Ascii.m19140a(str.replace('_', '-'));
            }
            if (caseFormat == CaseFormat.LOWER_UNDERSCORE) {
                return Ascii.m19140a(str);
            }
            return CaseFormat.super.mo19131a(caseFormat, str);
        }

        @Override // com.google.common.base.CaseFormat
        /* renamed from: d */
        public String mo19130d(String str) {
            return Ascii.m19138b(str);
        }
    };
    

    /* renamed from: g */
    public final CharMatcher f24350g;

    /* renamed from: h */
    public final String f24351h;

    /* loaded from: classes.dex */
    private static final class StringConverter extends Converter<String, String> implements Serializable {

        /* renamed from: b */
        public final CaseFormat f24352b;

        /* renamed from: c */
        public final CaseFormat f24353c;

        /* renamed from: a */
        public String mo17090d(String str) {
            return this.f24353c.m19134b(this.f24352b, str);
        }

        /* renamed from: b */
        public String mo17089e(String str) {
            return this.f24352b.m19134b(this.f24353c, str);
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(Object obj) {
            if (!(obj instanceof StringConverter)) {
                return false;
            }
            StringConverter stringConverter = (StringConverter) obj;
            return this.f24352b.equals(stringConverter.f24352b) && this.f24353c.equals(stringConverter.f24353c);
        }

        public int hashCode() {
            return this.f24352b.hashCode() ^ this.f24353c.hashCode();
        }

        public String toString() {
            return this.f24352b + ".converterTo(" + this.f24353c + ")";
        }
    }

    /* renamed from: b */
    public final String m19134b(CaseFormat caseFormat, String str) {
        Preconditions.m19035a(caseFormat);
        Preconditions.m19035a(str);
        return caseFormat == this ? str : mo19131a(caseFormat, str);
    }

    /* renamed from: c */
    public final String m19132c(String str) {
        return this == LOWER_CAMEL ? Ascii.m19140a(str) : mo19130d(str);
    }

    /* renamed from: d */
    public abstract String mo19130d(String str);

    CaseFormat(CharMatcher charMatcher, String str) {
        this.f24350g = charMatcher;
        this.f24351h = str;
    }

    /* renamed from: a */
    public String mo19131a(CaseFormat caseFormat, String str) {
        StringBuilder sb = null;
        int i = 0;
        int i2 = -1;
        while (true) {
            i2 = this.f24350g.mo19109a(str, i2 + 1);
            if (i2 == -1) {
                break;
            }
            if (i == 0) {
                sb = new StringBuilder(str.length() + (this.f24351h.length() * 4));
                sb.append(caseFormat.m19132c(str.substring(i, i2)));
            } else {
                sb.append(caseFormat.mo19130d(str.substring(i, i2)));
            }
            sb.append(caseFormat.f24351h);
            i = this.f24351h.length() + i2;
        }
        if (i == 0) {
            return caseFormat.m19132c(str);
        }
        sb.append(caseFormat.mo19130d(str.substring(i)));
        return sb.toString();
    }

    /* renamed from: b */
    public static String m19133b(String str) {
        if (str.isEmpty()) {
            return str;
        }
        return Ascii.m19136d(str.charAt(0)) + Ascii.m19140a(str.substring(1));
    }
}
