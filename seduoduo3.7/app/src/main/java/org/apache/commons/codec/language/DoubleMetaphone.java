package org.apache.commons.codec.language;

import java.util.Locale;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* loaded from: classes3.dex */
public class DoubleMetaphone implements StringEncoder {

    /* renamed from: a */
    public static final String[] f42365a = {"GN", "KN", "PN", "WR", "PS"};

    /* renamed from: b */
    public static final String[] f42366b = {"L", "R", "N", "M", "B", "H", "F", "V", "W", " "};

    /* renamed from: c */
    public static final String[] f42367c = {"ES", "EP", "EB", "EL", "EY", "IB", "IL", "IN", "IE", "EI", "ER"};

    /* renamed from: d */
    public static final String[] f42368d = {"L", "T", "K", "S", "N", "M", "B", "Z"};

    /* renamed from: e */
    public int f42369e = 4;

    /* renamed from: a */
    public String m2347a(String str, boolean z) {
        int i;
        String b = m2345b(str);
        if (b == null) {
            return null;
        }
        boolean e = m2333e(b);
        int i2 = m2337d(b) ? 1 : 0;
        DoubleMetaphoneResult doubleMetaphoneResult = new DoubleMetaphoneResult(m2353a());
        while (!doubleMetaphoneResult.m2313c() && i2 <= b.length() - 1) {
            char charAt = b.charAt(i2);
            if (charAt == 199) {
                doubleMetaphoneResult.m2320a('S');
            } else if (charAt != 209) {
                switch (charAt) {
                    case 'A':
                    case 'E':
                    case 'I':
                    case 'O':
                    case 'U':
                    case 'Y':
                        i2 = m2346a(doubleMetaphoneResult, i2);
                        break;
                    case 'B':
                        doubleMetaphoneResult.m2320a('P');
                        i = i2 + 1;
                        if (m2351a(b, i) != 'B') {
                            i2 = i;
                            break;
                        } else {
                            i2 += 2;
                            break;
                        }
                    case 'C':
                        i2 = m2349a(b, doubleMetaphoneResult, i2);
                        break;
                    case 'D':
                        i2 = m2335d(b, doubleMetaphoneResult, i2);
                        break;
                    case 'F':
                        doubleMetaphoneResult.m2320a('F');
                        i = i2 + 1;
                        if (m2351a(b, i) != 'F') {
                            i2 = i;
                            break;
                        } else {
                            i2 += 2;
                            break;
                        }
                    case 'G':
                        i2 = m2348a(b, doubleMetaphoneResult, i2, e);
                        break;
                    case 'H':
                        i2 = m2328f(b, doubleMetaphoneResult, i2);
                        break;
                    case 'J':
                        i2 = m2342b(b, doubleMetaphoneResult, i2, e);
                        break;
                    case 'K':
                        doubleMetaphoneResult.m2320a('K');
                        i = i2 + 1;
                        if (m2351a(b, i) != 'K') {
                            i2 = i;
                            break;
                        } else {
                            i2 += 2;
                            break;
                        }
                    case 'L':
                        i2 = m2327g(b, doubleMetaphoneResult, i2);
                        break;
                    case 'M':
                        doubleMetaphoneResult.m2320a('M');
                        if (!m2329f(b, i2)) {
                            break;
                        } else {
                            i2 += 2;
                            break;
                        }
                    case 'N':
                        doubleMetaphoneResult.m2320a('N');
                        i = i2 + 1;
                        if (m2351a(b, i) != 'N') {
                            i2 = i;
                            break;
                        } else {
                            i2 += 2;
                            break;
                        }
                    case 'P':
                        i2 = m2326h(b, doubleMetaphoneResult, i2);
                        break;
                    case 'Q':
                        doubleMetaphoneResult.m2320a('K');
                        i = i2 + 1;
                        if (m2351a(b, i) != 'Q') {
                            i2 = i;
                            break;
                        } else {
                            i2 += 2;
                            break;
                        }
                    case 'R':
                        i2 = m2338c(b, doubleMetaphoneResult, i2, e);
                        break;
                    case 'S':
                        i2 = m2334d(b, doubleMetaphoneResult, i2, e);
                        break;
                    case 'T':
                        i2 = m2324j(b, doubleMetaphoneResult, i2);
                        break;
                    case 'V':
                        doubleMetaphoneResult.m2320a('F');
                        i = i2 + 1;
                        if (m2351a(b, i) != 'V') {
                            i2 = i;
                            break;
                        } else {
                            i2 += 2;
                            break;
                        }
                    case 'W':
                        i2 = m2323k(b, doubleMetaphoneResult, i2);
                        break;
                    case 'X':
                        i2 = m2322l(b, doubleMetaphoneResult, i2);
                        break;
                    case 'Z':
                        i2 = m2330e(b, doubleMetaphoneResult, i2, e);
                        break;
                }
            } else {
                doubleMetaphoneResult.m2320a('N');
            }
            i2++;
        }
        return z ? doubleMetaphoneResult.m2321a() : doubleMetaphoneResult.m2316b();
    }

