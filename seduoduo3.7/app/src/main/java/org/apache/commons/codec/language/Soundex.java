package org.apache.commons.codec.language;

import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* loaded from: classes3.dex */
public class Soundex implements StringEncoder {

    /* renamed from: a */
    public static final char[] f42395a = "01230120022455012623010202".toCharArray();

    /* renamed from: b */
    public static final Soundex f42396b = new Soundex();

    /* renamed from: c */
    public static final Soundex f42397c = new Soundex("01230120022455012623010202", false);

    /* renamed from: d */
    public static final Soundex f42398d = new Soundex("-123-12--22455-12623-1-2-2");
    @Deprecated

    /* renamed from: e */
    public int f42399e;

    /* renamed from: f */
    public final char[] f42400f;

    /* renamed from: g */
    public final boolean f42401g;

    public Soundex() {
        this.f42399e = 4;
        this.f42400f = f42395a;
        this.f42401g = true;
    }

    /* renamed from: a */
    public final boolean m2290a(char[] cArr) {
        for (char c : cArr) {
            if (c == '-') {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public String m2289b(String str) {
        char a;
        if (str == null) {
            return null;
        }
        String a2 = SoundexUtils.m2288a(str);
        if (a2.length() == 0) {
            return a2;
        }
        char[] cArr = {'0', '0', '0', '0'};
        char charAt = a2.charAt(0);
        cArr[0] = charAt;
        char a3 = m2291a(charAt);
        char c = a3;
        int i = 1;
        for (int i2 = 1; i2 < a2.length() && i < cArr.length; i2++) {
            char charAt2 = a2.charAt(i2);
            if ((!this.f42401g || !(charAt2 == 'H' || charAt2 == 'W')) && (a = m2291a(charAt2)) != '-') {
                if (!(a == '0' || a == c)) {
                    i++;
                    cArr[i] = a;
                }
                c = a;
            }
        }
        return new String(cArr);
    }

    @Override // org.apache.commons.codec.Encoder
    /* renamed from: a */
    public Object mo2214a(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return m2289b((String) obj);
        }
        throw new EncoderException("Parameter supplied to Soundex encode is not of type java.lang.String");
    }

    public Soundex(String str) {
        this.f42399e = 4;
        this.f42400f = str.toCharArray();
        this.f42401g = !m2290a(this.f42400f);
    }

    /* renamed from: a */
    public final char m2291a(char c) {
        int i = c - 'A';
        if (i >= 0) {
            char[] cArr = this.f42400f;
            if (i < cArr.length) {
                return cArr[i];
            }
        }
        throw new IllegalArgumentException("The character is not mapped: " + c + " (index=" + i + ")");
    }

    public Soundex(String str, boolean z) {
        this.f42399e = 4;
        this.f42400f = str.toCharArray();
        this.f42401g = z;
    }
}
