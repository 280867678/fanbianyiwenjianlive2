package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.p162a.AbstractC4770c;
import com.fasterxml.jackson.core.type.AbstractC4828b;
import com.fasterxml.jackson.core.util.RequestPayload;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;

/* loaded from: classes3.dex */
public abstract class JsonParser implements AbstractC4826l, Closeable {

    /* renamed from: c */
    private static final int f13922c = -128;

    /* renamed from: d */
    private static final int f13923d = 255;

    /* renamed from: e */
    private static final int f13924e = -32768;

    /* renamed from: f */
    private static final int f13925f = 32767;

    /* renamed from: a */
    protected int f13926a;

    /* renamed from: b */
    protected transient RequestPayload f13927b;

    /* loaded from: classes3.dex */
    public enum NumberType {
        INT,
        LONG,
        BIG_INTEGER,
        FLOAT,
        DOUBLE,
        BIG_DECIMAL
    }

    /* renamed from: B */
    public boolean mo52586B() throws IOException {
        return false;
    }

    /* renamed from: C */
    public abstract void mo53976C();

    /* renamed from: D */
    public abstract JsonToken mo53975D();

    /* renamed from: E */
    public abstract String mo52585E() throws IOException;

    /* renamed from: G */
    public abstract String mo52584G() throws IOException;

    /* renamed from: H */
    public abstract char[] mo52583H() throws IOException;

    /* renamed from: I */
    public abstract int mo52582I() throws IOException;

    /* renamed from: J */
    public abstract int mo52581J() throws IOException;

    /* renamed from: K */
    public abstract boolean mo52580K();

    /* renamed from: L */
    public abstract Number mo52579L() throws IOException;

    /* renamed from: M */
    public abstract NumberType mo52578M() throws IOException;

    /* renamed from: P */
    public abstract int mo52577P() throws IOException;

    /* renamed from: Q */
    public abstract long mo52576Q() throws IOException;

    /* renamed from: R */
    public abstract BigInteger mo52575R() throws IOException;

    /* renamed from: S */
    public abstract float mo52574S() throws IOException;

    /* renamed from: T */
    public abstract double mo52573T() throws IOException;

    /* renamed from: U */
    public abstract BigDecimal mo52572U() throws IOException;

    /* renamed from: W */
    public Object mo52571W() throws IOException {
        return null;
    }

    /* renamed from: a */
    public double mo53969a(double d) throws IOException {
        return d;
    }

    /* renamed from: a */
    public int mo54357a(OutputStream outputStream) throws IOException {
        return -1;
    }

    /* renamed from: a */
    public int mo54508a(Writer writer) throws IOException {
        return -1;
    }

    /* renamed from: a */
    public abstract AbstractC4811g mo52570a();

    /* renamed from: a */
    public abstract void mo52566a(AbstractC4811g gVar);

    /* renamed from: a */
    public abstract boolean mo53965a(JsonToken jsonToken);

    /* renamed from: a */
    public boolean mo53962a(boolean z) throws IOException {
        return z;
    }

    /* renamed from: a */
    public abstract byte[] mo52569a(Base64Variant base64Variant) throws IOException;

    /* renamed from: ad */
    public boolean mo52564ad() {
        return false;
    }

    /* renamed from: ae */
    public boolean mo52563ae() {
        return false;
    }

    /* renamed from: af */
    public Object mo52562af() throws IOException {
        return null;
    }

    /* renamed from: ag */
    public Object mo52561ag() throws IOException {
        return null;
    }

    /* renamed from: b */
    public long mo53957b(long j) throws IOException {
        return j;
    }

    /* renamed from: b */
    public abstract void mo52555b(String str);

    /* renamed from: b */
    public boolean mo53955b(AbstractC4775c cVar) {
        return false;
    }

    /* renamed from: c */
    public abstract String mo53950c(String str) throws IOException;

    /* renamed from: c */
    public abstract boolean mo53952c(int i);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close() throws IOException;

    /* renamed from: d */
    public int mo53948d(int i) throws IOException {
        return i;
    }

    /* renamed from: d */
    public AbstractC4775c mo53949d() {
        return null;
    }

    /* renamed from: e */
    public boolean mo53947e() {
        return false;
    }

    /* renamed from: f */
    public boolean mo54558f() {
        return false;
    }

    /* renamed from: g */
    public AbstractC4770c mo54592g() {
        return null;
    }

    /* renamed from: h */
    public abstract boolean mo52552h();

    /* renamed from: i */
    public abstract AbstractC4795e mo52551i();

    /* renamed from: j */
    public abstract JsonLocation mo52550j();

    /* renamed from: k */
    public abstract JsonLocation mo52549k();

    /* renamed from: m */
    public int m54794m() {
        return 0;
    }

    /* renamed from: n */
    public abstract JsonToken mo52548n() throws IOException;

    /* renamed from: o */
    public abstract JsonToken mo53945o() throws IOException;