    /* renamed from: b */
    public final int m2343b(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i) {
        int i2 = i + 2;
        if (!m2350a(str, i2, 1, "I", "E", "H") || m2350a(str, i2, 2, "HU")) {
            doubleMetaphoneResult.m2320a('K');
            return i2;
        }
        if (!(i == 1 && m2351a(str, i - 1) == 'A') && !m2350a(str, i - 1, 5, "UCCEE", "UCCES")) {
            doubleMetaphoneResult.m2320a('X');
        } else {
            doubleMetaphoneResult.m2318a("KS");
        }
        return i + 3;
    }

    /* renamed from: c */
    public String m2341c(String str) {
        return m2347a(str, false);
    }

    /* renamed from: d */
    public final int m2335d(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i) {
        if (m2350a(str, i, 2, "DG")) {
            int i2 = i + 2;
            if (m2350a(str, i2, 1, "I", "E", "Y")) {
                doubleMetaphoneResult.m2320a('J');
                return i + 3;
            }
            doubleMetaphoneResult.m2318a("TK");
            return i2;
        } else if (m2350a(str, i, 2, "DT", "DD")) {
            doubleMetaphoneResult.m2320a('T');
            return i + 2;
        } else {
            doubleMetaphoneResult.m2320a('T');
            return i + 1;
        }
    }

    /* renamed from: e */
    public final int m2331e(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i) {
        if (i > 0 && !m2352a(m2351a(str, i - 1))) {
            doubleMetaphoneResult.m2320a('K');
        } else if (i == 0) {
            int i2 = i + 2;
            if (m2351a(str, i2) == 'I') {
                doubleMetaphoneResult.m2320a('J');
                return i2;
            }
            doubleMetaphoneResult.m2320a('K');
            return i2;
        } else if ((i <= 1 || !m2350a(str, i - 2, 1, "B", "H", "D")) && ((i <= 2 || !m2350a(str, i - 3, 1, "B", "H", "D")) && (i <= 3 || !m2350a(str, i - 4, 1, "B", "H")))) {
            if (i > 2 && m2351a(str, i - 1) == 'U' && m2350a(str, i - 3, 1, "C", "G", "L", "R", "T")) {
                doubleMetaphoneResult.m2320a('F');
            } else if (i > 0 && m2351a(str, i - 1) != 'I') {
                doubleMetaphoneResult.m2320a('K');
            }
        }
        return i + 2;
    }

    /* renamed from: f */
    public final int m2328f(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i) {
        if ((i != 0 && !m2352a(m2351a(str, i - 1))) || !m2352a(m2351a(str, i + 1))) {
            return i + 1;
        }
        doubleMetaphoneResult.m2320a('H');
        return i + 2;
    }

