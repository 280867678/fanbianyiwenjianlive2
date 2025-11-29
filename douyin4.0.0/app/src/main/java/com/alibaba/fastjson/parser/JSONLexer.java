package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.blankj.utilcode.constant.CacheConstants;
import com.google.android.exoplayer2.C2423C;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.text.Typography;

/* renamed from: com.alibaba.fastjson.parser.d */
/* loaded from: classes.dex */
public final class JSONLexer {

    /* renamed from: B */
    protected static final int[] f10715B;

    /* renamed from: C */
    public static final char[] f10716C;

    /* renamed from: D */
    static final int[] f10717D;

    /* renamed from: E */
    public static final boolean[] f10718E;

    /* renamed from: F */
    public static final boolean[] f10719F;

    /* renamed from: G */
    private static boolean f10720G = false;

    /* renamed from: H */
    private static final ThreadLocal<char[]> f10721H;

    /* renamed from: a */
    public static final char f10722a = 26;

    /* renamed from: b */
    public static final int f10723b = -1;

    /* renamed from: c */
    public static final int f10724c = -2;

    /* renamed from: d */
    public static final int f10725d = 0;

    /* renamed from: e */
    public static final int f10726e = 3;

    /* renamed from: f */
    public static final int f10727f = 4;

    /* renamed from: A */
    protected long f10728A;

    /* renamed from: g */
    protected int f10729g;

    /* renamed from: h */
    protected int f10730h;

    /* renamed from: i */
    public int f10731i;

    /* renamed from: j */
    protected char f10732j;

    /* renamed from: k */
    protected int f10733k;

    /* renamed from: l */
    protected int f10734l;

    /* renamed from: m */
    protected char[] f10735m;

    /* renamed from: n */
    protected int f10736n;

    /* renamed from: o */
    protected boolean f10737o;

    /* renamed from: p */
    protected boolean f10738p;

    /* renamed from: q */
    protected int f10739q;

    /* renamed from: r */
    protected boolean f10740r;

    /* renamed from: s */
    public TimeZone f10741s;

    /* renamed from: t */
    public Locale f10742t;

    /* renamed from: u */
    public Calendar f10743u;

    /* renamed from: v */
    public int f10744v;

    /* renamed from: w */
    protected final String f10745w;

    /* renamed from: x */
    protected final int f10746x;

    /* renamed from: y */
    protected String f10747y;

    /* renamed from: z */
    public boolean f10748z;

    /* renamed from: a */
    static boolean m33327a(char c, char c2, char c3, char c4, char c5, char c6, int i, int i2) {
        if (c < '1' || c > '3' || c2 < '0' || c2 > '9' || c3 < '0' || c3 > '9' || c4 < '0' || c4 > '9') {
            return false;
        }
        if (c5 == '0') {
            if (c6 < '1' || c6 > '9') {
                return false;
            }
        } else if (c5 != '1') {
            return false;
        } else {
            if (!(c6 == '0' || c6 == '1' || c6 == '2')) {
                return false;
            }
        }
        if (i == 48) {
            return i2 >= 49 && i2 <= 57;
        }
        if (i == 49 || i == 50) {
            return i2 >= 48 && i2 <= 57;
        }
        if (i == 51) {
            return i2 == 48 || i2 == 49;
        }
        return false;
    }

    /* renamed from: b */
    static boolean m33313b(char c, char c2, char c3, char c4, char c5, char c6) {
        if (c == '0') {
            if (c2 < '0' || c2 > '9') {
                return false;
            }
        } else if (c == '1') {
            if (c2 < '0' || c2 > '9') {
                return false;
            }
        } else if (c != '2' || c2 < '0' || c2 > '4') {
            return false;
        }
        if (c3 < '0' || c3 > '5') {
            if (!(c3 == '6' && c4 == '0')) {
                return false;
            }
        } else if (c4 < '0' || c4 > '9') {
            return false;
        }
        return (c5 < '0' || c5 > '5') ? c5 == '6' && c6 == '0' : c6 >= '0' && c6 <= '9';
    }

    static {
        int i;
        try {
            i = Class.forName("android.os.Build$VERSION").getField("SDK_INT").getInt(null);
        } catch (Exception unused) {
            i = -1;
        }
        char c = 0;
        f10720G = i >= 23;
        f10721H = new ThreadLocal<>();
        f10715B = new int[103];
        for (int i2 = 48; i2 <= 57; i2++) {
            f10715B[i2] = i2 - 48;
        }
        for (int i3 = 97; i3 <= 102; i3++) {
            f10715B[i3] = (i3 - 97) + 10;
        }
        for (int i4 = 65; i4 <= 70; i4++) {
            f10715B[i4] = (i4 - 65) + 10;
        }
        f10716C = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        f10717D = new int[256];
        Arrays.fill(f10717D, -1);
        int length = f10716C.length;
        for (int i5 = 0; i5 < length; i5++) {
            f10717D[f10716C[i5]] = i5;
        }
        f10717D[61] = 0;
        f10718E = new boolean[256];
        char c2 = 0;
        while (true) {
            boolean[] zArr = f10718E;
            if (c2 >= zArr.length) {
                break;
            }
            if (c2 >= 'A' && c2 <= 'Z') {
                zArr[c2] = true;
            } else if (c2 >= 'a' && c2 <= 'z') {
                f10718E[c2] = true;
            } else if (c2 == '_') {
                f10718E[c2] = true;
            }
            c2 = (char) (c2 + 1);
        }
        f10719F = new boolean[256];
        while (true) {
            boolean[] zArr2 = f10719F;
            if (c < zArr2.length) {
                if (c >= 'A' && c <= 'Z') {
                    zArr2[c] = true;
                } else if (c >= 'a' && c <= 'z') {
                    f10719F[c] = true;
                } else if (c == '_') {
                    f10719F[c] = true;
                } else if (c >= '0' && c <= '9') {
                    f10719F[c] = true;
                }
                c = (char) (c + 1);
            } else {
                return;
            }
        }
    }

    public JSONLexer(String str) {
        this(str, JSON.DEFAULT_PARSER_FEATURE);
    }

    public JSONLexer(char[] cArr, int i) {
        this(cArr, i, JSON.DEFAULT_PARSER_FEATURE);
    }

    public JSONLexer(char[] cArr, int i, int i2) {
        this(new String(cArr, 0, i), i2);
    }

    public JSONLexer(String str, int i) {
        this.f10731i = JSON.DEFAULT_PARSER_FEATURE;
        boolean z = false;
        this.f10737o = false;
        this.f10738p = false;
        this.f10741s = JSON.defaultTimeZone;
        this.f10742t = JSON.defaultLocale;
        String str2 = null;
        this.f10743u = null;
        this.f10744v = 0;
        this.f10735m = f10721H.get();
        if (this.f10735m == null) {
            this.f10735m = new char[512];
        }
        this.f10731i = i;
        this.f10745w = str;
        this.f10746x = this.f10745w.length();
        this.f10733k = -1;
        int i2 = this.f10733k + 1;
        this.f10733k = i2;
        this.f10732j = i2 >= this.f10746x ? f10722a : this.f10745w.charAt(i2);
        if (this.f10732j == 65279) {
            m33307c();
        }
        this.f10747y = (Feature.InitStringFieldAsEmpty.mask & i) != 0 ? "" : str2;
        this.f10748z = (Feature.DisableCircularReferenceDetect.mask & i) != 0 ? true : z;
    }

    /* renamed from: a */
    public final int m33332a() {
        return this.f10729g;
    }

    /* renamed from: b */
    public void m33315b() {
        char[] cArr = this.f10735m;
        if (cArr.length <= 8196) {
            f10721H.set(cArr);
        }
        this.f10735m = null;
    }

    /* renamed from: c */
    public char m33307c() {
        int i = this.f10733k + 1;
        this.f10733k = i;
        char charAt = i >= this.f10746x ? f10722a : this.f10745w.charAt(i);
        this.f10732j = charAt;
        return charAt;
    }

    /* renamed from: a */
    public final void m33322a(Feature feature, boolean z) {
        if (z) {
            this.f10731i |= feature.mask;
        } else {
            this.f10731i &= ~feature.mask;
        }
        if (feature == Feature.InitStringFieldAsEmpty) {
            this.f10747y = z ? "" : null;
        }
        this.f10748z = (this.f10731i & Feature.DisableCircularReferenceDetect.mask) != 0;
    }

    /* renamed from: a */
    public final boolean m33323a(Feature feature) {
        return (feature.mask & this.f10731i) != 0;
    }

    /* renamed from: a */
    public final void m33331a(char c) {
        this.f10736n = 0;
        while (true) {
            char c2 = this.f10732j;
            if (c2 == c) {
                int i = this.f10733k + 1;
                this.f10733k = i;
                this.f10732j = i >= this.f10746x ? f10722a : this.f10745w.charAt(i);
                m33303e();
                return;
            } else if (c2 == ' ' || c2 == '\n' || c2 == '\r' || c2 == '\t' || c2 == '\f' || c2 == '\b') {
                m33307c();
            } else {
                throw new JSONException("not match " + c + " - " + this.f10732j);
            }
        }
    }

    /* renamed from: d */
    public final String m33305d() {
        char charAt = this.f10745w.charAt((this.f10739q + this.f10736n) - 1);
        int i = this.f10736n;
        if (charAt == 'L' || charAt == 'S' || charAt == 'B' || charAt == 'F' || charAt == 'D') {
            i--;
        }
        return m33311b(this.f10739q, i);
    }

