package com.google.android.gms.common.server.response;

import android.util.Log;
import com.google.android.exoplayer2.C;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.util.r;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Map;
import java.util.Stack;
import kotlin.text.Typography;

@ShowFirstParty
@KeepForSdk
/* loaded from: classes.dex */
public class FastParser<T extends FastJsonResponse> {
    private static final char[] g = {'u', 'l', 'l'};
    private static final char[] h = {'r', 'u', 'e'};
    private static final char[] i = {'r', 'u', 'e', Typography.quote};
    private static final char[] j = {'a', 'l', 's', 'e'};
    private static final char[] k = {'a', 'l', 's', 'e', Typography.quote};
    private static final char[] l = {'\n'};
    private static final a<Integer> m = new com.google.android.gms.common.server.response.a();
    private static final a<Long> n = new b();
    private static final a<Float> o = new c();
    private static final a<Double> p = new d();
    private static final a<Boolean> q = new e();
    private static final a<String> r = new f();
    private static final a<BigInteger> s = new g();
    private static final a<BigDecimal> t = new h();

    /* renamed from: a  reason: collision with root package name */
    private final char[] f6064a = new char[1];

    /* renamed from: b  reason: collision with root package name */
    private final char[] f6065b = new char[32];

    /* renamed from: c  reason: collision with root package name */
    private final char[] f6066c = new char[1024];

    /* renamed from: d  reason: collision with root package name */
    private final StringBuilder f6067d = new StringBuilder(32);
    private final StringBuilder e = new StringBuilder(1024);
    private final Stack<Integer> f = new Stack<>();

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

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface a<O> {
        O a(FastParser fastParser, BufferedReader bufferedReader) throws ParseException, IOException;
    }