    /* renamed from: g */
    public final int m2327g(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i) {
        int i2 = i + 1;
        if (m2351a(str, i2) == 'L') {
            if (m2332e(str, i)) {
                doubleMetaphoneResult.m2312c('L');
            } else {
                doubleMetaphoneResult.m2320a('L');
            }
            return i + 2;
        }
        doubleMetaphoneResult.m2320a('L');
        return i2;
    }

    /* renamed from: h */
    public final int m2326h(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i) {
        int i2 = i + 1;
        if (m2351a(str, i2) == 'H') {
            doubleMetaphoneResult.m2320a('F');
            return i + 2;
        }
        doubleMetaphoneResult.m2320a('P');
        if (m2350a(str, i2, 1, "P", "B")) {
            i2 = i + 2;
        }
        return i2;
    }

    /* renamed from: i */
    public final int m2325i(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i) {
        int i2 = i + 2;
        if (m2351a(str, i2) == 'H') {
            int i3 = i + 3;
            if (m2350a(str, i3, 2, "OO", "ER", "EN", "UY", "ED", "EM")) {
                if (m2350a(str, i3, 2, "ER", "EN")) {
                    doubleMetaphoneResult.m2317a("X", "SK");
                } else {
                    doubleMetaphoneResult.m2318a("SK");
                }
            } else if (i != 0 || m2352a(m2351a(str, 3)) || m2351a(str, 3) == 'W') {
                doubleMetaphoneResult.m2320a('X');
            } else {
                doubleMetaphoneResult.m2319a('X', 'S');
            }
        } else if (m2350a(str, i2, 1, "I", "E", "Y")) {
            doubleMetaphoneResult.m2320a('S');
        } else {
            doubleMetaphoneResult.m2318a("SK");
        }
        return i + 3;
    }

    /* renamed from: j */
    public final int m2324j(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i) {
        if (m2350a(str, i, 4, "TION")) {
            doubleMetaphoneResult.m2320a('X');
        } else if (m2350a(str, i, 3, "TIA", "TCH")) {
            doubleMetaphoneResult.m2320a('X');
        } else if (m2350a(str, i, 2, "TH") || m2350a(str, i, 3, "TTH")) {
            int i2 = i + 2;
            if (m2350a(str, i2, 2, "OM", "AM") || m2350a(str, 0, 4, "VAN ", "VON ") || m2350a(str, 0, 3, "SCH")) {
                doubleMetaphoneResult.m2320a('T');
                return i2;
            }
            doubleMetaphoneResult.m2319a('0', 'T');
            return i2;
        } else {
            doubleMetaphoneResult.m2320a('T');
            int i3 = i + 1;
            return m2350a(str, i3, 1, "T", "D") ? i + 2 : i3;
        }
        return i + 3;
    }

    /* renamed from: k */
    public final int m2323k(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i) {
        int i2 = 2;
        if (m2350a(str, i, 2, "WR")) {
            doubleMetaphoneResult.m2320a('R');
        } else {
            if (i == 0) {
                int i3 = i + 1;
                if (m2352a(m2351a(str, i3)) || m2350a(str, i, 2, "WH")) {
                    if (m2352a(m2351a(str, i3))) {
                        doubleMetaphoneResult.m2319a('A', 'F');
                    } else {
                        doubleMetaphoneResult.m2320a('A');
                    }
                    return i3;
                }
            }
            if ((i != str.length() - 1 || !m2352a(m2351a(str, i - 1))) && !m2350a(str, i - 1, 5, "EWSKI", "EWSKY", "OWSKI", "OWSKY") && !m2350a(str, 0, 3, "SCH")) {
                i2 = 4;
                if (m2350a(str, i, 4, "WICZ", "WITZ")) {
                    doubleMetaphoneResult.m2317a("TS", "FX");
                }
            } else {
                doubleMetaphoneResult.m2315b('F');
            }
            return i + 1;
        }
        return i + i2;
    }

