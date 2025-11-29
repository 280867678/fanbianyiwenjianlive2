package org.apache.commons.codec.language;

import java.util.regex.Pattern;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* loaded from: classes3.dex */
public class Nysiis implements StringEncoder {

    /* renamed from: a */
    public static final char[] f42375a = {'A'};

    /* renamed from: b */
    public static final char[] f42376b = {'A', 'F'};

    /* renamed from: c */
    public static final char[] f42377c = {'C'};

    /* renamed from: d */
    public static final char[] f42378d = {'F', 'F'};

    /* renamed from: e */
    public static final char[] f42379e = {'G'};

    /* renamed from: f */
    public static final char[] f42380f = {'N'};

    /* renamed from: g */
    public static final char[] f42381g = {'N', 'N'};

    /* renamed from: h */
    public static final char[] f42382h = {'S'};

    /* renamed from: i */
    public static final char[] f42383i = {'S', 'S', 'S'};

    /* renamed from: j */
    public static final Pattern f42384j = Pattern.compile("^MAC");

    /* renamed from: k */
    public static final Pattern f42385k = Pattern.compile("^KN");

    /* renamed from: l */
    public static final Pattern f42386l = Pattern.compile("^K");

    /* renamed from: m */
    public static final Pattern f42387m = Pattern.compile("^(PH|PF)");

    /* renamed from: n */
    public static final Pattern f42388n = Pattern.compile("^SCH");

    /* renamed from: o */
    public static final Pattern f42389o = Pattern.compile("(EE|IE)$");

    /* renamed from: p */
    public static final Pattern f42390p = Pattern.compile("(DT|RT|RD|NT|ND)$");

    /* renamed from: q */
    public final boolean f42391q;

    public Nysiis() {
        this(true);
    }

    /* renamed from: a */
    public static boolean m2296a(char c) {
        return c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U';
    }

    /* renamed from: a */
    public static char[] m2295a(char c, char c2, char c3, char c4) {
        if (c2 == 'E' && c3 == 'V') {
            return f42376b;
        }
        if (m2296a(c2)) {
            return f42375a;
        }
        if (c2 == 'Q') {
            return f42379e;
        }
        if (c2 == 'Z') {
            return f42382h;
        }
        if (c2 == 'M') {
            return f42380f;
        }
        if (c2 == 'K') {
            if (c3 == 'N') {
                return f42381g;
            }
            return f42377c;
        } else if (c2 == 'S' && c3 == 'C' && c4 == 'H') {
            return f42383i;
        } else {
            if (c2 == 'P' && c3 == 'H') {
                return f42378d;
            }
            return (c2 != 'H' || (m2296a(c) && m2296a(c3))) ? (c2 != 'W' || !m2296a(c)) ? new char[]{c2} : new char[]{c} : new char[]{c};
        }
    }

    /* renamed from: b */
    public String m2294b(String str) {
        if (str == null) {
            return null;
        }
        String a = SoundexUtils.m2288a(str);
        if (a.length() == 0) {
            return a;
        }
        String replaceFirst = f42390p.matcher(f42389o.matcher(f42388n.matcher(f42387m.matcher(f42386l.matcher(f42385k.matcher(f42384j.matcher(a).replaceFirst("MCC")).replaceFirst("NN")).replaceFirst("C")).replaceFirst("FF")).replaceFirst("SSS")).replaceFirst("Y")).replaceFirst("D");
        StringBuilder sb = new StringBuilder(replaceFirst.length());
        sb.append(replaceFirst.charAt(0));
        char[] charArray = replaceFirst.toCharArray();
        int length = charArray.length;
        int i = 1;
        while (i < length) {
            char c = ' ';
            char c2 = i < length + (-1) ? charArray[i + 1] : ' ';
            if (i < length - 2) {
                c = charArray[i + 2];
            }
            int i2 = i - 1;
            char[] a2 = m2295a(charArray[i2], charArray[i], c2, c);
            System.arraycopy(a2, 0, charArray, i, a2.length);
            if (charArray[i] != charArray[i2]) {
                sb.append(charArray[i]);
            }
            i++;
        }
        if (sb.length() > 1) {
            char charAt = sb.charAt(sb.length() - 1);
            if (charAt == 'S') {
                sb.deleteCharAt(sb.length() - 1);
                charAt = sb.charAt(sb.length() - 1);
            }
            if (sb.length() > 2 && sb.charAt(sb.length() - 2) == 'A' && charAt == 'Y') {
                sb.deleteCharAt(sb.length() - 2);
            }
            if (charAt == 'A') {
                sb.deleteCharAt(sb.length() - 1);
            }
        }
        String sb2 = sb.toString();
        return m2297a() ? sb2.substring(0, Math.min(6, sb2.length())) : sb2;
    }

    public Nysiis(boolean z) {
        this.f42391q = z;
    }

    @Override // org.apache.commons.codec.Encoder
    /* renamed from: a */
    public Object mo2214a(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return m2294b((String) obj);
        }
        throw new EncoderException("Parameter supplied to Nysiis encode is not of type java.lang.String");
    }

    /* renamed from: a */
    public boolean m2297a() {
        return this.f42391q;
    }
}