    /* renamed from: r_ */
    public Object mo53944r_() {
        return null;
    }

    /* renamed from: s */
    public abstract JsonParser mo53025s() throws IOException;

    /* renamed from: t */
    public void mo53943t() throws IOException {
    }

    @Override // com.fasterxml.jackson.core.AbstractC4826l
    public abstract Version version();

    /* renamed from: w */
    public abstract JsonToken mo53940w();

    /* renamed from: x */
    public abstract int mo53939x();

    /* renamed from: y */
    public abstract boolean mo53938y();

    /* loaded from: classes3.dex */
    public enum Feature {
        AUTO_CLOSE_SOURCE(true),
        ALLOW_COMMENTS(false),
        ALLOW_YAML_COMMENTS(false),
        ALLOW_UNQUOTED_FIELD_NAMES(false),
        ALLOW_SINGLE_QUOTES(false),
        ALLOW_UNQUOTED_CONTROL_CHARS(false),
        ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER(false),
        ALLOW_NUMERIC_LEADING_ZEROS(false),
        ALLOW_NON_NUMERIC_NUMBERS(false),
        ALLOW_MISSING_VALUES(false),
        ALLOW_TRAILING_COMMA(false),
        STRICT_DUPLICATE_DETECTION(false),
        IGNORE_UNDEFINED(false),
        INCLUDE_SOURCE_IN_LOCATION(true);
        
        private final boolean _defaultState;
        private final int _mask = 1 << ordinal();

        public static int collectDefaults() {
            Feature[] values;
            int i = 0;
            for (Feature feature : values()) {
                if (feature.enabledByDefault()) {
                    i |= feature.getMask();
                }
            }
            return i;
        }

        Feature(boolean z) {
            this._defaultState = z;
        }

        public boolean enabledByDefault() {
            return this._defaultState;
        }

        public boolean enabledIn(int i) {
            return (i & this._mask) != 0;
        }

