package org.apache.commons.codec.language;

import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* loaded from: classes3.dex */
public class RefinedSoundex implements StringEncoder {

    /* renamed from: a */
    public static final char[] f42392a = "01360240043788015936020505".toCharArray();

    /* renamed from: b */
    public static final RefinedSoundex f42393b = new RefinedSoundex();

    /* renamed from: c */
    public final char[] f42394c = f42392a;

    @Override // org.apache.commons.codec.Encoder
    /* renamed from: a */
    public Object mo2214a(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return m2292b((String) obj);
        }
        throw new EncoderException("Parameter supplied to RefinedSoundex encode is not of type java.lang.String");
    }

    /* renamed from: b */
    public String m2292b(String str) {
        if (str == null) {
            return null;
        }
        String a = SoundexUtils.m2288a(str);
        if (a.length() == 0) {
            return a;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(a.charAt(0));
        char c = '*';
        for (int i = 0; i < a.length(); i++) {
            char a2 = m2293a(a.charAt(i));
            if (a2 != c) {
                if (a2 != 0) {
                    sb.append(a2);
                }
                c = a2;
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public char m2293a(char c) {
        if (!Character.isLetter(c)) {
            return (char) 0;
        }
        return this.f42394c[Character.toUpperCase(c) - 'A'];
    }
}
