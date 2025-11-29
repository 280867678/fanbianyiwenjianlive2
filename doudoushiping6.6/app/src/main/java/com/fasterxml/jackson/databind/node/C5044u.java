package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.AbstractC4795e;
import com.fasterxml.jackson.core.AbstractC4811g;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.core.p163b.AbstractC4774c;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.cfg.C4868d;
import com.fasterxml.jackson.databind.node.AbstractC5034n;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: com.fasterxml.jackson.databind.node.u */
/* loaded from: classes3.dex */
public class C5044u extends AbstractC4774c {

    /* renamed from: c */
    protected AbstractC4811g f14916c;

    /* renamed from: d */
    protected AbstractC5034n f14917d;

    /* renamed from: e */
    protected JsonToken f14918e;

    /* renamed from: f */
    protected boolean f14919f;

    /* renamed from: g */
    protected boolean f14920g;

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: J */
    public int mo52581J() throws IOException, JsonParseException {
        return 0;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: K */
    public boolean mo52580K() {
        return false;
    }

    public C5044u(AbstractC4920e eVar) {
        this(eVar, null);
    }

    public C5044u(AbstractC4920e eVar, AbstractC4811g gVar) {
        super(0);
        this.f14916c = gVar;
        if (eVar.mo53163g()) {
            this.f14918e = JsonToken.START_ARRAY;
            this.f14917d = new AbstractC5034n.C5035a(eVar, null);
        } else if (eVar.mo53067h()) {
            this.f14918e = JsonToken.START_OBJECT;
            this.f14917d = new AbstractC5034n.C5036b(eVar, null);
        } else {
            this.f14917d = new AbstractC5034n.C5037c(eVar, null);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public void mo52566a(AbstractC4811g gVar) {
        this.f14916c = gVar;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public AbstractC4811g mo52570a() {
        return this.f14916c;
    }

    @Override // com.fasterxml.jackson.core.JsonParser, com.fasterxml.jackson.core.AbstractC4826l
    public Version version() {
        return C4868d.f14528a;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f14920g) {
            this.f14920g = true;
            this.f14917d = null;
            this.f14034az = null;
        }
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: n */
    public JsonToken mo52548n() throws IOException, JsonParseException {
        JsonToken jsonToken = this.f14918e;
        if (jsonToken != null) {
            this.f14034az = jsonToken;
            this.f14918e = null;
            return this.f14034az;
        } else if (this.f14919f) {
            this.f14919f = false;
            if (!this.f14917d.mo53112t()) {
                this.f14034az = this.f14034az == JsonToken.START_OBJECT ? JsonToken.END_OBJECT : JsonToken.END_ARRAY;
                return this.f14034az;
            }
            this.f14917d = this.f14917d.m53118u();
            this.f14034az = this.f14917d.mo53116p();
            if (this.f14034az == JsonToken.START_OBJECT || this.f14034az == JsonToken.START_ARRAY) {
                this.f14919f = true;
            }
            return this.f14034az;
        } else {
            AbstractC5034n nVar = this.f14917d;
            if (nVar == null) {
                this.f14920g = true;
                return null;
            }
            this.f14034az = nVar.mo53116p();
            if (this.f14034az != null) {
                if (this.f14034az == JsonToken.START_OBJECT || this.f14034az == JsonToken.START_ARRAY) {
                    this.f14919f = true;
                }
                return this.f14034az;
            }
            this.f14034az = this.f14917d.mo53114r();
            this.f14917d = this.f14917d.mo52526a();
            return this.f14034az;
        }
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: s */
    public JsonParser mo53025s() throws IOException, JsonParseException {
        if (this.f14034az == JsonToken.START_OBJECT) {
            this.f14919f = false;
            this.f14034az = JsonToken.END_OBJECT;
        } else if (this.f14034az == JsonToken.START_ARRAY) {
            this.f14919f = false;
            this.f14034az = JsonToken.END_ARRAY;
        }
        return this;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: h */
    public boolean mo52552h() {
        return this.f14920g;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: E */
    public String mo52585E() {
        AbstractC5034n nVar = this.f14917d;
        if (nVar == null) {
            return null;
        }
        return nVar.mo52522k();
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: b */
    public void mo52555b(String str) {
        AbstractC5034n nVar = this.f14917d;
        if (nVar != null) {
            nVar.mo53117a(str);
        }
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: i */
    public AbstractC4795e mo52551i() {
        return this.f14917d;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: j */
    public JsonLocation mo52550j() {
        return JsonLocation.f13921NA;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: k */
    public JsonLocation mo52549k() {
        return JsonLocation.f13921NA;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: G */
    public String mo52584G() {
        AbstractC4920e ak;
        if (this.f14920g) {
            return null;
        }
        int i = C50451.f14921a[this.f14034az.ordinal()];
        if (i == 1) {
            return this.f14917d.mo52522k();
        }
        if (i == 2) {
            return m53027ak().mo53039D();
        }
        if (i == 3 || i == 4) {
            return String.valueOf(m53027ak().mo53051G());
        }
        if (i == 5 && (ak = m53027ak()) != null && ak.m53585A()) {
            return ak.mo53037O();
        }
        if (this.f14034az == null) {
            return null;
        }
        return this.f14034az.asString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.fasterxml.jackson.databind.node.u$1 */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class C50451 {

        /* renamed from: a */
        static final /* synthetic */ int[] f14921a = new int[JsonToken.values().length];

        static {
            try {
                f14921a[JsonToken.FIELD_NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14921a[JsonToken.VALUE_STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14921a[JsonToken.VALUE_NUMBER_INT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14921a[JsonToken.VALUE_NUMBER_FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14921a[JsonToken.VALUE_EMBEDDED_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: H */
    public char[] mo52583H() throws IOException, JsonParseException {
        return mo52584G().toCharArray();
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: I */
    public int mo52582I() throws IOException, JsonParseException {
        return mo52584G().length();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: M */
    public JsonParser.NumberType mo52578M() throws IOException, JsonParseException {
        AbstractC4920e al = m53026al();
        if (al == null) {
            return null;
        }
        return al.mo53042b();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: R */
    public BigInteger mo52575R() throws IOException, JsonParseException {
        return m53026al().mo53044N();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: U */
    public BigDecimal mo52572U() throws IOException, JsonParseException {
        return m53026al().mo53045M();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: T */
    public double mo52573T() throws IOException, JsonParseException {
        return m53026al().mo53046L();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: S */
    public float mo52574S() throws IOException, JsonParseException {
        return (float) m53026al().mo53046L();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: Q */
    public long mo52576Q() throws IOException, JsonParseException {
        return m53026al().mo53048J();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: P */
    public int mo52577P() throws IOException, JsonParseException {
        return m53026al().mo53049I();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: L */
    public Number mo52579L() throws IOException, JsonParseException {
        return m53026al().mo53051G();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: W */
    public Object mo52571W() {
        AbstractC4920e ak;
        if (this.f14920g || (ak = m53027ak()) == null) {
            return null;
        }
        if (ak.m53576m()) {
            return ((C5041r) ak).m53055V();
        }
        if (ak.m53585A()) {
            return ((C5024d) ak).mo53038E();
        }
        return null;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: B */
    public boolean mo52586B() {
        if (this.f14920g) {
            return false;
        }
        AbstractC4920e ak = m53027ak();
        if (ak instanceof AbstractC5039p) {
            return ((AbstractC5039p) ak).mo53107V();
        }
        return false;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public byte[] mo52569a(Base64Variant base64Variant) throws IOException, JsonParseException {
        AbstractC4920e ak = m53027ak();
        if (ak == null) {
            return null;
        }
        if (ak instanceof C5043t) {
            return ((C5043t) ak).m53034a(base64Variant);
        }
        return ak.mo53038E();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public int mo52568a(Base64Variant base64Variant, OutputStream outputStream) throws IOException, JsonParseException {
        byte[] a = mo52569a(base64Variant);
        if (a == null) {
            return 0;
        }
        outputStream.write(a, 0, a.length);
        return a.length;
    }

    /* renamed from: ak */
    protected AbstractC4920e m53027ak() {
        AbstractC5034n nVar;
        if (this.f14920g || (nVar = this.f14917d) == null) {
            return null;
        }
        return nVar.mo53113s();
    }

    /* renamed from: al */
    protected AbstractC4920e m53026al() throws JsonParseException {
        AbstractC4920e ak = m53027ak();
        if (ak != null && ak.m53575n()) {
            return ak;
        }
        JsonToken a = ak == null ? null : ak.mo53024a();
        throw m54795d("Current token (" + a + ") not numeric, cannot use numeric value accessors");
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c
    /* renamed from: aq */
    protected void mo52557aq() throws JsonParseException {
        m54741aI();
    }
}
