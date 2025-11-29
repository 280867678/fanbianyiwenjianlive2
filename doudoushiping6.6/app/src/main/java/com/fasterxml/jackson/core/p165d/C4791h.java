package com.fasterxml.jackson.core.p165d;

import com.amazonaws.services.p092s3.internal.Constants;
import com.fasterxml.jackson.core.AbstractC4811g;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.p163b.AbstractC4772a;
import com.fasterxml.jackson.core.p163b.AbstractC4773b;
import com.fasterxml.jackson.core.p167e.C4796a;
import com.fasterxml.jackson.core.p168io.C4814a;
import com.fasterxml.jackson.core.p168io.C4816c;
import com.fasterxml.jackson.core.util.C4832c;
import com.tencent.bugly.Bugly;
import java.io.DataInput;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.util.Arrays;

/* renamed from: com.fasterxml.jackson.core.d.h */
/* loaded from: classes3.dex */
public class C4791h extends AbstractC4773b {

    /* renamed from: aB */
    static final byte f14191aB = 10;

    /* renamed from: aD */
    protected AbstractC4811g f14194aD;

    /* renamed from: aE */
    protected final C4796a f14195aE;

    /* renamed from: aF */
    protected int[] f14196aF = new int[16];

    /* renamed from: aG */
    protected boolean f14197aG;

    /* renamed from: aH */
    protected DataInput f14198aH;

    /* renamed from: aI */
    protected int f14199aI;

    /* renamed from: aK */
    private int f14200aK;

    /* renamed from: aJ */
    private static final int[] f14193aJ = C4814a.m54127b();

    /* renamed from: aC */
    protected static final int[] f14192aC = C4814a.m54130a();

