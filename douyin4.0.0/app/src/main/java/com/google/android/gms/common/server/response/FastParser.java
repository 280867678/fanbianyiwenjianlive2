package com.google.android.gms.common.server.response;

import android.util.Log;
import com.google.android.exoplayer2.C2423C;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.util.C3316c;
import com.google.android.gms.common.util.C3331r;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import kotlin.text.Typography;

@ShowFirstParty
@KeepForSdk
/* loaded from: classes.dex */
public class FastParser<T extends FastJsonResponse> {

    /* renamed from: f */
    private static final char[] f21690f = {'u', 'l', 'l'};

    /* renamed from: g */
    private static final char[] f21691g = {'r', 'u', 'e'};

    /* renamed from: h */
    private static final char[] f21692h = {'r', 'u', 'e', Typography.quote};

    /* renamed from: i */
    private static final char[] f21693i = {'a', 'l', 's', 'e'};

    /* renamed from: j */
    private static final char[] f21694j = {'a', 'l', 's', 'e', Typography.quote};

    /* renamed from: k */
    private static final char[] f21695k = {'\n'};

    /* renamed from: m */
    private static final AbstractC3281a<Integer> f21696m = new C3282a();

    /* renamed from: n */
    private static final AbstractC3281a<Long> f21697n = new C3283b();

    /* renamed from: o */
    private static final AbstractC3281a<Float> f21698o = new C3284c();

    /* renamed from: p */
    private static final AbstractC3281a<Double> f21699p = new C3285d();

    /* renamed from: q */
    private static final AbstractC3281a<Boolean> f21700q = new C3286e();

    /* renamed from: r */
    private static final AbstractC3281a<String> f21701r = new C3287f();

    /* renamed from: s */
    private static final AbstractC3281a<BigInteger> f21702s = new C3288g();

    /* renamed from: t */
    private static final AbstractC3281a<BigDecimal> f21703t = new C3289h();

    /* renamed from: a */
    private final char[] f21704a = new char[1];

    /* renamed from: b */
    private final char[] f21705b = new char[32];

    /* renamed from: c */
    private final char[] f21706c = new char[1024];

    /* renamed from: d */
    private final StringBuilder f21707d = new StringBuilder(32);

    /* renamed from: e */
    private final StringBuilder f21708e = new StringBuilder(1024);

    /* renamed from: l */
    private final Stack<Integer> f21709l = new Stack<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.common.server.response.FastParser$a */
    /* loaded from: classes.dex */
    public interface AbstractC3281a<O> {
        /* renamed from: a */
        O mo21132a(FastParser fastParser, BufferedReader bufferedReader) throws ParseException, IOException;
    }

    @ShowFirstParty
    @KeepForSdk
    /* loaded from: classes.dex */
    public static class ParseException extends Exception {
        public ParseException(String str) {
            super(str);
        }

        public ParseException(String str, Throwable th) {
            super(str, th);
        }