    private final String b(BufferedReader bufferedReader) throws ParseException, IOException {
        bufferedReader.mark(1024);
        char j2 = j(bufferedReader);
        if (j2 != '\"') {
            if (j2 != ',') {
                int i2 = 1;
                if (j2 == '[') {
                    this.f.push(5);
                    bufferedReader.mark(32);
                    if (j(bufferedReader) == ']') {
                        a(5);
                    } else {
                        bufferedReader.reset();
                        boolean z = false;
                        boolean z2 = false;
                        while (i2 > 0) {
                            char j3 = j(bufferedReader);
                            if (j3 == 0) {
                                throw new ParseException("Unexpected EOF while parsing array");
                            } else if (!Character.isISOControl(j3)) {
                                if (j3 == '\"' && !z) {
                                    z2 = !z2;
                                }
                                if (j3 == '[' && !z2) {
                                    i2++;
                                }
                                if (j3 == ']' && !z2) {
                                    i2--;
                                }
                                z = (j3 != '\\' || !z2) ? false : !z;
                            } else {
                                throw new ParseException("Unexpected control character while reading array");
                            }
                        }
                        a(5);
                    }
                } else if (j2 != '{') {
                    bufferedReader.reset();
                    a(bufferedReader, this.f6066c);
                } else {
                    this.f.push(1);
                    bufferedReader.mark(32);
                    char j4 = j(bufferedReader);
                    if (j4 == '}') {
                        a(1);
                    } else if (j4 == '\"') {
                        bufferedReader.reset();
                        a(bufferedReader);
                        do {
                        } while (b(bufferedReader) != null);
                        a(1);
                    } else {
                        StringBuilder sb = new StringBuilder(18);
                        sb.append("Unexpected token ");
                        sb.append(j4);
                        throw new ParseException(sb.toString());
                    }
                }
            } else {
                throw new ParseException("Missing value");
            }
        } else if (bufferedReader.read(this.f6064a) != -1) {
            char c2 = this.f6064a[0];
            boolean z3 = false;
            do {
                if (c2 != '\"' || z3) {
                    z3 = c2 == '\\' ? !z3 : false;
                    if (bufferedReader.read(this.f6064a) != -1) {
                        c2 = this.f6064a[0];
                    } else {
                        throw new ParseException("Unexpected EOF while parsing string");
                    }
                }
            } while (!Character.isISOControl(c2));
            throw new ParseException("Unexpected control character while reading string");
        } else {
            throw new ParseException("Unexpected EOF while parsing string");
        }
        char j5 = j(bufferedReader);
        if (j5 == ',') {
            a(2);
            return a(bufferedReader);
        } else if (j5 == '}') {
            a(2);
            return null;
        } else {
            StringBuilder sb2 = new StringBuilder(18);
            sb2.append("Unexpected token ");
            sb2.append(j5);
            throw new ParseException(sb2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String c(BufferedReader bufferedReader) throws ParseException, IOException {
        return a(bufferedReader, this.f6065b, this.f6067d, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int d(BufferedReader bufferedReader) throws ParseException, IOException {
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        int a2 = a(bufferedReader, this.f6066c);
        if (a2 == 0) {
            return 0;
        }
        char[] cArr = this.f6066c;
        if (a2 > 0) {
            if (cArr[0] == '-') {
                i3 = 1;
                z = true;
                i2 = Integer.MIN_VALUE;
            } else {
                i3 = 0;
                z = false;
                i2 = -2147483647;
            }
            if (i3 < a2) {
                i5 = i3 + 1;
                int digit = Character.digit(cArr[i3], 10);
                if (digit >= 0) {
                    i4 = -digit;
                } else {
                    throw new ParseException("Unexpected non-digit character");
                }
            } else {
                i5 = i3;
                i4 = 0;
            }
            while (i5 < a2) {
                i5++;
                int digit2 = Character.digit(cArr[i5], 10);
                if (digit2 < 0) {
                    throw new ParseException("Unexpected non-digit character");
                } else if (i4 >= -214748364) {
                    int i6 = i4 * 10;
                    if (i6 >= i2 + digit2) {
                        i4 = i6 - digit2;
                    } else {
                        throw new ParseException("Number too large");
                    }
                } else {
                    throw new ParseException("Number too large");
                }
            }
            if (!z) {
                return -i4;
            }
            if (i5 > 1) {
                return i4;
            }
            throw new ParseException("No digits to parse");
        }
        throw new ParseException("No number to parse");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long e(BufferedReader bufferedReader) throws ParseException, IOException {
        boolean z;
        long j2;
        long j3;
        int i2;
        int a2 = a(bufferedReader, this.f6066c);
        if (a2 == 0) {
            return 0L;
        }
        char[] cArr = this.f6066c;
        if (a2 > 0) {
            int i3 = 0;
            if (cArr[0] == '-') {
                j2 = Long.MIN_VALUE;
                i3 = 1;
                z = true;
            } else {
                j2 = C.f4435b;
                z = false;
            }
            if (i3 < a2) {
                i2 = i3 + 1;
                int digit = Character.digit(cArr[i3], 10);
                if (digit >= 0) {
                    j3 = -digit;
                } else {
                    throw new ParseException("Unexpected non-digit character");
                }
            } else {
                j3 = 0;
                i2 = i3;
            }
            while (i2 < a2) {
                i2++;
                int digit2 = Character.digit(cArr[i2], 10);
                if (digit2 < 0) {
                    throw new ParseException("Unexpected non-digit character");
                } else if (j3 >= -922337203685477580L) {
                    long j4 = j3 * 10;
                    long j5 = digit2;
                    if (j4 >= j2 + j5) {
                        j3 = j4 - j5;
                    } else {
                        throw new ParseException("Number too large");
                    }
                } else {
                    throw new ParseException("Number too large");
                }
            }
            if (!z) {
                return -j3;
            }
            if (i2 > 1) {
                return j3;
            }
            throw new ParseException("No digits to parse");
        }
        throw new ParseException("No number to parse");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BigInteger f(BufferedReader bufferedReader) throws ParseException, IOException {
        int a2 = a(bufferedReader, this.f6066c);
        if (a2 == 0) {
            return null;
        }
        return new BigInteger(new String(this.f6066c, 0, a2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float g(BufferedReader bufferedReader) throws ParseException, IOException {
        int a2 = a(bufferedReader, this.f6066c);
        if (a2 == 0) {
            return 0.0f;
        }
        return Float.parseFloat(new String(this.f6066c, 0, a2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final double h(BufferedReader bufferedReader) throws ParseException, IOException {
        int a2 = a(bufferedReader, this.f6066c);
        if (a2 == 0) {
            return 0.0d;
        }
        return Double.parseDouble(new String(this.f6066c, 0, a2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BigDecimal i(BufferedReader bufferedReader) throws ParseException, IOException {
        int a2 = a(bufferedReader, this.f6066c);
        if (a2 == 0) {
            return null;
        }
        return new BigDecimal(new String(this.f6066c, 0, a2));
    }

    private final char j(BufferedReader bufferedReader) throws ParseException, IOException {
        if (bufferedReader.read(this.f6064a) == -1) {
            return (char) 0;
        }
        while (Character.isWhitespace(this.f6064a[0])) {
            if (bufferedReader.read(this.f6064a) == -1) {
                return (char) 0;
            }
        }
        return this.f6064a[0];
    }

    @KeepForSdk
    public void a(InputStream inputStream, T t2) throws ParseException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream), 1024);
        try {
            try {
                this.f.push(0);
                char j2 = j(bufferedReader);
                if (j2 != 0) {
                    if (j2 == '[') {
                        this.f.push(5);
                        Map<String, FastJsonResponse.Field<?, ?>> a2 = t2.a();
                        if (a2.size() == 1) {
                            FastJsonResponse.Field<?, ?> value = a2.entrySet().iterator().next().getValue();
                            t2.a(value, value.t0, a(bufferedReader, value));
                        } else {
                            throw new ParseException("Object array response class must have a single Field");
                        }
                    } else if (j2 == '{') {
                        this.f.push(1);
                        a(bufferedReader, t2);
                    } else {
                        StringBuilder sb = new StringBuilder(19);
                        sb.append("Unexpected token: ");
                        sb.append(j2);
                        throw new ParseException(sb.toString());
                    }
                    a(0);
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
    /* JADX WARN: Removed duplicated region for block: B:135:0x0299 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x027b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean a(java.io.BufferedReader r17, com.google.android.gms.common.server.response.FastJsonResponse r18) throws com.google.android.gms.common.server.response.FastParser.ParseException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 704
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.server.response.FastParser.a(java.io.BufferedReader, com.google.android.gms.common.server.response.FastJsonResponse):boolean");
    }

    private static String b(BufferedReader bufferedReader, char[] cArr, StringBuilder sb, char[] cArr2) throws ParseException, IOException {
        boolean z;
        sb.setLength(0);
        bufferedReader.mark(cArr.length);
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            int read = bufferedReader.read(cArr);
            if (read != -1) {
                for (int i2 = 0; i2 < read; i2++) {
                    char c2 = cArr[i2];
                    if (Character.isISOControl(c2)) {
                        if (cArr2 != null) {
                            for (char c3 : cArr2) {
                                if (c3 == c2) {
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
                    if (c2 != '\"' || z2) {
                        if (c2 == '\\') {
                            z2 = !z2;
                            z3 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        sb.append(cArr, 0, i2);
                        bufferedReader.reset();
                        bufferedReader.skip(i2 + 1);
                        if (z3) {
                            return r.b(sb.toString());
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

    private final void b(BufferedReader bufferedReader, char[] cArr) throws ParseException, IOException {
        int i2 = 0;
        while (i2 < cArr.length) {
            int read = bufferedReader.read(this.f6065b, 0, cArr.length - i2);
            if (read != -1) {
                for (int i3 = 0; i3 < read; i3++) {
                    if (cArr[i3 + i2] != this.f6065b[i3]) {
                        throw new ParseException("Unexpected character");
                    }
                }
                i2 += read;
            } else {
                throw new ParseException("Unexpected EOF");
            }
        }
    }

    private final String a(BufferedReader bufferedReader) throws ParseException, IOException {
        this.f.push(2);
        char j2 = j(bufferedReader);
        if (j2 == '\"') {
            this.f.push(3);
            String b2 = b(bufferedReader, this.f6065b, this.f6067d, null);
            a(3);
            if (j(bufferedReader) == ':') {
                return b2;
            }
            throw new ParseException("Expected key/value separator");
        } else if (j2 == ']') {
            a(2);
            a(1);
            a(5);
            return null;
        } else if (j2 == '}') {
            a(2);
            return null;
        } else {
            StringBuilder sb = new StringBuilder(19);
            sb.append("Unexpected token: ");
            sb.append(j2);
            throw new ParseException(sb.toString());
        }
    }

    private final <O> ArrayList<O> a(BufferedReader bufferedReader, a<O> aVar) throws ParseException, IOException {
        char j2 = j(bufferedReader);
        if (j2 == 'n') {
            b(bufferedReader, g);
            return null;
        } else if (j2 == '[') {
            this.f.push(5);
            ArrayList<O> arrayList = new ArrayList<>();
            while (true) {
                bufferedReader.mark(1024);
                char j3 = j(bufferedReader);
                if (j3 == 0) {
                    throw new ParseException("Unexpected EOF");
                } else if (j3 != ',') {
                    if (j3 != ']') {
                        bufferedReader.reset();
                        arrayList.add(aVar.a(this, bufferedReader));
                    } else {
                        a(5);
                        return arrayList;
                    }
                }
            }
        } else {
            throw new ParseException("Expected start of array");
        }
    }

    private final String a(BufferedReader bufferedReader, char[] cArr, StringBuilder sb, char[] cArr2) throws ParseException, IOException {
        char j2 = j(bufferedReader);
        if (j2 == '\"') {
            return b(bufferedReader, cArr, sb, cArr2);
        }
        if (j2 == 'n') {
            b(bufferedReader, g);
            return null;
        }
        throw new ParseException("Expected string");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(BufferedReader bufferedReader, boolean z) throws ParseException, IOException {
        while (true) {
            char j2 = j(bufferedReader);
            if (j2 != '\"') {
                if (j2 == 'f') {
                    b(bufferedReader, z ? k : j);
                    return false;
                } else if (j2 == 'n') {
                    b(bufferedReader, g);
                    return false;
                } else if (j2 == 't') {
                    b(bufferedReader, z ? i : h);
                    return true;
                } else {
                    StringBuilder sb = new StringBuilder(19);
                    sb.append("Unexpected token: ");
                    sb.append(j2);
                    throw new ParseException(sb.toString());
                }
            } else if (!z) {
                z = true;
            } else {
                throw new ParseException("No boolean value found in string");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T extends FastJsonResponse> ArrayList<T> a(BufferedReader bufferedReader, FastJsonResponse.Field<?, ?> field) throws ParseException, IOException {
        ArrayList<T> arrayList = (ArrayList<T>) new ArrayList();
        char j2 = j(bufferedReader);
        if (j2 == ']') {
            a(5);
            return arrayList;
        } else if (j2 == 'n') {
            b(bufferedReader, g);
            a(5);
            return null;
        } else if (j2 == '{') {
            this.f.push(1);
            while (true) {
                try {
                    FastJsonResponse a0 = field.a0();
                    if (!a(bufferedReader, a0)) {
                        return arrayList;
                    }
                    arrayList.add(a0);
                    char j3 = j(bufferedReader);
                    if (j3 != ',') {
                        if (j3 == ']') {
                            a(5);
                            return arrayList;
                        }
                        StringBuilder sb = new StringBuilder(19);
                        sb.append("Unexpected token: ");
                        sb.append(j3);
                        throw new ParseException(sb.toString());
                    } else if (j(bufferedReader) == '{') {
                        this.f.push(1);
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
            sb2.append(j2);
            throw new ParseException(sb2.toString());
        }
    }

    private final int a(BufferedReader bufferedReader, char[] cArr) throws ParseException, IOException {
        int i2;
        char j2 = j(bufferedReader);
        if (j2 == 0) {
            throw new ParseException("Unexpected EOF");
        } else if (j2 == ',') {
            throw new ParseException("Missing value");
        } else if (j2 == 'n') {
            b(bufferedReader, g);
            return 0;
        } else {
            bufferedReader.mark(1024);
            if (j2 == '\"') {
                i2 = 0;
                boolean z = false;
                while (i2 < cArr.length && bufferedReader.read(cArr, i2, 1) != -1) {
                    char c2 = cArr[i2];
                    if (Character.isISOControl(c2)) {
                        throw new ParseException("Unexpected control character while reading string");
                    } else if (c2 != '\"' || z) {
                        z = c2 == '\\' ? !z : false;
                        i2++;
                    } else {
                        bufferedReader.reset();
                        bufferedReader.skip(i2 + 1);
                        return i2;
                    }
                }
            } else {
                cArr[0] = j2;
                i2 = 1;
                while (i2 < cArr.length && bufferedReader.read(cArr, i2, 1) != -1) {
                    if (cArr[i2] == '}' || cArr[i2] == ',' || Character.isWhitespace(cArr[i2]) || cArr[i2] == ']') {
                        bufferedReader.reset();
                        bufferedReader.skip(i2 - 1);
                        cArr[i2] = 0;
                        return i2;
                    }
                    i2++;
                }
            }
            if (i2 == cArr.length) {
                throw new ParseException("Absurdly long value");
            }
            throw new ParseException("Unexpected EOF");
        }
    }

    private final void a(int i2) throws ParseException {
        if (!this.f.isEmpty()) {
            int intValue = this.f.pop().intValue();
            if (intValue != i2) {
                StringBuilder sb = new StringBuilder(46);
                sb.append("Expected state ");
                sb.append(i2);
                sb.append(" but had ");
                sb.append(intValue);
                throw new ParseException(sb.toString());
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder(46);
        sb2.append("Expected state ");
        sb2.append(i2);
        sb2.append(" but had empty stack");
        throw new ParseException(sb2.toString());
    }
}
