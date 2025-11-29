package com.fasterxml.jackson.core.p163b;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.core.p165d.C4785b;
import com.fasterxml.jackson.core.p165d.C4787d;
import com.fasterxml.jackson.core.p165d.C4789f;
import com.fasterxml.jackson.core.p168io.C4816c;
import com.fasterxml.jackson.core.p168io.C4819f;
import com.fasterxml.jackson.core.util.C4832c;
import com.fasterxml.jackson.core.util.C4837h;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;

/* renamed from: com.fasterxml.jackson.core.b.b */
/* loaded from: classes3.dex */
public abstract class AbstractC4773b extends AbstractC4774c {

    /* renamed from: A */
    protected int f13958A;

    /* renamed from: B */
    protected int f13959B;

    /* renamed from: C */
    protected int f13960C;

    /* renamed from: c */
    protected final C4816c f13961c;

    /* renamed from: d */
    protected boolean f13962d;

    /* renamed from: e */
    protected int f13963e;

    /* renamed from: f */
    protected int f13964f;

    /* renamed from: g */
    protected long f13965g;

    /* renamed from: i */
    protected int f13967i;

    /* renamed from: j */
    protected long f13968j;

    /* renamed from: l */
    protected int f13970l;

    /* renamed from: m */
    protected C4787d f13971m;

    /* renamed from: n */
    protected JsonToken f13972n;

    /* renamed from: o */
    protected final C4837h f13973o;

    /* renamed from: p */
    protected char[] f13974p;

    /* renamed from: q */
    protected boolean f13975q;

    /* renamed from: r */
    protected C4832c f13976r;

    /* renamed from: s */
    protected byte[] f13977s;

    /* renamed from: u */
    protected int f13979u;

    /* renamed from: v */
    protected long f13980v;

    /* renamed from: w */
    protected double f13981w;

    /* renamed from: x */
    protected BigInteger f13982x;

    /* renamed from: y */
    protected BigDecimal f13983y;

    /* renamed from: z */
    protected boolean f13984z;

    /* renamed from: h */
    protected int f13966h = 1;

    /* renamed from: k */
    protected int f13969k = 1;

    /* renamed from: t */
    protected int f13978t = 0;

    @Deprecated
    /* renamed from: aC */
    protected boolean m54772aC() throws IOException {
        return false;
    }

    /* renamed from: aD */
    protected void mo54347aD() throws IOException {
    }

    /* renamed from: ao */
    protected abstract void mo54329ao() throws IOException;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4773b(C4816c cVar, int i) {
        super(i);
        this.f13961c = cVar;
        this.f13973o = cVar.m54102d();
        this.f13971m = C4787d.m54530b(JsonParser.Feature.STRICT_DUPLICATE_DETECTION.enabledIn(i) ? C4785b.m54546a(this) : null);
    }