    /* renamed from: a */
    protected char m33326a(int i) {
        return i >= this.f10746x ? f10722a : this.f10745w.charAt(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0027, code lost:
        m33281p();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002a, code lost:
        return;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m33303e() {
        /*
            Method dump skipped, instructions count: 542
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexer.m33303e():void");
    }

    /* renamed from: b */
    public final void m33312b(int i) {
        this.f10736n = 0;
        while (true) {
            if (i != 2) {
                char c = f10722a;
                if (i == 4) {
                    char c2 = this.f10732j;
                    if (c2 == '\"') {
                        this.f10730h = this.f10733k;
                        m33293j();
                        return;
                    } else if (c2 >= '0' && c2 <= '9') {
                        this.f10730h = this.f10733k;
                        m33281p();
                        return;
                    } else if (this.f10732j == '{') {
                        this.f10729g = 12;
                        int i2 = this.f10733k + 1;
                        this.f10733k = i2;
                        if (i2 < this.f10746x) {
                            c = this.f10745w.charAt(i2);
                        }
                        this.f10732j = c;
                        return;
                    }
                } else if (i == 12) {
                    char c3 = this.f10732j;
                    if (c3 == '{') {
                        this.f10729g = 12;
                        int i3 = this.f10733k + 1;
                        this.f10733k = i3;
                        if (i3 < this.f10746x) {
                            c = this.f10745w.charAt(i3);
                        }
                        this.f10732j = c;
                        return;
                    } else if (c3 == '[') {
                        this.f10729g = 14;
                        int i4 = this.f10733k + 1;
                        this.f10733k = i4;
                        if (i4 < this.f10746x) {
                            c = this.f10745w.charAt(i4);
                        }
                        this.f10732j = c;
                        return;
                    }
                } else if (i != 18) {
                    if (i != 20) {
                        switch (i) {
                            case 14:
                                char c4 = this.f10732j;
                                if (c4 == '[') {
                                    this.f10729g = 14;
                                    m33307c();
                                    return;
                                } else if (c4 == '{') {
                                    this.f10729g = 12;
                                    m33307c();
                                    return;
                                }
                                break;
                            case 15:
                                if (this.f10732j == ']') {
                                    this.f10729g = 15;
                                    m33307c();
                                    return;
                                }
                                break;
                            case 16:
                                char c5 = this.f10732j;
                                if (c5 == ',') {
                                    this.f10729g = 16;
                                    int i5 = this.f10733k + 1;
                                    this.f10733k = i5;
                                    if (i5 < this.f10746x) {
                                        c = this.f10745w.charAt(i5);
                                    }
                                    this.f10732j = c;
                                    return;
                                } else if (c5 == '}') {
                                    this.f10729g = 13;
                                    int i6 = this.f10733k + 1;
                                    this.f10733k = i6;
                                    if (i6 < this.f10746x) {
                                        c = this.f10745w.charAt(i6);
                                    }
                                    this.f10732j = c;
                                    return;
                                } else if (c5 == ']') {
                                    this.f10729g = 15;
                                    int i7 = this.f10733k + 1;
                                    this.f10733k = i7;
                                    if (i7 < this.f10746x) {
                                        c = this.f10745w.charAt(i7);
                                    }
                                    this.f10732j = c;
                                    return;
                                } else if (c5 == 26) {
                                    this.f10729g = 20;
                                    return;
                                }
                                break;
                        }
                    }
                    if (this.f10732j == 26) {
                        this.f10729g = 20;
                        return;
                    }
                } else {
                    m33301f();
                    return;
                }
            } else {
                char c6 = this.f10732j;
                if (c6 < '0' || c6 > '9') {
                    char c7 = this.f10732j;
                    if (c7 == '\"') {
                        this.f10730h = this.f10733k;
                        m33293j();
                        return;
                    } else if (c7 == '[') {
                        this.f10729g = 14;
                        m33307c();
                        return;
                    } else if (c7 == '{') {
                        this.f10729g = 12;
                        m33307c();
                        return;
                    }
                } else {
                    this.f10730h = this.f10733k;
                    m33281p();
                    return;
                }
            }
            char c8 = this.f10732j;
            if (c8 == ' ' || c8 == '\n' || c8 == '\r' || c8 == '\t' || c8 == '\f' || c8 == '\b') {
                m33307c();
            } else {
                m33303e();
                return;
            }
        }
    }

    /* renamed from: f */
    public final void m33301f() {
        while (true) {
            char c = this.f10732j;
            if (!(c <= ' ' && (c == ' ' || c == '\n' || c == '\r' || c == '\t' || c == '\f' || c == '\b'))) {
                break;
            }
            m33307c();
        }
        char c2 = this.f10732j;
        if (c2 == '_' || Character.isLetter(c2)) {
            m33275v();
        } else {
            m33303e();
        }
    }

    /* renamed from: g */
    public final Number m33299g() throws NumberFormatException {
        char c;
        boolean z;
        long j;
        long j2;
        int i = this.f10739q;
        int i2 = this.f10736n + i;
        int i3 = i2 - 1;
        char charAt = i3 >= this.f10746x ? f10722a : this.f10745w.charAt(i3);
        if (charAt == 'B') {
            i2--;
            c = 'B';
        } else if (charAt == 'L') {
            i2--;
            c = 'L';
        } else if (charAt != 'S') {
            c = ' ';
        } else {
            i2--;
            c = 'S';
        }
        int i4 = this.f10739q;
        if ((i4 >= this.f10746x ? f10722a : this.f10745w.charAt(i4)) == '-') {
            j = Long.MIN_VALUE;
            i++;
            z = true;
        } else {
            j = C2423C.f15137b;
            z = false;
        }
        if (i < i2) {
            i++;
            j2 = -((i >= this.f10746x ? f10722a : this.f10745w.charAt(i)) - '0');
        } else {
            j2 = 0;
        }
        while (i < i2) {
            i++;
            int charAt2 = (i >= this.f10746x ? f10722a : this.f10745w.charAt(i)) - '0';
            if (j2 < -922337203685477580L) {
                return new BigInteger(m33305d());
            }
            long j3 = j2 * 10;
            long j4 = charAt2;
            if (j3 < j + j4) {
                return new BigInteger(m33305d());
            }
            j2 = j3 - j4;
        }
        if (!z) {
            long j5 = -j2;
            if (j5 > 2147483647L || c == 'L') {
                return Long.valueOf(j5);
            }
            if (c == 'S') {
                return Short.valueOf((short) j5);
            }
            if (c == 'B') {
                return Byte.valueOf((byte) j5);
            }
            return Integer.valueOf((int) j5);
        } else if (i <= this.f10739q + 1) {
            throw new NumberFormatException(m33305d());
        } else if (j2 < -2147483648L || c == 'L') {
            return Long.valueOf(j2);
        } else {
            if (c == 'S') {
                return Short.valueOf((short) j2);
            }
            if (c == 'B') {
                return Byte.valueOf((byte) j2);
            }
            return Integer.valueOf((int) j2);
        }
    }

    /* renamed from: a */
    public final String m33321a(SymbolTable nVar) {
        char c;
        while (true) {
            c = this.f10732j;
            if (c != ' ' && c != '\n' && c != '\r' && c != '\t' && c != '\f' && c != '\b') {
                break;
            }
            m33307c();
        }
        if (c == '\"') {
            return m33320a(nVar, Typography.quote);
        }
        if (c == '\'') {
            return m33320a(nVar, '\'');
        }
        if (c == '}') {
            m33307c();
            this.f10729g = 13;
            return null;
        } else if (c == ',') {
            m33307c();
            this.f10729g = 16;
            return null;
        } else if (c != 26) {
            return m33309b(nVar);
        } else {
            this.f10729g = 20;
            return null;
        }
    }

    /* renamed from: a */
    public String m33320a(SymbolTable nVar, char c) {
        String str;
        int i = this.f10733k + 1;
        int indexOf = this.f10745w.indexOf(c, i);
        if (indexOf != -1) {
            int i2 = indexOf - i;
            char[] a = m33325a(this.f10733k + 1, i2);
            int i3 = indexOf;
            boolean z = false;
            while (i2 > 0 && a[i2 - 1] == '\\') {
                int i4 = 1;
                for (int i5 = i2 - 2; i5 >= 0 && a[i5] == '\\'; i5--) {
                    i4++;
                }
                if (i4 % 2 == 0) {
                    break;
                }
                int indexOf2 = this.f10745w.indexOf(c, i3 + 1);
                int i6 = (indexOf2 - i3) + i2;
                if (i6 >= a.length) {
                    int length = (a.length * 3) / 2;
                    if (length < i6) {
                        length = i6;
                    }
                    char[] cArr = new char[length];
                    System.arraycopy(a, 0, cArr, 0, a.length);
                    a = cArr;
                }
                this.f10745w.getChars(i3, indexOf2, a, i2);
                i3 = indexOf2;
                i2 = i6;
                z = true;
            }
            if (!z) {
                int i7 = 0;
                for (int i8 = 0; i8 < i2; i8++) {
                    char c2 = a[i8];
                    i7 = (i7 * 31) + c2;
                    if (c2 == '\\') {
                        z = true;
                    }
                }
                if (z) {
                    str = m33316a(a, i2);
                } else {
                    str = i2 < 20 ? nVar.m33243a(a, 0, i2, i7) : new String(a, 0, i2);
                }
            } else {
                str = m33316a(a, i2);
            }
            this.f10733k = i3 + 1;
            int i9 = this.f10733k;
            this.f10732j = i9 >= this.f10746x ? f10722a : this.f10745w.charAt(i9);
            return str;
        }
        throw new JSONException("unclosed str, " + m33297h());
    }

    /* renamed from: a */
    private static String m33316a(char[] cArr, int i) {
        char[] cArr2 = new char[i];
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            char c = cArr[i2];
            if (c != '\\') {
                i3++;
                cArr2[i3] = c;
            } else {
                i2++;
                char c2 = cArr[i2];
                switch (c2) {
                    case '/':
                        i3++;
                        cArr2[i3] = '/';
                        continue;
                    case '0':
                        i3++;
                        cArr2[i3] = 0;
                        continue;
                    case '1':
                        i3++;
                        cArr2[i3] = 1;
                        continue;
                    case '2':
                        i3++;
                        cArr2[i3] = 2;
                        continue;
                    case '3':
                        i3++;
                        cArr2[i3] = 3;
                        continue;
                    case '4':
                        i3++;
                        cArr2[i3] = 4;
                        continue;
                    case '5':
                        i3++;
                        cArr2[i3] = 5;
                        continue;
                    case '6':
                        i3++;
                        cArr2[i3] = 6;
                        continue;
                    case '7':
                        i3++;
                        cArr2[i3] = 7;
                        continue;
                    default:
                        switch (c2) {
                            case 't':
                                i3++;
                                cArr2[i3] = '\t';
                                continue;
                            case 'u':
                                i3++;
                                int i4 = i2 + 1;
                                int i5 = i4 + 1;
                                int i6 = i5 + 1;
                                i2 = i6 + 1;
                                cArr2[i3] = (char) Integer.parseInt(new String(new char[]{cArr[i4], cArr[i5], cArr[i6], cArr[i2]}), 16);
                                continue;
                            case 'v':
                                i3++;
                                cArr2[i3] = 11;
                                continue;
                            default:
                                switch (c2) {
                                    case '\"':
                                        i3++;
                                        cArr2[i3] = Typography.quote;
                                        continue;
                                    case '\'':
                                        i3++;
                                        cArr2[i3] = '\'';
                                        continue;
                                    case 'F':
                                    case 'f':
                                        i3++;
                                        cArr2[i3] = '\f';
                                        continue;
                                    case '\\':
                                        i3++;
                                        cArr2[i3] = '\\';
                                        continue;
                                    case 'b':
                                        i3++;
                                        cArr2[i3] = '\b';
                                        continue;
                                    case 'n':
                                        i3++;
                                        cArr2[i3] = '\n';
                                        continue;
                                    case 'r':
                                        i3++;
                                        cArr2[i3] = '\r';
                                        continue;
                                    case 'x':
                                        i3++;
                                        int[] iArr = f10715B;
                                        int i7 = i2 + 1;
                                        i2 = i7 + 1;
                                        cArr2[i3] = (char) ((iArr[cArr[i7]] * 16) + iArr[cArr[i2]]);
                                        continue;
                                        continue;
                                        continue;
                                    default:
                                        throw new JSONException("unclosed.str.lit");
                                }
                        }
                }
            }
            i2++;
        }
        return new String(cArr2, 0, i3);
    }

    /* renamed from: h */
    public String m33297h() {
        StringBuilder sb = new StringBuilder();
        sb.append("pos ");
        sb.append(this.f10733k);
        sb.append(", json : ");
        sb.append(this.f10746x < 65536 ? this.f10745w : this.f10745w.substring(0, 65536));
        return sb.toString();
    }

    /* renamed from: i */
    protected void m33295i() {
        m33307c();
        char c = this.f10732j;
        if (c == '/') {
            do {
                m33307c();
            } while (this.f10732j != '\n');
            m33307c();
        } else if (c == '*') {
            m33307c();
            while (true) {
                char c2 = this.f10732j;
                if (c2 == 26) {
                    return;
                }
                if (c2 == '*') {
                    m33307c();
                    if (this.f10732j == '/') {
                        m33307c();
                        return;
                    }
                } else {
                    m33307c();
                }
            }
        } else {
            throw new JSONException("invalid comment");
        }
    }

    /* renamed from: b */
    public final String m33309b(SymbolTable nVar) {
        int i = this.f10732j;
        boolean[] zArr = f10718E;
        if (i >= zArr.length || zArr[i]) {
            this.f10739q = this.f10733k;
            this.f10736n = 1;
            while (true) {
                char c = m33307c();
                boolean[] zArr2 = f10719F;
                if (c < zArr2.length && !zArr2[c]) {
                    break;
                }
                i = (i * 31) + c;
                this.f10736n++;
            }
            this.f10732j = m33326a(this.f10733k);
            this.f10729g = 18;
            if (this.f10736n != 4 || !this.f10745w.startsWith("null", this.f10739q)) {
                return nVar.m33244a(this.f10745w, this.f10739q, this.f10736n, i);
            }
            return null;
        }
        throw new JSONException("illegal identifier : " + this.f10732j + ", " + m33297h());
    }

    /* renamed from: j */
    public final void m33293j() {
        char c = this.f10732j;
        int i = this.f10733k + 1;
        int indexOf = this.f10745w.indexOf(c, i);
        if (indexOf != -1) {
            int i2 = indexOf - i;
            char[] a = m33325a(this.f10733k + 1, i2);
            boolean z = false;
            while (i2 > 0 && a[i2 - 1] == '\\') {
                int i3 = 1;
                for (int i4 = i2 - 2; i4 >= 0 && a[i4] == '\\'; i4--) {
                    i3++;
                }
                if (i3 % 2 == 0) {
                    break;
                }
                int indexOf2 = this.f10745w.indexOf(c, indexOf + 1);
                int i5 = (indexOf2 - indexOf) + i2;
                if (i5 >= a.length) {
                    int length = (a.length * 3) / 2;
                    if (length < i5) {
                        length = i5;
                    }
                    char[] cArr = new char[length];
                    System.arraycopy(a, 0, cArr, 0, a.length);
                    a = cArr;
                }
                this.f10745w.getChars(indexOf, indexOf2, a, i2);
                indexOf = indexOf2;
                i2 = i5;
                z = true;
            }
            if (!z) {
                for (int i6 = 0; i6 < i2; i6++) {
                    if (a[i6] == '\\') {
                        z = true;
                    }
                }
            }
            this.f10735m = a;
            this.f10736n = i2;
            this.f10739q = this.f10733k;
            this.f10740r = z;
            this.f10733k = indexOf + 1;
            int i7 = this.f10733k;
            this.f10732j = i7 >= this.f10746x ? f10722a : this.f10745w.charAt(i7);
            this.f10729g = 4;
            return;
        }
        throw new JSONException("unclosed str, " + m33297h());
    }

    /* renamed from: b */
    public String m33314b(char c) {
        String str;
        int i = this.f10733k + 1;
        int indexOf = this.f10745w.indexOf(c, i);
        if (indexOf != -1) {
            if (f10720G) {
                str = this.f10745w.substring(i, indexOf);
            } else {
                int i2 = indexOf - i;
                str = new String(m33325a(this.f10733k + 1, i2), 0, i2);
            }
            if (str.indexOf(92) != -1) {
                while (true) {
                    int i3 = 0;
                    for (int i4 = indexOf - 1; i4 >= 0 && this.f10745w.charAt(i4) == '\\'; i4--) {
                        i3++;
                    }
                    if (i3 % 2 == 0) {
                        break;
                    }
                    indexOf = this.f10745w.indexOf(c, indexOf + 1);
                }
                int i5 = indexOf - i;
                str = m33316a(m33325a(this.f10733k + 1, i5), i5);
            }
            this.f10733k = indexOf + 1;
            int i6 = this.f10733k;
            this.f10732j = i6 >= this.f10746x ? f10722a : this.f10745w.charAt(i6);
            return str;
        }
        throw new JSONException("unclosed str, " + m33297h());
    }

    /* renamed from: k */
    public final int m33291k() {
        boolean z;
        int i;
        int i2 = this.f10739q;
        int i3 = this.f10736n + i2;
        int i4 = 0;
        if ((i2 >= this.f10746x ? f10722a : this.f10745w.charAt(i2)) == '-') {
            i = Integer.MIN_VALUE;
            i2++;
            z = true;
        } else {
            i = -2147483647;
            z = false;
        }
        if (i2 < i3) {
            i2++;
            i4 = -((i2 >= this.f10746x ? f10722a : this.f10745w.charAt(i2)) - '0');
        }
        while (i2 < i3) {
            int i5 = i2 + 1;
            char charAt = i2 >= this.f10746x ? f10722a : this.f10745w.charAt(i2);
            if (charAt == 'L' || charAt == 'S' || charAt == 'B') {
                i2 = i5;
                break;
            }
            int i6 = charAt - '0';
            if (i4 >= -214748364) {
                int i7 = i4 * 10;
                if (i7 >= i + i6) {
                    i4 = i7 - i6;
                    i2 = i5;
                } else {
                    throw new NumberFormatException(m33305d());
                }
            } else {
                throw new NumberFormatException(m33305d());
            }
        }
        if (!z) {
            return -i4;
        }
        if (i2 > this.f10739q + 1) {
            return i4;
        }
        throw new NumberFormatException(m33305d());
    }

    /* renamed from: l */
    public byte[] m33289l() {
        return m33319a(this.f10745w, this.f10739q + 1, this.f10736n);
    }

    /* renamed from: v */
    private void m33275v() {
        this.f10739q = this.f10733k - 1;
        this.f10740r = false;
        do {
            this.f10736n++;
            m33307c();
        } while (Character.isLetterOrDigit(this.f10732j));
        String m = m33287m();
        if (m.equals("null")) {
            this.f10729g = 8;
        } else if (m.equals("true")) {
            this.f10729g = 6;
        } else if (m.equals("false")) {
            this.f10729g = 7;
        } else if (m.equals("new")) {
            this.f10729g = 9;
        } else if (m.equals("undefined")) {
            this.f10729g = 23;
        } else if (m.equals("Set")) {
            this.f10729g = 21;
        } else if (m.equals("TreeSet")) {
            this.f10729g = 22;
        } else {
            this.f10729g = 18;
        }
    }

    /* renamed from: m */
    public final String m33287m() {
        if (this.f10740r) {
            return m33316a(this.f10735m, this.f10736n);
        }
        return m33311b(this.f10739q + 1, this.f10736n);
    }

    /* renamed from: b */
    private final String m33311b(int i, int i2) {
        char[] cArr = this.f10735m;
        if (i2 < cArr.length) {
            this.f10745w.getChars(i, i + i2, cArr, 0);
            return new String(this.f10735m, 0, i2);
        }
        char[] cArr2 = new char[i2];
        this.f10745w.getChars(i, i2 + i, cArr2, 0);
        return new String(cArr2);
    }

    /* renamed from: a */
    final char[] m33325a(int i, int i2) {
        char[] cArr = this.f10735m;
        if (i2 < cArr.length) {
            this.f10745w.getChars(i, i2 + i, cArr, 0);
            return this.f10735m;
        }
        char[] cArr2 = new char[i2];
        this.f10735m = cArr2;
        this.f10745w.getChars(i, i2 + i, cArr2, 0);
        return cArr2;
    }

    /* renamed from: n */
    public final boolean m33285n() {
        int i = 0;
        while (true) {
            char a = m33326a(i);
            boolean z = true;
            if (a == 26) {
                return true;
            }
            if (a > ' ' || !(a == ' ' || a == '\n' || a == '\r' || a == '\t' || a == '\f' || a == '\b')) {
                z = false;
            }
            if (!z) {
                return false;
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public final void m33283o() {
        while (true) {
            char c = this.f10732j;
            if (c > '/') {
                return;
            }
            if (c == ' ' || c == '\r' || c == '\n' || c == '\t' || c == '\f' || c == '\b') {
                m33307c();
            } else if (c == '/') {
                m33295i();
            } else {
                return;
            }
        }
    }

    /* renamed from: p */
    public final void m33281p() {
        int i = this.f10733k;
        this.f10739q = i;
        this.f10737o = false;
        if (this.f10732j == '-') {
            this.f10736n++;
            int i2 = i + 1;
            this.f10733k = i2;
            this.f10732j = i2 >= this.f10746x ? f10722a : this.f10745w.charAt(i2);
        }
        while (true) {
            char c = this.f10732j;
            if (c < '0' || c > '9') {
                break;
            }
            this.f10736n++;
            int i3 = this.f10733k + 1;
            this.f10733k = i3;
            this.f10732j = i3 >= this.f10746x ? f10722a : this.f10745w.charAt(i3);
        }
        this.f10738p = false;
        if (this.f10732j == '.') {
            this.f10736n++;
            int i4 = this.f10733k + 1;
            this.f10733k = i4;
            this.f10732j = i4 >= this.f10746x ? f10722a : this.f10745w.charAt(i4);
            this.f10738p = true;
            while (true) {
                char c2 = this.f10732j;
                if (c2 < '0' || c2 > '9') {
                    break;
                }
                this.f10736n++;
                int i5 = this.f10733k + 1;
                this.f10733k = i5;
                this.f10732j = i5 >= this.f10746x ? f10722a : this.f10745w.charAt(i5);
            }
        }
        char c3 = this.f10732j;
        if (c3 == 'L') {
            this.f10736n++;
            m33307c();
        } else if (c3 == 'S') {
            this.f10736n++;
            m33307c();
        } else if (c3 == 'B') {
            this.f10736n++;
            m33307c();
        } else if (c3 == 'F') {
            this.f10736n++;
            m33307c();
            this.f10738p = true;
        } else if (c3 == 'D') {
            this.f10736n++;
            m33307c();
            this.f10738p = true;
        } else if (c3 == 'e' || c3 == 'E') {
            this.f10736n++;
            int i6 = this.f10733k + 1;
            this.f10733k = i6;
            this.f10732j = i6 >= this.f10746x ? f10722a : this.f10745w.charAt(i6);
            char c4 = this.f10732j;
            if (c4 == '+' || c4 == '-') {
                this.f10736n++;
                int i7 = this.f10733k + 1;
                this.f10733k = i7;
                this.f10732j = i7 >= this.f10746x ? f10722a : this.f10745w.charAt(i7);
            }
            while (true) {
                char c5 = this.f10732j;
                if (c5 < '0' || c5 > '9') {
                    break;
                }
                this.f10736n++;
                int i8 = this.f10733k + 1;
                this.f10733k = i8;
                this.f10732j = i8 >= this.f10746x ? f10722a : this.f10745w.charAt(i8);
            }
            char c6 = this.f10732j;
            if (c6 == 'D' || c6 == 'F') {
                this.f10736n++;
                m33307c();
            }
            this.f10737o = true;
            this.f10738p = true;
        }
        if (this.f10738p) {
            this.f10729g = 3;
        } else {
            this.f10729g = 2;
        }
    }

    /* renamed from: q */
    public boolean m33280q() {
        boolean z = false;
        int i = 1;
        if (this.f10745w.startsWith("false", this.f10733k)) {
            i = 5;
        } else if (this.f10745w.startsWith("true", this.f10733k)) {
            z = true;
            i = 4;
        } else {
            char c = this.f10732j;
            if (c == '1') {
                z = true;
            } else if (c != '0') {
                this.f10744v = -1;
                return false;
            }
        }
        this.f10733k += i;
        this.f10732j = m33326a(this.f10733k);
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0215 A[Catch: NumberFormatException -> 0x025d, TryCatch #0 {NumberFormatException -> 0x025d, blocks: (B:116:0x0203, B:121:0x020c, B:122:0x0211, B:124:0x0215, B:127:0x021d, B:129:0x0224, B:130:0x0226, B:133:0x022d, B:136:0x0233, B:138:0x0238, B:141:0x023e, B:143:0x0243, B:145:0x024d, B:146:0x0253), top: B:152:0x01ff }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x022d A[Catch: NumberFormatException -> 0x025d, TryCatch #0 {NumberFormatException -> 0x025d, blocks: (B:116:0x0203, B:121:0x020c, B:122:0x0211, B:124:0x0215, B:127:0x021d, B:129:0x0224, B:130:0x0226, B:133:0x022d, B:136:0x0233, B:138:0x0238, B:141:0x023e, B:143:0x0243, B:145:0x024d, B:146:0x0253), top: B:152:0x01ff }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0238 A[Catch: NumberFormatException -> 0x025d, TryCatch #0 {NumberFormatException -> 0x025d, blocks: (B:116:0x0203, B:121:0x020c, B:122:0x0211, B:124:0x0215, B:127:0x021d, B:129:0x0224, B:130:0x0226, B:133:0x022d, B:136:0x0233, B:138:0x0238, B:141:0x023e, B:143:0x0243, B:145:0x024d, B:146:0x0253), top: B:152:0x01ff }] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Number m33279r() {
        /*
            Method dump skipped, instructions count: 640
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexer.m33279r():java.lang.Number");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c9, code lost:
        if (r3 != false) goto L_?;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00cc, code lost:
        return -r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:?, code lost:
        return r4;
     */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long m33278s() {
        /*
            r11 = this;
            r0 = 0
            r11.f10739q = r0
            char r1 = r11.f10732j
            r2 = 1
            r3 = 45
            if (r1 != r3) goto L_0x003f
            r0 = -9223372036854775808
            int r3 = r11.f10739q
            int r3 = r3 + r2
            r11.f10739q = r3
            int r3 = r11.f10733k
            int r3 = r3 + r2
            r11.f10733k = r3
            int r4 = r11.f10746x
            if (r3 >= r4) goto L_0x0024
            java.lang.String r4 = r11.f10745w
            char r3 = r4.charAt(r3)
            r11.f10732j = r3
            r3 = 1
            goto L_0x0046
        L_0x0024:
            com.alibaba.fastjson.JSONException r0 = new com.alibaba.fastjson.JSONException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "syntax error, "
            r1.append(r2)
            java.lang.String r2 = r11.m33297h()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x003f:
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0 = r3
            r3 = 0
        L_0x0046:
            r4 = 0
        L_0x0048:
            char r6 = r11.f10732j
            r7 = 48
            if (r6 < r7) goto L_0x00c9
            r7 = 57
            if (r6 > r7) goto L_0x00c9
            int r6 = r6 + (-48)
            r7 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r9 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r9 < 0) goto L_0x00a6
            r7 = 10
            long r4 = r4 * r7
            long r6 = (long) r6
            long r8 = r0 + r6
            int r10 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r10 < 0) goto L_0x0083
            long r4 = r4 - r6
            int r6 = r11.f10739q
            int r6 = r6 + r2
            r11.f10739q = r6
            int r6 = r11.f10733k
            int r6 = r6 + r2
            r11.f10733k = r6
            int r7 = r11.f10746x
            if (r6 < r7) goto L_0x007a
            r6 = 26
            goto L_0x0080
        L_0x007a:
            java.lang.String r7 = r11.f10745w
            char r6 = r7.charAt(r6)
        L_0x0080:
            r11.f10732j = r6
            goto L_0x0048
        L_0x0083:
            com.alibaba.fastjson.JSONException r0 = new com.alibaba.fastjson.JSONException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "error long value, "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r2 = ", "
            r1.append(r2)
            java.lang.String r2 = r11.m33297h()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x00a6:
            com.alibaba.fastjson.JSONException r0 = new com.alibaba.fastjson.JSONException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "error long value, "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r2 = ", "
            r1.append(r2)
            java.lang.String r2 = r11.m33297h()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x00c9:
            if (r3 != 0) goto L_0x00cc
            long r4 = -r4
        L_0x00cc:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexer.m33278s():long");
    }

    /* renamed from: t */
    public final long m33277t() throws NumberFormatException {
        long j;
        boolean z;
        long j2;
        int i = this.f10739q;
        int i2 = this.f10736n + i;
        if (m33326a(i) == '-') {
            j = Long.MIN_VALUE;
            i++;
            z = true;
        } else {
            j = C2423C.f15137b;
            z = false;
        }
        if (i < i2) {
            i++;
            j2 = -(m33326a(i) - '0');
        } else {
            j2 = 0;
        }
        while (i < i2) {
            int i3 = i + 1;
            char charAt = i >= this.f10746x ? f10722a : this.f10745w.charAt(i);
            if (charAt == 'L' || charAt == 'S' || charAt == 'B') {
                i = i3;
                break;
            }
            int i4 = charAt - '0';
            if (j2 >= -922337203685477580L) {
                long j3 = j2 * 10;
                long j4 = i4;
                if (j3 >= j + j4) {
                    j2 = j3 - j4;
                    i = i3;
                } else {
                    throw new NumberFormatException(m33305d());
                }
            } else {
                throw new NumberFormatException(m33305d());
            }
        }
        if (!z) {
            return -j2;
        }
        if (i > this.f10739q + 1) {
            return j2;
        }
        throw new NumberFormatException(m33305d());
    }

    /* renamed from: a */
    public final Number m33318a(boolean z) {
        char[] cArr;
        boolean z2;
        int i = (this.f10739q + this.f10736n) - 1;
        char charAt = i >= this.f10746x ? f10722a : this.f10745w.charAt(i);
        try {
            if (charAt == 'F') {
                return Float.valueOf(Float.parseFloat(m33305d()));
            }
            if (charAt == 'D') {
                return Double.valueOf(Double.parseDouble(m33305d()));
            }
            if (z) {
                return m33276u();
            }
            char charAt2 = this.f10745w.charAt((this.f10739q + this.f10736n) - 1);
            int i2 = this.f10736n;
            if (charAt2 == 'L' || charAt2 == 'S' || charAt2 == 'B' || charAt2 == 'F' || charAt2 == 'D') {
                i2--;
            }
            int i3 = this.f10739q;
            int i4 = 0;
            if (i2 < this.f10735m.length) {
                this.f10745w.getChars(i3, i3 + i2, this.f10735m, 0);
                cArr = this.f10735m;
            } else {
                char[] cArr2 = new char[i2];
                this.f10745w.getChars(i3, i3 + i2, cArr2, 0);
                cArr = cArr2;
            }
            if (i2 > 9 || this.f10737o) {
                return Double.valueOf(Double.parseDouble(new String(cArr, 0, i2)));
            }
            char c = cArr[0];
            int i5 = 2;
            if (c == '-') {
                c = cArr[1];
                z2 = true;
            } else if (c == '+') {
                c = cArr[1];
                z2 = false;
            } else {
                z2 = false;
                i5 = 1;
            }
            int i6 = c - '0';
            while (i5 < i2) {
                char c2 = cArr[i5];
                if (c2 == '.') {
                    i4 = 1;
                } else {
                    i6 = (i6 * 10) + (c2 - '0');
                    if (i4 != 0) {
                        i4 *= 10;
                    }
                }
                i5++;
            }
            double d = i6 / i4;
            if (z2) {
                d = -d;
            }
            return Double.valueOf(d);
        } catch (NumberFormatException e) {
            throw new JSONException(e.getMessage() + ", " + m33297h());
        }
    }

    /* renamed from: u */
    public final BigDecimal m33276u() {
        char charAt = this.f10745w.charAt((this.f10739q + this.f10736n) - 1);
        int i = this.f10736n;
        if (charAt == 'L' || charAt == 'S' || charAt == 'B' || charAt == 'F' || charAt == 'D') {
            i--;
        }
        int i2 = this.f10739q;
        char[] cArr = this.f10735m;
        if (i < cArr.length) {
            this.f10745w.getChars(i2, i2 + i, cArr, 0);
            return new BigDecimal(this.f10735m, 0, i);
        }
        char[] cArr2 = new char[i];
        this.f10745w.getChars(i2, i + i2, cArr2, 0);
        return new BigDecimal(cArr2);
    }

    /* renamed from: a */
    public boolean m33324a(long j) {
        char c = this.f10732j;
        int i = this.f10733k + 1;
        int i2 = 1;
        while (c != '\"' && c != '\'') {
            if (c > ' ' || !(c == ' ' || c == '\n' || c == '\r' || c == '\t' || c == '\f' || c == '\b')) {
                this.f10728A = 0L;
                this.f10744v = -2;
                return false;
            }
            i2++;
            int i3 = this.f10733k + i2;
            c = i3 >= this.f10746x ? f10722a : this.f10745w.charAt(i3);
        }
        long j2 = -3750763034362895579L;
        int i4 = i;
        while (true) {
            if (i4 >= this.f10746x) {
                break;
            }
            char charAt = this.f10745w.charAt(i4);
            if (charAt == c) {
                i2 += (i4 - i) + 1;
                break;
            }
            j2 = 1099511628211L * (j2 ^ charAt);
            i4++;
        }
        if (j2 != j) {
            this.f10744v = -2;
            this.f10728A = j2;
            return false;
        }
        int i5 = i2 + 1;
        int i6 = this.f10733k + i2;
        char charAt2 = i6 >= this.f10746x ? f10722a : this.f10745w.charAt(i6);
        while (charAt2 != ':') {
            if (charAt2 > ' ' || !(charAt2 == ' ' || charAt2 == '\n' || charAt2 == '\r' || charAt2 == '\t' || charAt2 == '\f' || charAt2 == '\b')) {
                throw new JSONException("match feild error expect ':'");
            }
            i5++;
            int i7 = this.f10733k + i5;
            charAt2 = i7 >= this.f10746x ? f10722a : this.f10745w.charAt(i7);
        }
        int i8 = this.f10733k + i5;
        char charAt3 = i8 >= this.f10746x ? f10722a : this.f10745w.charAt(i8);
        if (charAt3 == '{') {
            this.f10733k = i8 + 1;
            int i9 = this.f10733k;
            this.f10732j = i9 >= this.f10746x ? f10722a : this.f10745w.charAt(i9);
            this.f10729g = 12;
        } else if (charAt3 == '[') {
            this.f10733k = i8 + 1;
            int i10 = this.f10733k;
            this.f10732j = i10 >= this.f10746x ? f10722a : this.f10745w.charAt(i10);
            this.f10729g = 14;
        } else {
            this.f10733k = i8;
            int i11 = this.f10733k;
            this.f10732j = i11 >= this.f10746x ? f10722a : this.f10745w.charAt(i11);
            m33303e();
        }
        return true;
    }

    /* renamed from: o */
    private int m33282o(long j) {
        char c = this.f10732j;
        int i = this.f10733k;
        int i2 = 1;
        while (c != '\"' && c != '\'') {
            if (c == ' ' || c == '\n' || c == '\r' || c == '\t' || c == '\f' || c == '\b') {
                i2++;
                int i3 = this.f10733k + i2;
                c = i3 >= this.f10746x ? f10722a : this.f10745w.charAt(i3);
            } else {
                this.f10728A = 0L;
                this.f10744v = -2;
                return 0;
            }
        }
        long j2 = -3750763034362895579L;
        int i4 = this.f10733k + i2;
        while (true) {
            if (i4 >= this.f10746x) {
                break;
            }
            char charAt = this.f10745w.charAt(i4);
            if (charAt == c) {
                i2 += (i4 - this.f10733k) - i2;
                break;
            }
            j2 = 1099511628211L * (charAt ^ j2);
            i4++;
        }
        if (j2 != j) {
            this.f10728A = j2;
            this.f10744v = -2;
            return 0;
        }
        int i5 = i2 + 1;
        int i6 = this.f10733k + i5;
        char charAt2 = i6 >= this.f10746x ? f10722a : this.f10745w.charAt(i6);
        while (charAt2 != ':') {
            if (charAt2 > ' ' || !(charAt2 == ' ' || charAt2 == '\n' || charAt2 == '\r' || charAt2 == '\t' || charAt2 == '\f' || charAt2 == '\b')) {
                throw new JSONException("match feild error expect ':'");
            }
            i5++;
            int i7 = this.f10733k + i5;
            charAt2 = i7 >= this.f10746x ? f10722a : this.f10745w.charAt(i7);
        }
        return i5 + 1;
    }

    /* renamed from: b */
    public int m33310b(long j) {
        int i;
        char charAt;
        char c;
        int i2;
        this.f10744v = 0;
        int o = m33282o(j);
        if (o == 0) {
            return 0;
        }
        int i3 = o + 1;
        int i4 = this.f10733k + o;
        int i5 = this.f10746x;
        char c2 = f10722a;
        char charAt2 = i4 >= i5 ? f10722a : this.f10745w.charAt(i4);
        boolean z = charAt2 == '\"';
        if (z) {
            i3++;
            int i6 = this.f10733k + i3;
            charAt2 = i6 >= this.f10746x ? f10722a : this.f10745w.charAt(i6);
            z = true;
        }
        boolean z2 = charAt2 == '-';
        if (z2) {
            i3++;
            int i7 = this.f10733k + i3;
            charAt2 = i7 >= this.f10746x ? f10722a : this.f10745w.charAt(i7);
        }
        if (charAt2 < '0' || charAt2 > '9') {
            this.f10744v = -1;
            return 0;
        }
        int i8 = charAt2 - '0';
        while (true) {
            i = i3 + 1;
            int i9 = this.f10733k + i3;
            charAt = i9 >= this.f10746x ? f10722a : this.f10745w.charAt(i9);
            if (charAt < '0' || charAt > '9') {
                break;
            }
            i8 = (i8 * 10) + (charAt - '0');
            i3 = i;
        }
        if (charAt == '.') {
            this.f10744v = -1;
            return 0;
        }
        if (charAt != '\"') {
            c = charAt;
            i2 = i;
        } else if (!z) {
            this.f10744v = -1;
            return 0;
        } else {
            i2 = i + 1;
            int i10 = this.f10733k + i;
            c = i10 >= this.f10746x ? f10722a : this.f10745w.charAt(i10);
        }
        if (i8 < 0) {
            this.f10744v = -1;
            return 0;
        }
        while (c != ',') {
            if (c <= ' ' && (c == ' ' || c == '\n' || c == '\r' || c == '\t' || c == '\f' || c == '\b')) {
                i2++;
                int i11 = this.f10733k + i2;
                c = i11 >= this.f10746x ? f10722a : this.f10745w.charAt(i11);
            } else if (c == '}') {
                int i12 = i2 + 1;
                char a = m33326a(this.f10733k + i2);
                if (a == ',') {
                    this.f10729g = 16;
                    this.f10733k += i12 - 1;
                    int i13 = this.f10733k + 1;
                    this.f10733k = i13;
                    if (i13 < this.f10746x) {
                        c2 = this.f10745w.charAt(i13);
                    }
                    this.f10732j = c2;
                } else if (a == ']') {
                    this.f10729g = 15;
                    this.f10733k += i12 - 1;
                    int i14 = this.f10733k + 1;
                    this.f10733k = i14;
                    if (i14 < this.f10746x) {
                        c2 = this.f10745w.charAt(i14);
                    }
                    this.f10732j = c2;
                } else if (a == '}') {
                    this.f10729g = 13;
                    this.f10733k += i12 - 1;
                    int i15 = this.f10733k + 1;
                    this.f10733k = i15;
                    if (i15 < this.f10746x) {
                        c2 = this.f10745w.charAt(i15);
                    }
                    this.f10732j = c2;
                } else if (a == 26) {
                    this.f10729g = 20;
                    this.f10733k += i12 - 1;
                    this.f10732j = f10722a;
                } else {
                    this.f10744v = -1;
                    return 0;
                }
                this.f10744v = 4;
                return z2 ? -i8 : i8;
            } else {
                this.f10744v = -1;
                return 0;
            }
        }
        this.f10733k += i2 - 1;
        int i16 = this.f10733k + 1;
        this.f10733k = i16;
        if (i16 < this.f10746x) {
            c2 = this.f10745w.charAt(i16);
        }
        this.f10732j = c2;
        this.f10744v = 3;
        this.f10729g = 16;
        return z2 ? -i8 : i8;
    }

    /* renamed from: c */
    public final int[] m33306c(long j) {
        int[] iArr;
        int i;
        int i2;
        char c;
        int i3;
        boolean z;
        int i4;
        this.f10744v = 0;
        int o = m33282o(j);
        int[] iArr2 = null;
        if (o == 0) {
            return null;
        }
        int i5 = o + 1;
        int i6 = this.f10733k + o;
        if ((i6 >= this.f10746x ? f10722a : this.f10745w.charAt(i6)) != '[') {
            this.f10744v = -1;
            return null;
        }
        int i7 = i5 + 1;
        int i8 = this.f10733k + i5;
        char charAt = i8 >= this.f10746x ? f10722a : this.f10745w.charAt(i8);
        int[] iArr3 = new int[16];
        if (charAt == ']') {
            i = i7 + 1;
            int i9 = this.f10733k + i7;
            c = i9 >= this.f10746x ? f10722a : this.f10745w.charAt(i9);
            i2 = 0;
            iArr = iArr3;
        } else {
            iArr = iArr3;
            int i10 = 0;
            while (true) {
                if (charAt == '-') {
                    i3 = i7 + 1;
                    int i11 = this.f10733k + i7;
                    charAt = i11 >= this.f10746x ? f10722a : this.f10745w.charAt(i11);
                    z = true;
                } else {
                    i3 = i7;
                    z = false;
                }
                if (charAt >= '0') {
                    if (charAt > '9') {
                        i4 = -1;
                        iArr2 = null;
                        break;
                    }
                    int i12 = charAt - '0';
                    while (true) {
                        i7 = i3 + 1;
                        int i13 = this.f10733k + i3;
                        charAt = i13 >= this.f10746x ? f10722a : this.f10745w.charAt(i13);
                        if (charAt < '0' || charAt > '9') {
                            break;
                        }
                        i12 = (i12 * 10) + (charAt - '0');
                        i3 = i7;
                    }
                    if (i10 >= iArr.length) {
                        int[] iArr4 = new int[(iArr.length * 3) / 2];
                        System.arraycopy(iArr, 0, iArr4, 0, i10);
                        iArr = iArr4;
                    }
                    i2 = i10 + 1;
                    if (z) {
                        i12 = -i12;
                    }
                    iArr[i10] = i12;
                    if (charAt == ',') {
                        i7++;
                        int i14 = this.f10733k + i7;
                        charAt = i14 >= this.f10746x ? f10722a : this.f10745w.charAt(i14);
                    } else if (charAt == ']') {
                        i = i7 + 1;
                        int i15 = this.f10733k + i7;
                        c = i15 >= this.f10746x ? f10722a : this.f10745w.charAt(i15);
                    }
                    iArr2 = null;
                    i10 = i2;
                } else {
                    i4 = -1;
                    break;
                }
            }
            this.f10744v = i4;
            return iArr2;
        }
        if (i2 != iArr.length) {
            int[] iArr5 = new int[i2];
            System.arraycopy(iArr, 0, iArr5, 0, i2);
            iArr = iArr5;
        }
        if (c == ',') {
            this.f10733k += i - 1;
            m33307c();
            this.f10744v = 3;
            this.f10729g = 16;
            return iArr;
        } else if (c == '}') {
            int i16 = i + 1;
            char a = m33326a(this.f10733k + i);
            if (a == ',') {
                this.f10729g = 16;
                this.f10733k += i16 - 1;
                m33307c();
            } else if (a == ']') {
                this.f10729g = 15;
                this.f10733k += i16 - 1;
                m33307c();
            } else if (a == '}') {
                this.f10729g = 13;
                this.f10733k += i16 - 1;
                m33307c();
            } else if (a == 26) {
                this.f10733k += i16 - 1;
                this.f10729g = 20;
                this.f10732j = f10722a;
            } else {
                this.f10744v = -1;
                return null;
            }
            this.f10744v = 4;
            return iArr;
        } else {
            this.f10744v = -1;
            return null;
        }
    }

    /* renamed from: d */
    public long m33304d(long j) {
        int i;
        char charAt;
        boolean z = false;
        this.f10744v = 0;
        int o = m33282o(j);
        if (o == 0) {
            return 0L;
        }
        int i2 = o + 1;
        int i3 = this.f10733k + o;
        char charAt2 = i3 >= this.f10746x ? f10722a : this.f10745w.charAt(i3);
        boolean z2 = charAt2 == '\"';
        if (z2) {
            i2++;
            int i4 = this.f10733k + i2;
            charAt2 = i4 >= this.f10746x ? f10722a : this.f10745w.charAt(i4);
        }
        if (charAt2 == '-') {
            z = true;
        }
        if (z) {
            i2++;
            int i5 = this.f10733k + i2;
            charAt2 = i5 >= this.f10746x ? f10722a : this.f10745w.charAt(i5);
        }
        if (charAt2 < '0' || charAt2 > '9') {
            this.f10744v = -1;
            return 0L;
        }
        long j2 = charAt2 - '0';
        while (true) {
            i = i2 + 1;
            int i6 = this.f10733k + i2;
            charAt = i6 >= this.f10746x ? f10722a : this.f10745w.charAt(i6);
            if (charAt < '0' || charAt > '9') {
                break;
            }
            j2 = (j2 * 10) + (charAt - '0');
            i2 = i;
        }
        if (charAt == '.') {
            this.f10744v = -1;
            return 0L;
        }
        if (charAt == '\"') {
            if (!z2) {
                this.f10744v = -1;
                return 0L;
            }
            i++;
            int i7 = this.f10733k + i;
            charAt = i7 >= this.f10746x ? f10722a : this.f10745w.charAt(i7);
        }
        if (j2 < 0) {
            this.f10744v = -1;
            return 0L;
        } else if (charAt == ',') {
            this.f10733k += i - 1;
            int i8 = this.f10733k + 1;
            this.f10733k = i8;
            this.f10732j = i8 >= this.f10746x ? f10722a : this.f10745w.charAt(i8);
            this.f10744v = 3;
            this.f10729g = 16;
            return z ? -j2 : j2;
        } else if (charAt == '}') {
            int i9 = i + 1;
            char a = m33326a(this.f10733k + i);
            if (a == ',') {
                this.f10729g = 16;
                this.f10733k += i9 - 1;
                int i10 = this.f10733k + 1;
                this.f10733k = i10;
                this.f10732j = i10 >= this.f10746x ? f10722a : this.f10745w.charAt(i10);
            } else if (a == ']') {
                this.f10729g = 15;
                this.f10733k += i9 - 1;
                int i11 = this.f10733k + 1;
                this.f10733k = i11;
                this.f10732j = i11 >= this.f10746x ? f10722a : this.f10745w.charAt(i11);
            } else if (a == '}') {
                this.f10729g = 13;
                this.f10733k += i9 - 1;
                int i12 = this.f10733k + 1;
                this.f10733k = i12;
                this.f10732j = i12 >= this.f10746x ? f10722a : this.f10745w.charAt(i12);
            } else if (a == 26) {
                this.f10729g = 20;
                this.f10733k += i9 - 1;
                this.f10732j = f10722a;
            } else {
                this.f10744v = -1;
                return 0L;
            }
            this.f10744v = 4;
            return z ? -j2 : j2;
        } else {
            this.f10744v = -1;
            return 0L;
        }
    }

    /* renamed from: e */
    public String m33302e(long j) {
        String str;
        this.f10744v = 0;
        int o = m33282o(j);
        if (o == 0) {
            return null;
        }
        int i = o + 1;
        int i2 = this.f10733k + o;
        if (i2 >= this.f10746x) {
            throw new JSONException("unclosed str, " + m33297h());
        } else if (this.f10745w.charAt(i2) != '\"') {
            this.f10744v = -1;
            return this.f10747y;
        } else {
            int i3 = this.f10733k + i;
            int indexOf = this.f10745w.indexOf(34, i3);
            if (indexOf != -1) {
                if (f10720G) {
                    str = this.f10745w.substring(i3, indexOf);
                } else {
                    int i4 = indexOf - i3;
                    str = new String(m33325a(this.f10733k + i, i4), 0, i4);
                }
                if (str.indexOf(92) != -1) {
                    boolean z = false;
                    while (true) {
                        int i5 = indexOf - 1;
                        int i6 = 0;
                        while (i5 >= 0 && this.f10745w.charAt(i5) == '\\') {
                            i6++;
                            i5--;
                            z = true;
                        }
                        if (i6 % 2 == 0) {
                            break;
                        }
                        indexOf = this.f10745w.indexOf(34, indexOf + 1);
                        z = z;
                    }
                    int i7 = indexOf - i3;
                    char[] a = m33325a(this.f10733k + i, i7);
                    if (z) {
                        str = m33316a(a, i7);
                    } else {
                        str = new String(a, 0, i7);
                        if (str.indexOf(92) != -1) {
                            str = m33316a(a, i7);
                        }
                    }
                }
                int i8 = indexOf + 1;
                int i9 = this.f10746x;
                char c = f10722a;
                char charAt = i8 >= i9 ? f10722a : this.f10745w.charAt(i8);
                if (charAt == ',') {
                    this.f10733k = i8;
                    int i10 = this.f10733k + 1;
                    this.f10733k = i10;
                    if (i10 < this.f10746x) {
                        c = this.f10745w.charAt(i10);
                    }
                    this.f10732j = c;
                    this.f10744v = 3;
                    this.f10729g = 16;
                    return str;
                } else if (charAt == '}') {
                    int i11 = i8 + 1;
                    char charAt2 = i11 >= this.f10746x ? f10722a : this.f10745w.charAt(i11);
                    if (charAt2 == ',') {
                        this.f10729g = 16;
                        this.f10733k = i11;
                        m33307c();
                    } else if (charAt2 == ']') {
                        this.f10729g = 15;
                        this.f10733k = i11;
                        m33307c();
                    } else if (charAt2 == '}') {
                        this.f10729g = 13;
                        this.f10733k = i11;
                        m33307c();
                    } else if (charAt2 == 26) {
                        this.f10729g = 20;
                        this.f10733k = i11;
                        this.f10732j = f10722a;
                    } else {
                        this.f10744v = -1;
                        return this.f10747y;
                    }
                    this.f10744v = 4;
                    return str;
                } else {
                    this.f10744v = -1;
                    return this.f10747y;
                }
            } else {
                throw new JSONException("unclosed str, " + m33297h());
            }
        }
    }

    /* renamed from: f */
    public Date m33300f(long j) {
        int i;
        char c;
        Date date;
        int i2;
        char charAt;
        this.f10744v = 0;
        int o = m33282o(j);
        if (o == 0) {
            return null;
        }
        int i3 = this.f10733k;
        char c2 = this.f10732j;
        int i4 = o + 1;
        int i5 = o + i3;
        int i6 = this.f10746x;
        char c3 = f10722a;
        char charAt2 = i5 >= i6 ? f10722a : this.f10745w.charAt(i5);
        if (charAt2 == '\"') {
            int i7 = this.f10733k;
            int i8 = i7 + i4;
            int i9 = i4 + 1;
            int i10 = i7 + i4;
            if (i10 < this.f10746x) {
                this.f10745w.charAt(i10);
            }
            int indexOf = this.f10745w.indexOf(34, this.f10733k + i9);
            if (indexOf != -1) {
                int i11 = indexOf - i8;
                this.f10733k = i8;
                if (m33317a(false, i11)) {
                    date = this.f10743u.getTime();
                    int i12 = i9 + i11;
                    i = i12 + 1;
                    c = m33326a(i12 + i3);
                    this.f10733k = i3;
                } else {
                    this.f10733k = i3;
                    this.f10744v = -1;
                    return null;
                }
            } else {
                throw new JSONException("unclosed str");
            }
        } else if (charAt2 < '0' || charAt2 > '9') {
            this.f10744v = -1;
            return null;
        } else {
            long j2 = charAt2 - '0';
            while (true) {
                i2 = i4 + 1;
                int i13 = this.f10733k + i4;
                charAt = i13 >= this.f10746x ? f10722a : this.f10745w.charAt(i13);
                if (charAt < '0' || charAt > '9') {
                    break;
                }
                j2 = (j2 * 10) + (charAt - '0');
                i4 = i2;
            }
            if (charAt == '.') {
                this.f10744v = -1;
                return null;
            }
            if (charAt == '\"') {
                i = i2 + 1;
                int i14 = this.f10733k + i2;
                c = i14 >= this.f10746x ? f10722a : this.f10745w.charAt(i14);
            } else {
                c = charAt;
                i = i2;
            }
            if (j2 < 0) {
                this.f10744v = -1;
                return null;
            }
            date = new Date(j2);
        }
        if (c == ',') {
            this.f10733k += i - 1;
            int i15 = this.f10733k + 1;
            this.f10733k = i15;
            if (i15 < this.f10746x) {
                c3 = this.f10745w.charAt(i15);
            }
            this.f10732j = c3;
            this.f10744v = 3;
            this.f10729g = 16;
            return date;
        } else if (c == '}') {
            int i16 = i + 1;
            char a = m33326a(this.f10733k + i);
            if (a == ',') {
                this.f10729g = 16;
                this.f10733k += i16 - 1;
                int i17 = this.f10733k + 1;
                this.f10733k = i17;
                if (i17 < this.f10746x) {
                    c3 = this.f10745w.charAt(i17);
                }
                this.f10732j = c3;
            } else if (a == ']') {
                this.f10729g = 15;
                this.f10733k += i16 - 1;
                int i18 = this.f10733k + 1;
                this.f10733k = i18;
                if (i18 < this.f10746x) {
                    c3 = this.f10745w.charAt(i18);
                }
                this.f10732j = c3;
            } else if (a == '}') {
                this.f10729g = 13;
                this.f10733k += i16 - 1;
                int i19 = this.f10733k + 1;
                this.f10733k = i19;
                if (i19 < this.f10746x) {
                    c3 = this.f10745w.charAt(i19);
                }
                this.f10732j = c3;
            } else if (a == 26) {
                this.f10729g = 20;
                this.f10733k += i16 - 1;
                this.f10732j = f10722a;
            } else {
                this.f10733k = i3;
                this.f10732j = c2;
                this.f10744v = -1;
                return null;
            }
            this.f10744v = 4;
            return date;
        } else {
            this.f10733k = i3;
            this.f10732j = c2;
            this.f10744v = -1;
            return null;
        }
    }

    /* renamed from: g */
    public boolean m33298g(long j) {
        boolean z;
        int i;
        this.f10744v = 0;
        int o = m33282o(j);
        if (o == 0) {
            return false;
        }
        if (this.f10745w.startsWith("false", this.f10733k + o)) {
            i = o + 5;
            z = false;
        } else if (this.f10745w.startsWith("true", this.f10733k + o)) {
            i = o + 4;
            z = true;
        } else if (this.f10745w.startsWith("\"false\"", this.f10733k + o)) {
            i = o + 7;
            z = false;
        } else if (this.f10745w.startsWith("\"true\"", this.f10733k + o)) {
            i = o + 6;
            z = true;
        } else if (this.f10745w.charAt(this.f10733k + o) == '1') {
            i = o + 1;
            z = true;
        } else if (this.f10745w.charAt(this.f10733k + o) == '0') {
            i = o + 1;
            z = false;
        } else if (this.f10745w.startsWith("\"1\"", this.f10733k + o)) {
            i = o + 3;
            z = true;
        } else if (this.f10745w.startsWith("\"0\"", this.f10733k + o)) {
            i = o + 3;
            z = false;
        } else {
            this.f10744v = -1;
            return false;
        }
        int i2 = i + 1;
        int i3 = this.f10733k + i;
        int i4 = this.f10746x;
        char c = f10722a;
        char charAt = i3 >= i4 ? f10722a : this.f10745w.charAt(i3);
        while (charAt != ',') {
            if (charAt != '}' && (charAt == ' ' || charAt == '\n' || charAt == '\r' || charAt == '\t' || charAt == '\f' || charAt == '\b')) {
                i2++;
                int i5 = this.f10733k + i2;
                charAt = i5 >= this.f10746x ? f10722a : this.f10745w.charAt(i5);
            } else if (charAt == '}') {
                int i6 = i2 + 1;
                char a = m33326a(this.f10733k + i2);
                if (a == ',') {
                    this.f10729g = 16;
                    this.f10733k += i6 - 1;
                    int i7 = this.f10733k + 1;
                    this.f10733k = i7;
                    if (i7 < this.f10746x) {
                        c = this.f10745w.charAt(i7);
                    }
                    this.f10732j = c;
                } else if (a == ']') {
                    this.f10729g = 15;
                    this.f10733k += i6 - 1;
                    int i8 = this.f10733k + 1;
                    this.f10733k = i8;
                    if (i8 < this.f10746x) {
                        c = this.f10745w.charAt(i8);
                    }
                    this.f10732j = c;
                } else if (a == '}') {
                    this.f10729g = 13;
                    this.f10733k += i6 - 1;
                    int i9 = this.f10733k + 1;
                    this.f10733k = i9;
                    if (i9 < this.f10746x) {
                        c = this.f10745w.charAt(i9);
                    }
                    this.f10732j = c;
                } else if (a == 26) {
                    this.f10729g = 20;
                    this.f10733k += i6 - 1;
                    this.f10732j = f10722a;
                } else {
                    this.f10744v = -1;
                    return false;
                }
                this.f10744v = 4;
                return z;
            } else {
                this.f10744v = -1;
                return false;
            }
        }
        this.f10733k += i2 - 1;
        int i10 = this.f10733k + 1;
        this.f10733k = i10;
        if (i10 < this.f10746x) {
            c = this.f10745w.charAt(i10);
        }
        this.f10732j = c;
        this.f10744v = 3;
        this.f10729g = 16;
        return z;
    }

    /* renamed from: h */
    public final float m33296h(long j) {
        int i;
        char a;
        int i2;
        float f;
        int i3;
        char a2;
        boolean z = false;
        this.f10744v = 0;
        int o = m33282o(j);
        if (o == 0) {
            return 0.0f;
        }
        int i4 = o + 1;
        char a3 = m33326a(this.f10733k + o);
        int i5 = (this.f10733k + i4) - 1;
        boolean z2 = a3 == '-';
        if (z2) {
            i4++;
            a3 = m33326a(this.f10733k + i4);
        }
        if (a3 < '0' || a3 > '9') {
            this.f10744v = -1;
            return 0.0f;
        }
        int i6 = a3 - '0';
        while (true) {
            i = i4 + 1;
            a = m33326a(this.f10733k + i4);
            if (a < '0' || a > '9') {
                break;
            }
            i6 = (i6 * 10) + (a - '0');
            i4 = i;
        }
        if (a == '.') {
            int i7 = i + 1;
            char a4 = m33326a(this.f10733k + i);
            if (a4 < '0' || a4 > '9') {
                this.f10744v = -1;
                return 0.0f;
            }
            i6 = (i6 * 10) + (a4 - '0');
            int i8 = 10;
            while (true) {
                i3 = i7 + 1;
                a2 = m33326a(this.f10733k + i7);
                if (a2 < '0' || a2 > '9') {
                    break;
                }
                i6 = (i6 * 10) + (a2 - '0');
                i8 *= 10;
                i7 = i3;
            }
            i = i3;
            i2 = i8;
            a = a2;
        } else {
            i2 = 1;
        }
        if (a == 'e' || a == 'E') {
            z = true;
        }
        if (z) {
            int i9 = i + 1;
            a = m33326a(this.f10733k + i);
            if (a == '+' || a == '-') {
                i = i9 + 1;
                a = m33326a(this.f10733k + i9);
            } else {
                i = i9;
            }
            while (a >= '0' && a <= '9') {
                i++;
                a = m33326a(this.f10733k + i);
            }
        }
        int i10 = ((this.f10733k + i) - i5) - 1;
        if (z || i10 >= 10) {
            f = Float.parseFloat(m33311b(i5, i10));
        } else {
            f = i6 / i2;
            if (z2) {
                f = -f;
            }
        }
        if (a == ',') {
            this.f10733k += i - 1;
            m33307c();
            this.f10744v = 3;
            this.f10729g = 16;
            return f;
        } else if (a == '}') {
            int i11 = i + 1;
            char a5 = m33326a(this.f10733k + i);
            if (a5 == ',') {
                this.f10729g = 16;
                this.f10733k += i11 - 1;
                m33307c();
            } else if (a5 == ']') {
                this.f10729g = 15;
                this.f10733k += i11 - 1;
                m33307c();
            } else if (a5 == '}') {
                this.f10729g = 13;
                this.f10733k += i11 - 1;
                m33307c();
            } else if (a5 == 26) {
                this.f10733k += i11 - 1;
                this.f10729g = 20;
                this.f10732j = f10722a;
            } else {
                this.f10744v = -1;
                return 0.0f;
            }
            this.f10744v = 4;
            return f;
        } else {
            this.f10744v = -1;
            return 0.0f;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x0224, code lost:
        r18.f10744v = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0227, code lost:
        return r3;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float[] m33294i(long r19) {
        /*
            Method dump skipped, instructions count: 552
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexer.m33294i(long):float[]");
    }

    /* JADX WARN: Code restructure failed: missing block: B:166:0x02a5, code lost:
        r20.f10744v = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x02ab, code lost:
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00eb, code lost:
        r20.f10744v = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ef, code lost:
        return r3;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float[][] m33292j(long r21) {
        /*
            Method dump skipped, instructions count: 689
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexer.m33292j(long):float[][]");
    }

    /* renamed from: k */
    public final double m33290k(long j) {
        int i;
        char a;
        char c;
        int i2;
        double d;
        int i3;
        this.f10744v = 0;
        int o = m33282o(j);
        if (o == 0) {
            return 0.0d;
        }
        int i4 = o + 1;
        char a2 = m33326a(this.f10733k + o);
        int i5 = (this.f10733k + i4) - 1;
        boolean z = a2 == '-';
        if (z) {
            i4++;
            a2 = m33326a(this.f10733k + i4);
        }
        if (a2 < '0' || a2 > '9') {
            this.f10744v = -1;
            return 0.0d;
        }
        int i6 = a2 - '0';
        while (true) {
            i = i4 + 1;
            a = m33326a(this.f10733k + i4);
            if (a < '0' || a > '9') {
                break;
            }
            i6 = (i6 * 10) + (a - '0');
            i4 = i;
        }
        if (a == '.') {
            int i7 = i + 1;
            char a3 = m33326a(this.f10733k + i);
            if (a3 < '0' || a3 > '9') {
                this.f10744v = -1;
                return 0.0d;
            }
            i6 = (i6 * 10) + (a3 - '0');
            i2 = 10;
            while (true) {
                i3 = i7 + 1;
                c = m33326a(this.f10733k + i7);
                if (c < '0' || c > '9') {
                    break;
                }
                i6 = (i6 * 10) + (c - '0');
                i2 *= 10;
                i7 = i3;
            }
            i = i3;
        } else {
            c = a;
            i2 = 1;
        }
        boolean z2 = c == 'e' || c == 'E';
        if (z2) {
            int i8 = i + 1;
            char a4 = m33326a(this.f10733k + i);
            if (a4 == '+' || a4 == '-') {
                i = i8 + 1;
                c = m33326a(this.f10733k + i8);
            } else {
                i = i8;
                c = a4;
            }
            while (c >= '0' && c <= '9') {
                i++;
                c = m33326a(this.f10733k + i);
            }
        }
        int i9 = ((this.f10733k + i) - i5) - 1;
        if (z2 || i9 >= 10) {
            d = Double.parseDouble(m33311b(i5, i9));
        } else {
            d = i6 / i2;
            if (z) {
                d = -d;
            }
        }
        if (c == ',') {
            this.f10733k += i - 1;
            m33307c();
            this.f10744v = 3;
            this.f10729g = 16;
            return d;
        } else if (c == '}') {
            int i10 = i + 1;
            char a5 = m33326a(this.f10733k + i);
            if (a5 == ',') {
                this.f10729g = 16;
                this.f10733k += i10 - 1;
                m33307c();
            } else if (a5 == ']') {
                this.f10729g = 15;
                this.f10733k += i10 - 1;
                m33307c();
            } else if (a5 == '}') {
                this.f10729g = 13;
                this.f10733k += i10 - 1;
                m33307c();
            } else if (a5 == 26) {
                this.f10733k += i10 - 1;
                this.f10729g = 20;
                this.f10732j = f10722a;
            } else {
                this.f10744v = -1;
                return 0.0d;
            }
            this.f10744v = 4;
            return d;
        } else {
            this.f10744v = -1;
            return 0.0d;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x0224, code lost:
        r18.f10744v = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0227, code lost:
        return r3;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final double[] m33288l(long r19) {
        /*
            Method dump skipped, instructions count: 552
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexer.m33288l(long):double[]");
    }

    /* JADX WARN: Code restructure failed: missing block: B:166:0x02a5, code lost:
        r20.f10744v = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x02ab, code lost:
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00eb, code lost:
        r20.f10744v = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ef, code lost:
        return r3;
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final double[][] m33286m(long r21) {
        /*
            Method dump skipped, instructions count: 688
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexer.m33286m(long):double[][]");
    }

    /* renamed from: n */
    public long m33284n(long j) {
        this.f10744v = 0;
        int o = m33282o(j);
        if (o == 0) {
            return 0L;
        }
        int i = o + 1;
        int i2 = this.f10733k + o;
        int i3 = this.f10746x;
        char c = f10722a;
        if ((i2 >= i3 ? f10722a : this.f10745w.charAt(i2)) != '\"') {
            this.f10744v = -1;
            return 0L;
        }
        long j2 = -3750763034362895579L;
        int i4 = this.f10733k;
        while (true) {
            int i5 = i + 1;
            int i6 = this.f10733k + i;
            char charAt = i6 >= this.f10746x ? f10722a : this.f10745w.charAt(i6);
            if (charAt == '\"') {
                int i7 = i5 + 1;
                int i8 = this.f10733k + i5;
                char charAt2 = i8 >= this.f10746x ? f10722a : this.f10745w.charAt(i8);
                if (charAt2 == ',') {
                    this.f10733k += i7 - 1;
                    int i9 = this.f10733k + 1;
                    this.f10733k = i9;
                    if (i9 < this.f10746x) {
                        c = this.f10745w.charAt(i9);
                    }
                    this.f10732j = c;
                    this.f10744v = 3;
                    return j2;
                } else if (charAt2 == '}') {
                    int i10 = i7 + 1;
                    int i11 = this.f10733k + i7;
                    char charAt3 = i11 >= this.f10746x ? f10722a : this.f10745w.charAt(i11);
                    if (charAt3 == ',') {
                        this.f10729g = 16;
                        this.f10733k += i10 - 1;
                        m33307c();
                    } else if (charAt3 == ']') {
                        this.f10729g = 15;
                        this.f10733k += i10 - 1;
                        m33307c();
                    } else if (charAt3 == '}') {
                        this.f10729g = 13;
                        this.f10733k += i10 - 1;
                        m33307c();
                    } else if (charAt3 == 26) {
                        this.f10729g = 20;
                        this.f10733k += i10 - 1;
                        this.f10732j = f10722a;
                    } else {
                        this.f10744v = -1;
                        return 0L;
                    }
                    this.f10744v = 4;
                    return j2;
                } else {
                    this.f10744v = -1;
                    return 0L;
                }
            } else {
                j2 = (j2 ^ charAt) * 1099511628211L;
                if (charAt == '\\') {
                    this.f10744v = -1;
                    return 0L;
                }
                i = i5;
            }
        }
    }

    /* renamed from: b */
    public boolean m33308b(boolean z) {
        return m33317a(z, this.f10746x - this.f10733k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public boolean m33317a(boolean z, int i) {
        boolean z2;
        char c;
        int i2;
        char c2;
        char c3;
        char c4;
        char c5;
        char c6;
        int i3;
        int i4;
        int i5;
        int i6;
        char c7;
        char c8;
        int i7;
        char c9;
        char c10;
        char c11;
        char a;
        int i8;
        int i9;
        int i10;
        char a2;
        char a3;
        char a4;
        char a5;
        if (!z && i > 13) {
            char a6 = m33326a(this.f10733k);
            char a7 = m33326a(this.f10733k + 1);
            char a8 = m33326a(this.f10733k + 2);
            char a9 = m33326a(this.f10733k + 3);
            char a10 = m33326a(this.f10733k + 4);
            char a11 = m33326a(this.f10733k + 5);
            char a12 = m33326a((this.f10733k + i) - 1);
            char a13 = m33326a((this.f10733k + i) - 2);
            if (a6 == '/' && a7 == 'D' && a8 == 'a' && a9 == 't' && a10 == 'e' && a11 == '(' && a12 == '/' && a13 == ')') {
                int i11 = -1;
                for (int i12 = 6; i12 < i; i12++) {
                    char a14 = m33326a(this.f10733k + i12);
                    if (a14 != '+') {
                        if (a14 < '0' || a14 > '9') {
                            break;
                        }
                    } else {
                        i11 = i12;
                    }
                }
                if (i11 == -1) {
                    return false;
                }
                int i13 = this.f10733k + 6;
                long parseLong = Long.parseLong(m33311b(i13, i11 - i13));
                this.f10743u = Calendar.getInstance(this.f10741s, this.f10742t);
                this.f10743u.setTimeInMillis(parseLong);
                this.f10729g = 5;
                return true;
            }
        }
        if (i == 8 || i == 14) {
            c2 = '-';
            i2 = 14;
            c = '0';
            z2 = false;
        } else if (i == 16 && ((a5 = m33326a(this.f10733k + 10)) == 'T' || a5 == ' ')) {
            c2 = '-';
            i2 = 14;
            c = '0';
            z2 = false;
        } else if (i == 17 && m33326a(this.f10733k + 6) != '-') {
            c2 = '-';
            i2 = 14;
            c = '0';
            z2 = false;
        } else if (i < 9) {
            return false;
        } else {
            char a15 = m33326a(this.f10733k);
            char a16 = m33326a(this.f10733k + 1);
            char a17 = m33326a(this.f10733k + 2);
            char a18 = m33326a(this.f10733k + 3);
            char a19 = m33326a(this.f10733k + 4);
            char a20 = m33326a(this.f10733k + 5);
            char a21 = m33326a(this.f10733k + 6);
            char a22 = m33326a(this.f10733k + 7);
            char a23 = m33326a(this.f10733k + 8);
            char a24 = m33326a(this.f10733k + 9);
            if ((a19 == '-' && a22 == '-') || (a19 == '/' && a22 == '/')) {
                a22 = a16;
                c11 = a21;
                c9 = a24;
                c10 = a23;
                i7 = 10;
                a21 = a15;
                a23 = a17;
                a24 = a18;
            } else if (a19 == '-' && a21 == '-') {
                if (a23 == ' ') {
                    a21 = a15;
                    a23 = a17;
                    a24 = a18;
                    c11 = a20;
                    c9 = a22;
                    a20 = '0';
                    c10 = '0';
                    i7 = 8;
                    a22 = a16;
                } else {
                    a21 = a15;
                    a24 = a18;
                    c11 = a20;
                    c10 = a22;
                    c9 = a23;
                    a20 = '0';
                    i7 = 9;
                    a22 = a16;
                    a23 = a17;
                }
            } else if ((a17 == '.' && a20 == '.') || (a17 == '-' && a20 == '-')) {
                c10 = a15;
                c9 = a16;
                a20 = a18;
                c11 = a19;
                i7 = 10;
            } else if (a19 != 24180 && a19 != 45380) {
                return false;
            } else {
                if (a22 == 26376 || a22 == 50900) {
                    if (a24 == 26085 || a24 == 51068) {
                        a22 = a16;
                        a24 = a18;
                        c11 = a21;
                        c9 = a23;
                        c10 = '0';
                        i7 = 10;
                        a21 = a15;
                        a23 = a17;
                    } else if (m33326a(this.f10733k + 10) != 26085 && m33326a(this.f10733k + 10) != 51068) {
                        return false;
                    } else {
                        a22 = a16;
                        c11 = a21;
                        c9 = a24;
                        c10 = a23;
                        i7 = 11;
                        a21 = a15;
                        a23 = a17;
                        a24 = a18;
                    }
                } else if (a21 != 26376 && a21 != 50900) {
                    return false;
                } else {
                    if (a23 == 26085 || a23 == 51068) {
                        a21 = a15;
                        a23 = a17;
                        a24 = a18;
                        c11 = a20;
                        c9 = a22;
                        a20 = '0';
                        c10 = '0';
                        i7 = 10;
                        a22 = a16;
                    } else if (a24 != 26085 && a24 != 51068) {
                        return false;
                    } else {
                        a21 = a15;
                        a24 = a18;
                        c11 = a20;
                        c10 = a22;
                        c9 = a23;
                        a20 = '0';
                        i7 = 10;
                        a22 = a16;
                        a23 = a17;
                    }
                }
            }
            if (!m33327a(a21, a22, a23, a24, a20, c11, (int) c10, (int) c9)) {
                return false;
            }
            m33328a(a21, a22, a23, a24, a20, c11, c10, c9);
            char a25 = m33326a(this.f10733k + i7);
            if (a25 == 'T' || (a25 == ' ' && !z)) {
                int i14 = i7 + 9;
                if (!(i >= i14 && m33326a(this.f10733k + i7 + 3) == ':' && m33326a(this.f10733k + i7 + 6) == ':')) {
                    return false;
                }
                char a26 = m33326a(this.f10733k + i7 + 1);
                char a27 = m33326a(this.f10733k + i7 + 2);
                char a28 = m33326a(this.f10733k + i7 + 4);
                char a29 = m33326a(this.f10733k + i7 + 5);
                char a30 = m33326a(this.f10733k + i7 + 7);
                char a31 = m33326a(this.f10733k + i7 + 8);
                if (!m33313b(a26, a27, a28, a29, a30, a31)) {
                    return false;
                }
                m33329a(a26, a27, a28, a29, a30, a31);
                char a32 = m33326a(this.f10733k + i7 + 9);
                if (a32 == '.') {
                    int i15 = i7 + 11;
                    if (i < i15 || (a = m33326a(this.f10733k + i7 + 10)) < '0' || a > '9') {
                        return false;
                    }
                    int i16 = a - '0';
                    if (i <= i15 || (a4 = m33326a(this.f10733k + i7 + 11)) < '0' || a4 > '9') {
                        i9 = 1;
                        i8 = 2;
                    } else {
                        i16 = (i16 * 10) + (a4 - '0');
                        i9 = 2;
                        i8 = 2;
                    }
                    if (i9 == i8 && (a3 = m33326a(this.f10733k + i7 + 12)) >= '0' && a3 <= '9') {
                        i16 = (i16 * 10) + (a3 - '0');
                        i9 = 3;
                    }
                    this.f10743u.set(14, i16);
                    char a33 = m33326a(this.f10733k + i7 + 10 + i9);
                    if (a33 == '+' || a33 == '-') {
                        char a34 = m33326a(this.f10733k + i7 + 10 + i9 + 1);
                        if (a34 < '0' || a34 > '1' || (a2 = m33326a(this.f10733k + i7 + 10 + i9 + 2)) < '0' || a2 > '9') {
                            return false;
                        }
                        char a35 = m33326a(this.f10733k + i7 + 10 + i9 + 3);
                        if (a35 == ':') {
                            if (!(m33326a(this.f10733k + i7 + 10 + i9 + 4) == '0' && m33326a(this.f10733k + i7 + 10 + i9 + 5) == '0')) {
                                return false;
                            }
                            i10 = 6;
                        } else if (a35 != '0') {
                            i10 = 3;
                        } else if (m33326a(this.f10733k + i7 + 10 + i9 + 4) != '0') {
                            return false;
                        } else {
                            i10 = 5;
                        }
                        m33330a(a33, a34, a2);
                    } else if (a33 == 'Z') {
                        if (this.f10743u.getTimeZone().getRawOffset() != 0) {
                            String[] availableIDs = TimeZone.getAvailableIDs(0);
                            if (availableIDs.length > 0) {
                                this.f10743u.setTimeZone(TimeZone.getTimeZone(availableIDs[0]));
                            }
                        }
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    int i17 = i7 + 10 + i9 + i10;
                    char a36 = m33326a(this.f10733k + i17);
                    if (!(a36 == 26 || a36 == '\"')) {
                        return false;
                    }
                    int i18 = this.f10733k + i17;
                    this.f10733k = i18;
                    this.f10732j = m33326a(i18);
                    this.f10729g = 5;
                    return true;
                }
                this.f10743u.set(14, 0);
                int i19 = this.f10733k + i14;
                this.f10733k = i19;
                this.f10732j = m33326a(i19);
                this.f10729g = 5;
                if (a32 == 'Z' && this.f10743u.getTimeZone().getRawOffset() != 0) {
                    String[] availableIDs2 = TimeZone.getAvailableIDs(0);
                    if (availableIDs2.length > 0) {
                        this.f10743u.setTimeZone(TimeZone.getTimeZone(availableIDs2[0]));
                    }
                }
                return true;
            } else if (a25 == '\"' || a25 == 26 || a25 == 26085 || a25 == 51068) {
                this.f10743u.set(11, 0);
                this.f10743u.set(12, 0);
                this.f10743u.set(13, 0);
                this.f10743u.set(14, 0);
                int i20 = this.f10733k + i7;
                this.f10733k = i20;
                this.f10732j = m33326a(i20);
                this.f10729g = 5;
                return true;
            } else if ((a25 != '+' && a25 != '-') || this.f10746x != i7 + 6 || m33326a(this.f10733k + i7 + 3) != ':' || m33326a(this.f10733k + i7 + 4) != '0' || m33326a(this.f10733k + i7 + 5) != '0') {
                return false;
            } else {
                m33329a('0', '0', '0', '0', '0', '0');
                this.f10743u.set(14, 0);
                m33330a(a25, m33326a(this.f10733k + i7 + 1), m33326a(this.f10733k + i7 + 2));
                return true;
            }
        }
        if (z) {
            return z2;
        }
        char a37 = m33326a(this.f10733k);
        char a38 = m33326a(this.f10733k + 1);
        char a39 = m33326a(this.f10733k + 2);
        char a40 = m33326a(this.f10733k + 3);
        char a41 = m33326a(this.f10733k + 4);
        char a42 = m33326a(this.f10733k + 5);
        char a43 = m33326a(this.f10733k + 6);
        char a44 = m33326a(this.f10733k + 7);
        char a45 = m33326a(this.f10733k + 8);
        boolean z3 = a41 == c2 && a44 == c2;
        boolean z4 = z3 && i == 16;
        boolean z5 = z3 && i == 17;
        if (z5 || z4) {
            c3 = m33326a(this.f10733k + 9);
            c6 = a42;
            c5 = a43;
            c4 = a45;
        } else {
            c6 = a41;
            c5 = a42;
            c4 = a43;
            c3 = a44;
        }
        if (!m33327a(a37, a38, a39, a40, c6, c5, (int) c4, (int) c3)) {
            return z2;
        }
        m33328a(a37, a38, a39, a40, c6, c5, c4, c3);
        if (i != 8) {
            char a46 = m33326a(this.f10733k + 9);
            char a47 = m33326a(this.f10733k + 10);
            char a48 = m33326a(this.f10733k + 11);
            char a49 = m33326a(this.f10733k + 12);
            char a50 = m33326a(this.f10733k + 13);
            if (!(z5 && a47 == 'T' && a50 == ':' && m33326a(this.f10733k + 16) == 'Z') && (!z4 || !((a47 == ' ' || a47 == 'T') && a50 == ':'))) {
                c7 = a50;
                c8 = a48;
                a48 = a45;
            } else {
                a47 = m33326a(this.f10733k + i2);
                c8 = m33326a(this.f10733k + 15);
                a46 = a49;
                c7 = '0';
                a49 = '0';
            }
            if (!m33313b(a48, a46, a47, c8, a49, c7)) {
                return z2;
            }
            if (i != 17 || z5) {
                i4 = 0;
            } else {
                char a51 = m33326a(this.f10733k + i2);
                char a52 = m33326a(this.f10733k + 15);
                char a53 = m33326a(this.f10733k + 16);
                if (a51 < c || a51 > '9' || a52 < c || a52 > '9' || a53 < c || a53 > '9') {
                    return z2;
                }
                i4 = ((a51 - c) * 100) + ((a52 - c) * 10) + (a53 - c);
            }
            int i21 = (a46 - c) + ((a48 - c) * 10);
            i6 = ((a47 - c) * 10) + (c8 - c);
            i5 = ((a49 - c) * 10) + (c7 - c);
            i3 = i21;
        } else {
            i6 = 0;
            i5 = 0;
            i4 = 0;
            i3 = z2;
        }
        this.f10743u.set(11, i3);
        this.f10743u.set(12, i6);
        this.f10743u.set(13, i5);
        this.f10743u.set(i2, i4);
        this.f10729g = 5;
        return true;
    }

    /* renamed from: a */
    protected void m33329a(char c, char c2, char c3, char c4, char c5, char c6) {
        this.f10743u.set(11, ((c - '0') * 10) + (c2 - '0'));
        this.f10743u.set(12, ((c3 - '0') * 10) + (c4 - '0'));
        this.f10743u.set(13, ((c5 - '0') * 10) + (c6 - '0'));
    }

    /* renamed from: a */
    protected void m33330a(char c, char c2, char c3) {
        int i = (((c2 - '0') * 10) + (c3 - '0')) * CacheConstants.f12259c * 1000;
        if (c == '-') {
            i = -i;
        }
        if (this.f10743u.getTimeZone().getRawOffset() != i) {
            String[] availableIDs = TimeZone.getAvailableIDs(i);
            if (availableIDs.length > 0) {
                this.f10743u.setTimeZone(TimeZone.getTimeZone(availableIDs[0]));
            }
        }
    }

    /* renamed from: a */
    private void m33328a(char c, char c2, char c3, char c4, char c5, char c6, char c7, char c8) {
        this.f10743u = Calendar.getInstance(this.f10741s, this.f10742t);
        this.f10743u.set(1, ((c - '0') * 1000) + ((c2 - '0') * 100) + ((c3 - '0') * 10) + (c4 - '0'));
        this.f10743u.set(2, (((c5 - '0') * 10) + (c6 - '0')) - 1);
        this.f10743u.set(5, ((c7 - '0') * 10) + (c8 - '0'));
    }

    /* renamed from: a */
    public static final byte[] m33319a(String str, int i, int i2) {
        int i3;
        int i4 = 0;
        if (i2 == 0) {
            return new byte[0];
        }
        int i5 = (i + i2) - 1;
        while (i < i5 && f10717D[str.charAt(i)] < 0) {
            i++;
        }
        while (i5 > 0 && f10717D[str.charAt(i5)] < 0) {
            i5--;
        }
        int i6 = str.charAt(i5) == '=' ? str.charAt(i5 + (-1)) == '=' ? 2 : 1 : 0;
        int i7 = (i5 - i) + 1;
        if (i2 > 76) {
            i3 = (str.charAt(76) == '\r' ? i7 / 78 : 0) << 1;
        } else {
            i3 = 0;
        }
        int i8 = (((i7 - i3) * 6) >> 3) - i6;
        byte[] bArr = new byte[i8];
        int i9 = (i8 / 3) * 3;
        int i10 = i;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i9) {
            int i13 = i10 + 1;
            int i14 = i13 + 1;
            int i15 = i14 + 1;
            int i16 = i15 + 1;
            int i17 = (f10717D[str.charAt(i10)] << 18) | (f10717D[str.charAt(i13)] << 12) | (f10717D[str.charAt(i14)] << 6) | f10717D[str.charAt(i15)];
            int i18 = i11 + 1;
            bArr[i11] = (byte) (i17 >> 16);
            int i19 = i18 + 1;
            bArr[i18] = (byte) (i17 >> 8);
            i11 = i19 + 1;
            bArr[i19] = (byte) i17;
            if (i3 <= 0 || (i12 = i12 + 1) != 19) {
                i10 = i16;
            } else {
                i10 = i16 + 2;
                i12 = 0;
            }
        }
        if (i11 < i8) {
            int i20 = 0;
            while (i10 <= i5 - i6) {
                i10++;
                i4 |= f10717D[str.charAt(i10)] << (18 - (i20 * 6));
                i20++;
            }
            int i21 = 16;
            while (i11 < i8) {
                i11++;
                bArr[i11] = (byte) (i4 >> i21);
                i21 -= 8;
            }
        }
        return bArr;
    }
}