    /* renamed from: l */
    public final int m2322l(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i) {
        if (i == 0) {
            doubleMetaphoneResult.m2320a('S');
            return i + 1;
        }
        if (i != str.length() - 1 || (!m2350a(str, i - 3, 3, "IAU", "EAU") && !m2350a(str, i - 2, 2, "AU", "OU"))) {
            doubleMetaphoneResult.m2318a("KS");
        }
        int i2 = i + 1;
        return m2350a(str, i2, 1, "C", "X") ? i + 2 : i2;
    }

    /* loaded from: classes3.dex */
    public class DoubleMetaphoneResult {

        /* renamed from: a */
        public final StringBuilder f42370a;

        /* renamed from: b */
        public final StringBuilder f42371b;

        /* renamed from: c */
        public final int f42372c;

        public DoubleMetaphoneResult(int i) {
            this.f42370a = new StringBuilder(DoubleMetaphone.this.m2353a());
            this.f42371b = new StringBuilder(DoubleMetaphone.this.m2353a());
            this.f42372c = i;
        }

        /* renamed from: a */
        public void m2320a(char c) {
            m2312c(c);
            m2315b(c);
        }

        /* renamed from: b */
        public void m2315b(char c) {
            if (this.f42371b.length() < this.f42372c) {
                this.f42371b.append(c);
            }
        }

        /* renamed from: c */
        public void m2312c(char c) {
            if (this.f42370a.length() < this.f42372c) {
                this.f42370a.append(c);
            }
        }

        /* renamed from: a */
        public void m2319a(char c, char c2) {
            m2312c(c);
            m2315b(c2);
        }

        /* renamed from: b */
        public void m2314b(String str) {
            int length = this.f42372c - this.f42371b.length();
            if (str.length() <= length) {
                this.f42371b.append(str);
            } else {
                this.f42371b.append(str.substring(0, length));
            }
        }

        /* renamed from: c */
        public void m2311c(String str) {
            int length = this.f42372c - this.f42370a.length();
            if (str.length() <= length) {
                this.f42370a.append(str);
            } else {
                this.f42370a.append(str.substring(0, length));
            }
        }

        /* renamed from: a */
        public void m2318a(String str) {
            m2311c(str);
            m2314b(str);
        }

        /* renamed from: a */
        public void m2317a(String str, String str2) {
            m2311c(str);
            m2314b(str2);
        }

        /* renamed from: b */
        public String m2316b() {
            return this.f42370a.toString();
        }

        /* renamed from: c */
        public boolean m2313c() {
            return this.f42370a.length() >= this.f42372c && this.f42371b.length() >= this.f42372c;
        }

        /* renamed from: a */
        public String m2321a() {
            return this.f42371b.toString();
        }
    }

    /* renamed from: c */
    public final int m2339c(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i) {
        if (i > 0 && m2350a(str, i, 4, "CHAE")) {
            doubleMetaphoneResult.m2319a('K', 'X');
        } else if (m2340c(str, i)) {
            doubleMetaphoneResult.m2320a('K');
        } else if (m2336d(str, i)) {
            doubleMetaphoneResult.m2320a('K');
        } else {
            if (i <= 0) {
                doubleMetaphoneResult.m2320a('X');
            } else if (m2350a(str, 0, 2, "MC")) {
                doubleMetaphoneResult.m2320a('K');
            } else {
                doubleMetaphoneResult.m2319a('X', 'K');
            }
            return i + 2;
        }
        return i + 2;
    }

    /* renamed from: f */
    public final boolean m2329f(String str, int i) {
        int i2 = i + 1;
        if (m2351a(str, i2) == 'M') {
            return true;
        }
        return m2350a(str, i + (-1), 3, "UMB") && (i2 == str.length() - 1 || m2350a(str, i + 2, 2, "ER"));
    }

