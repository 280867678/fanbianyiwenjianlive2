package org.apache.commons.codec.language;

import java.util.Locale;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* loaded from: classes3.dex */
public class ColognePhonetic implements StringEncoder {

    /* renamed from: a */
    public static final char[] f42343a = {'A', 'E', 'I', 'J', 'O', 'U', 'Y'};

    /* renamed from: b */
    public static final char[] f42344b = {'S', 'C', 'Z'};

    /* renamed from: c */
    public static final char[] f42345c = {'W', 'F', 'P', 'V'};

    /* renamed from: d */
    public static final char[] f42346d = {'G', 'K', 'Q'};

    /* renamed from: e */
    public static final char[] f42347e = {'C', 'K', 'Q'};

    /* renamed from: f */
    public static final char[] f42348f = {'A', 'H', 'K', 'L', 'O', 'Q', 'R', 'U', 'X'};

    /* renamed from: g */
    public static final char[] f42349g = {'S', 'Z'};

    /* renamed from: h */
    public static final char[] f42350h = {'A', 'H', 'O', 'U', 'K', 'Q', 'X'};

    /* renamed from: i */
    public static final char[] f42351i = {'T', 'D', 'X'};

    /* renamed from: j */
    public static final char[][] f42352j = {new char[]{196, 'A'}, new char[]{220, 'U'}, new char[]{214, 'O'}, new char[]{223, 'S'}};

    /* renamed from: a */
    public static boolean m2376a(char[] cArr, char c) {
        for (char c2 : cArr) {
            if (c2 == c) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public String m2375b(String str) {
        char c;
        if (str == null) {
            return null;
        }
        String c2 = m2374c(str);
        CologneOutputBuffer cologneOutputBuffer = new CologneOutputBuffer(c2.length() * 2);
        CologneInputBuffer cologneInputBuffer = new CologneInputBuffer(c2.toCharArray());
        int a = cologneInputBuffer.m2373a();
        char c3 = '/';
        char c4 = '-';
        while (a > 0) {
            char d = cologneInputBuffer.m2369d();
            int a2 = cologneInputBuffer.m2373a();
            char b = a2 > 0 ? cologneInputBuffer.m2371b() : '-';
            if (m2376a(f42343a, d)) {
                c = '0';
            } else if (d == 'H' || d < 'A' || d > 'Z') {
                if (c3 == '/') {
                    a = a2;
                } else {
                    c = '-';
                }
            } else if (d == 'B' || (d == 'P' && b != 'H')) {
                c = '1';
            } else if ((d == 'D' || d == 'T') && !m2376a(f42344b, b)) {
                c = '2';
            } else if (m2376a(f42345c, d)) {
                c = '3';
            } else {
                if (!m2376a(f42346d, d)) {
                    if (d != 'X' || m2376a(f42347e, c4)) {
                        if (!(d == 'S' || d == 'Z')) {
                            if (d == 'C') {
                                if (c3 != '/') {
                                }
                            } else if (!m2376a(f42351i, d)) {
                                c = d == 'R' ? '7' : d == 'L' ? '5' : (d == 'M' || d == 'N') ? '6' : d;
                            }
                        }
                        c = '8';
                    } else {
                        cologneInputBuffer.m2372a('S');
                        a2++;
                    }
                }
                c = '4';
            }
            if (c != '-' && ((c3 != c && (c != '0' || c3 == '/')) || c < '0' || c > '8')) {
                cologneOutputBuffer.m2368a(c);
            }
            c3 = c;
            c4 = d;
            a = a2;
        }
        return cologneOutputBuffer.toString();
    }

    /* renamed from: c */
    public final String m2374c(String str) {
        char[] charArray = str.toUpperCase(Locale.GERMAN).toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            if (charArray[i] > 'Z') {
                char[][] cArr = f42352j;
                int length = cArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        char[] cArr2 = cArr[i2];
                        if (charArray[i] == cArr2[0]) {
                            charArray[i] = cArr2[1];
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
        return new String(charArray);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public class CologneInputBuffer extends CologneBuffer {
        public CologneInputBuffer(char[] cArr) {
            super(cArr);
        }

        /* renamed from: a */
        public void m2372a(char c) {
            this.f42354b++;
            this.f42353a[m2370c()] = c;
        }

        /* renamed from: b */
        public char m2371b() {
            return this.f42353a[m2370c()];
        }

        /* renamed from: c */
        public int m2370c() {
            return this.f42353a.length - this.f42354b;
        }

        /* renamed from: d */
        public char m2369d() {
            this.f42354b--;
            return m2371b();
        }

        @Override // org.apache.commons.codec.language.ColognePhonetic.CologneBuffer
        /* renamed from: a */
        public char[] mo2367a(int i, int i2) {
            char[] cArr = new char[i2];
            char[] cArr2 = this.f42353a;
            System.arraycopy(cArr2, (cArr2.length - this.f42354b) + i, cArr, 0, i2);
            return cArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public class CologneOutputBuffer extends CologneBuffer {
        public CologneOutputBuffer(int i) {
            super(i);
        }

        /* renamed from: a */
        public void m2368a(char c) {
            char[] cArr = this.f42353a;
            int i = this.f42354b;
            cArr[i] = c;
            this.f42354b = i + 1;
        }

        @Override // org.apache.commons.codec.language.ColognePhonetic.CologneBuffer
        /* renamed from: a */
        public char[] mo2367a(int i, int i2) {
            char[] cArr = new char[i2];
            System.arraycopy(this.f42353a, i, cArr, 0, i2);
            return cArr;
        }
    }

    @Override // org.apache.commons.codec.Encoder
    /* renamed from: a */
    public Object mo2214a(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return mo2213a((String) obj);
        }
        throw new EncoderException("This method's parameter was expected to be of the type " + String.class.getName() + ". But actually it was of the type " + obj.getClass().getName() + ".");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public abstract class CologneBuffer {

        /* renamed from: a */
        public final char[] f42353a;

        /* renamed from: b */
        public int f42354b;

        public CologneBuffer(char[] cArr) {
            this.f42354b = 0;
            this.f42353a = cArr;
            this.f42354b = cArr.length;
        }

        /* renamed from: a */
        public int m2373a() {
            return this.f42354b;
        }

        /* renamed from: a */
        public abstract char[] mo2367a(int i, int i2);

        public String toString() {
            return new String(mo2367a(0, this.f42354b));
        }

        public CologneBuffer(int i) {
            this.f42354b = 0;
            this.f42353a = new char[i];
            this.f42354b = 0;
        }
    }

    @Override // org.apache.commons.codec.StringEncoder
    /* renamed from: a */
    public String mo2213a(String str) {
        return m2375b(str);
    }
}