    /* renamed from: f */
    private static final int m54420f(int i, int i2) {
        return i2 == 4 ? i : i | ((-1) << (i2 << 3));
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public int mo54357a(OutputStream outputStream) throws IOException {
        return 0;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b
    /* renamed from: ao */
    protected void mo54329ao() throws IOException {
    }

    public C4791h(C4816c cVar, int i, DataInput dataInput, AbstractC4811g gVar, C4796a aVar, int i2) {
        super(cVar, i);
        this.f14199aI = -1;
        this.f14194aD = gVar;
        this.f14195aE = aVar;
        this.f14198aH = dataInput;
        this.f14199aI = i2;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public AbstractC4811g mo52570a() {
        return this.f14194aD;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public void mo52566a(AbstractC4811g gVar) {
        this.f14194aD = gVar;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: r_ */
    public Object mo53944r_() {
        return this.f14198aH;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b
    /* renamed from: ap */
    protected void mo54328ap() throws IOException {
        super.mo54328ap();
        this.f14195aE.m54218b();
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: G */
    public String mo52584G() throws IOException {
        if (this.f14034az != JsonToken.VALUE_STRING) {
            return m54424c(this.f14034az);
        }
        if (!this.f14197aG) {
            return this.f13973o.m53905h();
        }
        this.f14197aG = false;
        return m54441aQ();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: b */
    public int mo53954b(Writer writer) throws IOException {
        JsonToken jsonToken = this.f14034az;
        if (jsonToken == JsonToken.VALUE_STRING) {
            if (this.f14197aG) {
                this.f14197aG = false;
                mo54347aD();
            }
            return this.f13973o.m53927a(writer);
        } else if (jsonToken == JsonToken.FIELD_NAME) {
            String k = this.f13971m.mo52522k();
            writer.write(k);
            return k.length();
        } else if (jsonToken == null) {
            return 0;
        } else {
            if (jsonToken.isNumeric()) {
                return this.f13973o.m53927a(writer);
            }
            char[] asCharArray = jsonToken.asCharArray();
            writer.write(asCharArray);
            return asCharArray.length;
        }
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: ac */
    public String mo53959ac() throws IOException {
        if (this.f14034az == JsonToken.VALUE_STRING) {
            if (!this.f14197aG) {
                return this.f13973o.m53905h();
            }
            this.f14197aG = false;
            return m54441aQ();
        } else if (this.f14034az == JsonToken.FIELD_NAME) {
            return mo52585E();
        } else {
            return super.mo53950c((String) null);
        }
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: c */
    public String mo53950c(String str) throws IOException {
        if (this.f14034az == JsonToken.VALUE_STRING) {
            if (!this.f14197aG) {
                return this.f13973o.m53905h();
            }
            this.f14197aG = false;
            return m54441aQ();
        } else if (this.f14034az == JsonToken.FIELD_NAME) {
            return mo52585E();
        } else {
            return super.mo53950c(str);
        }
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: Y */
    public int mo53971Y() throws IOException {
        JsonToken jsonToken = this.f14034az;
        if (jsonToken != JsonToken.VALUE_NUMBER_INT && jsonToken != JsonToken.VALUE_NUMBER_FLOAT) {
            return super.mo53948d(0);
        }
        if ((this.f13978t & 1) == 0) {
            if (this.f13978t == 0) {
                return m54765at();
            }
            if ((this.f13978t & 1) == 0) {
                m54764au();
            }
        }
        return this.f13979u;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: d */
    public int mo53948d(int i) throws IOException {
        JsonToken jsonToken = this.f14034az;
        if (jsonToken != JsonToken.VALUE_NUMBER_INT && jsonToken != JsonToken.VALUE_NUMBER_FLOAT) {
            return super.mo53948d(i);
        }
        if ((this.f13978t & 1) == 0) {
            if (this.f13978t == 0) {
                return m54765at();
            }
            if ((this.f13978t & 1) == 0) {
                m54764au();
            }
        }
        return this.f13979u;
    }

    /* renamed from: c */
    protected final String m54424c(JsonToken jsonToken) {
        if (jsonToken == null) {
            return null;
        }
        int id = jsonToken.m54793id();
        if (id == 5) {
            return this.f13971m.mo52522k();
        }
        if (id == 6 || id == 7 || id == 8) {
            return this.f13973o.m53905h();
        }
        return jsonToken.asString();
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: H */
    public char[] mo52583H() throws IOException {
        if (this.f14034az == null) {
            return null;
        }
        int id = this.f14034az.m54793id();
        if (id != 5) {
            if (id != 6) {
                if (!(id == 7 || id == 8)) {
                    return this.f14034az.asCharArray();
                }
            } else if (this.f14197aG) {
                this.f14197aG = false;
                mo54347aD();
            }
            return this.f13973o.m53907g();
        }
        if (!this.f13975q) {
            String k = this.f13971m.mo52522k();
            int length = k.length();
            if (this.f13974p == null) {
                this.f13974p = this.f13961c.m54099e(length);
            } else if (this.f13974p.length < length) {
                this.f13974p = new char[length];
            }
            k.getChars(0, length, this.f13974p, 0);
            this.f13975q = true;
        }
        return this.f13974p;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: I */
    public int mo52582I() throws IOException {
        if (this.f14034az == JsonToken.VALUE_STRING) {
            if (this.f14197aG) {
                this.f14197aG = false;
                mo54347aD();
            }
            return this.f13973o.m53913d();
        } else if (this.f14034az == JsonToken.FIELD_NAME) {
            return this.f13971m.mo52522k().length();
        } else {
            if (this.f14034az == null) {
                return 0;
            }
            if (this.f14034az.isNumeric()) {
                return this.f13973o.m53913d();
            }
            return this.f14034az.asCharArray().length;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0016, code lost:
        if (r0 != 8) goto L17;
     */
    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int mo52581J() throws java.io.IOException {
        /*
            r3 = this;
            com.fasterxml.jackson.core.JsonToken r0 = r3.f14034az
            r1 = 0
            if (r0 == 0) goto L29
            com.fasterxml.jackson.core.JsonToken r0 = r3.f14034az
            int r0 = r0.m54793id()
            r2 = 5
            if (r0 == r2) goto L29
            r2 = 6
            if (r0 == r2) goto L19
            r2 = 7
            if (r0 == r2) goto L22
            r2 = 8
            if (r0 == r2) goto L22
            goto L29
        L19:
            boolean r0 = r3.f14197aG
            if (r0 == 0) goto L22
            r3.f14197aG = r1
            r3.mo54347aD()
        L22:
            com.fasterxml.jackson.core.util.h r0 = r3.f13973o
            int r0 = r0.m53911e()
            return r0
        L29:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4791h.mo52581J():int");
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b, com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public byte[] mo52569a(Base64Variant base64Variant) throws IOException {
        if (this.f14034az != JsonToken.VALUE_STRING && (this.f14034az != JsonToken.VALUE_EMBEDDED_OBJECT || this.f13977s == null)) {
            m54727j("Current token (" + this.f14034az + ") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary");
        }
        if (this.f14197aG) {
            try {
                this.f13977s = m54425c(base64Variant);
                this.f14197aG = false;
            } catch (IllegalArgumentException e) {
                throw m54795d("Failed to decode VALUE_STRING as base64 (" + base64Variant + "): " + e.getMessage());
            }
        } else if (this.f13977s == null) {
            C4832c as = m54766as();
            m54750a(mo52584G(), as, base64Variant);
            this.f13977s = as.m54011d();
        }
        return this.f13977s;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public int mo52568a(Base64Variant base64Variant, OutputStream outputStream) throws IOException {
        if (!this.f14197aG || this.f14034az != JsonToken.VALUE_STRING) {
            byte[] a = mo52569a(base64Variant);
            outputStream.write(a);
            return a.length;
        }
        byte[] g = this.f13961c.m54097g();
        try {
            return m54456a(base64Variant, outputStream, g);
        } finally {
            this.f13961c.m54104c(g);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d2, code lost:
        r11.f14197aG = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d4, code lost:
        if (r4 <= 0) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d6, code lost:
        r3 = r3 + r4;
        r13.write(r14, 0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00da, code lost:
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:?, code lost:
        return r3;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected int m54456a(com.fasterxml.jackson.core.Base64Variant r12, java.io.OutputStream r13, byte[] r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4791h.m54456a(com.fasterxml.jackson.core.Base64Variant, java.io.OutputStream, byte[]):int");
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: n */
    public JsonToken mo52548n() throws IOException {
        JsonToken jsonToken;
        if (this.f13962d) {
            return null;
        }
        if (this.f14034az == JsonToken.FIELD_NAME) {
            return m54444aN();
        }
        this.f13978t = 0;
        if (this.f14197aG) {
            m54446aL();
        }
        int aS = m54439aS();
        if (aS < 0) {
            close();
            this.f14034az = null;
            return null;
        }
        this.f13977s = null;
        this.f13969k = this.f13966h;
        if (aS == 93 || aS == 125) {
            m54405w(aS);
            return this.f14034az;
        }
        if (this.f13971m.m54526r()) {
            if (aS != 44) {
                m54737c(aS, "was expecting comma to separate " + this.f13971m.m54239f() + " entries");
            }
            aS = m54440aR();
            if (JsonParser.Feature.ALLOW_TRAILING_COMMA.enabledIn(this.f13926a) && (aS == 93 || aS == 125)) {
                m54405w(aS);
                return this.f14034az;
            }
        }
        if (!this.f13971m.m54241d()) {
            return m54412p(aS);
        }
        this.f13971m.m54532a(m54418j(aS));
        this.f14034az = JsonToken.FIELD_NAME;
        int aT = m54438aT();
        if (aT == 34) {
            this.f14197aG = true;
            this.f13972n = JsonToken.VALUE_STRING;
            return this.f14034az;
        }
        if (aT == 45) {
            jsonToken = m54448aJ();
        } else if (aT == 91) {
            jsonToken = JsonToken.START_ARRAY;
        } else if (aT == 102) {
            m54455a(Bugly.SDK_IS_DEV, 1);
            jsonToken = JsonToken.VALUE_FALSE;
        } else if (aT == 110) {
            m54455a(Constants.f8361n, 1);
            jsonToken = JsonToken.VALUE_NULL;
        } else if (aT == 116) {
            m54455a("true", 1);
            jsonToken = JsonToken.VALUE_TRUE;
        } else if (aT != 123) {
            switch (aT) {
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                    jsonToken = m54419i(aT);
                    break;
                default:
                    jsonToken = m54416l(aT);
                    break;
            }
        } else {
            jsonToken = JsonToken.START_OBJECT;
        }
        this.f13972n = jsonToken;
        return this.f14034az;
    }

    /* renamed from: p */
    private final JsonToken m54412p(int i) throws IOException {
        if (i == 34) {
            this.f14197aG = true;
            JsonToken jsonToken = JsonToken.VALUE_STRING;
            this.f14034az = jsonToken;
            return jsonToken;
        } else if (i == 45) {
            JsonToken aJ = m54448aJ();
            this.f14034az = aJ;
            return aJ;
        } else if (i == 91) {
            this.f13971m = this.f13971m.m54537a(this.f13969k, this.f13970l);
            JsonToken jsonToken2 = JsonToken.START_ARRAY;
            this.f14034az = jsonToken2;
            return jsonToken2;
        } else if (i == 102) {
            m54455a(Bugly.SDK_IS_DEV, 1);
            JsonToken jsonToken3 = JsonToken.VALUE_FALSE;
            this.f14034az = jsonToken3;
            return jsonToken3;
        } else if (i == 110) {
            m54455a(Constants.f8361n, 1);
            JsonToken jsonToken4 = JsonToken.VALUE_NULL;
            this.f14034az = jsonToken4;
            return jsonToken4;
        } else if (i == 116) {
            m54455a("true", 1);
            JsonToken jsonToken5 = JsonToken.VALUE_TRUE;
            this.f14034az = jsonToken5;
            return jsonToken5;
        } else if (i != 123) {
            switch (i) {
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                    JsonToken i2 = m54419i(i);
                    this.f14034az = i2;
                    return i2;
                default:
                    JsonToken l = m54416l(i);
                    this.f14034az = l;
                    return l;
            }
        } else {
            this.f13971m = this.f13971m.m54531b(this.f13969k, this.f13970l);
            JsonToken jsonToken6 = JsonToken.START_OBJECT;
            this.f14034az = jsonToken6;
            return jsonToken6;
        }
    }

    /* renamed from: aN */
    private final JsonToken m54444aN() {
        this.f13975q = false;
        JsonToken jsonToken = this.f13972n;
        this.f13972n = null;
        if (jsonToken == JsonToken.START_ARRAY) {
            this.f13971m = this.f13971m.m54537a(this.f13969k, this.f13970l);
        } else if (jsonToken == JsonToken.START_OBJECT) {
            this.f13971m = this.f13971m.m54531b(this.f13969k, this.f13970l);
        }
        this.f14034az = jsonToken;
        return jsonToken;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: t */
    public void mo53943t() throws IOException {
        if (this.f14197aG) {
            this.f14197aG = false;
            mo54347aD();
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: p */
    public String mo52547p() throws IOException {
        JsonToken jsonToken;
        this.f13978t = 0;
        if (this.f14034az == JsonToken.FIELD_NAME) {
            m54444aN();
            return null;
        }
        if (this.f14197aG) {
            m54446aL();
        }
        int aR = m54440aR();
        this.f13977s = null;
        this.f13969k = this.f13966h;
        if (aR == 93 || aR == 125) {
            m54405w(aR);
            return null;
        }
        if (this.f13971m.m54526r()) {
            if (aR != 44) {
                m54737c(aR, "was expecting comma to separate " + this.f13971m.m54239f() + " entries");
            }
            aR = m54440aR();
            if (JsonParser.Feature.ALLOW_TRAILING_COMMA.enabledIn(this.f13926a) && (aR == 93 || aR == 125)) {
                m54405w(aR);
                return null;
            }
        }
        if (!this.f13971m.m54241d()) {
            m54412p(aR);
            return null;
        }
        String j = m54418j(aR);
        this.f13971m.m54532a(j);
        this.f14034az = JsonToken.FIELD_NAME;
        int aT = m54438aT();
        if (aT == 34) {
            this.f14197aG = true;
            this.f13972n = JsonToken.VALUE_STRING;
            return j;
        }
        if (aT == 45) {
            jsonToken = m54448aJ();
        } else if (aT == 91) {
            jsonToken = JsonToken.START_ARRAY;
        } else if (aT == 102) {
            m54455a(Bugly.SDK_IS_DEV, 1);
            jsonToken = JsonToken.VALUE_FALSE;
        } else if (aT == 110) {
            m54455a(Constants.f8361n, 1);
            jsonToken = JsonToken.VALUE_NULL;
        } else if (aT == 116) {
            m54455a("true", 1);
            jsonToken = JsonToken.VALUE_TRUE;
        } else if (aT != 123) {
            switch (aT) {
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                    jsonToken = m54419i(aT);
                    break;
                default:
                    jsonToken = m54416l(aT);
                    break;
            }
        } else {
            jsonToken = JsonToken.START_OBJECT;
        }
        this.f13972n = jsonToken;
        return j;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: q */
    public String mo54291q() throws IOException {
        if (this.f14034az == JsonToken.FIELD_NAME) {
            this.f13975q = false;
            JsonToken jsonToken = this.f13972n;
            this.f13972n = null;
            this.f14034az = jsonToken;
            if (jsonToken != JsonToken.VALUE_STRING) {
                if (jsonToken == JsonToken.START_ARRAY) {
                    this.f13971m = this.f13971m.m54537a(this.f13969k, this.f13970l);
                } else if (jsonToken == JsonToken.START_OBJECT) {
                    this.f13971m = this.f13971m.m54531b(this.f13969k, this.f13970l);
                }
                return null;
            } else if (!this.f14197aG) {
                return this.f13973o.m53905h();
            } else {
                this.f14197aG = false;
                return m54441aQ();
            }
        } else if (mo52548n() == JsonToken.VALUE_STRING) {
            return mo52584G();
        } else {
            return null;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: b */
    public int mo54326b(int i) throws IOException {
        if (this.f14034az != JsonToken.FIELD_NAME) {
            return mo52548n() == JsonToken.VALUE_NUMBER_INT ? mo52577P() : i;
        }
        this.f13975q = false;
        JsonToken jsonToken = this.f13972n;
        this.f13972n = null;
        this.f14034az = jsonToken;
        if (jsonToken == JsonToken.VALUE_NUMBER_INT) {
            return mo52577P();
        }
        if (jsonToken == JsonToken.START_ARRAY) {
            this.f13971m = this.f13971m.m54537a(this.f13969k, this.f13970l);
        } else if (jsonToken == JsonToken.START_OBJECT) {
            this.f13971m = this.f13971m.m54531b(this.f13969k, this.f13970l);
        }
        return i;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public long mo54360a(long j) throws IOException {
        if (this.f14034az != JsonToken.FIELD_NAME) {
            return mo52548n() == JsonToken.VALUE_NUMBER_INT ? mo52576Q() : j;
        }
        this.f13975q = false;
        JsonToken jsonToken = this.f13972n;
        this.f13972n = null;
        this.f14034az = jsonToken;
        if (jsonToken == JsonToken.VALUE_NUMBER_INT) {
            return mo52576Q();
        }
        if (jsonToken == JsonToken.START_ARRAY) {
            this.f13971m = this.f13971m.m54537a(this.f13969k, this.f13970l);
        } else if (jsonToken == JsonToken.START_OBJECT) {
            this.f13971m = this.f13971m.m54531b(this.f13969k, this.f13970l);
        }
        return j;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: r */
    public Boolean mo54289r() throws IOException {
        if (this.f14034az == JsonToken.FIELD_NAME) {
            this.f13975q = false;
            JsonToken jsonToken = this.f13972n;
            this.f13972n = null;
            this.f14034az = jsonToken;
            if (jsonToken == JsonToken.VALUE_TRUE) {
                return Boolean.TRUE;
            }
            if (jsonToken == JsonToken.VALUE_FALSE) {
                return Boolean.FALSE;
            }
            if (jsonToken == JsonToken.START_ARRAY) {
                this.f13971m = this.f13971m.m54537a(this.f13969k, this.f13970l);
            } else if (jsonToken == JsonToken.START_OBJECT) {
                this.f13971m = this.f13971m.m54531b(this.f13969k, this.f13970l);
            }
            return null;
        }
        JsonToken n = mo52548n();
        if (n == JsonToken.VALUE_TRUE) {
            return Boolean.TRUE;
        }
        if (n == JsonToken.VALUE_FALSE) {
            return Boolean.FALSE;
        }
        return null;
    }

    /* renamed from: i */
    protected JsonToken m54419i(int i) throws IOException {
        int i2;
        char[] n = this.f13973o.m53899n();
        int i3 = 1;
        if (i == 48) {
            i2 = m54443aO();
            if (i2 > 57 || i2 < 48) {
                n[0] = '0';
            } else {
                i3 = 0;
            }
        } else {
            n[0] = (char) i;
            i2 = this.f14198aH.readUnsignedByte();
        }
        int i4 = i3;
        int i5 = i4;
        while (i2 <= 57 && i2 >= 48) {
            i5++;
            i4++;
            n[i4] = (char) i2;
            i2 = this.f14198aH.readUnsignedByte();
        }
        if (i2 == 46 || i2 == 101 || i2 == 69) {
            return m54452a(n, i4, i2, false, i5);
        }
        this.f13973o.m53928a(i4);
        if (this.f13971m.m54242c()) {
            m54442aP();
        } else {
            this.f14199aI = i2;
        }
        return m54777a(false, i5);
    }

    /* renamed from: aJ */
    protected JsonToken m54448aJ() throws IOException {
        int i;
        char[] n = this.f13973o.m53899n();
        n[0] = '-';
        int readUnsignedByte = this.f14198aH.readUnsignedByte();
        n[1] = (char) readUnsignedByte;
        if (readUnsignedByte <= 48) {
            if (readUnsignedByte != 48) {
                return m54457a(readUnsignedByte, true);
            }
            i = m54443aO();
        } else if (readUnsignedByte > 57) {
            return m54457a(readUnsignedByte, true);
        } else {
            i = this.f14198aH.readUnsignedByte();
        }
        int i2 = 2;
        int i3 = 1;
        while (i <= 57 && i >= 48) {
            i3++;
            i2++;
            n[i2] = (char) i;
            i = this.f14198aH.readUnsignedByte();
        }
        if (i == 46 || i == 101 || i == 69) {
            return m54452a(n, i2, i, true, i3);
        }
        this.f13973o.m53928a(i2);
        this.f14199aI = i;
        if (this.f13971m.m54242c()) {
            m54442aP();
        }
        return m54777a(true, i3);
    }

    /* renamed from: aO */
    private final int m54443aO() throws IOException {
        int readUnsignedByte = this.f14198aH.readUnsignedByte();
        if (readUnsignedByte >= 48 && readUnsignedByte <= 57) {
            if (!mo53951c(JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS)) {
                m54733f("Leading zeroes not allowed");
            }
            while (readUnsignedByte == 48) {
                readUnsignedByte = this.f14198aH.readUnsignedByte();
            }
        }
        return readUnsignedByte;
    }

    /* renamed from: a */
    private final JsonToken m54452a(char[] cArr, int i, int i2, boolean z, int i3) throws IOException {
        int i4;
        int i5;
        int readUnsignedByte;
        if (i2 == 46) {
            i++;
            cArr[i] = (char) i2;
            char[] cArr2 = cArr;
            int i6 = 0;
            while (true) {
                readUnsignedByte = this.f14198aH.readUnsignedByte();
                if (readUnsignedByte < 48 || readUnsignedByte > 57) {
                    break;
                }
                i6++;
                if (i >= cArr2.length) {
                    cArr2 = this.f13973o.m53897p();
                    i = 0;
                }
                i++;
                cArr2[i] = (char) readUnsignedByte;
            }
            if (i6 == 0) {
                m54740b(readUnsignedByte, "Decimal point not followed by a digit");
            }
            i4 = i6;
            cArr = cArr2;
            i2 = readUnsignedByte;
        } else {
            i4 = 0;
        }
        if (i2 == 101 || i2 == 69) {
            if (i >= cArr.length) {
                cArr = this.f13973o.m53897p();
                i = 0;
            }
            int i7 = i + 1;
            cArr[i] = (char) i2;
            int readUnsignedByte2 = this.f14198aH.readUnsignedByte();
            if (readUnsignedByte2 == 45 || readUnsignedByte2 == 43) {
                if (i7 >= cArr.length) {
                    cArr = this.f13973o.m53897p();
                    i7 = 0;
                }
                i7++;
                cArr[i7] = (char) readUnsignedByte2;
                readUnsignedByte2 = this.f14198aH.readUnsignedByte();
            }
            i2 = readUnsignedByte2;
            char[] cArr3 = cArr;
            i5 = 0;
            while (i2 <= 57 && i2 >= 48) {
                i5++;
                if (i7 >= cArr3.length) {
                    cArr3 = this.f13973o.m53897p();
                    i7 = 0;
                }
                i7++;
                cArr3[i7] = (char) i2;
                i2 = this.f14198aH.readUnsignedByte();
            }
            if (i5 == 0) {
                m54740b(i2, "Exponent indicator not followed by a digit");
            }
            i = i7;
        } else {
            i5 = 0;
        }
        this.f14199aI = i2;
        if (this.f13971m.m54242c()) {
            m54442aP();
        }
        this.f13973o.m53928a(i);
        return m54757b(z, i3, i4, i5);
    }

    /* renamed from: aP */
    private final void m54442aP() throws IOException {
        int i = this.f14199aI;
        if (i <= 32) {
            this.f14199aI = -1;
            if (i == 13 || i == 10) {
                this.f13966h++;
                return;
            }
            return;
        }
        m54734f(i);
    }

    /* renamed from: j */
    protected final String m54418j(int i) throws IOException {
        if (i != 34) {
            return m54417k(i);
        }
        int[] iArr = f14192aC;
        int readUnsignedByte = this.f14198aH.readUnsignedByte();
        if (iArr[readUnsignedByte] != 0) {
            return readUnsignedByte == 34 ? "" : m54431b(0, readUnsignedByte, 0);
        }
        int readUnsignedByte2 = this.f14198aH.readUnsignedByte();
        if (iArr[readUnsignedByte2] == 0) {
            int i2 = (readUnsignedByte << 8) | readUnsignedByte2;
            int readUnsignedByte3 = this.f14198aH.readUnsignedByte();
            if (iArr[readUnsignedByte3] == 0) {
                int i3 = (i2 << 8) | readUnsignedByte3;
                int readUnsignedByte4 = this.f14198aH.readUnsignedByte();
                if (iArr[readUnsignedByte4] == 0) {
                    int i4 = (i3 << 8) | readUnsignedByte4;
                    int readUnsignedByte5 = this.f14198aH.readUnsignedByte();
                    if (iArr[readUnsignedByte5] == 0) {
                        this.f14200aK = i4;
                        return m54411q(readUnsignedByte5);
                    } else if (readUnsignedByte5 == 34) {
                        return m54422e(i4, 4);
                    } else {
                        return m54431b(i4, readUnsignedByte5, 4);
                    }
                } else if (readUnsignedByte4 == 34) {
                    return m54422e(i3, 3);
                } else {
                    return m54431b(i3, readUnsignedByte4, 3);
                }
            } else if (readUnsignedByte3 == 34) {
                return m54422e(i2, 2);
            } else {
                return m54431b(i2, readUnsignedByte3, 2);
            }
        } else if (readUnsignedByte2 == 34) {
            return m54422e(readUnsignedByte, 1);
        } else {
            return m54431b(readUnsignedByte, readUnsignedByte2, 1);
        }
    }

    /* renamed from: q */
    private final String m54411q(int i) throws IOException {
        int[] iArr = f14192aC;
        int readUnsignedByte = this.f14198aH.readUnsignedByte();
        if (iArr[readUnsignedByte] == 0) {
            int i2 = (i << 8) | readUnsignedByte;
            int readUnsignedByte2 = this.f14198aH.readUnsignedByte();
            if (iArr[readUnsignedByte2] == 0) {
                int i3 = (i2 << 8) | readUnsignedByte2;
                int readUnsignedByte3 = this.f14198aH.readUnsignedByte();
                if (iArr[readUnsignedByte3] == 0) {
                    int i4 = (i3 << 8) | readUnsignedByte3;
                    int readUnsignedByte4 = this.f14198aH.readUnsignedByte();
                    if (iArr[readUnsignedByte4] == 0) {
                        return m54423d(readUnsignedByte4, i4);
                    }
                    if (readUnsignedByte4 == 34) {
                        return m54426c(this.f14200aK, i4, 4);
                    }
                    return m54460a(this.f14200aK, i4, readUnsignedByte4, 4);
                } else if (readUnsignedByte3 == 34) {
                    return m54426c(this.f14200aK, i3, 3);
                } else {
                    return m54460a(this.f14200aK, i3, readUnsignedByte3, 3);
                }
            } else if (readUnsignedByte2 == 34) {
                return m54426c(this.f14200aK, i2, 2);
            } else {
                return m54460a(this.f14200aK, i2, readUnsignedByte2, 2);
            }
        } else if (readUnsignedByte == 34) {
            return m54426c(this.f14200aK, i, 1);
        } else {
            return m54460a(this.f14200aK, i, readUnsignedByte, 1);
        }
    }

    /* renamed from: d */
    private final String m54423d(int i, int i2) throws IOException {
        int[] iArr = f14192aC;
        int readUnsignedByte = this.f14198aH.readUnsignedByte();
        if (iArr[readUnsignedByte] == 0) {
            int i3 = (i << 8) | readUnsignedByte;
            int readUnsignedByte2 = this.f14198aH.readUnsignedByte();
            if (iArr[readUnsignedByte2] == 0) {
                int i4 = (i3 << 8) | readUnsignedByte2;
                int readUnsignedByte3 = this.f14198aH.readUnsignedByte();
                if (iArr[readUnsignedByte3] == 0) {
                    int i5 = (i4 << 8) | readUnsignedByte3;
                    int readUnsignedByte4 = this.f14198aH.readUnsignedByte();
                    if (iArr[readUnsignedByte4] == 0) {
                        return m54461a(readUnsignedByte4, i2, i5);
                    }
                    if (readUnsignedByte4 == 34) {
                        return m54430b(this.f14200aK, i2, i5, 4);
                    }
                    return m54459a(this.f14200aK, i2, i5, readUnsignedByte4, 4);
                } else if (readUnsignedByte3 == 34) {
                    return m54430b(this.f14200aK, i2, i4, 3);
                } else {
                    return m54459a(this.f14200aK, i2, i4, readUnsignedByte3, 3);
                }
            } else if (readUnsignedByte2 == 34) {
                return m54430b(this.f14200aK, i2, i3, 2);
            } else {
                return m54459a(this.f14200aK, i2, i3, readUnsignedByte2, 2);
            }
        } else if (readUnsignedByte == 34) {
            return m54430b(this.f14200aK, i2, i, 1);
        } else {
            return m54459a(this.f14200aK, i2, i, readUnsignedByte, 1);
        }
    }

    /* renamed from: a */
    private final String m54461a(int i, int i2, int i3) throws IOException {
        int[] iArr = this.f14196aF;
        iArr[0] = this.f14200aK;
        iArr[1] = i2;
        iArr[2] = i3;
        int[] iArr2 = f14192aC;
        int i4 = i;
        int i5 = 3;
        while (true) {
            int readUnsignedByte = this.f14198aH.readUnsignedByte();
            if (iArr2[readUnsignedByte] == 0) {
                int i6 = (i4 << 8) | readUnsignedByte;
                int readUnsignedByte2 = this.f14198aH.readUnsignedByte();
                if (iArr2[readUnsignedByte2] == 0) {
                    int i7 = (i6 << 8) | readUnsignedByte2;
                    int readUnsignedByte3 = this.f14198aH.readUnsignedByte();
                    if (iArr2[readUnsignedByte3] == 0) {
                        int i8 = (i7 << 8) | readUnsignedByte3;
                        int readUnsignedByte4 = this.f14198aH.readUnsignedByte();
                        if (iArr2[readUnsignedByte4] == 0) {
                            int[] iArr3 = this.f14196aF;
                            if (i5 >= iArr3.length) {
                                this.f14196aF = m54428b(iArr3, i5);
                            }
                            i5++;
                            this.f14196aF[i5] = i8;
                            i4 = readUnsignedByte4;
                        } else if (readUnsignedByte4 == 34) {
                            return m54450a(this.f14196aF, i5, i8, 4);
                        } else {
                            return m54449a(this.f14196aF, i5, i8, readUnsignedByte4, 4);
                        }
                    } else if (readUnsignedByte3 == 34) {
                        return m54450a(this.f14196aF, i5, i7, 3);
                    } else {
                        return m54449a(this.f14196aF, i5, i7, readUnsignedByte3, 3);
                    }
                } else if (readUnsignedByte2 == 34) {
                    return m54450a(this.f14196aF, i5, i6, 2);
                } else {
                    return m54449a(this.f14196aF, i5, i6, readUnsignedByte2, 2);
                }
            } else if (readUnsignedByte == 34) {
                return m54450a(this.f14196aF, i5, i4, 1);
            } else {
                return m54449a(this.f14196aF, i5, i4, readUnsignedByte, 1);
            }
        }
    }

    /* renamed from: b */
    private final String m54431b(int i, int i2, int i3) throws IOException {
        return m54449a(this.f14196aF, 0, i, i2, i3);
    }

    /* renamed from: a */
    private final String m54460a(int i, int i2, int i3, int i4) throws IOException {
        int[] iArr = this.f14196aF;
        iArr[0] = i;
        return m54449a(iArr, 1, i2, i3, i4);
    }

    /* renamed from: a */
    private final String m54459a(int i, int i2, int i3, int i4, int i5) throws IOException {
        int[] iArr = this.f14196aF;
        iArr[0] = i;
        iArr[1] = i2;
        return m54449a(iArr, 2, i3, i4, i5);
    }

    /* renamed from: a */
    protected final String m54449a(int[] iArr, int i, int i2, int i3, int i4) throws IOException {
        int[] iArr2 = f14192aC;
        while (true) {
            if (iArr2[i3] != 0) {
                if (i3 == 34) {
                    break;
                }
                if (i3 != 92) {
                    m54736d(i3, "name");
                } else {
                    i3 = mo54327az();
                }
                if (i3 > 127) {
                    if (i4 >= 4) {
                        if (i >= iArr.length) {
                            iArr = m54428b(iArr, iArr.length);
                            this.f14196aF = iArr;
                        }
                        i++;
                        iArr[i] = i2;
                        i2 = 0;
                        i4 = 0;
                    }
                    if (i3 < 2048) {
                        i2 = (i2 << 8) | (i3 >> 6) | 192;
                        i4++;
                    } else {
                        int i5 = (i2 << 8) | (i3 >> 12) | 224;
                        int i6 = i4 + 1;
                        if (i6 >= 4) {
                            if (i >= iArr.length) {
                                iArr = m54428b(iArr, iArr.length);
                                this.f14196aF = iArr;
                            }
                            i++;
                            iArr[i] = i5;
                            i5 = 0;
                            i6 = 0;
                        }
                        i2 = (i5 << 8) | ((i3 >> 6) & 63) | 128;
                        i4 = i6 + 1;
                    }
                    i3 = (i3 & 63) | 128;
                }
            }
            if (i4 < 4) {
                i4++;
                i2 = (i2 << 8) | i3;
            } else {
                if (i >= iArr.length) {
                    iArr = m54428b(iArr, iArr.length);
                    this.f14196aF = iArr;
                }
                i++;
                iArr[i] = i2;
                i2 = i3;
                i4 = 1;
            }
            i3 = this.f14198aH.readUnsignedByte();
        }
        if (i4 > 0) {
            if (i >= iArr.length) {
                iArr = m54428b(iArr, iArr.length);
                this.f14196aF = iArr;
            }
            i++;
            iArr[i] = m54420f(i2, i4);
        }
        String a = this.f14195aE.m54220a(iArr, i);
        return a == null ? m54451a(iArr, i, i4) : a;
    }

    /* renamed from: k */
    protected String m54417k(int i) throws IOException {
        if (i == 39 && mo53951c(JsonParser.Feature.ALLOW_SINGLE_QUOTES)) {
            return m54447aK();
        }
        if (!mo53951c(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES)) {
            m54737c((char) m54415m(i), "was expecting double-quote to start field name");
        }
        int[] d = C4814a.m54125d();
        if (d[i] != 0) {
            m54737c(i, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        int[] iArr = this.f14196aF;
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        int i5 = 0;
        do {
            if (i2 < 4) {
                i2++;
                i5 = (i5 << 8) | i3;
            } else {
                if (i4 >= iArr.length) {
                    iArr = m54428b(iArr, iArr.length);
                    this.f14196aF = iArr;
                }
                i4++;
                iArr[i4] = i5;
                i5 = i3;
                i2 = 1;
            }
            i3 = this.f14198aH.readUnsignedByte();
        } while (d[i3] == 0);
        this.f14199aI = i3;
        if (i2 > 0) {
            if (i4 >= iArr.length) {
                int[] b = m54428b(iArr, iArr.length);
                this.f14196aF = b;
                iArr = b;
            }
            i4++;
            iArr[i4] = i5;
        }
        String a = this.f14195aE.m54220a(iArr, i4);
        return a == null ? m54451a(iArr, i4, i2) : a;
    }

    /* renamed from: aK */
    protected String m54447aK() throws IOException {
        int i;
        int readUnsignedByte = this.f14198aH.readUnsignedByte();
        if (readUnsignedByte == 39) {
            return "";
        }
        int[] iArr = this.f14196aF;
        int[] iArr2 = f14192aC;
        int[] iArr3 = iArr;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (readUnsignedByte != 39) {
            if (!(readUnsignedByte == 34 || iArr2[readUnsignedByte] == 0)) {
                if (readUnsignedByte != 92) {
                    m54736d(readUnsignedByte, "name");
                } else {
                    readUnsignedByte = mo54327az();
                }
                if (readUnsignedByte > 127) {
                    if (i2 >= 4) {
                        if (i3 >= iArr3.length) {
                            iArr3 = m54428b(iArr3, iArr3.length);
                            this.f14196aF = iArr3;
                        }
                        i3++;
                        iArr3[i3] = i4;
                        i2 = 0;
                        i4 = 0;
                    }
                    if (readUnsignedByte < 2048) {
                        i4 = (i4 << 8) | (readUnsignedByte >> 6) | 192;
                        i2++;
                    } else {
                        int i5 = (i4 << 8) | (readUnsignedByte >> 12) | 224;
                        int i6 = i2 + 1;
                        if (i6 >= 4) {
                            if (i3 >= iArr3.length) {
                                int[] b = m54428b(iArr3, iArr3.length);
                                this.f14196aF = b;
                                iArr3 = b;
                            }
                            i3++;
                            iArr3[i3] = i5;
                            i6 = 0;
                            i5 = 0;
                        }
                        i4 = (i5 << 8) | ((readUnsignedByte >> 6) & 63) | 128;
                        i2 = i6 + 1;
                    }
                    readUnsignedByte = (readUnsignedByte & 63) | 128;
                }
            }
            if (i2 < 4) {
                i2++;
                i4 = readUnsignedByte | (i4 << 8);
            } else {
                if (i3 >= iArr3.length) {
                    iArr3 = m54428b(iArr3, iArr3.length);
                    this.f14196aF = iArr3;
                }
                i3++;
                iArr3[i3] = i4;
                i4 = readUnsignedByte;
                i2 = 1;
            }
            readUnsignedByte = this.f14198aH.readUnsignedByte();
        }
        if (i2 > 0) {
            if (i3 >= iArr3.length) {
                int[] b2 = m54428b(iArr3, iArr3.length);
                this.f14196aF = b2;
                iArr3 = b2;
            }
            i = i3 + 1;
            iArr3[i3] = m54420f(i4, i2);
        } else {
            i = i3;
        }
        String a = this.f14195aE.m54220a(iArr3, i);
        return a == null ? m54451a(iArr3, i, i2) : a;
    }

    /* renamed from: e */
    private final String m54422e(int i, int i2) throws JsonParseException {
        int f = m54420f(i, i2);
        String c = this.f14195aE.m54210c(f);
        if (c != null) {
            return c;
        }
        int[] iArr = this.f14196aF;
        iArr[0] = f;
        return m54451a(iArr, 1, i2);
    }

    /* renamed from: c */
    private final String m54426c(int i, int i2, int i3) throws JsonParseException {
        int f = m54420f(i2, i3);
        String a = this.f14195aE.m54231a(i, f);
        if (a != null) {
            return a;
        }
        int[] iArr = this.f14196aF;
        iArr[0] = i;
        iArr[1] = f;
        return m54451a(iArr, 2, i3);
    }

    /* renamed from: b */
    private final String m54430b(int i, int i2, int i3, int i4) throws JsonParseException {
        int f = m54420f(i3, i4);
        String a = this.f14195aE.m54230a(i, i2, f);
        if (a != null) {
            return a;
        }
        int[] iArr = this.f14196aF;
        iArr[0] = i;
        iArr[1] = i2;
        iArr[2] = m54420f(f, i4);
        return m54451a(iArr, 3, i4);
    }

    /* renamed from: a */
    private final String m54450a(int[] iArr, int i, int i2, int i3) throws JsonParseException {
        if (i >= iArr.length) {
            iArr = m54428b(iArr, iArr.length);
            this.f14196aF = iArr;
        }
        int i4 = i + 1;
        iArr[i] = m54420f(i2, i3);
        String a = this.f14195aE.m54220a(iArr, i4);
        return a == null ? m54451a(iArr, i4, i3) : a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e3  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String m54451a(int[] r17, int r18, int r19) throws com.fasterxml.jackson.core.JsonParseException {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4791h.m54451a(int[], int, int):java.lang.String");
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b
    /* renamed from: aD */
    protected void mo54347aD() throws IOException {
        char[] n = this.f13973o.m53899n();
        int[] iArr = f14193aJ;
        int length = n.length;
        int i = 0;
        while (true) {
            int readUnsignedByte = this.f14198aH.readUnsignedByte();
            if (iArr[readUnsignedByte] == 0) {
                int i2 = i + 1;
                n[i] = (char) readUnsignedByte;
                if (i2 >= length) {
                    m54453a(n, i2, this.f14198aH.readUnsignedByte());
                    return;
                }
                i = i2;
            } else if (readUnsignedByte == 34) {
                this.f13973o.m53928a(i);
                return;
            } else {
                m54453a(n, i, readUnsignedByte);
                return;
            }
        }
    }

    /* renamed from: aQ */
    private String m54441aQ() throws IOException {
        char[] n = this.f13973o.m53899n();
        int[] iArr = f14193aJ;
        int length = n.length;
        int i = 0;
        while (true) {
            int readUnsignedByte = this.f14198aH.readUnsignedByte();
            if (iArr[readUnsignedByte] == 0) {
                int i2 = i + 1;
                n[i] = (char) readUnsignedByte;
                if (i2 >= length) {
                    m54453a(n, i2, this.f14198aH.readUnsignedByte());
                    return this.f13973o.m53905h();
                }
                i = i2;
            } else if (readUnsignedByte == 34) {
                return this.f13973o.m53920b(i);
            } else {
                m54453a(n, i, readUnsignedByte);
                return this.f13973o.m53905h();
            }
        }
    }

    /* renamed from: a */
    private final void m54453a(char[] cArr, int i, int i2) throws IOException {
        int i3;
        int[] iArr = f14193aJ;
        int length = cArr.length;
        while (true) {
            if (iArr[i2] == 0) {
                if (i >= length) {
                    cArr = this.f13973o.m53897p();
                    length = cArr.length;
                    i = 0;
                }
                i3 = i + 1;
                cArr[i] = (char) i2;
                i2 = this.f14198aH.readUnsignedByte();
            } else if (i2 == 34) {
                this.f13973o.m53928a(i);
                return;
            } else {
                int i4 = iArr[i2];
                if (i4 == 1) {
                    i2 = mo54327az();
                } else if (i4 == 2) {
                    i2 = m54409s(i2);
                } else if (i4 == 3) {
                    i2 = m54408t(i2);
                } else if (i4 == 4) {
                    int u = m54407u(i2);
                    int i5 = i + 1;
                    cArr[i] = (char) (55296 | (u >> 10));
                    if (i5 >= cArr.length) {
                        cArr = this.f13973o.m53897p();
                        length = cArr.length;
                        i = 0;
                    } else {
                        i = i5;
                    }
                    i2 = (u & 1023) | AbstractC4772a.f13943d;
                } else if (i2 < 32) {
                    m54736d(i2, "string value");
                } else {
                    m54414n(i2);
                }
                if (i >= cArr.length) {
                    cArr = this.f13973o.m53897p();
                    length = cArr.length;
                    i = 0;
                }
                i3 = i + 1;
                cArr[i] = (char) i2;
                i2 = this.f14198aH.readUnsignedByte();
            }
            i = i3;
        }
    }

    /* renamed from: aL */
    protected void m54446aL() throws IOException {
        this.f14197aG = false;
        int[] iArr = f14193aJ;
        while (true) {
            int readUnsignedByte = this.f14198aH.readUnsignedByte();
            if (iArr[readUnsignedByte] != 0) {
                if (readUnsignedByte != 34) {
                    int i = iArr[readUnsignedByte];
                    if (i == 1) {
                        mo54327az();
                    } else if (i == 2) {
                        m54433aY();
                    } else if (i == 3) {
                        m54432aZ();
                    } else if (i == 4) {
                        m54427ba();
                    } else if (readUnsignedByte < 32) {
                        m54736d(readUnsignedByte, "string value");
                    } else {
                        m54414n(readUnsignedByte);
                    }
                } else {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x001b, code lost:
        if (r4 != 44) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0030, code lost:
        if (r3.f13971m.m54244b() == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0039, code lost:
        if (mo53951c(com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_MISSING_VALUES) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003b, code lost:
        r3.f14199aI = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003f, code lost:
        return com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008d  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.fasterxml.jackson.core.JsonToken m54416l(int r4) throws java.io.IOException {
        /*
            r3 = this;
            r0 = 39
            if (r4 == r0) goto L7a
            r0 = 73
            r1 = 1
            if (r4 == r0) goto L60
            r0 = 78
            if (r4 == r0) goto L46
            r0 = 93
            if (r4 == r0) goto L2a
            r0 = 125(0x7d, float:1.75E-43)
            if (r4 == r0) goto L40
            r0 = 43
            if (r4 == r0) goto L1e
            r0 = 44
            if (r4 == r0) goto L33
            goto L87
        L1e:
            java.io.DataInput r4 = r3.f14198aH
            int r4 = r4.readUnsignedByte()
            r0 = 0
            com.fasterxml.jackson.core.JsonToken r4 = r3.m54457a(r4, r0)
            return r4
        L2a:
            com.fasterxml.jackson.core.d.d r0 = r3.f13971m
            boolean r0 = r0.m54244b()
            if (r0 != 0) goto L33
            goto L87
        L33:
            com.fasterxml.jackson.core.JsonParser$Feature r0 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_MISSING_VALUES
            boolean r0 = r3.mo53951c(r0)
            if (r0 == 0) goto L40
            r3.f14199aI = r4
            com.fasterxml.jackson.core.JsonToken r4 = com.fasterxml.jackson.core.JsonToken.VALUE_NULL
            return r4
        L40:
            java.lang.String r0 = "expected a value"
            r3.m54737c(r4, r0)
            goto L7a
        L46:
            java.lang.String r0 = "NaN"
            r3.m54455a(r0, r1)
            com.fasterxml.jackson.core.JsonParser$Feature r1 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS
            boolean r1 = r3.mo53951c(r1)
            if (r1 == 0) goto L5a
            r1 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            com.fasterxml.jackson.core.JsonToken r4 = r3.m54778a(r0, r1)
            return r4
        L5a:
            java.lang.String r0 = "Non-standard token 'NaN': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"
            r3.m54727j(r0)
            goto L87
        L60:
            java.lang.String r0 = "Infinity"
            r3.m54455a(r0, r1)
            com.fasterxml.jackson.core.JsonParser$Feature r1 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS
            boolean r1 = r3.mo53951c(r1)
            if (r1 == 0) goto L74
            r1 = 9218868437227405312(0x7ff0000000000000, double:Infinity)
            com.fasterxml.jackson.core.JsonToken r4 = r3.m54778a(r0, r1)
            return r4
        L74:
            java.lang.String r0 = "Non-standard token 'Infinity': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"
            r3.m54727j(r0)
            goto L87
        L7a:
            com.fasterxml.jackson.core.JsonParser$Feature r0 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_SINGLE_QUOTES
            boolean r0 = r3.mo53951c(r0)
            if (r0 == 0) goto L87
            com.fasterxml.jackson.core.JsonToken r4 = r3.m54445aM()
            return r4
        L87:
            boolean r0 = java.lang.Character.isJavaIdentifierStart(r4)
            if (r0 == 0) goto La4
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = ""
            r0.append(r1)
            char r1 = (char) r4
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "('true', 'false' or 'null')"
            r3.m54458a(r4, r0, r1)
        La4:
            java.lang.String r0 = "expected a valid value (number, String, array, object, 'true', 'false' or 'null')"
            r3.m54737c(r4, r0)
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4791h.m54416l(int):com.fasterxml.jackson.core.JsonToken");
    }

    /* renamed from: aM */
    protected JsonToken m54445aM() throws IOException {
        char[] n = this.f13973o.m53899n();
        int[] iArr = f14193aJ;
        int i = 0;
        while (true) {
            int length = n.length;
            if (i >= n.length) {
                n = this.f13973o.m53897p();
                length = n.length;
                i = 0;
            }
            while (true) {
                int readUnsignedByte = this.f14198aH.readUnsignedByte();
                if (readUnsignedByte == 39) {
                    this.f13973o.m53928a(i);
                    return JsonToken.VALUE_STRING;
                } else if (iArr[readUnsignedByte] != 0) {
                    int i2 = iArr[readUnsignedByte];
                    if (i2 == 1) {
                        readUnsignedByte = mo54327az();
                    } else if (i2 == 2) {
                        readUnsignedByte = m54409s(readUnsignedByte);
                    } else if (i2 == 3) {
                        readUnsignedByte = m54408t(readUnsignedByte);
                    } else if (i2 != 4) {
                        if (readUnsignedByte < 32) {
                            m54736d(readUnsignedByte, "string value");
                        }
                        m54414n(readUnsignedByte);
                    } else {
                        int u = m54407u(readUnsignedByte);
                        int i3 = i + 1;
                        n[i] = (char) (55296 | (u >> 10));
                        if (i3 >= n.length) {
                            n = this.f13973o.m53897p();
                            i3 = 0;
                        }
                        readUnsignedByte = 56320 | (u & 1023);
                        i = i3;
                    }
                    if (i >= n.length) {
                        n = this.f13973o.m53897p();
                        i = 0;
                    }
                    i++;
                    n[i] = (char) readUnsignedByte;
                } else {
                    int i4 = i + 1;
                    n[i] = (char) readUnsignedByte;
                    if (i4 >= length) {
                        i = i4;
                        break;
                    }
                    i = i4;
                }
            }
        }
    }

    /* renamed from: a */
    protected JsonToken m54457a(int i, boolean z) throws IOException {
        String str;
        while (i == 73) {
            i = this.f14198aH.readUnsignedByte();
            if (i != 78) {
                if (i != 110) {
                    break;
                }
                str = z ? "-Infinity" : "+Infinity";
            } else {
                str = z ? "-INF" : "+INF";
            }
            m54455a(str, 3);
            if (mo53951c(JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS)) {
                return m54778a(str, z ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY);
            }
            m54727j("Non-standard token '" + str + "': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow");
        }
        m54740b(i, "expected digit (0-9) to follow minus sign, for valid numeric value");
        return null;
    }

    /* renamed from: a */
    protected final void m54455a(String str, int i) throws IOException {
        int length = str.length();
        do {
            int readUnsignedByte = this.f14198aH.readUnsignedByte();
            if (readUnsignedByte != str.charAt(i)) {
                m54421e(readUnsignedByte, str.substring(0, i));
            }
            i++;
        } while (i < length);
        int readUnsignedByte2 = this.f14198aH.readUnsignedByte();
        if (!(readUnsignedByte2 < 48 || readUnsignedByte2 == 93 || readUnsignedByte2 == 125)) {
            m54454a(str, i, readUnsignedByte2);
        }
        this.f14199aI = readUnsignedByte2;
    }

    /* renamed from: a */
    private final void m54454a(String str, int i, int i2) throws IOException {
        char m = (char) m54415m(i2);
        if (Character.isJavaIdentifierPart(m)) {
            m54421e(m, str.substring(0, i));
        }
    }

    /* renamed from: aR */
    private final int m54440aR() throws IOException {
        int i = this.f14199aI;
        if (i < 0) {
            i = this.f14198aH.readUnsignedByte();
        } else {
            this.f14199aI = -1;
        }
        while (i <= 32) {
            if (i == 13 || i == 10) {
                this.f13966h++;
            }
            i = this.f14198aH.readUnsignedByte();
        }
        return (i == 47 || i == 35) ? m54410r(i) : i;
    }

    /* renamed from: aS */
    private final int m54439aS() throws IOException {
        int i = this.f14199aI;
        if (i < 0) {
            try {
                i = this.f14198aH.readUnsignedByte();
            } catch (EOFException unused) {
                return m54767ar();
            }
        } else {
            this.f14199aI = -1;
        }
        while (i <= 32) {
            if (i == 13 || i == 10) {
                this.f13966h++;
            }
            try {
                i = this.f14198aH.readUnsignedByte();
            } catch (EOFException unused2) {
                return m54767ar();
            }
        }
        return (i == 47 || i == 35) ? m54410r(i) : i;
    }

    /* renamed from: r */
    private final int m54410r(int i) throws IOException {
        while (true) {
            if (i > 32) {
                if (i == 47) {
                    m54437aU();
                } else if (i != 35 || !m54435aW()) {
                    break;
                }
            } else if (i == 13 || i == 10) {
                this.f13966h++;
            }
            i = this.f14198aH.readUnsignedByte();
        }
        return i;
    }

    /* renamed from: aT */
    private final int m54438aT() throws IOException {
        int i = this.f14199aI;
        if (i < 0) {
            i = this.f14198aH.readUnsignedByte();
        } else {
            this.f14199aI = -1;
        }
        if (i == 58) {
            int readUnsignedByte = this.f14198aH.readUnsignedByte();
            if (readUnsignedByte > 32) {
                return (readUnsignedByte == 47 || readUnsignedByte == 35) ? m54429b(readUnsignedByte, true) : readUnsignedByte;
            }
            if ((readUnsignedByte == 32 || readUnsignedByte == 9) && (readUnsignedByte = this.f14198aH.readUnsignedByte()) > 32) {
                return (readUnsignedByte == 47 || readUnsignedByte == 35) ? m54429b(readUnsignedByte, true) : readUnsignedByte;
            }
            return m54429b(readUnsignedByte, true);
        }
        if (i == 32 || i == 9) {
            i = this.f14198aH.readUnsignedByte();
        }
        if (i != 58) {
            return m54429b(i, false);
        }
        int readUnsignedByte2 = this.f14198aH.readUnsignedByte();
        if (readUnsignedByte2 > 32) {
            return (readUnsignedByte2 == 47 || readUnsignedByte2 == 35) ? m54429b(readUnsignedByte2, true) : readUnsignedByte2;
        }
        if ((readUnsignedByte2 == 32 || readUnsignedByte2 == 9) && (readUnsignedByte2 = this.f14198aH.readUnsignedByte()) > 32) {
            return (readUnsignedByte2 == 47 || readUnsignedByte2 == 35) ? m54429b(readUnsignedByte2, true) : readUnsignedByte2;
        }
        return m54429b(readUnsignedByte2, true);
    }

    /* renamed from: b */
    private final int m54429b(int i, boolean z) throws IOException {
        while (true) {
            if (i > 32) {
                if (i == 47) {
                    m54437aU();
                } else if (i != 35 || !m54435aW()) {
                    if (z) {
                        return i;
                    }
                    if (i != 58) {
                        m54737c(i, "was expecting a colon to separate field name and value");
                    }
                    z = true;
                }
            } else if (i == 13 || i == 10) {
                this.f13966h++;
            }
            i = this.f14198aH.readUnsignedByte();
        }
    }

    /* renamed from: aU */
    private final void m54437aU() throws IOException {
        if (!mo53951c(JsonParser.Feature.ALLOW_COMMENTS)) {
            m54737c(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        int readUnsignedByte = this.f14198aH.readUnsignedByte();
        if (readUnsignedByte == 47) {
            m54434aX();
        } else if (readUnsignedByte == 42) {
            m54436aV();
        } else {
            m54737c(readUnsignedByte, "was expecting either '*' or '/' for a comment");
        }
    }

    /* renamed from: aV */
    private final void m54436aV() throws IOException {
        int[] e = C4814a.m54124e();
        int readUnsignedByte = this.f14198aH.readUnsignedByte();
        while (true) {
            int i = e[readUnsignedByte];
            if (i != 0) {
                if (i == 2) {
                    m54433aY();
                } else if (i == 3) {
                    m54432aZ();
                } else if (i == 4) {
                    m54427ba();
                } else if (i == 10 || i == 13) {
                    this.f13966h++;
                } else if (i != 42) {
                    m54414n(readUnsignedByte);
                } else {
                    readUnsignedByte = this.f14198aH.readUnsignedByte();
                    if (readUnsignedByte == 47) {
                        return;
                    }
                }
            }
            readUnsignedByte = this.f14198aH.readUnsignedByte();
        }
    }

    /* renamed from: aW */
    private final boolean m54435aW() throws IOException {
        if (!mo53951c(JsonParser.Feature.ALLOW_YAML_COMMENTS)) {
            return false;
        }
        m54434aX();
        return true;
    }

    /* renamed from: aX */
    private final void m54434aX() throws IOException {
        int[] e = C4814a.m54124e();
        while (true) {
            int readUnsignedByte = this.f14198aH.readUnsignedByte();
            int i = e[readUnsignedByte];
            if (i != 0) {
                if (i == 2) {
                    m54433aY();
                } else if (i == 3) {
                    m54432aZ();
                } else if (i == 4) {
                    m54427ba();
                } else if (i == 10 || i == 13) {
                    break;
                } else if (i != 42 && i < 0) {
                    m54414n(readUnsignedByte);
                }
            }
        }
        this.f13966h++;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b
    /* renamed from: az */
    protected char mo54327az() throws IOException {
        int readUnsignedByte = this.f14198aH.readUnsignedByte();
        if (readUnsignedByte == 34 || readUnsignedByte == 47 || readUnsignedByte == 92) {
            return (char) readUnsignedByte;
        }
        if (readUnsignedByte == 98) {
            return '\b';
        }
        if (readUnsignedByte == 102) {
            return '\f';
        }
        if (readUnsignedByte == 110) {
            return '\n';
        }
        if (readUnsignedByte == 114) {
            return '\r';
        }
        if (readUnsignedByte == 116) {
            return '\t';
        }
        if (readUnsignedByte != 117) {
            return m54752a((char) m54415m(readUnsignedByte));
        }
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            int readUnsignedByte2 = this.f14198aH.readUnsignedByte();
            int a = C4814a.m54129a(readUnsignedByte2);
            if (a < 0) {
                m54737c(readUnsignedByte2, "expected a hex-digit for character escape sequence");
            }
            i = (i << 4) | a;
        }
        return (char) i;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected int m54415m(int r7) throws java.io.IOException {
        /*
            r6 = this;
            r7 = r7 & 255(0xff, float:3.57E-43)
            r0 = 127(0x7f, float:1.78E-43)
            if (r7 <= r0) goto L6e
            r0 = r7 & 224(0xe0, float:3.14E-43)
            r1 = 2
            r2 = 1
            r3 = 192(0xc0, float:2.69E-43)
            if (r0 != r3) goto L12
            r7 = r7 & 31
        L10:
            r0 = 1
            goto L2c
        L12:
            r0 = r7 & 240(0xf0, float:3.36E-43)
            r3 = 224(0xe0, float:3.14E-43)
            if (r0 != r3) goto L1c
            r7 = r7 & 15
            r0 = 2
            goto L2c
        L1c:
            r0 = r7 & 248(0xf8, float:3.48E-43)
            r3 = 240(0xf0, float:3.36E-43)
            if (r0 != r3) goto L26
            r7 = r7 & 7
            r0 = 3
            goto L2c
        L26:
            r0 = r7 & 255(0xff, float:3.57E-43)
            r6.m54413o(r0)
            goto L10
        L2c:
            java.io.DataInput r3 = r6.f14198aH
            int r3 = r3.readUnsignedByte()
            r4 = r3 & 192(0xc0, float:2.69E-43)
            r5 = 128(0x80, float:1.794E-43)
            if (r4 == r5) goto L3d
            r4 = r3 & 255(0xff, float:3.57E-43)
            r6.m54406v(r4)
        L3d:
            int r7 = r7 << 6
            r3 = r3 & 63
            r7 = r7 | r3
            if (r0 <= r2) goto L6e
            java.io.DataInput r2 = r6.f14198aH
            int r2 = r2.readUnsignedByte()
            r3 = r2 & 192(0xc0, float:2.69E-43)
            if (r3 == r5) goto L53
            r3 = r2 & 255(0xff, float:3.57E-43)
            r6.m54406v(r3)
        L53:
            int r7 = r7 << 6
            r2 = r2 & 63
            r7 = r7 | r2
            if (r0 <= r1) goto L6e
            java.io.DataInput r0 = r6.f14198aH
            int r0 = r0.readUnsignedByte()
            r1 = r0 & 192(0xc0, float:2.69E-43)
            if (r1 == r5) goto L69
            r1 = r0 & 255(0xff, float:3.57E-43)
            r6.m54406v(r1)
        L69:
            int r7 = r7 << 6
            r0 = r0 & 63
            r7 = r7 | r0
        L6e:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4791h.m54415m(int):int");
    }

    /* renamed from: s */
    private final int m54409s(int i) throws IOException {
        int readUnsignedByte = this.f14198aH.readUnsignedByte();
        if ((readUnsignedByte & 192) != 128) {
            m54406v(readUnsignedByte & 255);
        }
        return ((i & 31) << 6) | (readUnsignedByte & 63);
    }

    /* renamed from: t */
    private final int m54408t(int i) throws IOException {
        int i2 = i & 15;
        int readUnsignedByte = this.f14198aH.readUnsignedByte();
        if ((readUnsignedByte & 192) != 128) {
            m54406v(readUnsignedByte & 255);
        }
        int i3 = (i2 << 6) | (readUnsignedByte & 63);
        int readUnsignedByte2 = this.f14198aH.readUnsignedByte();
        if ((readUnsignedByte2 & 192) != 128) {
            m54406v(readUnsignedByte2 & 255);
        }
        return (i3 << 6) | (readUnsignedByte2 & 63);
    }

    /* renamed from: u */
    private final int m54407u(int i) throws IOException {
        int readUnsignedByte = this.f14198aH.readUnsignedByte();
        if ((readUnsignedByte & 192) != 128) {
            m54406v(readUnsignedByte & 255);
        }
        int i2 = ((i & 7) << 6) | (readUnsignedByte & 63);
        int readUnsignedByte2 = this.f14198aH.readUnsignedByte();
        if ((readUnsignedByte2 & 192) != 128) {
            m54406v(readUnsignedByte2 & 255);
        }
        int i3 = (i2 << 6) | (readUnsignedByte2 & 63);
        int readUnsignedByte3 = this.f14198aH.readUnsignedByte();
        if ((readUnsignedByte3 & 192) != 128) {
            m54406v(readUnsignedByte3 & 255);
        }
        return ((i3 << 6) | (readUnsignedByte3 & 63)) - 65536;
    }

    /* renamed from: aY */
    private final void m54433aY() throws IOException {
        int readUnsignedByte = this.f14198aH.readUnsignedByte();
        if ((readUnsignedByte & 192) != 128) {
            m54406v(readUnsignedByte & 255);
        }
    }

    /* renamed from: aZ */
    private final void m54432aZ() throws IOException {
        int readUnsignedByte = this.f14198aH.readUnsignedByte();
        if ((readUnsignedByte & 192) != 128) {
            m54406v(readUnsignedByte & 255);
        }
        int readUnsignedByte2 = this.f14198aH.readUnsignedByte();
        if ((readUnsignedByte2 & 192) != 128) {
            m54406v(readUnsignedByte2 & 255);
        }
    }

    /* renamed from: ba */
    private final void m54427ba() throws IOException {
        int readUnsignedByte = this.f14198aH.readUnsignedByte();
        if ((readUnsignedByte & 192) != 128) {
            m54406v(readUnsignedByte & 255);
        }
        int readUnsignedByte2 = this.f14198aH.readUnsignedByte();
        if ((readUnsignedByte2 & 192) != 128) {
            m54406v(readUnsignedByte2 & 255);
        }
        int readUnsignedByte3 = this.f14198aH.readUnsignedByte();
        if ((readUnsignedByte3 & 192) != 128) {
            m54406v(readUnsignedByte3 & 255);
        }
    }

    /* renamed from: e */
    protected void m54421e(int i, String str) throws IOException {
        m54458a(i, str, "'null', 'true', 'false' or NaN");
    }

    /* renamed from: a */
    protected void m54458a(int i, String str, String str2) throws IOException {
        StringBuilder sb = new StringBuilder(str);
        while (true) {
            char m = (char) m54415m(i);
            if (!Character.isJavaIdentifierPart(m)) {
                m54727j("Unrecognized token '" + sb.toString() + "': was expecting " + str2);
                return;
            }
            sb.append(m);
            i = this.f14198aH.readUnsignedByte();
        }
    }

    /* renamed from: n */
    protected void m54414n(int i) throws JsonParseException {
        if (i < 32) {
            m54732g(i);
        }
        m54413o(i);
    }

    /* renamed from: o */
    protected void m54413o(int i) throws JsonParseException {
        m54727j("Invalid UTF-8 start byte 0x" + Integer.toHexString(i));
    }

    /* renamed from: v */
    private void m54406v(int i) throws JsonParseException {
        m54727j("Invalid UTF-8 middle byte 0x" + Integer.toHexString(i));
    }

    /* renamed from: b */
    private static int[] m54428b(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        return Arrays.copyOf(iArr, iArr.length + i);
    }

    /* renamed from: c */
    protected final byte[] m54425c(Base64Variant base64Variant) throws IOException {
        int readUnsignedByte;
        C4832c as = m54766as();
        while (true) {
            int readUnsignedByte2 = this.f14198aH.readUnsignedByte();
            if (readUnsignedByte2 > 32) {
                int decodeBase64Char = base64Variant.decodeBase64Char(readUnsignedByte2);
                if (decodeBase64Char < 0) {
                    if (readUnsignedByte2 == 34) {
                        return as.m54011d();
                    }
                    decodeBase64Char = m54780a(base64Variant, readUnsignedByte2, 0);
                    if (decodeBase64Char < 0) {
                        continue;
                    }
                }
                int readUnsignedByte3 = this.f14198aH.readUnsignedByte();
                int decodeBase64Char2 = base64Variant.decodeBase64Char(readUnsignedByte3);
                if (decodeBase64Char2 < 0) {
                    decodeBase64Char2 = m54780a(base64Variant, readUnsignedByte3, 1);
                }
                int i = (decodeBase64Char << 6) | decodeBase64Char2;
                int readUnsignedByte4 = this.f14198aH.readUnsignedByte();
                int decodeBase64Char3 = base64Variant.decodeBase64Char(readUnsignedByte4);
                if (decodeBase64Char3 < 0) {
                    if (decodeBase64Char3 != -2) {
                        if (readUnsignedByte4 == 34) {
                            as.m54016a(i >> 4);
                            if (base64Variant.usesPadding()) {
                                m54759b(base64Variant);
                            }
                            return as.m54011d();
                        }
                        decodeBase64Char3 = m54780a(base64Variant, readUnsignedByte4, 2);
                    }
                    if (decodeBase64Char3 == -2) {
                        readUnsignedByte = this.f14198aH.readUnsignedByte();
                        if (base64Variant.usesPaddingChar(readUnsignedByte) || (readUnsignedByte == 92 && m54780a(base64Variant, readUnsignedByte, 3) == -2)) {
                            as.m54016a(i >> 4);
                        }
                    }
                }
                int i2 = (i << 6) | decodeBase64Char3;
                int readUnsignedByte5 = this.f14198aH.readUnsignedByte();
                int decodeBase64Char4 = base64Variant.decodeBase64Char(readUnsignedByte5);
                if (decodeBase64Char4 < 0) {
                    if (decodeBase64Char4 != -2) {
                        if (readUnsignedByte5 == 34) {
                            as.m54014b(i2 >> 2);
                            if (base64Variant.usesPadding()) {
                                m54759b(base64Variant);
                            }
                            return as.m54011d();
                        }
                        decodeBase64Char4 = m54780a(base64Variant, readUnsignedByte5, 3);
                    }
                    if (decodeBase64Char4 == -2) {
                        as.m54014b(i2 >> 2);
                    }
                }
                as.m54012c((i2 << 6) | decodeBase64Char4);
            }
        }
        throw m54779a(base64Variant, readUnsignedByte, 3, "expected padding character '" + base64Variant.getPaddingChar() + "'");
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b, com.fasterxml.jackson.core.JsonParser
    /* renamed from: j */
    public JsonLocation mo52550j() {
        return new JsonLocation(m54774aA(), -1L, -1L, this.f13969k, -1);
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b, com.fasterxml.jackson.core.JsonParser
    /* renamed from: k */
    public JsonLocation mo52549k() {
        return new JsonLocation(m54774aA(), -1L, -1L, this.f13966h, -1);
    }

    /* renamed from: w */
    private void m54405w(int i) throws JsonParseException {
        if (i == 93) {
            if (!this.f13971m.m54244b()) {
                m54783a(i, '}');
            }
            this.f13971m = this.f13971m.m54528p();
            this.f14034az = JsonToken.END_ARRAY;
        }
        if (i == 125) {
            if (!this.f13971m.m54241d()) {
                m54783a(i, ']');
            }
            this.f13971m = this.f13971m.m54528p();
            this.f14034az = JsonToken.END_OBJECT;
        }
    }
}