    /* renamed from: b */
    public final int m2342b(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i, boolean z) {
        if (m2350a(str, i, 4, "JOSE") || m2350a(str, 0, 4, "SAN ")) {
            if ((i == 0 && m2351a(str, i + 4) == ' ') || str.length() == 4 || m2350a(str, 0, 4, "SAN ")) {
                doubleMetaphoneResult.m2320a('H');
            } else {
                doubleMetaphoneResult.m2319a('J', 'H');
            }
            return i + 1;
        }
        if (i != 0 || m2350a(str, i, 4, "JOSE")) {
            int i2 = i - 1;
            if (m2352a(m2351a(str, i2)) && !z) {
                int i3 = i + 1;
                if (m2351a(str, i3) == 'A' || m2351a(str, i3) == 'O') {
                    doubleMetaphoneResult.m2319a('J', 'H');
                }
            }
            if (i == str.length() - 1) {
                doubleMetaphoneResult.m2319a('J', ' ');
            } else if (!m2350a(str, i + 1, 1, f42368d) && !m2350a(str, i2, 1, "S", "K", "L")) {
                doubleMetaphoneResult.m2320a('J');
            }
        } else {
            doubleMetaphoneResult.m2319a('J', 'A');
        }
        int i4 = i + 1;
        return m2351a(str, i4) == 'J' ? i + 2 : i4;
    }

    /* renamed from: d */
    public final int m2334d(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i, boolean z) {
        if (!m2350a(str, i - 1, 3, "ISL", "YSL")) {
            if (i != 0 || !m2350a(str, i, 5, "SUGAR")) {
                if (m2350a(str, i, 2, "SH")) {
                    if (m2350a(str, i + 1, 4, "HEIM", "HOEK", "HOLM", "HOLZ")) {
                        doubleMetaphoneResult.m2320a('S');
                    } else {
                        doubleMetaphoneResult.m2320a('X');
                    }
                } else if (m2350a(str, i, 3, "SIO", "SIA") || m2350a(str, i, 4, "SIAN")) {
                    if (z) {
                        doubleMetaphoneResult.m2320a('S');
                    } else {
                        doubleMetaphoneResult.m2319a('S', 'X');
                    }
                    return i + 3;
                } else {
                    if (i != 0 || !m2350a(str, i + 1, 1, "M", "N", "L", "W")) {
                        int i2 = i + 1;
                        if (!m2350a(str, i2, 1, "Z")) {
                            if (m2350a(str, i, 2, "SC")) {
                                return m2325i(str, doubleMetaphoneResult, i);
                            }
                            if (i != str.length() - 1 || !m2350a(str, i - 2, 2, "AI", "OI")) {
                                doubleMetaphoneResult.m2320a('S');
                            } else {
                                doubleMetaphoneResult.m2315b('S');
                            }
                            if (!m2350a(str, i2, 1, "S", "Z")) {
                                return i2;
                            }
                        }
                    }
                    doubleMetaphoneResult.m2319a('S', 'X');
                    int i3 = i + 1;
                    if (!m2350a(str, i3, 1, "Z")) {
                        return i3;
                    }
                }
                return i + 2;
            }
            doubleMetaphoneResult.m2319a('X', 'S');
        }
        return i + 1;
    }

    /* renamed from: c */
    public final int m2338c(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i, boolean z) {
        if (i != str.length() - 1 || z || !m2350a(str, i - 2, 2, "IE") || m2350a(str, i - 4, 2, "ME", "MA")) {
            doubleMetaphoneResult.m2320a('R');
        } else {
            doubleMetaphoneResult.m2315b('R');
        }
        int i2 = i + 1;
        return m2351a(str, i2) == 'R' ? i + 2 : i2;
    }

    /* renamed from: e */
    public final int m2330e(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i, boolean z) {
        int i2 = i + 1;
        if (m2351a(str, i2) == 'H') {
            doubleMetaphoneResult.m2320a('J');
            return i + 2;
        }
        if (m2350a(str, i2, 2, "ZO", "ZI", "ZA") || (z && i > 0 && m2351a(str, i - 1) != 'T')) {
            doubleMetaphoneResult.m2317a("S", "TS");
        } else {
            doubleMetaphoneResult.m2320a('S');
        }
        if (m2351a(str, i2) == 'Z') {
            i2 = i + 2;
        }
        return i2;
    }