        public int getMask() {
            return this._mask;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public JsonParser() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public JsonParser(int i) {
        this.f13926a = i;
    }

    /* renamed from: c */
    public Object mo53953c() {
        AbstractC4795e i = mo52551i();
        if (i == null) {
            return null;
        }
        return i.mo52520m();
    }

    /* renamed from: a */
    public void mo53963a(Object obj) {
        AbstractC4795e i = mo52551i();
        if (i != null) {
            i.mo52524a(obj);
        }
    }

    /* renamed from: a */
    public void m54805a(RequestPayload requestPayload) {
        this.f13927b = requestPayload;
    }

    /* renamed from: a */
    public void m54802a(byte[] bArr, String str) {
        this.f13927b = bArr == null ? null : new RequestPayload(bArr, str);
    }

    /* renamed from: a */
    public void m54803a(String str) {
        this.f13927b = str == null ? null : new RequestPayload(str);
    }

    /* renamed from: a */
    public void mo53964a(AbstractC4775c cVar) {
        throw new UnsupportedOperationException("Parser of type " + getClass().getName() + " does not support schema of type '" + cVar.m54725a() + "'");
    }

    /* renamed from: a */
    public JsonParser mo53966a(Feature feature) {
        this.f13926a = feature.getMask() | this.f13926a;
        return this;
    }

    /* renamed from: b */
    public JsonParser mo53956b(Feature feature) {
        this.f13926a = (feature.getMask() ^ (-1)) & this.f13926a;
        return this;
    }

    /* renamed from: a */
    public JsonParser m54807a(Feature feature, boolean z) {
        if (z) {
            mo53966a(feature);
        } else {
            mo53956b(feature);
        }
        return this;
    }

    /* renamed from: c */
    public boolean mo53951c(Feature feature) {
        return feature.enabledIn(this.f13926a);
    }

    /* renamed from: l */
    public int mo53946l() {
        return this.f13926a;
    }

    @Deprecated
    /* renamed from: a */
    public JsonParser mo53968a(int i) {
        this.f13926a = i;
        return this;
    }

    /* renamed from: a */
    public JsonParser mo53967a(int i, int i2) {
        return mo53968a((i & i2) | (this.f13926a & (i2 ^ (-1))));
    }

    /* renamed from: b */
    public JsonParser mo53958b(int i, int i2) {
        throw new IllegalArgumentException("No FormatFeatures defined for parser of type " + getClass().getName());
    }

    /* renamed from: a */
    public boolean mo54358a(AbstractC4813i iVar) throws IOException {
        return mo52548n() == JsonToken.FIELD_NAME && iVar.getValue().equals(mo52585E());
    }

    /* renamed from: p */
    public String mo52547p() throws IOException {
        if (mo52548n() == JsonToken.FIELD_NAME) {
            return mo52585E();
        }
        return null;
    }

    /* renamed from: q */
    public String mo54291q() throws IOException {
        if (mo52548n() == JsonToken.VALUE_STRING) {
            return mo52584G();
        }
        return null;
    }

    /* renamed from: b */
    public int mo54326b(int i) throws IOException {
        return mo52548n() == JsonToken.VALUE_NUMBER_INT ? mo52577P() : i;
    }

    /* renamed from: a */
    public long mo54360a(long j) throws IOException {
        return mo52548n() == JsonToken.VALUE_NUMBER_INT ? mo52576Q() : j;
    }

    /* renamed from: r */
    public Boolean mo54289r() throws IOException {
        JsonToken n = mo52548n();
        if (n == JsonToken.VALUE_TRUE) {
            return Boolean.TRUE;
        }
        if (n == JsonToken.VALUE_FALSE) {
            return Boolean.FALSE;
        }
        return null;
    }

    /* renamed from: u */
    public JsonToken mo53942u() {
        return mo53940w();
    }

    /* renamed from: v */
    public int mo53941v() {
        return mo53939x();
    }

    /* renamed from: z */
    public boolean mo53937z() {
        return mo53942u() == JsonToken.START_ARRAY;
    }

    /* renamed from: A */
    public boolean mo53977A() {
        return mo53942u() == JsonToken.START_OBJECT;
    }

    /* renamed from: F */
    public String m54809F() throws IOException {
        return mo52585E();
    }

    /* renamed from: b */
    public int mo53954b(Writer writer) throws IOException, UnsupportedOperationException {
        String G = mo52584G();
        if (G == null) {
            return 0;
        }
        writer.write(G);
        return G.length();
    }

    /* renamed from: N */
    public byte mo53974N() throws IOException {
        int P = mo52577P();
        if (P >= f13922c && P <= 255) {
            return (byte) P;
        }
        throw m54795d("Numeric value (" + mo52584G() + ") out of range of Java byte");
    }

    /* renamed from: O */
    public short mo53973O() throws IOException {
        int P = mo52577P();
        if (P >= f13924e && P <= f13925f) {
            return (short) P;
        }
        throw m54795d("Numeric value (" + mo52584G() + ") out of range of Java short");
    }

    /* renamed from: V */
    public boolean mo53972V() throws IOException {
        JsonToken u = mo53942u();
        if (u == JsonToken.VALUE_TRUE) {
            return true;
        }
        if (u == JsonToken.VALUE_FALSE) {
            return false;
        }
        throw new JsonParseException(this, String.format("Current token (%s) not of boolean type", u)).withRequestPayload(this.f13927b);
    }

    /* renamed from: X */
    public byte[] m54808X() throws IOException {
        return mo52569a(C4767a.m54792a());
    }

    /* renamed from: b */
    public int m54797b(OutputStream outputStream) throws IOException {
        return mo52568a(C4767a.m54792a(), outputStream);
    }

    /* renamed from: a */
    public int mo52568a(Base64Variant base64Variant, OutputStream outputStream) throws IOException {
        m54799aj();
        return 0;
    }

    /* renamed from: Y */
    public int mo53971Y() throws IOException {
        return mo53948d(0);
    }

    /* renamed from: Z */
    public long mo53970Z() throws IOException {
        return mo53957b(0L);
    }

    /* renamed from: aa */
    public double mo53961aa() throws IOException {
        return mo53969a(0.0d);
    }

    /* renamed from: ab */
    public boolean mo53960ab() throws IOException {
        return mo53962a(false);
    }

    /* renamed from: ac */
    public String mo53959ac() throws IOException {
        return mo53950c((String) null);
    }

    /* renamed from: a */
    public <T> T m54804a(Class<T> cls) throws IOException {
        return (T) m54800ai().readValue(this, cls);
    }

    /* renamed from: a */
    public <T> T m54806a(AbstractC4828b<?> bVar) throws IOException {
        return (T) m54800ai().readValue(this, bVar);
    }

    /* renamed from: b */
    public <T> Iterator<T> m54796b(Class<T> cls) throws IOException {
        return m54800ai().readValues(this, cls);
    }

    /* renamed from: b */
    public <T> Iterator<T> m54798b(AbstractC4828b<?> bVar) throws IOException {
        return m54800ai().readValues(this, bVar);
    }

    /* renamed from: ah */
    public <T extends AbstractC4825k> T m54801ah() throws IOException {
        return (T) m54800ai().readTree(this);
    }

    /* renamed from: ai */
    protected AbstractC4811g m54800ai() {
        AbstractC4811g a = mo52570a();
        if (a != null) {
            return a;
        }
        throw new IllegalStateException("No ObjectCodec defined for parser, needed for deserialization");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public JsonParseException m54795d(String str) {
        return new JsonParseException(this, str).withRequestPayload(this.f13927b);
    }

    /* renamed from: aj */
    protected void m54799aj() {
        throw new UnsupportedOperationException("Operation not supported by parser of type " + getClass().getName());
    }
}