        public ParseException(Throwable th) {
            super(th);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public void m21181a(InputStream inputStream, T t) throws ParseException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream), 1024);
        try {
            try {
                this.f21709l.push(0);
                char j = m21164j(bufferedReader);
                if (j != 0) {
                    if (j == '[') {
                        this.f21709l.push(5);
                        Map<String, FastJsonResponse.Field<?, ?>> a = t.mo21162a();
                        if (a.size() == 1) {
                            FastJsonResponse.Field<?, ?> value = a.entrySet().iterator().next().getValue();
                            t.mo21133i(value, value.f21683e, m21187a(bufferedReader, value));
                        } else {
                            throw new ParseException("Object array response class must have a single Field");
                        }
                    } else if (j == '{') {
                        this.f21709l.push(1);
                        m21186a(bufferedReader, t);
                    } else {
                        StringBuilder sb = new StringBuilder(19);
                        sb.append("Unexpected token: ");
                        sb.append(j);
                        throw new ParseException(sb.toString());
                    }
                    m21191a(0);
                    try {
                        bufferedReader.close();
                    } catch (IOException unused) {
                        Log.w("FastParser", "Failed to close reader while parsing.");
                    }
                } else {
                    throw new ParseException("No data to parse");
                }
            } catch (IOException e) {
                throw new ParseException(e);
            }
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (IOException unused2) {
                Log.w("FastParser", "Failed to close reader while parsing.");
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private final boolean m21186a(BufferedReader bufferedReader, FastJsonResponse fastJsonResponse) throws ParseException, IOException {
        HashMap hashMap;
        Map<String, FastJsonResponse.Field<?, ?>> a = fastJsonResponse.mo21162a();
        String a2 = m21188a(bufferedReader);
        if (a2 == null) {
            m21191a(1);
            return false;
        }
        while (a2 != null) {
            FastJsonResponse.Field<?, ?> field = a.get(a2);
            if (field == null) {
                a2 = m21179b(bufferedReader);
            } else {
                this.f21709l.push(4);
                switch (field.f21679a) {
                    case 0:
                        if (!field.f21680b) {
                            fastJsonResponse.m21238a((FastJsonResponse.Field) field, m21173d(bufferedReader));
                            break;
                        } else {
                            fastJsonResponse.m21232a((FastJsonResponse.Field) field, (ArrayList<Integer>) m21185a(bufferedReader, f21696m));
                            break;
                        }
                    case 1:
                        if (!field.f21680b) {
                            fastJsonResponse.m21233a((FastJsonResponse.Field) field, m21169f(bufferedReader));
                            break;
                        } else {
                            fastJsonResponse.m21224b((FastJsonResponse.Field) field, (ArrayList<BigInteger>) m21185a(bufferedReader, f21702s));
                            break;
                        }
                    case 2:
                        if (!field.f21680b) {
                            fastJsonResponse.m21237a((FastJsonResponse.Field) field, m21171e(bufferedReader));
                            break;
                        } else {
                            fastJsonResponse.m21223c(field, m21185a(bufferedReader, f21697n));
                            break;
                        }
                    case 3:
                        if (!field.f21680b) {
                            fastJsonResponse.m21239a((FastJsonResponse.Field) field, m21167g(bufferedReader));
                            break;
                        } else {
                            fastJsonResponse.m21222d(field, m21185a(bufferedReader, f21698o));
                            break;
                        }
                    case 4:
                        if (!field.f21680b) {
                            fastJsonResponse.m21240a(field, m21166h(bufferedReader));
                            break;
                        } else {
                            fastJsonResponse.m21221e(field, m21185a(bufferedReader, f21699p));
                            break;
                        }
                    case 5:
                        if (!field.f21680b) {
                            fastJsonResponse.m21234a((FastJsonResponse.Field) field, m21165i(bufferedReader));
                            break;
                        } else {
                            fastJsonResponse.m21220f(field, m21185a(bufferedReader, f21703t));
                            break;
                        }
                    case 6:
                        if (!field.f21680b) {
                            fastJsonResponse.m21230a(field, m21184a(bufferedReader, false));
                            break;
                        } else {
                            fastJsonResponse.m21219g(field, m21185a(bufferedReader, f21700q));
                            break;
                        }
                    case 7:
                        if (!field.f21680b) {
                            fastJsonResponse.m21235a((FastJsonResponse.Field) field, m21175c(bufferedReader));
                            break;
                        } else {
                            fastJsonResponse.m21218h(field, m21185a(bufferedReader, f21701r));
                            break;
                        }
                    case 8:
                        fastJsonResponse.m21229a((FastJsonResponse.Field) field, C3316c.m21059a(m21182a(bufferedReader, this.f21706c, this.f21708e, f21695k)));
                        break;
                    case 9:
                        fastJsonResponse.m21229a((FastJsonResponse.Field) field, C3316c.m21057b(m21182a(bufferedReader, this.f21706c, this.f21708e, f21695k)));
                        break;
                    case 10:
                        char j = m21164j(bufferedReader);
                        if (j == 'n') {
                            m21178b(bufferedReader, f21690f);
                            hashMap = null;
                        } else if (j == '{') {
                            this.f21709l.push(1);
                            hashMap = new HashMap();
                            while (true) {
                                char j2 = m21164j(bufferedReader);
                                if (j2 == 0) {
                                    throw new ParseException("Unexpected EOF");
                                } else if (j2 == '\"') {
                                    String b = m21177b(bufferedReader, this.f21705b, this.f21707d, null);
                                    if (m21164j(bufferedReader) != ':') {
                                        String valueOf = String.valueOf(b);
                                        throw new ParseException(valueOf.length() != 0 ? "No map value found for key ".concat(valueOf) : new String("No map value found for key "));
                                    } else if (m21164j(bufferedReader) != '\"') {
                                        String valueOf2 = String.valueOf(b);
                                        throw new ParseException(valueOf2.length() != 0 ? "Expected String value for key ".concat(valueOf2) : new String("Expected String value for key "));
                                    } else {
                                        hashMap.put(b, m21177b(bufferedReader, this.f21705b, this.f21707d, null));
                                        char j3 = m21164j(bufferedReader);
                                        if (j3 != ',') {
                                            if (j3 == '}') {
                                                m21191a(1);
                                            } else {
                                                StringBuilder sb = new StringBuilder(48);
                                                sb.append("Unexpected character while parsing string map: ");
                                                sb.append(j3);
                                                throw new ParseException(sb.toString());
                                            }
                                        }
                                    }
                                } else if (j2 == '}') {
                                    m21191a(1);
                                }
                            }
                        } else {
                            throw new ParseException("Expected start of a map object");
                        }
                        fastJsonResponse.m21231a((FastJsonResponse.Field) field, (Map<String, String>) hashMap);
                        break;
                    case 11:
                        if (field.f21680b) {
                            char j4 = m21164j(bufferedReader);
                            if (j4 == 'n') {
                                m21178b(bufferedReader, f21690f);
                                fastJsonResponse.mo21133i(field, field.f21683e, null);
                                break;
                            } else {
                                this.f21709l.push(5);
                                if (j4 == '[') {
                                    fastJsonResponse.mo21133i(field, field.f21683e, m21187a(bufferedReader, field));
                                    break;
                                } else {
                                    throw new ParseException("Expected array start");
                                }
                            }
                        } else {
                            char j5 = m21164j(bufferedReader);
                            if (j5 == 'n') {
                                m21178b(bufferedReader, f21690f);
                                fastJsonResponse.mo21157a(field, field.f21683e, (String) null);
                                break;
                            } else {
                                this.f21709l.push(1);
                                if (j5 == '{') {
                                    try {
                                        FastJsonResponse d = field.m21204d();
                                        m21186a(bufferedReader, d);
                                        fastJsonResponse.mo21157a(field, field.f21683e, (String) d);
                                        break;
                                    } catch (IllegalAccessException e) {
                                        throw new ParseException("Error instantiating inner object", e);
                                    } catch (InstantiationException e2) {
                                        throw new ParseException("Error instantiating inner object", e2);
                                    }
                                } else {
                                    throw new ParseException("Expected start of object");
                                }
                            }
                        }
                    default:
                        int i = field.f21679a;
                        StringBuilder sb2 = new StringBuilder(30);
                        sb2.append("Invalid field type ");
                        sb2.append(i);
                        throw new ParseException(sb2.toString());
                }
                m21191a(4);
                m21191a(2);
                char j6 = m21164j(bufferedReader);
                if (j6 == ',') {
                    a2 = m21188a(bufferedReader);
                } else if (j6 == '}') {
                    a2 = null;
                } else {
                    StringBuilder sb3 = new StringBuilder(55);
                    sb3.append("Expected end of object or field separator, but found: ");
                    sb3.append(j6);
                    throw new ParseException(sb3.toString());
                }
            }
        }
        m21191a(1);
        return true;
    }

    /* renamed from: a */
    private final String m21188a(BufferedReader bufferedReader) throws ParseException, IOException {
        this.f21709l.push(2);
        char j = m21164j(bufferedReader);
        if (j == '\"') {
            this.f21709l.push(3);
            String b = m21177b(bufferedReader, this.f21705b, this.f21707d, null);
            m21191a(3);
            if (m21164j(bufferedReader) == ':') {
                return b;
            }
            throw new ParseException("Expected key/value separator");
        } else if (j == ']') {
            m21191a(2);
            m21191a(1);
            m21191a(5);
            return null;
        } else if (j == '}') {
            m21191a(2);
            return null;
        } else {
            StringBuilder sb = new StringBuilder(19);
            sb.append("Unexpected token: ");
            sb.append(j);
            throw new ParseException(sb.toString());
        }
    }

    /* renamed from: b */
    private final String m21179b(BufferedReader bufferedReader) throws ParseException, IOException {
        bufferedReader.mark(1024);
        char j = m21164j(bufferedReader);
        if (j != '\"') {
            if (j != ',') {
                int i = 1;
                if (j == '[') {
                    this.f21709l.push(5);
                    bufferedReader.mark(32);
                    if (m21164j(bufferedReader) == ']') {
                        m21191a(5);
                    } else {
                        bufferedReader.reset();
                        boolean z = false;
                        boolean z2 = false;
                        while (i > 0) {
                            char j2 = m21164j(bufferedReader);
                            if (j2 == 0) {
                                throw new ParseException("Unexpected EOF while parsing array");
                            } else if (!Character.isISOControl(j2)) {
                                if (j2 == '\"' && !z) {
                                    z2 = !z2;
                                }
                                if (j2 == '[' && !z2) {
                                    i++;
                                }
                                if (j2 == ']' && !z2) {
                                    i--;
                                }
                                z = (j2 != '\\' || !z2) ? false : !z;
                            } else {
                                throw new ParseException("Unexpected control character while reading array");
                            }
                        }
                        m21191a(5);
                    }
                } else if (j != '{') {
                    bufferedReader.reset();
                    m21183a(bufferedReader, this.f21706c);
                } else {
                    this.f21709l.push(1);
                    bufferedReader.mark(32);
                    char j3 = m21164j(bufferedReader);
                    if (j3 == '}') {
                        m21191a(1);
                    } else if (j3 == '\"') {
                        bufferedReader.reset();
                        m21188a(bufferedReader);
                        do {
                        } while (m21179b(bufferedReader) != null);
                        m21191a(1);
                    } else {
                        StringBuilder sb = new StringBuilder(18);
                        sb.append("Unexpected token ");
                        sb.append(j3);
                        throw new ParseException(sb.toString());
                    }
                }
            } else {
                throw new ParseException("Missing value");
            }
        } else if (bufferedReader.read(this.f21704a) != -1) {
            char c = this.f21704a[0];
            boolean z3 = false;
            do {
                if (c != '\"' || z3) {
                    z3 = c == '\\' ? !z3 : false;
                    if (bufferedReader.read(this.f21704a) != -1) {
                        c = this.f21704a[0];
                    } else {
                        throw new ParseException("Unexpected EOF while parsing string");
                    }
                }
            } while (!Character.isISOControl(c));
            throw new ParseException("Unexpected control character while reading string");
        } else {
            throw new ParseException("Unexpected EOF while parsing string");
        }
        char j4 = m21164j(bufferedReader);
        if (j4 == ',') {
            m21191a(2);
            return m21188a(bufferedReader);
        } else if (j4 == '}') {
            m21191a(2);
            return null;
        } else {
            StringBuilder sb2 = new StringBuilder(18);
            sb2.append("Unexpected token ");
            sb2.append(j4);
            throw new ParseException(sb2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final String m21175c(BufferedReader bufferedReader) throws ParseException, IOException {
        return m21182a(bufferedReader, this.f21705b, this.f21707d, null);
    }

    /* renamed from: a */
    private final <O> ArrayList<O> m21185a(BufferedReader bufferedReader, AbstractC3281a<O> aVar) throws ParseException, IOException {
        char j = m21164j(bufferedReader);
        if (j == 'n') {
            m21178b(bufferedReader, f21690f);
            return null;
        } else if (j == '[') {
            this.f21709l.push(5);
            ArrayList<O> arrayList = new ArrayList<>();
            while (true) {
                bufferedReader.mark(1024);
                char j2 = m21164j(bufferedReader);
                if (j2 == 0) {
                    throw new ParseException("Unexpected EOF");
                } else if (j2 != ',') {
                    if (j2 != ']') {
                        bufferedReader.reset();
                        arrayList.add(aVar.mo21132a(this, bufferedReader));
                    } else {
                        m21191a(5);
                        return arrayList;
                    }
                }
            }
        } else {
            throw new ParseException("Expected start of array");
        }
    }

    /* renamed from: a */
    private final String m21182a(BufferedReader bufferedReader, char[] cArr, StringBuilder sb, char[] cArr2) throws ParseException, IOException {
        char j = m21164j(bufferedReader);
        if (j == '\"') {
            return m21177b(bufferedReader, cArr, sb, cArr2);
        }
        if (j == 'n') {
            m21178b(bufferedReader, f21690f);
            return null;
        }
        throw new ParseException("Expected string");
    }

    /* renamed from: b */
    private static String m21177b(BufferedReader bufferedReader, char[] cArr, StringBuilder sb, char[] cArr2) throws ParseException, IOException {
        boolean z;
        sb.setLength(0);
        bufferedReader.mark(cArr.length);
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            int read = bufferedReader.read(cArr);
            if (read != -1) {
                for (int i = 0; i < read; i++) {
                    char c = cArr[i];
                    if (Character.isISOControl(c)) {
                        if (cArr2 != null) {
                            for (char c2 : cArr2) {
                                if (c2 == c) {
                                    z = true;
                                    break;
                                }
                            }
                        }
                        z = false;
                        if (!z) {
                            throw new ParseException("Unexpected control character while reading string");
                        }
                    }
                    if (c != '\"' || z2) {
                        if (c == '\\') {
                            z2 = !z2;
                            z3 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        sb.append(cArr, 0, i);
                        bufferedReader.reset();
                        bufferedReader.skip(i + 1);
                        if (z3) {
                            return C3331r.m20999a(sb.toString());
                        }
                        return sb.toString();
                    }
                }
                sb.append(cArr, 0, read);
                bufferedReader.mark(cArr.length);
                z2 = z2;
                z3 = z3;
            } else {
                throw new ParseException("Unexpected EOF while parsing string");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final int m21173d(BufferedReader bufferedReader) throws ParseException, IOException {
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        int a = m21183a(bufferedReader, this.f21706c);
        if (a == 0) {
            return 0;
        }
        char[] cArr = this.f21706c;
        if (a > 0) {
            if (cArr[0] == '-') {
                i2 = 1;
                z = true;
                i = Integer.MIN_VALUE;
            } else {
                i2 = 0;
                z = false;
                i = -2147483647;
            }
            if (i2 < a) {
                i4 = i2 + 1;
                int digit = Character.digit(cArr[i2], 10);
                if (digit >= 0) {
                    i3 = -digit;
                } else {
                    throw new ParseException("Unexpected non-digit character");
                }
            } else {
                i4 = i2;
                i3 = 0;
            }
            while (i4 < a) {
                i4++;
                int digit2 = Character.digit(cArr[i4], 10);
                if (digit2 < 0) {
                    throw new ParseException("Unexpected non-digit character");
                } else if (i3 >= -214748364) {
                    int i5 = i3 * 10;
                    if (i5 >= i + digit2) {
                        i3 = i5 - digit2;
                    } else {
                        throw new ParseException("Number too large");
                    }
                } else {
                    throw new ParseException("Number too large");
                }
            }
            if (!z) {
                return -i3;
            }
            if (i4 > 1) {
                return i3;
            }
            throw new ParseException("No digits to parse");
        }
        throw new ParseException("No number to parse");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public final long m21171e(BufferedReader bufferedReader) throws ParseException, IOException {
        boolean z;
        long j;
        long j2;
        int i;
        int a = m21183a(bufferedReader, this.f21706c);
        if (a == 0) {
            return 0L;
        }
        char[] cArr = this.f21706c;
        if (a > 0) {
            int i2 = 0;
            if (cArr[0] == '-') {
                j = Long.MIN_VALUE;
                i2 = 1;
                z = true;
            } else {
                j = C2423C.f15137b;
                z = false;
            }
            if (i2 < a) {
                i = i2 + 1;
                int digit = Character.digit(cArr[i2], 10);
                if (digit >= 0) {
                    j2 = -digit;
                } else {
                    throw new ParseException("Unexpected non-digit character");
                }
            } else {
                j2 = 0;
                i = i2;
            }
            while (i < a) {
                i++;
                int digit2 = Character.digit(cArr[i], 10);
                if (digit2 < 0) {
                    throw new ParseException("Unexpected non-digit character");
                } else if (j2 >= -922337203685477580L) {
                    long j3 = j2 * 10;
                    long j4 = digit2;
                    if (j3 >= j + j4) {
                        j2 = j3 - j4;
                    } else {
                        throw new ParseException("Number too large");
                    }
                } else {
                    throw new ParseException("Number too large");
                }
            }
            if (!z) {
                return -j2;
            }
            if (i > 1) {
                return j2;
            }
            throw new ParseException("No digits to parse");
        }
        throw new ParseException("No number to parse");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public final BigInteger m21169f(BufferedReader bufferedReader) throws ParseException, IOException {
        int a = m21183a(bufferedReader, this.f21706c);
        if (a == 0) {
            return null;
        }
        return new BigInteger(new String(this.f21706c, 0, a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final boolean m21184a(BufferedReader bufferedReader, boolean z) throws ParseException, IOException {
        while (true) {
            char j = m21164j(bufferedReader);
            if (j != '\"') {
                if (j == 'f') {
                    m21178b(bufferedReader, z ? f21694j : f21693i);
                    return false;
                } else if (j == 'n') {
                    m21178b(bufferedReader, f21690f);
                    return false;
                } else if (j == 't') {
                    m21178b(bufferedReader, z ? f21692h : f21691g);
                    return true;
                } else {
                    StringBuilder sb = new StringBuilder(19);
                    sb.append("Unexpected token: ");
                    sb.append(j);
                    throw new ParseException(sb.toString());
                }
            } else if (!z) {
                z = true;
            } else {
                throw new ParseException("No boolean value found in string");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public final float m21167g(BufferedReader bufferedReader) throws ParseException, IOException {
        int a = m21183a(bufferedReader, this.f21706c);
        if (a == 0) {
            return 0.0f;
        }
        return Float.parseFloat(new String(this.f21706c, 0, a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public final double m21166h(BufferedReader bufferedReader) throws ParseException, IOException {
        int a = m21183a(bufferedReader, this.f21706c);
        if (a == 0) {
            return 0.0d;
        }
        return Double.parseDouble(new String(this.f21706c, 0, a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public final BigDecimal m21165i(BufferedReader bufferedReader) throws ParseException, IOException {
        int a = m21183a(bufferedReader, this.f21706c);
        if (a == 0) {
            return null;
        }
        return new BigDecimal(new String(this.f21706c, 0, a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private final <T extends FastJsonResponse> ArrayList<T> m21187a(BufferedReader bufferedReader, FastJsonResponse.Field<?, ?> field) throws ParseException, IOException {
        ArrayList<T> arrayList = (ArrayList<T>) new ArrayList();
        char j = m21164j(bufferedReader);
        if (j == ']') {
            m21191a(5);
            return arrayList;
        } else if (j == 'n') {
            m21178b(bufferedReader, f21690f);
            m21191a(5);
            return null;
        } else if (j == '{') {
            this.f21709l.push(1);
            while (true) {
                try {
                    FastJsonResponse d = field.m21204d();
                    if (!m21186a(bufferedReader, d)) {
                        return arrayList;
                    }
                    arrayList.add(d);
                    char j2 = m21164j(bufferedReader);
                    if (j2 != ',') {
                        if (j2 == ']') {
                            m21191a(5);
                            return arrayList;
                        }
                        StringBuilder sb = new StringBuilder(19);
                        sb.append("Unexpected token: ");
                        sb.append(j2);
                        throw new ParseException(sb.toString());
                    } else if (m21164j(bufferedReader) == '{') {
                        this.f21709l.push(1);
                    } else {
                        throw new ParseException("Expected start of next object in array");
                    }
                } catch (IllegalAccessException e) {
                    throw new ParseException("Error instantiating inner object", e);
                } catch (InstantiationException e2) {
                    throw new ParseException("Error instantiating inner object", e2);
                }
            }
        } else {
            StringBuilder sb2 = new StringBuilder(19);
            sb2.append("Unexpected token: ");
            sb2.append(j);
            throw new ParseException(sb2.toString());
        }
    }

    /* renamed from: j */
    private final char m21164j(BufferedReader bufferedReader) throws ParseException, IOException {
        if (bufferedReader.read(this.f21704a) == -1) {
            return (char) 0;
        }
        while (Character.isWhitespace(this.f21704a[0])) {
            if (bufferedReader.read(this.f21704a) == -1) {
                return (char) 0;
            }
        }
        return this.f21704a[0];
    }

    /* renamed from: a */
    private final int m21183a(BufferedReader bufferedReader, char[] cArr) throws ParseException, IOException {
        int i;
        char j = m21164j(bufferedReader);
        if (j == 0) {
            throw new ParseException("Unexpected EOF");
        } else if (j == ',') {
            throw new ParseException("Missing value");
        } else if (j == 'n') {
            m21178b(bufferedReader, f21690f);
            return 0;
        } else {
            bufferedReader.mark(1024);
            if (j == '\"') {
                i = 0;
                boolean z = false;
                while (i < cArr.length && bufferedReader.read(cArr, i, 1) != -1) {
                    char c = cArr[i];
                    if (Character.isISOControl(c)) {
                        throw new ParseException("Unexpected control character while reading string");
                    } else if (c != '\"' || z) {
                        z = c == '\\' ? !z : false;
                        i++;
                    } else {
                        bufferedReader.reset();
                        bufferedReader.skip(i + 1);
                        return i;
                    }
                }
            } else {
                cArr[0] = j;
                i = 1;
                while (i < cArr.length && bufferedReader.read(cArr, i, 1) != -1) {
                    if (cArr[i] == '}' || cArr[i] == ',' || Character.isWhitespace(cArr[i]) || cArr[i] == ']') {
                        bufferedReader.reset();
                        bufferedReader.skip(i - 1);
                        cArr[i] = 0;
                        return i;
                    }
                    i++;
                }
            }
            if (i == cArr.length) {
                throw new ParseException("Absurdly long value");
            }
            throw new ParseException("Unexpected EOF");
        }
    }

    /* renamed from: b */
    private final void m21178b(BufferedReader bufferedReader, char[] cArr) throws ParseException, IOException {
        int i = 0;
        while (i < cArr.length) {
            int read = bufferedReader.read(this.f21705b, 0, cArr.length - i);
            if (read != -1) {
                for (int i2 = 0; i2 < read; i2++) {
                    if (cArr[i2 + i] != this.f21705b[i2]) {
                        throw new ParseException("Unexpected character");
                    }
                }
                i += read;
            } else {
                throw new ParseException("Unexpected EOF");
            }
        }
    }

    /* renamed from: a */
    private final void m21191a(int i) throws ParseException {
        if (!this.f21709l.isEmpty()) {
            int intValue = this.f21709l.pop().intValue();
            if (intValue != i) {
                StringBuilder sb = new StringBuilder(46);
                sb.append("Expected state ");
                sb.append(i);
                sb.append(" but had ");
                sb.append(intValue);
                throw new ParseException(sb.toString());
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder(46);
        sb2.append("Expected state ");
        sb2.append(i);
        sb2.append(" but had empty stack");
        throw new ParseException(sb2.toString());
    }
}