    /* renamed from: c */
    public final boolean m2340c(String str, int i) {
        if (i != 0) {
            return false;
        }
        int i2 = i + 1;
        return (m2350a(str, i2, 5, "HARAC", "HARIS") || m2350a(str, i2, 3, "HOR", "HYM", "HIA", "HEM")) && !m2350a(str, 0, 5, "CHORE");
    }

    /* renamed from: e */
    public final boolean m2332e(String str, int i) {
        if (i != str.length() - 3 || !m2350a(str, i - 1, 4, "ILLO", "ILLA", "ALLE")) {
            return (m2350a(str, str.length() - 2, 2, "AS", "OS") || m2350a(str, str.length() - 1, 1, "A", "O")) && m2350a(str, i - 1, 4, "ALLE");
        }
        return true;
    }

    /* renamed from: b */
    public final boolean m2344b(String str, int i) {
        if (m2350a(str, i, 4, "CHIA")) {
            return true;
        }
        if (i <= 1) {
            return false;
        }
        int i2 = i - 2;
        if (m2352a(m2351a(str, i2)) || !m2350a(str, i - 1, 3, "ACH")) {
            return false;
        }
        char a = m2351a(str, i + 2);
        return !(a == 'I' || a == 'E') || m2350a(str, i2, 6, "BACHER", "MACHER");
    }

    /* renamed from: e */
    public final boolean m2333e(String str) {
        return str.indexOf(87) > -1 || str.indexOf(75) > -1 || str.indexOf("CZ") > -1 || str.indexOf("WITZ") > -1;
    }

