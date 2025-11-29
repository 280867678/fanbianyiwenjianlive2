package com.fasterxml.jackson.core.p163b;

import com.amazonaws.services.p092s3.internal.Constants;
import com.fasterxml.jackson.core.AbstractC4795e;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.p168io.C4819f;
import com.fasterxml.jackson.core.p168io.JsonEOFException;
import com.fasterxml.jackson.core.util.C4832c;
import com.fasterxml.jackson.core.util.C4840j;
import com.google.android.exoplayer2.C6011c;
import com.tencent.bugly.Bugly;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: com.fasterxml.jackson.core.b.c */
/* loaded from: classes3.dex */
public abstract class AbstractC4774c extends JsonParser {

    /* renamed from: D */
    protected static final int f13985D = 9;

    /* renamed from: E */
    protected static final int f13986E = 10;

    /* renamed from: F */
    protected static final int f13987F = 13;

    /* renamed from: G */
    protected static final int f13988G = 32;

    /* renamed from: H */
    protected static final int f13989H = 91;

    /* renamed from: I */
    protected static final int f13990I = 93;

    /* renamed from: J */
    protected static final int f13991J = 123;

    /* renamed from: K */
    protected static final int f13992K = 125;

    /* renamed from: L */
    protected static final int f13993L = 34;

    /* renamed from: M */
    protected static final int f13994M = 39;

    /* renamed from: N */
    protected static final int f13995N = 92;

    /* renamed from: O */
    protected static final int f13996O = 47;

    /* renamed from: P */
    protected static final int f13997P = 42;

    /* renamed from: Q */
    protected static final int f13998Q = 58;

    /* renamed from: R */
    protected static final int f13999R = 44;

    /* renamed from: S */
    protected static final int f14000S = 35;

    /* renamed from: T */
    protected static final int f14001T = 48;

    /* renamed from: U */
    protected static final int f14002U = 57;

    /* renamed from: V */
    protected static final int f14003V = 45;

    /* renamed from: W */
    protected static final int f14004W = 43;

    /* renamed from: X */
    protected static final int f14005X = 46;

    /* renamed from: Y */
    protected static final int f14006Y = 101;

    /* renamed from: Z */
    protected static final int f14007Z = 69;

    /* renamed from: aa */
    protected static final char f14008aa = 0;

    /* renamed from: ad */
    protected static final int f14011ad = 0;

    /* renamed from: ae */
    protected static final int f14012ae = 1;

    /* renamed from: af */
    protected static final int f14013af = 2;

    /* renamed from: ag */
    protected static final int f14014ag = 4;

    /* renamed from: ah */
    protected static final int f14015ah = 8;

    /* renamed from: ai */
    protected static final int f14016ai = 16;

    /* renamed from: aj */
    protected static final int f14017aj = 32;

    /* renamed from: au */
    protected static final double f14028au = -9.223372036854776E18d;

    /* renamed from: av */
    protected static final double f14029av = 9.223372036854776E18d;

    /* renamed from: aw */
    protected static final double f14030aw = -2.147483648E9d;

    /* renamed from: ax */
    protected static final double f14031ax = 2.147483647E9d;

    /* renamed from: ay */
    protected static final int f14032ay = 256;

    /* renamed from: aA */
    protected JsonToken f14033aA;

    /* renamed from: az */
    protected JsonToken f14034az;

    /* renamed from: ab */
    protected static final byte[] f14009ab = new byte[0];

    /* renamed from: ac */
    protected static final int[] f14010ac = new int[0];

    /* renamed from: as */
    protected static final long f14026as = -2147483648L;

    /* renamed from: ak */
    protected static final BigInteger f14018ak = BigInteger.valueOf(f14026as);

    /* renamed from: at */
    protected static final long f14027at = 2147483647L;

    /* renamed from: al */
    protected static final BigInteger f14019al = BigInteger.valueOf(f14027at);

    /* renamed from: am */
    protected static final BigInteger f14020am = BigInteger.valueOf(Long.MIN_VALUE);

    /* renamed from: an */
    protected static final BigInteger f14021an = BigInteger.valueOf(Long.MAX_VALUE);

    /* renamed from: ao */
    protected static final BigDecimal f14022ao = new BigDecimal(f14020am);

    /* renamed from: ap */
    protected static final BigDecimal f14023ap = new BigDecimal(f14021an);

