package com.google.android.gms.common.server.response;

import android.util.Log;
import com.google.android.exoplayer2.C2061C;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.util.C2953c;
import com.google.android.gms.common.util.C2968r;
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
    private static final char[] f19664f = {'u', 'l', 'l'};

    /* renamed from: g */
    private static final char[] f19665g = {'r', 'u', 'e'};

    /* renamed from: h */
    private static final char[] f19666h = {'r', 'u', 'e', Typography.quote};

    /* renamed from: i */
    private static final char[] f19667i = {'a', 'l', 's', 'e'};

    /* renamed from: j */
    private static final char[] f19668j = {'a', 'l', 's', 'e', Typography.quote};

    /* renamed from: k */
    private static final char[] f19669k = {'\n'};

    /* renamed from: m */
    private static final AbstractC2918a<Integer> f19670m = new C2919a();

    /* renamed from: n */
    private static final AbstractC2918a<Long> f19671n = new C2920b();

    /* renamed from: o */
    private static final AbstractC2918a<Float> f19672o = new C2921c();

    /* renamed from: p */
    private static final AbstractC2918a<Double> f19673p = new C2922d();

    /* renamed from: q */
    private static final AbstractC2918a<Boolean> f19674q = new C2923e();

    /* renamed from: r */
    private static final AbstractC2918a<String> f19675r = new C2924f();

    /* renamed from: s */
    private static final AbstractC2918a<BigInteger> f19676s = new C2925g();

    /* renamed from: t */
    private static final AbstractC2918a<BigDecimal> f19677t = new C2926h();

    /* renamed from: a */
    private final char[] f19678a = new char[1];

    /* renamed from: b */
    private final char[] f19679b = new char[32];

    /* renamed from: c */
    private final char[] f19680c = new char[1024];

    /* renamed from: d */
    private final StringBuilder f19681d = new StringBuilder(32);

    /* renamed from: e */
    private final StringBuilder f19682e = new StringBuilder(1024);

    /* renamed from: l */
    private final Stack<Integer> f19683l = new Stack<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.common.server.response.FastParser$a */
    /* loaded from: classes.dex */
    public interface AbstractC2918a<O> {
        /* renamed from: a */
        O mo18547a(FastParser fastParser, BufferedReader bufferedReader) throws ParseException, IOException;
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
    public void m18596a(InputStream inputStream, T t) throws ParseException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream), 1024);
        try {
            try {
                this.f19683l.push(0);
                char j = m18579j(bufferedReader);
                if (j != 0) {
                    if (j == '[') {
                        this.f19683l.push(5);
                        Map<String, FastJsonResponse.Field<?, ?>> a = t.mo18577a();
                        if (a.size() == 1) {
                            FastJsonResponse.Field<?, ?> value = a.entrySet().iterator().next().getValue();
                            t.mo18548i(value, value.f19657e, m18602a(bufferedReader, value));
                        } else {
                            throw new ParseException("Object array response class must have a single Field");
                        }
                    } else if (j == '{') {
                        this.f19683l.push(1);
                        m18601a(bufferedReader, t);
                    } else {
                        StringBuilder sb = new StringBuilder(19);
                        sb.append("Unexpected token: ");
                        sb.append(j);
                        throw new ParseException(sb.toString());
                    }
                    m18606a(0);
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
    private final boolean m18601a(BufferedReader bufferedReader, FastJsonResponse fastJsonResponse) throws ParseException, IOException {
        HashMap hashMap;
        Map<String, FastJsonResponse.Field<?, ?>> a = fastJsonResponse.mo18577a();
        String a2 = m18603a(bufferedReader);
        if (a2 == null) {
            m18606a(1);
            return false;
        }
        while (a2 != null) {
            FastJsonResponse.Field<?, ?> field = a.get(a2);
            if (field == null) {
                a2 = m18594b(bufferedReader);
            } else {
                this.f19683l.push(4);
                switch (field.f19653a) {
                    case 0:
                        if (!field.f19654b) {
                            fastJsonResponse.m18653a((FastJsonResponse.Field) field, m18588d(bufferedReader));
                            break;
                        } else {
                            fastJsonResponse.m18647a((FastJsonResponse.Field) field, (ArrayList<Integer>) m18600a(bufferedReader, f19670m));
                            break;
                        }
                    case 1:
                        if (!field.f19654b) {
                            fastJsonResponse.m18648a((FastJsonResponse.Field) field, m18584f(bufferedReader));
                            break;
                        } else {
                            fastJsonResponse.m18639b((FastJsonResponse.Field) field, (ArrayList<BigInteger>) m18600a(bufferedReader, f19676s));
                            break;
                        }
                    case 2:
                        if (!field.f19654b) {
                            fastJsonResponse.m18652a((FastJsonResponse.Field) field, m18586e(bufferedReader));
                            break;
                        } else {
                            fastJsonResponse.m18638c(field, m18600a(bufferedReader, f19671n));
                            break;
                        }
                    case 3:
                        if (!field.f19654b) {
                            fastJsonResponse.m18654a((FastJsonResponse.Field) field, m18582g(bufferedReader));
                            break;
                        } else {
                            fastJsonResponse.m18637d(field, m18600a(bufferedReader, f19672o));
                            break;
                        }
                    case 4:
                        if (!field.f19654b) {
                            fastJsonResponse.m18655a(field, m18581h(bufferedReader));
                            break;
                        } else {
                            fastJsonResponse.m18636e(field, m18600a(bufferedReader, f19673p));
                            break;
                        }
                    case 5:
                        if (!field.f19654b) {
                            fastJsonResponse.m18649a((FastJsonResponse.Field) field, m18580i(bufferedReader));
                            break;
                        } else {
                            fastJsonResponse.m18635f(field, m18600a(bufferedReader, f19677t));
                            break;
                        }
                    case 6:
                        if (!field.f19654b) {
                            fastJsonResponse.m18645a(field, m18599a(bufferedReader, false));
                            break;
                        } else {
                            fastJsonResponse.m18634g(field, m18600a(bufferedReader, f19674q));
                            break;
                        }
                    case 7:
                        if (!field.f19654b) {
                            fastJsonResponse.m18650a((FastJsonResponse.Field) field, m18590c(bufferedReader));
                            break;
                        } else {
                            fastJsonResponse.m18633h(field, m18600a(bufferedReader, f19675r));
                            break;
                        }
                    case 8:
                        fastJsonResponse.m18644a((FastJsonResponse.Field) field, C2953c.m18474a(m18597a(bufferedReader, this.f19680c, this.f19682e, f19669k)));
                        break;
                    case 9:
                        fastJsonResponse.m18644a((FastJsonResponse.Field) field, C2953c.m18472b(m18597a(bufferedReader, this.f19680c, this.f19682e, f19669k)));
                        break;
                    case 10:
                        char j = m18579j(bufferedReader);
                        if (j == 'n') {
                            m18593b(bufferedReader, f19664f);
                            hashMap = null;
                        } else if (j == '{') {
                            this.f19683l.push(1);
                            hashMap = new HashMap();
                            while (true) {
                                char j2 = m18579j(bufferedReader);
                                if (j2 == 0) {
                                    throw new ParseException("Unexpected EOF");
                                } else if (j2 == '\"') {
                                    String b = m18592b(bufferedReader, this.f19679b, this.f19681d, null);
                                    if (m18579j(bufferedReader) != ':') {
                                        String valueOf = String.valueOf(b);
                                        throw new ParseException(valueOf.length() != 0 ? "No map value found for key ".concat(valueOf) : new String("No map value found for key "));
                                    } else if (m18579j(bufferedReader) != '\"') {
                                        String valueOf2 = String.valueOf(b);
                                        throw new ParseException(valueOf2.length() != 0 ? "Expected String value for key ".concat(valueOf2) : new String("Expected String value for key "));
                                    } else {
                                        hashMap.put(b, m18592b(bufferedReader, this.f19679b, this.f19681d, null));
                                        char j3 = m18579j(bufferedReader);
                                        if (j3 != ',') {
                                            if (j3 == '}') {
                                                m18606a(1);
                                            } else {
                                                StringBuilder sb = new StringBuilder(48);
                                                sb.append("Unexpected character while parsing string map: ");
                                                sb.append(j3);
                                                throw new ParseException(sb.toString());
                                            }
                                        }
                                    }
                                } else if (j2 == '}') {
                                    m18606a(1);
                                }
                            }
                        } else {
                            throw new ParseException("Expected start of a map object");
                        }
                        fastJsonResponse.m18646a((FastJsonResponse.Field) field, (Map<String, String>) hashMap);
                        break;
                    case 11:
                        if (field.f19654b) {
                            char j4 = m18579j(bufferedReader);
                            if (j4 == 'n') {
                                m18593b(bufferedReader, f19664f);
                                fastJsonResponse.mo18548i(field, field.f19657e, null);
                                break;
                            } else {
                                this.f19683l.push(5);
                                if (j4 == '[') {
                                    fastJsonResponse.mo18548i(field, field.f19657e, m18602a(bufferedReader, field));
                                    break;
                                } else {
                                    throw new ParseException("Expected array start");
                                }
                            }
                        } else {
                            char j5 = m18579j(bufferedReader);
                            if (j5 == 'n') {
                                m18593b(bufferedReader, f19664f);
                                fastJsonResponse.mo18572a(field, field.f19657e, (String) null);
                                break;
                            } else {
                                this.f19683l.push(1);
                                if (j5 == '{') {
                                    try {
                                        FastJsonResponse d = field.m18619d();
                                        m18601a(bufferedReader, d);
                                        fastJsonResponse.mo18572a(field, field.f19657e, (String) d);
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
                        int i = field.f19653a;
                        StringBuilder sb2 = new StringBuilder(30);
                        sb2.append("Invalid field type ");
                        sb2.append(i);
                        throw new ParseException(sb2.toString());
                }
                m18606a(4);
                m18606a(2);
                char j6 = m18579j(bufferedReader);
                if (j6 == ',') {
                    a2 = m18603a(bufferedReader);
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
        m18606a(1);
        return true;
    }

    /* renamed from: a */
    private final String m18603a(BufferedReader bufferedReader) throws ParseException, IOException {
        this.f19683l.push(2);
        char j = m18579j(bufferedReader);
        if (j == '\"') {
            this.f19683l.push(3);
            String b = m18592b(bufferedReader, this.f19679b, this.f19681d, null);
            m18606a(3);
            if (m18579j(bufferedReader) == ':') {
                return b;
            }
            throw new ParseException("Expected key/value separator");
        } else if (j == ']') {
            m18606a(2);
            m18606a(1);
            m18606a(5);
            return null;
        } else if (j == '}') {
            m18606a(2);
            return null;
        } else {
            StringBuilder sb = new StringBuilder(19);
            sb.append("Unexpected token: ");
            sb.append(j);
            throw new ParseException(sb.toString());
        }
    }

    /* renamed from: b */
    private final String m18594b(BufferedReader bufferedReader) throws ParseException, IOException {
        bufferedReader.mark(1024);
        char j = m18579j(bufferedReader);
        if (j != '\"') {
            if (j != ',') {
                int i = 1;
                if (j == '[') {
                    this.f19683l.push(5);
                    bufferedReader.mark(32);
                    if (m18579j(bufferedReader) == ']') {
                        m18606a(5);
                    } else {
                        bufferedReader.reset();
                        boolean z = false;
                        boolean z2 = false;
                        while (i > 0) {
                            char j2 = m18579j(bufferedReader);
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
                        m18606a(5);
                    }
                } else if (j != '{') {
                    bufferedReader.reset();
                    m18598a(bufferedReader, this.f19680c);
                } else {
                    this.f19683l.push(1);
                    bufferedReader.mark(32);
                    char j3 = m18579j(bufferedReader);
                    if (j3 == '}') {
                        m18606a(1);
                    } else if (j3 == '\"') {
                        bufferedReader.reset();
                        m18603a(bufferedReader);
                        do {
                        } while (m18594b(bufferedReader) != null);
                        m18606a(1);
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
        } else if (bufferedReader.read(this.f19678a) != -1) {
            char c = this.f19678a[0];
            boolean z3 = false;
            do {
                if (c != '\"' || z3) {
                    z3 = c == '\\' ? !z3 : false;
                    if (bufferedReader.read(this.f19678a) != -1) {
                        c = this.f19678a[0];
                    } else {
                        throw new ParseException("Unexpected EOF while parsing string");
                    }
                }
            } while (!Character.isISOControl(c));
            throw new ParseException("Unexpected control character while reading string");
        } else {
            throw new ParseException("Unexpected EOF while parsing string");
        }
        char j4 = m18579j(bufferedReader);
        if (j4 == ',') {
            m18606a(2);
            return m18603a(bufferedReader);
        } else if (j4 == '}') {
            m18606a(2);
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
    public final String m18590c(BufferedReader bufferedReader) throws ParseException, IOException {
        return m18597a(bufferedReader, this.f19679b, this.f19681d, null);
    }

    /* renamed from: a */
    private final <O> ArrayList<O> m18600a(BufferedReader bufferedReader, AbstractC2918a<O> aVar) throws ParseException, IOException {
        char j = m18579j(bufferedReader);
        if (j == 'n') {
            m18593b(bufferedReader, f19664f);
            return null;
        } else if (j == '[') {
            this.f19683l.push(5);
            ArrayList<O> arrayList = new ArrayList<>();
            while (true) {
                bufferedReader.mark(1024);
                char j2 = m18579j(bufferedReader);
                if (j2 == 0) {
                    throw new ParseException("Unexpected EOF");
                } else if (j2 != ',') {
                    if (j2 != ']') {
                        bufferedReader.reset();
                        arrayList.add(aVar.mo18547a(this, bufferedReader));
                    } else {
                        m18606a(5);
                        return arrayList;
                    }
                }
            }
        } else {
            throw new ParseException("Expected start of array");
        }
    }

    /* renamed from: a */
    private final String m18597a(BufferedReader bufferedReader, char[] cArr, StringBuilder sb, char[] cArr2) throws ParseException, IOException {
        char j = m18579j(bufferedReader);
        if (j == '\"') {
            return m18592b(bufferedReader, cArr, sb, cArr2);
        }
        if (j == 'n') {
            m18593b(bufferedReader, f19664f);
            return null;
        }
        throw new ParseException("Expected string");
    }

    /* renamed from: b */
    private static String m18592b(BufferedReader bufferedReader, char[] cArr, StringBuilder sb, char[] cArr2) throws ParseException, IOException {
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
                            return C2968r.m18414a(sb.toString());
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
    public final int m18588d(BufferedReader bufferedReader) throws ParseException, IOException {
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        int a = m18598a(bufferedReader, this.f19680c);
        if (a == 0) {
            return 0;
        }
        char[] cArr = this.f19680c;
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
    public final long m18586e(BufferedReader bufferedReader) throws ParseException, IOException {
        boolean z;
        long j;
        long j2;
        int i;
        int a = m18598a(bufferedReader, this.f19680c);
        if (a == 0) {
            return 0L;
        }
        char[] cArr = this.f19680c;
        if (a > 0) {
            int i2 = 0;
            if (cArr[0] == '-') {
                j = Long.MIN_VALUE;
                i2 = 1;
                z = true;
            } else {
                j = C2061C.f13111b;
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
    public final BigInteger m18584f(BufferedReader bufferedReader) throws ParseException, IOException {
        int a = m18598a(bufferedReader, this.f19680c);
        if (a == 0) {
            return null;
        }
        return new BigInteger(new String(this.f19680c, 0, a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final boolean m18599a(BufferedReader bufferedReader, boolean z) throws ParseException, IOException {
        while (true) {
            char j = m18579j(bufferedReader);
            if (j != '\"') {
                if (j == 'f') {
                    m18593b(bufferedReader, z ? f19668j : f19667i);
                    return false;
                } else if (j == 'n') {
                    m18593b(bufferedReader, f19664f);
                    return false;
                } else if (j == 't') {
                    m18593b(bufferedReader, z ? f19666h : f19665g);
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
    public final float m18582g(BufferedReader bufferedReader) throws ParseException, IOException {
        int a = m18598a(bufferedReader, this.f19680c);
        if (a == 0) {
            return 0.0f;
        }
        return Float.parseFloat(new String(this.f19680c, 0, a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public final double m18581h(BufferedReader bufferedReader) throws ParseException, IOException {
        int a = m18598a(bufferedReader, this.f19680c);
        if (a == 0) {
            return 0.0d;
        }
        return Double.parseDouble(new String(this.f19680c, 0, a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public final BigDecimal m18580i(BufferedReader bufferedReader) throws ParseException, IOException {
        int a = m18598a(bufferedReader, this.f19680c);
        if (a == 0) {
            return null;
        }
        return new BigDecimal(new String(this.f19680c, 0, a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private final <T extends FastJsonResponse> ArrayList<T> m18602a(BufferedReader bufferedReader, FastJsonResponse.Field<?, ?> field) throws ParseException, IOException {
        ArrayList<T> arrayList = (ArrayList<T>) new ArrayList();
        char j = m18579j(bufferedReader);
        if (j == ']') {
            m18606a(5);
            return arrayList;
        } else if (j == 'n') {
            m18593b(bufferedReader, f19664f);
            m18606a(5);
            return null;
        } else if (j == '{') {
            this.f19683l.push(1);
            while (true) {
                try {
                    FastJsonResponse d = field.m18619d();
                    if (!m18601a(bufferedReader, d)) {
                        return arrayList;
                    }
                    arrayList.add(d);
                    char j2 = m18579j(bufferedReader);
                    if (j2 != ',') {
                        if (j2 == ']') {
                            m18606a(5);
                            return arrayList;
                        }
                        StringBuilder sb = new StringBuilder(19);
                        sb.append("Unexpected token: ");
                        sb.append(j2);
                        throw new ParseException(sb.toString());
                    } else if (m18579j(bufferedReader) == '{') {
                        this.f19683l.push(1);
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
    private final char m18579j(BufferedReader bufferedReader) throws ParseException, IOException {
        if (bufferedReader.read(this.f19678a) == -1) {
            return (char) 0;
        }
        while (Character.isWhitespace(this.f19678a[0])) {
            if (bufferedReader.read(this.f19678a) == -1) {
                return (char) 0;
            }
        }
        return this.f19678a[0];
    }

    /* renamed from: a */
    private final int m18598a(BufferedReader bufferedReader, char[] cArr) throws ParseException, IOException {
        int i;
        char j = m18579j(bufferedReader);
        if (j == 0) {
            throw new ParseException("Unexpected EOF");
        } else if (j == ',') {
            throw new ParseException("Missing value");
        } else if (j == 'n') {
            m18593b(bufferedReader, f19664f);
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
    private final void m18593b(BufferedReader bufferedReader, char[] cArr) throws ParseException, IOException {
        int i = 0;
        while (i < cArr.length) {
            int read = bufferedReader.read(this.f19679b, 0, cArr.length - i);
            if (read != -1) {
                for (int i2 = 0; i2 < read; i2++) {
                    if (cArr[i2 + i] != this.f19679b[i2]) {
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
    private final void m18606a(int i) throws ParseException {
        if (!this.f19683l.isEmpty()) {
            int intValue = this.f19683l.pop().intValue();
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