    /* renamed from: d */
    public final boolean m2336d(String str, int i) {
        if (!m2350a(str, 0, 4, "VAN ", "VON ") && !m2350a(str, 0, 3, "SCH") && !m2350a(str, i - 2, 6, "ORCHES", "ARCHIT", "ORCHID")) {
            int i2 = i + 2;
            if (!m2350a(str, i2, 1, "T", "S")) {
                if (!m2350a(str, i - 1, 1, "A", "O", "U", "E") && i != 0) {
                    return false;
                }
                if (!m2350a(str, i2, 1, f42366b) && i + 1 != str.length() - 1) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: b */
    public final String m2345b(String str) {
        if (str == null) {
            return null;
        }
        String trim = str.trim();
        if (trim.length() == 0) {
            return null;
        }
        return trim.toUpperCase(Locale.ENGLISH);
    }

    /* renamed from: d */
    public final boolean m2337d(String str) {
        for (String str2 : f42365a) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.apache.commons.codec.Encoder
    /* renamed from: a */
    public Object mo2214a(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return m2341c((String) obj);
        }
        throw new EncoderException("DoubleMetaphone encode parameter is not of type String");
    }

    /* renamed from: a */
    public int m2353a() {
        return this.f42369e;
    }

    /* renamed from: a */
    public final int m2346a(DoubleMetaphoneResult doubleMetaphoneResult, int i) {
        if (i == 0) {
            doubleMetaphoneResult.m2320a('A');
        }
        return i + 1;
    }

    /* renamed from: a */
    public final int m2349a(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i) {
        if (m2344b(str, i)) {
            doubleMetaphoneResult.m2320a('K');
        } else if (i == 0 && m2350a(str, i, 6, "CAESAR")) {
            doubleMetaphoneResult.m2320a('S');
        } else if (m2350a(str, i, 2, "CH")) {
            return m2339c(str, doubleMetaphoneResult, i);
        } else {
            if (!m2350a(str, i, 2, "CZ") || m2350a(str, i - 2, 4, "WICZ")) {
                int i2 = i + 1;
                if (m2350a(str, i2, 3, "CIA")) {
                    doubleMetaphoneResult.m2320a('X');
                } else if (m2350a(str, i, 2, "CC") && (i != 1 || m2351a(str, 0) != 'M')) {
                    return m2343b(str, doubleMetaphoneResult, i);
                } else {
                    if (m2350a(str, i, 2, "CK", "CG", "CQ")) {
                        doubleMetaphoneResult.m2320a('K');
                    } else if (!m2350a(str, i, 2, "CI", "CE", "CY")) {
                        doubleMetaphoneResult.m2320a('K');
                        if (!m2350a(str, i2, 2, " C", " Q", " G")) {
                            if (!m2350a(str, i2, 1, "C", "K", "Q") || m2350a(str, i2, 2, "CE", "CI")) {
                                return i2;
                            }
                        }
                    } else if (m2350a(str, i, 3, "CIO", "CIE", "CIA")) {
                        doubleMetaphoneResult.m2319a('S', 'X');
                    } else {
                        doubleMetaphoneResult.m2320a('S');
                    }
                }
                return i + 3;
            }
            doubleMetaphoneResult.m2319a('S', 'X');
        }
        return i + 2;
    }

    /* renamed from: a */
    public final int m2348a(String str, DoubleMetaphoneResult doubleMetaphoneResult, int i, boolean z) {
        int i2 = i + 1;
        if (m2351a(str, i2) == 'H') {
            return m2331e(str, doubleMetaphoneResult, i);
        }
        if (m2351a(str, i2) == 'N') {
            if (i == 1 && m2352a(m2351a(str, 0)) && !z) {
                doubleMetaphoneResult.m2317a("KN", "N");
            } else if (m2350a(str, i + 2, 2, "EY") || m2351a(str, i2) == 'Y' || z) {
                doubleMetaphoneResult.m2318a("KN");
            } else {
                doubleMetaphoneResult.m2317a("N", "KN");
            }
        } else if (m2350a(str, i2, 2, "LI") && !z) {
            doubleMetaphoneResult.m2317a("KL", "L");
        } else if (i != 0 || (m2351a(str, i2) != 'Y' && !m2350a(str, i2, 2, f42367c))) {
            if ((m2350a(str, i2, 2, "ER") || m2351a(str, i2) == 'Y') && !m2350a(str, 0, 6, "DANGER", "RANGER", "MANGER")) {
                int i3 = i - 1;
                if (!m2350a(str, i3, 1, "E", "I") && !m2350a(str, i3, 3, "RGY", "OGY")) {
                    doubleMetaphoneResult.m2319a('K', 'J');
                    return i + 2;
                }
            }
            if (m2350a(str, i2, 1, "E", "I", "Y") || m2350a(str, i - 1, 4, "AGGI", "OGGI")) {
                if (m2350a(str, 0, 4, "VAN ", "VON ") || m2350a(str, 0, 3, "SCH") || m2350a(str, i2, 2, "ET")) {
                    doubleMetaphoneResult.m2320a('K');
                } else if (m2350a(str, i2, 3, "IER")) {
                    doubleMetaphoneResult.m2320a('J');
                } else {
                    doubleMetaphoneResult.m2319a('J', 'K');
                }
                return i + 2;
            } else if (m2351a(str, i2) == 'G') {
                int i4 = i + 2;
                doubleMetaphoneResult.m2320a('K');
                return i4;
            } else {
                doubleMetaphoneResult.m2320a('K');
                return i2;
            }
        } else {
            doubleMetaphoneResult.m2319a('K', 'J');
        }
        return i + 2;
    }

    /* renamed from: a */
    public final boolean m2352a(char c) {
        return "AEIOUY".indexOf(c) != -1;
    }

    /* renamed from: a */
    public char m2351a(String str, int i) {
        if (i < 0 || i >= str.length()) {
            return (char) 0;
        }
        return str.charAt(i);
    }

    /* renamed from: a */
    public static boolean m2350a(String str, int i, int i2, String... strArr) {
        int i3;
        if (i < 0 || (i3 = i2 + i) > str.length()) {
            return false;
        }
        String substring = str.substring(i, i3);
        for (String str2 : strArr) {
            if (substring.equals(str2)) {
                return true;
            }
        }
        return false;
    }
}