    @Override // com.fasterxml.jackson.core.JsonParser, com.fasterxml.jackson.core.AbstractC4826l
    public Version version() {
        return C4789f.f14178a;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: c */
    public Object mo53953c() {
        return this.f13971m.mo52520m();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public void mo53963a(Object obj) {
        this.f13971m.mo52524a(obj);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public JsonParser mo53966a(JsonParser.Feature feature) {
        this.f13926a |= feature.getMask();
        if (feature == JsonParser.Feature.STRICT_DUPLICATE_DETECTION && this.f13971m.m54527q() == null) {
            this.f13971m = this.f13971m.m54534a(C4785b.m54546a(this));
        }
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: b */
    public JsonParser mo53956b(JsonParser.Feature feature) {
        this.f13926a &= feature.getMask() ^ (-1);
        if (feature == JsonParser.Feature.STRICT_DUPLICATE_DETECTION) {
            this.f13971m = this.f13971m.m54534a((C4785b) null);
        }
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    @Deprecated
    /* renamed from: a */
    public JsonParser mo53968a(int i) {
        int i2 = this.f13926a ^ i;
        if (i2 != 0) {
            this.f13926a = i;
            m54756c(i, i2);
        }
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public JsonParser mo53967a(int i, int i2) {
        int i3 = this.f13926a;
        int i4 = (i & i2) | ((i2 ^ (-1)) & i3);
        int i5 = i3 ^ i4;
        if (i5 != 0) {
            this.f13926a = i4;
            m54756c(i4, i5);
        }
        return this;
    }

    /* renamed from: c */
    protected void m54756c(int i, int i2) {
        int mask = JsonParser.Feature.STRICT_DUPLICATE_DETECTION.getMask();
        if ((i2 & mask) != 0 && (i & mask) != 0) {
            if (this.f13971m.m54527q() == null) {
                this.f13971m = this.f13971m.m54534a(C4785b.m54546a(this));
            } else {
                this.f13971m = this.f13971m.m54534a((C4785b) null);
            }
        }
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: E */
    public String mo52585E() throws IOException {
        C4787d o;
        if ((this.f14034az == JsonToken.START_OBJECT || this.f14034az == JsonToken.START_ARRAY) && (o = this.f13971m.mo52526a()) != null) {
            return o.mo52522k();
        }
        return this.f13971m.mo52522k();
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: b */
    public void mo52555b(String str) {
        C4787d dVar = this.f13971m;
        if (this.f14034az == JsonToken.START_OBJECT || this.f14034az == JsonToken.START_ARRAY) {
            dVar = dVar.mo52526a();
        }
        try {
            dVar.m54532a(str);
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f13962d) {
            this.f13963e = Math.max(this.f13963e, this.f13964f);
            this.f13962d = true;
            try {
                mo54329ao();
            } finally {
                mo54328ap();
            }
        }
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: h */
    public boolean mo52552h() {
        return this.f13962d;
    }

    /* renamed from: ak */
    public C4787d mo52551i() {
        return this.f13971m;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: j */
    public JsonLocation mo52550j() {
        return new JsonLocation(m54774aA(), -1L, m54770al(), m54769am(), m54768an());
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: k */
    public JsonLocation mo52549k() {
        return new JsonLocation(m54774aA(), -1L, this.f13963e + this.f13965g, this.f13966h, (this.f13963e - this.f13967i) + 1);
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: K */
    public boolean mo52580K() {
        if (this.f14034az == JsonToken.VALUE_STRING) {
            return true;
        }
        if (this.f14034az == JsonToken.FIELD_NAME) {
            return this.f13975q;
        }
        return false;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public byte[] mo52569a(Base64Variant base64Variant) throws IOException {
        if (this.f13977s == null) {
            if (this.f14034az != JsonToken.VALUE_STRING) {
                m54727j("Current token (" + this.f14034az + ") not VALUE_STRING, can not access as binary");
            }
            C4832c as = m54766as();
            m54750a(mo52584G(), as, base64Variant);
            this.f13977s = as.m54011d();
        }
        return this.f13977s;
    }

    /* renamed from: al */
    public long m54770al() {
        return this.f13968j;
    }

    /* renamed from: am */
    public int m54769am() {
        return this.f13969k;
    }

    /* renamed from: an */
    public int m54768an() {
        int i = this.f13970l;
        return i < 0 ? i : i + 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ap */
    public void mo54328ap() throws IOException {
        this.f13973o.m53930a();
        char[] cArr = this.f13974p;
        if (cArr != null) {
            this.f13974p = null;
            this.f13961c.m54103c(cArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c
    /* renamed from: aq */
    public void mo52557aq() throws JsonParseException {
        if (!this.f13971m.m54242c()) {
            m54751a(String.format(": expected close marker for %s (start marker at %s)", this.f13971m.m54244b() ? "Array" : "Object", this.f13971m.mo54243b(m54774aA())), (JsonToken) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ar */
    public final int m54767ar() throws JsonParseException {
        mo52557aq();
        return -1;
    }

    /* renamed from: as */
    public C4832c m54766as() {
        C4832c cVar = this.f13976r;
        if (cVar == null) {
            this.f13976r = new C4832c();
        } else {
            cVar.m54017a();
        }
        return this.f13976r;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final JsonToken m54776a(boolean z, int i, int i2, int i3) {
        if (i2 >= 1 || i3 >= 1) {
            return m54757b(z, i, i2, i3);
        }
        return m54777a(z, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final JsonToken m54777a(boolean z, int i) {
        this.f13984z = z;
        this.f13958A = i;
        this.f13959B = 0;
        this.f13960C = 0;
        this.f13978t = 0;
        return JsonToken.VALUE_NUMBER_INT;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final JsonToken m54757b(boolean z, int i, int i2, int i3) {
        this.f13984z = z;
        this.f13958A = i;
        this.f13959B = i2;
        this.f13960C = i3;
        this.f13978t = 0;
        return JsonToken.VALUE_NUMBER_FLOAT;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final JsonToken m54778a(String str, double d) {
        this.f13973o.m53926a(str);
        this.f13981w = d;
        this.f13978t = 8;
        return JsonToken.VALUE_NUMBER_FLOAT;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: B */
    public boolean mo52586B() {
        if (this.f14034az != JsonToken.VALUE_NUMBER_FLOAT || (this.f13978t & 8) == 0) {
            return false;
        }
        double d = this.f13981w;
        return Double.isNaN(d) || Double.isInfinite(d);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: L */
    public Number mo52579L() throws IOException {
        if (this.f13978t == 0) {
            m54755e(0);
        }
        if (this.f14034az == JsonToken.VALUE_NUMBER_INT) {
            int i = this.f13978t;
            if ((i & 1) != 0) {
                return Integer.valueOf(this.f13979u);
            }
            if ((i & 2) != 0) {
                return Long.valueOf(this.f13980v);
            }
            if ((i & 4) != 0) {
                return this.f13982x;
            }
            return this.f13983y;
        }
        int i2 = this.f13978t;
        if ((i2 & 16) != 0) {
            return this.f13983y;
        }
        if ((i2 & 8) == 0) {
            m54741aI();
        }
        return Double.valueOf(this.f13981w);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: M */
    public JsonParser.NumberType mo52578M() throws IOException {
        if (this.f13978t == 0) {
            m54755e(0);
        }
        if (this.f14034az == JsonToken.VALUE_NUMBER_INT) {
            int i = this.f13978t;
            if ((i & 1) != 0) {
                return JsonParser.NumberType.INT;
            }
            if ((i & 2) != 0) {
                return JsonParser.NumberType.LONG;
            }
            return JsonParser.NumberType.BIG_INTEGER;
        } else if ((this.f13978t & 16) != 0) {
            return JsonParser.NumberType.BIG_DECIMAL;
        } else {
            return JsonParser.NumberType.DOUBLE;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: P */
    public int mo52577P() throws IOException {
        int i = this.f13978t;
        if ((i & 1) == 0) {
            if (i == 0) {
                return m54765at();
            }
            if ((i & 1) == 0) {
                m54764au();
            }
        }
        return this.f13979u;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: Q */
    public long mo52576Q() throws IOException {
        int i = this.f13978t;
        if ((i & 2) == 0) {
            if (i == 0) {
                m54755e(2);
            }
            if ((this.f13978t & 2) == 0) {
                m54763av();
            }
        }
        return this.f13980v;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: R */
    public BigInteger mo52575R() throws IOException {
        int i = this.f13978t;
        if ((i & 4) == 0) {
            if (i == 0) {
                m54755e(4);
            }
            if ((this.f13978t & 4) == 0) {
                m54762aw();
            }
        }
        return this.f13982x;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: S */
    public float mo52574S() throws IOException {
        return (float) mo52573T();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: T */
    public double mo52573T() throws IOException {
        int i = this.f13978t;
        if ((i & 8) == 0) {
            if (i == 0) {
                m54755e(8);
            }
            if ((this.f13978t & 8) == 0) {
                m54761ax();
            }
        }
        return this.f13981w;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: U */
    public BigDecimal mo52572U() throws IOException {
        int i = this.f13978t;
        if ((i & 16) == 0) {
            if (i == 0) {
                m54755e(16);
            }
            if ((this.f13978t & 16) == 0) {
                m54760ay();
            }
        }
        return this.f13983y;
    }

    /* renamed from: e */
    protected void m54755e(int i) throws IOException {
        if (this.f14034az == JsonToken.VALUE_NUMBER_INT) {
            int i2 = this.f13958A;
            if (i2 <= 9) {
                this.f13979u = this.f13973o.m53924a(this.f13984z);
                this.f13978t = 1;
            } else if (i2 <= 18) {
                long b = this.f13973o.m53918b(this.f13984z);
                if (i2 == 10) {
                    if (this.f13984z) {
                        if (b >= -2147483648L) {
                            this.f13979u = (int) b;
                            this.f13978t = 1;
                            return;
                        }
                    } else if (b <= 2147483647L) {
                        this.f13979u = (int) b;
                        this.f13978t = 1;
                        return;
                    }
                }
                this.f13980v = b;
                this.f13978t = 2;
            } else {
                m54753j(i);
            }
        } else if (this.f14034az == JsonToken.VALUE_NUMBER_FLOAT) {
            m54754i(i);
        } else {
            m54749a("Current token (%s) not numeric, can not use numeric value accessors", (Object) this.f14034az);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: at */
    public int m54765at() throws IOException {
        if (this.f14034az != JsonToken.VALUE_NUMBER_INT || this.f13958A > 9) {
            m54755e(1);
            if ((this.f13978t & 1) == 0) {
                m54764au();
            }
            return this.f13979u;
        }
        int a = this.f13973o.m53924a(this.f13984z);
        this.f13979u = a;
        this.f13978t = 1;
        return a;
    }

    /* renamed from: i */
    private void m54754i(int i) throws IOException {
        try {
            if (i == 16) {
                this.f13983y = this.f13973o.m53903j();
                this.f13978t = 16;
            } else {
                this.f13981w = this.f13973o.m53902k();
                this.f13978t = 8;
            }
        } catch (NumberFormatException e) {
            m54747a("Malformed numeric value (" + m54729h(this.f13973o.m53905h()) + ")", (Throwable) e);
        }
    }

    /* renamed from: j */
    private void m54753j(int i) throws IOException {
        String h = this.f13973o.m53905h();
        try {
            int i2 = this.f13958A;
            char[] g = this.f13973o.m53907g();
            int e = this.f13973o.m53911e();
            if (this.f13984z) {
                e++;
            }
            if (C4819f.m54075a(g, e, i2, this.f13984z)) {
                this.f13980v = Long.parseLong(h);
                this.f13978t = 2;
                return;
            }
            if (i == 1 || i == 2) {
                m54782a(i, h);
            }
            if (!(i == 8 || i == 32)) {
                this.f13982x = new BigInteger(h);
                this.f13978t = 4;
                return;
            }
            this.f13981w = C4819f.m54072c(h);
            this.f13978t = 8;
        } catch (NumberFormatException e2) {
            m54747a("Malformed numeric value (" + m54729h(h) + ")", (Throwable) e2);
        }
    }

    /* renamed from: a */
    protected void m54782a(int i, String str) throws IOException {
        m54748a("Numeric value (%s) out of range of %s", m54731g(str), i == 2 ? "long" : "int");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: au */
    public void m54764au() throws IOException {
        int i = this.f13978t;
        if ((i & 2) != 0) {
            long j = this.f13980v;
            int i2 = (int) j;
            if (i2 != j) {
                m54727j("Numeric value (" + mo52584G() + ") out of range of int");
            }
            this.f13979u = i2;
        } else if ((i & 4) != 0) {
            if (f14018ak.compareTo(this.f13982x) > 0 || f14019al.compareTo(this.f13982x) < 0) {
                m54745aE();
            }
            this.f13979u = this.f13982x.intValue();
        } else if ((i & 8) != 0) {
            double d = this.f13981w;
            if (d < -2.147483648E9d || d > 2.147483647E9d) {
                m54745aE();
            }
            this.f13979u = (int) this.f13981w;
        } else if ((i & 16) != 0) {
            if (f14024aq.compareTo(this.f13983y) > 0 || f14025ar.compareTo(this.f13983y) < 0) {
                m54745aE();
            }
            this.f13979u = this.f13983y.intValue();
        } else {
            m54741aI();
        }
        this.f13978t |= 1;
    }

    /* renamed from: av */
    protected void m54763av() throws IOException {
        int i = this.f13978t;
        if ((i & 1) != 0) {
            this.f13980v = this.f13979u;
        } else if ((i & 4) != 0) {
            if (f14020am.compareTo(this.f13982x) > 0 || f14021an.compareTo(this.f13982x) < 0) {
                m54744aF();
            }
            this.f13980v = this.f13982x.longValue();
        } else if ((i & 8) != 0) {
            double d = this.f13981w;
            if (d < -9.223372036854776E18d || d > 9.223372036854776E18d) {
                m54744aF();
            }
            this.f13980v = (long) this.f13981w;
        } else if ((i & 16) != 0) {
            if (f14022ao.compareTo(this.f13983y) > 0 || f14023ap.compareTo(this.f13983y) < 0) {
                m54744aF();
            }
            this.f13980v = this.f13983y.longValue();
        } else {
            m54741aI();
        }
        this.f13978t |= 2;
    }

    /* renamed from: aw */
    protected void m54762aw() throws IOException {
        int i = this.f13978t;
        if ((i & 16) != 0) {
            this.f13982x = this.f13983y.toBigInteger();
        } else if ((i & 2) != 0) {
            this.f13982x = BigInteger.valueOf(this.f13980v);
        } else if ((i & 1) != 0) {
            this.f13982x = BigInteger.valueOf(this.f13979u);
        } else if ((i & 8) != 0) {
            this.f13982x = BigDecimal.valueOf(this.f13981w).toBigInteger();
        } else {
            m54741aI();
        }
        this.f13978t |= 4;
    }

    /* renamed from: ax */
    protected void m54761ax() throws IOException {
        int i = this.f13978t;
        if ((i & 16) != 0) {
            this.f13981w = this.f13983y.doubleValue();
        } else if ((i & 4) != 0) {
            this.f13981w = this.f13982x.doubleValue();
        } else if ((i & 2) != 0) {
            this.f13981w = this.f13980v;
        } else if ((i & 1) != 0) {
            this.f13981w = this.f13979u;
        } else {
            m54741aI();
        }
        this.f13978t |= 8;
    }

    /* renamed from: ay */
    protected void m54760ay() throws IOException {
        int i = this.f13978t;
        if ((i & 8) != 0) {
            this.f13983y = C4819f.m54070d(mo52584G());
        } else if ((i & 4) != 0) {
            this.f13983y = new BigDecimal(this.f13982x);
        } else if ((i & 2) != 0) {
            this.f13983y = BigDecimal.valueOf(this.f13980v);
        } else if ((i & 1) != 0) {
            this.f13983y = BigDecimal.valueOf(this.f13979u);
        } else {
            m54741aI();
        }
        this.f13978t |= 16;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m54783a(int i, char c) throws JsonParseException {
        C4787d ak = mo52551i();
        m54727j(String.format("Unexpected close marker '%s': expected '%c' (for %s starting at %s)", Character.valueOf((char) i), Character.valueOf(c), ak.m54239f(), ak.mo54243b(m54774aA())));
    }

    /* renamed from: az */
    protected char mo54327az() throws IOException {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final int m54780a(Base64Variant base64Variant, int i, int i2) throws IOException {
        if (i == 92) {
            char az = mo54327az();
            if (az <= ' ' && i2 == 0) {
                return -1;
            }
            int decodeBase64Char = base64Variant.decodeBase64Char((int) az);
            if (decodeBase64Char >= 0 || decodeBase64Char == -2) {
                return decodeBase64Char;
            }
            throw m54758b(base64Variant, az, i2);
        }
        throw m54758b(base64Variant, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final int m54781a(Base64Variant base64Variant, char c, int i) throws IOException {
        if (c == '\\') {
            char az = mo54327az();
            if (az <= ' ' && i == 0) {
                return -1;
            }
            int decodeBase64Char = base64Variant.decodeBase64Char(az);
            if (decodeBase64Char >= 0 || (decodeBase64Char == -2 && i >= 2)) {
                return decodeBase64Char;
            }
            throw m54758b(base64Variant, az, i);
        }
        throw m54758b(base64Variant, c, i);
    }

    /* renamed from: b */
    protected IllegalArgumentException m54758b(Base64Variant base64Variant, int i, int i2) throws IllegalArgumentException {
        return m54779a(base64Variant, i, i2, (String) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public IllegalArgumentException m54779a(Base64Variant base64Variant, int i, int i2, String str) throws IllegalArgumentException {
        String str2;
        if (i <= 32) {
            str2 = String.format("Illegal white space character (code 0x%s) as character #%d of 4-char base64 unit: can only used between units", Integer.toHexString(i), Integer.valueOf(i2 + 1));
        } else if (base64Variant.usesPaddingChar(i)) {
            str2 = "Unexpected padding character ('" + base64Variant.getPaddingChar() + "') as character #" + (i2 + 1) + " of 4-char base64 unit: padding only legal as 3rd or 4th character";
        } else if (!Character.isDefined(i) || Character.isISOControl(i)) {
            str2 = "Illegal character (code 0x" + Integer.toHexString(i) + ") in base64 content";
        } else {
            str2 = "Illegal character '" + ((char) i) + "' (code 0x" + Integer.toHexString(i) + ") in base64 content";
        }
        if (str != null) {
            str2 = str2 + ": " + str;
        }
        return new IllegalArgumentException(str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m54759b(Base64Variant base64Variant) throws IOException {
        m54727j(base64Variant.missingPaddingMessage());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: aA */
    public Object m54774aA() {
        if (JsonParser.Feature.INCLUDE_SOURCE_IN_LOCATION.enabledIn(this.f13926a)) {
            return this.f13961c.m54119a();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static int[] m54775a(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        return Arrays.copyOf(iArr, iArr.length + i);
    }

    @Deprecated
    /* renamed from: aB */
    protected void m54773aB() throws IOException {
        if (!m54772aC()) {
            m54743aG();
        }
    }
}
