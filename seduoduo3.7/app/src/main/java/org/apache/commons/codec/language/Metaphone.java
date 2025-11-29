package org.apache.commons.codec.language;

import java.util.Locale;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* loaded from: classes3.dex */
public class Metaphone implements StringEncoder {

    /* renamed from: a */
    public int f42374a = 4;

    /* renamed from: a */
    public final boolean m2303a(int i, int i2) {
        return i2 + 1 == i;
    }

    /* renamed from: a */
    public final boolean m2302a(StringBuilder sb, int i) {
        return "AEIOU".indexOf(sb.charAt(i)) >= 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    public String m2299b(String str) {
        int length;
        int i;
        if (str == null || (length = str.length()) == 0) {
            return "";
        }
        if (length == 1) {
            return str.toUpperCase(Locale.ENGLISH);
        }
        char[] charArray = str.toUpperCase(Locale.ENGLISH).toCharArray();
        StringBuilder sb = new StringBuilder(40);
        StringBuilder sb2 = new StringBuilder(10);
        char c = charArray[0];
        if (c != 'A') {
            if (c == 'G' || c == 'K' || c == 'P') {
                if (charArray[1] == 'N') {
                    sb.append(charArray, 1, charArray.length - 1);
                } else {
                    sb.append(charArray);
                }
            } else if (c != 'W') {
                if (c != 'X') {
                    sb.append(charArray);
                } else {
                    charArray[0] = 'S';
                    sb.append(charArray);
                }
            } else if (charArray[1] == 'R') {
                sb.append(charArray, 1, charArray.length - 1);
            } else if (charArray[1] == 'H') {
                sb.append(charArray, 1, charArray.length - 1);
                sb.setCharAt(0, 'W');
            } else {
                sb.append(charArray);
            }
        } else if (charArray[1] == 'E') {
            sb.append(charArray, 1, charArray.length - 1);
        } else {
            sb.append(charArray);
        }
        int length2 = sb.length();
        int i2 = 0;
        while (sb2.length() < m2304a() && i2 < length2) {
            char charAt = sb.charAt(i2);
            if (charAt == 'C' || !m2298b(sb, i2, charAt)) {
                switch (charAt) {
                    case 'A':
                    case 'E':
                    case 'I':
                    case 'O':
                    case 'U':
                        if (i2 == 0) {
                            sb2.append(charAt);
                        }
                        i = i2;
                        break;
                    case 'B':
                        if (!m2298b(sb, i2, 'M') || !m2303a(length2, i2)) {
                            sb2.append(charAt);
                        }
                        i = i2;
                        break;
                    case 'C':
                        if (!m2298b(sb, i2, 'S') || m2303a(length2, i2) || "EIY".indexOf(sb.charAt(i2 + 1)) < 0) {
                            if (m2300a(sb, i2, "CIA")) {
                                sb2.append('X');
                            } else if (!m2303a(length2, i2) && "EIY".indexOf(sb.charAt(i2 + 1)) >= 0) {
                                sb2.append('S');
                            } else if (m2298b(sb, i2, 'S') && m2301a(sb, i2, 'H')) {
                                sb2.append('K');
                            } else if (!m2301a(sb, i2, 'H')) {
                                sb2.append('K');
                            } else if (i2 != 0 || length2 < 3 || !m2302a(sb, 2)) {
                                sb2.append('X');
                            } else {
                                sb2.append('K');
                            }
                        }
                        i = i2;
                        break;
                    case 'D':
                        if (!m2303a(length2, i2 + 1) && m2301a(sb, i2, 'G')) {
                            i = i2 + 2;
                            if ("EIY".indexOf(sb.charAt(i)) >= 0) {
                                sb2.append('J');
                                break;
                            }
                        }
                        sb2.append('T');
                        i = i2;
                        break;
                    case 'F':
                    case 'J':
                    case 'L':
                    case 'M':
                    case 'N':
                    case 'R':
                        sb2.append(charAt);
                        i = i2;
                        break;
                    case 'G':
                        int i3 = i2 + 1;
                        if ((!m2303a(length2, i3) || !m2301a(sb, i2, 'H')) && ((m2303a(length2, i3) || !m2301a(sb, i2, 'H') || m2302a(sb, i2 + 2)) && (i2 <= 0 || (!m2300a(sb, i2, "GN") && !m2300a(sb, i2, "GNED"))))) {
                            boolean z = m2298b(sb, i2, 'G');
                            if (m2303a(length2, i2) || "EIY".indexOf(sb.charAt(i3)) < 0 || z) {
                                sb2.append('K');
                            } else {
                                sb2.append('J');
                            }
                        }
                        i = i2;
                        break;
                    case 'H':
                        if (!m2303a(length2, i2) && ((i2 <= 0 || "CSPTG".indexOf(sb.charAt(i2 - 1)) < 0) && m2302a(sb, i2 + 1))) {
                            sb2.append('H');
                        }
                        i = i2;
                        break;
                    case 'K':
                        if (i2 <= 0) {
                            sb2.append(charAt);
                        } else if (!m2298b(sb, i2, 'C')) {
                            sb2.append(charAt);
                        }
                        i = i2;
                        break;
                    case 'P':
                        if (m2301a(sb, i2, 'H')) {
                            sb2.append('F');
                        } else {
                            sb2.append(charAt);
                        }
                        i = i2;
                        break;
                    case 'Q':
                        sb2.append('K');
                        i = i2;
                        break;
                    case 'S':
                        if (m2300a(sb, i2, "SH") || m2300a(sb, i2, "SIO") || m2300a(sb, i2, "SIA")) {
                            sb2.append('X');
                        } else {
                            sb2.append('S');
                        }
                        i = i2;
                        break;
                    case 'T':
                        if (m2300a(sb, i2, "TIA") || m2300a(sb, i2, "TIO")) {
                            sb2.append('X');
                        } else if (!m2300a(sb, i2, "TCH")) {
                            if (m2300a(sb, i2, "TH")) {
                                sb2.append('0');
                            } else {
                                sb2.append('T');
                            }
                        }
                        i = i2;
                        break;
                    case 'V':
                        sb2.append('F');
                        i = i2;
                        break;
                    case 'W':
                    case 'Y':
                        if (!m2303a(length2, i2) && m2302a(sb, i2 + 1)) {
                            sb2.append(charAt);
                        }
                        i = i2;
                        break;
                    case 'X':
                        sb2.append('K');
                        sb2.append('S');
                        i = i2;
                        break;
                    case 'Z':
                        sb2.append('S');
                        i = i2;
                        break;
                    default:
                        i = i2;
                        break;
                }
                i2 = i + 1;
            } else {
                i2++;
            }
            if (sb2.length() > m2304a()) {
                sb2.setLength(m2304a());
            }
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public final boolean m2301a(StringBuilder sb, int i, char c) {
        return i >= 0 && i < sb.length() - 1 && sb.charAt(i + 1) == c;
    }

    /* renamed from: a */
    public final boolean m2300a(StringBuilder sb, int i, String str) {
        if (i < 0 || (str.length() + i) - 1 >= sb.length()) {
            return false;
        }
        return sb.substring(i, str.length() + i).equals(str);
    }

    @Override // org.apache.commons.codec.Encoder
    /* renamed from: a */
    public Object mo2214a(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return m2299b((String) obj);
        }
        throw new EncoderException("Parameter supplied to Metaphone encode is not of type java.lang.String");
    }

    /* renamed from: a */
    public int m2304a() {
        return this.f42374a;
    }

    /* renamed from: b */
    public final boolean m2298b(StringBuilder sb, int i, char c) {
        return i > 0 && i < sb.length() && sb.charAt(i - 1) == c;
    }
}