    /* renamed from: aq */
    protected static final BigDecimal f14024aq = new BigDecimal(f14018ak);

    /* renamed from: ar */
    protected static final BigDecimal f14025ar = new BigDecimal(f14019al);

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: E */
    public abstract String mo52585E() throws IOException;

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: G */
    public abstract String mo52584G() throws IOException;

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: H */
    public abstract char[] mo52583H() throws IOException;

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: I */
    public abstract int mo52582I() throws IOException;

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: J */
    public abstract int mo52581J() throws IOException;

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: K */
    public abstract boolean mo52580K();

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public abstract byte[] mo52569a(Base64Variant base64Variant) throws IOException;

    /* renamed from: aq */
    protected abstract void mo52557aq() throws JsonParseException;

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: b */
    public abstract void mo52555b(String str);

    @Override // com.fasterxml.jackson.core.JsonParser, java.io.Closeable, java.lang.AutoCloseable
    public abstract void close() throws IOException;

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: h */
    public abstract boolean mo52552h();

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: i */
    public abstract AbstractC4795e mo52551i();

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: n */
    public abstract JsonToken mo52548n() throws IOException;

    protected AbstractC4774c() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4774c(int i) {
        super(i);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: u */
    public JsonToken mo53942u() {
        return this.f14034az;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: v */
    public int mo53941v() {
        JsonToken jsonToken = this.f14034az;
        if (jsonToken == null) {
            return 0;
        }
        return jsonToken.m54793id();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: w */
    public JsonToken mo53940w() {
        return this.f14034az;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: x */
    public int mo53939x() {
        JsonToken jsonToken = this.f14034az;
        if (jsonToken == null) {
            return 0;
        }
        return jsonToken.m54793id();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: y */
    public boolean mo53938y() {
        return this.f14034az != null;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: c */
    public boolean mo53952c(int i) {
        JsonToken jsonToken = this.f14034az;
        return jsonToken == null ? i == 0 : jsonToken.m54793id() == i;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public boolean mo53965a(JsonToken jsonToken) {
        return this.f14034az == jsonToken;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: z */
    public boolean mo53937z() {
        return this.f14034az == JsonToken.START_ARRAY;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: A */
    public boolean mo53977A() {
        return this.f14034az == JsonToken.START_OBJECT;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: o */
    public JsonToken mo53945o() throws IOException {
        JsonToken n = mo52548n();
        return n == JsonToken.FIELD_NAME ? mo52548n() : n;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: s */
    public JsonParser mo53025s() throws IOException {
        if (this.f14034az != JsonToken.START_OBJECT && this.f14034az != JsonToken.START_ARRAY) {
            return this;
        }
        int i = 1;
        while (true) {
            JsonToken n = mo52548n();
            if (n == null) {
                mo52557aq();
                return this;
            } else if (n.isStructStart()) {
                i++;
            } else if (n.isStructEnd()) {
                i--;
                if (i == 0) {
                    return this;
                }
            } else if (n == JsonToken.NOT_AVAILABLE) {
                m54749a("Not enough content available for `skipChildren()`: non-blocking parser? (%s)", getClass().getName());
            }
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: C */
    public void mo53976C() {
        JsonToken jsonToken = this.f14034az;
        if (jsonToken != null) {
            this.f14033aA = jsonToken;
            this.f14034az = null;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: D */
    public JsonToken mo53975D() {
        return this.f14033aA;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public boolean mo53962a(boolean z) throws IOException {
        JsonToken jsonToken = this.f14034az;
        if (jsonToken != null) {
            switch (jsonToken.m54793id()) {
                case 6:
                    String trim = mo52584G().trim();
                    if ("true".equals(trim)) {
                        return true;
                    }
                    if (Bugly.SDK_IS_DEV.equals(trim) || m54735e(trim)) {
                        return false;
                    }
                    break;
                case 7:
                    return mo52577P() != 0;
                case 9:
                    return true;
                case 10:
                case 11:
                    return false;
                case 12:
                    Object W = mo52571W();
                    if (W instanceof Boolean) {
                        return ((Boolean) W).booleanValue();
                    }
                    break;
            }
        }
        return z;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: Y */
    public int mo53971Y() throws IOException {
        JsonToken jsonToken = this.f14034az;
        if (jsonToken == JsonToken.VALUE_NUMBER_INT || jsonToken == JsonToken.VALUE_NUMBER_FLOAT) {
            return mo52577P();
        }
        return mo53948d(0);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: d */
    public int mo53948d(int i) throws IOException {
        JsonToken jsonToken = this.f14034az;
        if (jsonToken == JsonToken.VALUE_NUMBER_INT || jsonToken == JsonToken.VALUE_NUMBER_FLOAT) {
            return mo52577P();
        }
        if (jsonToken == null) {
            return i;
        }
        int id = jsonToken.m54793id();
        if (id != 6) {
            switch (id) {
                case 9:
                    return 1;
                case 10:
                case 11:
                    return 0;
                case 12:
                    Object W = mo52571W();
                    return W instanceof Number ? ((Number) W).intValue() : i;
                default:
                    return i;
            }
        } else {
            String G = mo52584G();
            if (m54735e(G)) {
                return 0;
            }
            return C4819f.m54080a(G, i);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: Z */
    public long mo53970Z() throws IOException {
        JsonToken jsonToken = this.f14034az;
        if (jsonToken == JsonToken.VALUE_NUMBER_INT || jsonToken == JsonToken.VALUE_NUMBER_FLOAT) {
            return mo52576Q();
        }
        return mo53957b(0L);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: b */
    public long mo53957b(long j) throws IOException {
        JsonToken jsonToken = this.f14034az;
        if (jsonToken == JsonToken.VALUE_NUMBER_INT || jsonToken == JsonToken.VALUE_NUMBER_FLOAT) {
            return mo52576Q();
        }
        if (jsonToken == null) {
            return j;
        }
        int id = jsonToken.m54793id();
        if (id != 6) {
            switch (id) {
                case 9:
                    return 1L;
                case 10:
                case 11:
                    return 0L;
                case 12:
                    Object W = mo52571W();
                    return W instanceof Number ? ((Number) W).longValue() : j;
                default:
                    return j;
            }
        } else {
            String G = mo52584G();
            if (m54735e(G)) {
                return 0L;
            }
            return C4819f.m54079a(G, j);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public double mo53969a(double d) throws IOException {
        JsonToken jsonToken = this.f14034az;
        if (jsonToken == null) {
            return d;
        }
        switch (jsonToken.m54793id()) {
            case 6:
                String G = mo52584G();
                if (m54735e(G)) {
                    return 0.0d;
                }
                return C4819f.m54081a(G, d);
            case 7:
            case 8:
                return mo52573T();
            case 9:
                return 1.0d;
            case 10:
            case 11:
                return 0.0d;
            case 12:
                Object W = mo52571W();
                return W instanceof Number ? ((Number) W).doubleValue() : d;
            default:
                return d;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: ac */
    public String mo53959ac() throws IOException {
        if (this.f14034az == JsonToken.VALUE_STRING) {
            return mo52584G();
        }
        if (this.f14034az == JsonToken.FIELD_NAME) {
            return mo52585E();
        }
        return mo53950c((String) null);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: c */
    public String mo53950c(String str) throws IOException {
        if (this.f14034az == JsonToken.VALUE_STRING) {
            return mo52584G();
        }
        if (this.f14034az == JsonToken.FIELD_NAME) {
            return mo52585E();
        }
        JsonToken jsonToken = this.f14034az;
        return (jsonToken == null || jsonToken == JsonToken.VALUE_NULL || !this.f14034az.isScalarValue()) ? str : mo52584G();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m54750a(String str, C4832c cVar, Base64Variant base64Variant) throws IOException {
        try {
            base64Variant.decode(str, cVar);
        } catch (IllegalArgumentException e) {
            m54727j(e.getMessage());
        }
    }

    /* renamed from: e */
    protected boolean m54735e(String str) {
        return Constants.f8361n.equals(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m54740b(int i, String str) throws JsonParseException {
        String format = String.format("Unexpected character (%s) in numeric value", m54730h(i));
        if (str != null) {
            format = format + ": " + str;
        }
        m54727j(format);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public void m54733f(String str) throws JsonParseException {
        m54727j("Invalid numeric value: " + str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: aE */
    public void m54745aE() throws IOException {
        m54727j(String.format("Numeric value (%s) out of range of int (%d - %s)", m54731g(mo52584G()), Integer.MIN_VALUE, Integer.MAX_VALUE));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: aF */
    public void m54744aF() throws IOException {
        m54727j(String.format("Numeric value (%s) out of range of long (%d - %s)", m54731g(mo52584G()), Long.MIN_VALUE, Long.MAX_VALUE));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public String m54731g(String str) {
        int length = str.length();
        if (length < 1000) {
            return str;
        }
        if (str.startsWith(C16737c.f52603s)) {
            length--;
        }
        return String.format("[Integer with %d digits]", Integer.valueOf(length));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public String m54729h(String str) {
        int length = str.length();
        if (length < 1000) {
            return str;
        }
        if (str.startsWith(C16737c.f52603s)) {
            length--;
        }
        return String.format("[number with %d characters]", Integer.valueOf(length));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void m54737c(int i, String str) throws JsonParseException {
        if (i < 0) {
            m54743aG();
        }
        String format = String.format("Unexpected character (%s)", m54730h(i));
        if (str != null) {
            format = format + ": " + str;
        }
        m54727j(format);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: aG */
    public void m54743aG() throws JsonParseException {
        m54751a(" in " + this.f14034az, this.f14034az);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m54739b(JsonToken jsonToken) throws JsonParseException {
        String str;
        if (jsonToken == JsonToken.VALUE_STRING) {
            str = " in a String value";
        } else {
            str = (jsonToken == JsonToken.VALUE_NUMBER_INT || jsonToken == JsonToken.VALUE_NUMBER_FLOAT) ? " in a Number value" : " in a value";
        }
        m54751a(str, jsonToken);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m54751a(String str, JsonToken jsonToken) throws JsonParseException {
        throw new JsonEOFException(this, jsonToken, "Unexpected end-of-input" + str);
    }

    @Deprecated
    /* renamed from: aH */
    protected void m54742aH() throws JsonParseException {
        m54728i(" in a value");
    }

    @Deprecated
    /* renamed from: i */
    protected void m54728i(String str) throws JsonParseException {
        throw new JsonEOFException(this, null, "Unexpected end-of-input" + str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public void m54734f(int i) throws JsonParseException {
        m54737c(i, "Expected space separating root-level values");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public void m54732g(int i) throws JsonParseException {
        m54727j("Illegal character (" + m54730h((char) i) + "): only regular white space (\\r, \\n, \\t) is allowed between tokens");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void m54736d(int i, String str) throws JsonParseException {
        if (!mo53951c(JsonParser.Feature.ALLOW_UNQUOTED_CONTROL_CHARS) || i > 32) {
            m54727j("Illegal unquoted character (" + m54730h((char) i) + "): has to be escaped using backslash to be included in " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public char m54752a(char c) throws JsonProcessingException {
        if (mo53951c(JsonParser.Feature.ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER)) {
            return c;
        }
        if (c == '\'' && mo53951c(JsonParser.Feature.ALLOW_SINGLE_QUOTES)) {
            return c;
        }
        m54727j("Unrecognized character escape " + m54730h(c));
        return c;
    }

    /* renamed from: h */
    protected static final String m54730h(int i) {
        char c = (char) i;
        if (Character.isISOControl(c)) {
            return "(CTRL-CHAR, code " + i + ")";
        } else if (i > 255) {
            return "'" + c + "' (code " + i + " / 0x" + Integer.toHexString(i) + ")";
        } else {
            return "'" + c + "' (code " + i + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public final void m54727j(String str) throws JsonParseException {
        throw m54795d(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m54749a(String str, Object obj) throws JsonParseException {
        throw m54795d(String.format(str, obj));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m54748a(String str, Object obj, Object obj2) throws JsonParseException {
        throw m54795d(String.format(str, obj, obj2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m54747a(String str, Throwable th) throws JsonParseException {
        throw m54738b(str, th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: aI */
    public final void m54741aI() {
        C4840j.m53883b();
    }

    /* renamed from: b */
    protected final JsonParseException m54738b(String str, Throwable th) {
        return new JsonParseException(this, str, th);
    }

    /* renamed from: k */
    protected static byte[] m54726k(String str) {
        byte[] bArr = new byte[str.length()];
        int length = str.length();
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) str.charAt(i);
        }
        return bArr;
    }

    /* renamed from: a */
    protected static String m54746a(byte[] bArr) {
        try {
            return new String(bArr, C6011c.f17781i);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
