package com.fasterxml.jackson.core.p165d;

import com.amazonaws.services.p092s3.internal.Constants;
import com.fasterxml.jackson.core.AbstractC4811g;
import com.fasterxml.jackson.core.AbstractC4813i;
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
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Writer;

/* renamed from: com.fasterxml.jackson.core.d.j */
/* loaded from: classes4.dex */
public class C4793j extends AbstractC4773b {

    /* renamed from: aB */
    static final byte f14225aB = 10;

    /* renamed from: aE */
    protected AbstractC4811g f14229aE;

    /* renamed from: aF */
    protected final C4796a f14230aF;

    /* renamed from: aG */
    protected int[] f14231aG = new int[16];

    /* renamed from: aH */
    protected boolean f14232aH;

    /* renamed from: aI */
    protected int f14233aI;

    /* renamed from: aJ */
    protected int f14234aJ;

    /* renamed from: aK */
    protected int f14235aK;

    /* renamed from: aL */
    protected InputStream f14236aL;

    /* renamed from: aM */
    protected byte[] f14237aM;

    /* renamed from: aN */
    protected boolean f14238aN;

    /* renamed from: aP */
    private int f14239aP;

    /* renamed from: aO */
    private static final int[] f14228aO = C4814a.m54127b();

    /* renamed from: aC */
    protected static final int[] f14226aC = C4814a.m54130a();

    /* renamed from: aD */
    protected static final int f14227aD = JsonParser.Feature.ALLOW_TRAILING_COMMA.getMask();

    /* renamed from: g */
    private static final int m54301g(int i, int i2) {
        return i2 == 4 ? i : i | ((-1) << (i2 << 3));
    }

    public C4793j(C4816c cVar, int i, InputStream inputStream, AbstractC4811g gVar, C4796a aVar, byte[] bArr, int i2, int i3, boolean z) {
        super(cVar, i);
        this.f14236aL = inputStream;
        this.f14229aE = gVar;
        this.f14230aF = aVar;
        this.f14237aM = bArr;
        this.f13963e = i2;
        this.f13964f = i3;
        this.f13967i = i2;
        this.f13965g = -i2;
        this.f14238aN = z;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public AbstractC4811g mo52570a() {
        return this.f14229aE;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public void mo52566a(AbstractC4811g gVar) {
        this.f14229aE = gVar;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public int mo54357a(OutputStream outputStream) throws IOException {
        int i = this.f13964f - this.f13963e;
        if (i < 1) {
            return 0;
        }
        outputStream.write(this.f14237aM, this.f13963e, i);
        return i;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: r_ */
    public Object mo53944r_() {
        return this.f14236aL;
    }

    /* renamed from: aJ */
    protected final boolean m54346aJ() throws IOException {
        byte[] bArr;
        int length;
        int i = this.f13964f;
        this.f13965g += this.f13964f;
        this.f13967i -= this.f13964f;
        this.f14233aI -= i;
        InputStream inputStream = this.f14236aL;
        if (inputStream == null || (length = (bArr = this.f14237aM).length) == 0) {
            return false;
        }
        int read = inputStream.read(bArr, 0, length);
        if (read > 0) {
            this.f13963e = 0;
            this.f13964f = read;
            return true;
        }
        mo54329ao();
        if (read == 0) {
            throw new IOException("InputStream.read() returned 0 characters when trying to read " + this.f14237aM.length + " bytes");
        }
        return false;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b
    /* renamed from: ao */
    protected void mo54329ao() throws IOException {
        if (this.f14236aL != null) {
            if (this.f13961c.m54106c() || mo53951c(JsonParser.Feature.AUTO_CLOSE_SOURCE)) {
                this.f14236aL.close();
            }
            this.f14236aL = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b
    /* renamed from: ap */
    public void mo54328ap() throws IOException {
        byte[] bArr;
        super.mo54328ap();
        this.f14230aF.m54218b();
        if (this.f14238aN && (bArr = this.f14237aM) != null) {
            this.f14237aM = f14009ab;
            this.f13961c.m54115a(bArr);
        }
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: G */
    public String mo52584G() throws IOException {
        if (this.f14034az != JsonToken.VALUE_STRING) {
            return m54306c(this.f14034az);
        }
        if (!this.f14232aH) {
            return this.f13973o.m53905h();
        }
        this.f14232aH = false;
        return m54341aO();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: b */
    public int mo53954b(Writer writer) throws IOException {
        JsonToken jsonToken = this.f14034az;
        if (jsonToken == JsonToken.VALUE_STRING) {
            if (this.f14232aH) {
                this.f14232aH = false;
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
            if (!this.f14232aH) {
                return this.f13973o.m53905h();
            }
            this.f14232aH = false;
            return m54341aO();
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
            if (!this.f14232aH) {
                return this.f13973o.m53905h();
            }
            this.f14232aH = false;
            return m54341aO();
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
    protected final String m54306c(JsonToken jsonToken) {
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
            } else if (this.f14232aH) {
                this.f14232aH = false;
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
        if (this.f14034az == null) {
            return 0;
        }
        int id = this.f14034az.m54793id();
        if (id == 5) {
            return this.f13971m.mo52522k().length();
        }
        if (id != 6) {
            if (!(id == 7 || id == 8)) {
                return this.f14034az.asCharArray().length;
            }
        } else if (this.f14232aH) {
            this.f14232aH = false;
            mo54347aD();
        }
        return this.f13973o.m53913d();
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
            boolean r0 = r3.f14232aH
            if (r0 == 0) goto L22
            r3.f14232aH = r1
            r3.mo54347aD()
        L22:
            com.fasterxml.jackson.core.util.h r0 = r3.f13973o
            int r0 = r0.m53911e()
            return r0
        L29:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4793j.mo52581J():int");
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b, com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public byte[] mo52569a(Base64Variant base64Variant) throws IOException {
        if (this.f14034az != JsonToken.VALUE_STRING && (this.f14034az != JsonToken.VALUE_EMBEDDED_OBJECT || this.f13977s == null)) {
            m54727j("Current token (" + this.f14034az + ") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary");
        }
        if (this.f14232aH) {
            try {
                this.f13977s = m54307c(base64Variant);
                this.f14232aH = false;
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
        if (!this.f14232aH || this.f14034az != JsonToken.VALUE_STRING) {
            byte[] a = mo52569a(base64Variant);
            outputStream.write(a);
            return a.length;
        }
        byte[] g = this.f13961c.m54097g();
        try {
            return m54359a(base64Variant, outputStream, g);
        } finally {
            this.f13961c.m54104c(g);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x012e, code lost:
        r16.f14232aH = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0130, code lost:
        if (r8 <= 0) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0132, code lost:
        r7 = r7 + r8;
        r18.write(r19, 0, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0136, code lost:
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:?, code lost:
        return r7;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected int m54359a(com.fasterxml.jackson.core.Base64Variant r17, java.io.OutputStream r18, byte[] r19) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4793j.m54359a(com.fasterxml.jackson.core.Base64Variant, java.io.OutputStream, byte[]):int");
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: n */
    public JsonToken mo52548n() throws IOException {
        JsonToken jsonToken;
        if (this.f14034az == JsonToken.FIELD_NAME) {
            return m54334aV();
        }
        this.f13978t = 0;
        if (this.f14232aH) {
            m54340aP();
        }
        int aZ = m54330aZ();
        if (aZ < 0) {
            close();
            this.f14034az = null;
            return null;
        }
        this.f13977s = null;
        if (aZ == 93) {
            m54310bl();
            JsonToken jsonToken2 = JsonToken.END_ARRAY;
            this.f14034az = jsonToken2;
            return jsonToken2;
        } else if (aZ == 125) {
            m54309bm();
            JsonToken jsonToken3 = JsonToken.END_OBJECT;
            this.f14034az = jsonToken3;
            return jsonToken3;
        } else {
            if (this.f13971m.m54526r()) {
                if (aZ != 44) {
                    m54737c(aZ, "was expecting comma to separate " + this.f13971m.m54239f() + " entries");
                }
                aZ = m54332aX();
                if ((this.f13926a & f14227aD) != 0 && (aZ == 93 || aZ == 125)) {
                    return m54366A(aZ);
                }
            }
            if (!this.f13971m.m54241d()) {
                m54312bj();
                return m54288r(aZ);
            }
            m54311bk();
            this.f13971m.m54532a(m54299j(aZ));
            this.f14034az = JsonToken.FIELD_NAME;
            int bb = m54320bb();
            m54312bj();
            if (bb == 34) {
                this.f14232aH = true;
                this.f13972n = JsonToken.VALUE_STRING;
                return this.f14034az;
            }
            if (bb == 45) {
                jsonToken = m54345aK();
            } else if (bb == 91) {
                jsonToken = JsonToken.START_ARRAY;
            } else if (bb == 102) {
                m54337aS();
                jsonToken = JsonToken.VALUE_FALSE;
            } else if (bb == 110) {
                m54336aT();
                jsonToken = JsonToken.VALUE_NULL;
            } else if (bb == 116) {
                m54338aR();
                jsonToken = JsonToken.VALUE_TRUE;
            } else if (bb != 123) {
                switch (bb) {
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
                        jsonToken = m54300i(bb);
                        break;
                    default:
                        jsonToken = m54295m(bb);
                        break;
                }
            } else {
                jsonToken = JsonToken.START_OBJECT;
            }
            this.f13972n = jsonToken;
            return this.f14034az;
        }
    }

    /* renamed from: r */
    private final JsonToken m54288r(int i) throws IOException {
        if (i == 34) {
            this.f14232aH = true;
            JsonToken jsonToken = JsonToken.VALUE_STRING;
            this.f14034az = jsonToken;
            return jsonToken;
        } else if (i == 45) {
            JsonToken aK = m54345aK();
            this.f14034az = aK;
            return aK;
        } else if (i == 91) {
            this.f13971m = this.f13971m.m54537a(this.f13969k, this.f13970l);
            JsonToken jsonToken2 = JsonToken.START_ARRAY;
            this.f14034az = jsonToken2;
            return jsonToken2;
        } else if (i == 102) {
            m54337aS();
            JsonToken jsonToken3 = JsonToken.VALUE_FALSE;
            this.f14034az = jsonToken3;
            return jsonToken3;
        } else if (i == 110) {
            m54336aT();
            JsonToken jsonToken4 = JsonToken.VALUE_NULL;
            this.f14034az = jsonToken4;
            return jsonToken4;
        } else if (i == 116) {
            m54338aR();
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
                    JsonToken i2 = m54300i(i);
                    this.f14034az = i2;
                    return i2;
                default:
                    JsonToken m = m54295m(i);
                    this.f14034az = m;
                    return m;
            }
        } else {
            this.f13971m = this.f13971m.m54531b(this.f13969k, this.f13970l);
            JsonToken jsonToken6 = JsonToken.START_OBJECT;
            this.f14034az = jsonToken6;
            return jsonToken6;
        }
    }

    /* renamed from: aV */
    private final JsonToken m54334aV() {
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
        if (this.f14232aH) {
            this.f14232aH = false;
            mo54347aD();
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public boolean mo54358a(AbstractC4813i iVar) throws IOException {
        int i = 0;
        this.f13978t = 0;
        if (this.f14034az == JsonToken.FIELD_NAME) {
            m54334aV();
            return false;
        }
        if (this.f14232aH) {
            m54340aP();
        }
        int aZ = m54330aZ();
        if (aZ < 0) {
            close();
            this.f14034az = null;
            return false;
        }
        this.f13977s = null;
        if (aZ == 93) {
            m54310bl();
            this.f14034az = JsonToken.END_ARRAY;
            return false;
        } else if (aZ == 125) {
            m54309bm();
            this.f14034az = JsonToken.END_OBJECT;
            return false;
        } else {
            if (this.f13971m.m54526r()) {
                if (aZ != 44) {
                    m54737c(aZ, "was expecting comma to separate " + this.f13971m.m54239f() + " entries");
                }
                aZ = m54332aX();
                if ((this.f13926a & f14227aD) != 0 && (aZ == 93 || aZ == 125)) {
                    m54366A(aZ);
                    return false;
                }
            }
            if (!this.f13971m.m54241d()) {
                m54312bj();
                m54288r(aZ);
                return false;
            }
            m54311bk();
            if (aZ == 34) {
                byte[] asQuotedUTF8 = iVar.asQuotedUTF8();
                int length = asQuotedUTF8.length;
                if (this.f13963e + length + 4 < this.f13964f) {
                    int i2 = this.f13963e + length;
                    if (this.f14237aM[i2] == 34) {
                        int i3 = this.f13963e;
                        while (i3 != i2) {
                            if (asQuotedUTF8[i] == this.f14237aM[i3]) {
                                i++;
                                i3++;
                            }
                        }
                        this.f13971m.m54532a(iVar.getValue());
                        m54286t(m54287s(i3 + 1));
                        return true;
                    }
                }
            }
            return m54362a(aZ, iVar);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: p */
    public String mo52547p() throws IOException {
        JsonToken jsonToken;
        this.f13978t = 0;
        if (this.f14034az == JsonToken.FIELD_NAME) {
            m54334aV();
            return null;
        }
        if (this.f14232aH) {
            m54340aP();
        }
        int aZ = m54330aZ();
        if (aZ < 0) {
            close();
            this.f14034az = null;
            return null;
        }
        this.f13977s = null;
        if (aZ == 93) {
            m54310bl();
            this.f14034az = JsonToken.END_ARRAY;
            return null;
        } else if (aZ == 125) {
            m54309bm();
            this.f14034az = JsonToken.END_OBJECT;
            return null;
        } else {
            if (this.f13971m.m54526r()) {
                if (aZ != 44) {
                    m54737c(aZ, "was expecting comma to separate " + this.f13971m.m54239f() + " entries");
                }
                aZ = m54332aX();
                if ((this.f13926a & f14227aD) != 0 && (aZ == 93 || aZ == 125)) {
                    m54366A(aZ);
                    return null;
                }
            }
            if (!this.f13971m.m54241d()) {
                m54312bj();
                m54288r(aZ);
                return null;
            }
            m54311bk();
            String j = m54299j(aZ);
            this.f13971m.m54532a(j);
            this.f14034az = JsonToken.FIELD_NAME;
            int bb = m54320bb();
            m54312bj();
            if (bb == 34) {
                this.f14232aH = true;
                this.f13972n = JsonToken.VALUE_STRING;
                return j;
            }
            if (bb == 45) {
                jsonToken = m54345aK();
            } else if (bb == 91) {
                jsonToken = JsonToken.START_ARRAY;
            } else if (bb == 102) {
                m54337aS();
                jsonToken = JsonToken.VALUE_FALSE;
            } else if (bb == 110) {
                m54336aT();
                jsonToken = JsonToken.VALUE_NULL;
            } else if (bb == 116) {
                m54338aR();
                jsonToken = JsonToken.VALUE_TRUE;
            } else if (bb != 123) {
                switch (bb) {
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
                        jsonToken = m54300i(bb);
                        break;
                    default:
                        jsonToken = m54295m(bb);
                        break;
                }
            } else {
                jsonToken = JsonToken.START_OBJECT;
            }
            this.f13972n = jsonToken;
            return j;
        }
    }

    /* renamed from: s */
    private final int m54287s(int i) throws IOException {
        int i2;
        int i3;
        byte[] bArr = this.f14237aM;
        int i4 = i + 1;
        byte b = bArr[i];
        if (b == 58) {
            int i5 = i4 + 1;
            byte b2 = bArr[i4];
            if (b2 > 32) {
                if (!(b2 == 47 || b2 == 35)) {
                    this.f13963e = i5;
                    return b2;
                }
            } else if (b2 == 32 || b2 == 9) {
                int i6 = i5 + 1;
                byte b3 = this.f14237aM[i5];
                if (b3 <= 32 || b3 == 47 || b3 == 35) {
                    i5 = i6;
                } else {
                    this.f13963e = i6;
                    return b3;
                }
            }
            this.f13963e = i5 - 1;
            return m54322b(true);
        }
        if (b == 32 || b == 9) {
            i2 = i4 + 1;
            b = this.f14237aM[i4];
        } else {
            i2 = i4;
        }
        if (b == 58) {
            int i7 = i2 + 1;
            byte b4 = this.f14237aM[i2];
            if (b4 > 32) {
                if (!(b4 == 47 || b4 == 35)) {
                    this.f13963e = i7;
                    return b4;
                }
            } else if (b4 == 32 || b4 == 9) {
                i3 = i7 + 1;
                byte b5 = this.f14237aM[i7];
                if (!(b5 <= 32 || b5 == 47 || b5 == 35)) {
                    this.f13963e = i3;
                    return b5;
                }
                this.f13963e = i3 - 1;
                return m54322b(true);
            }
            i3 = i7;
            this.f13963e = i3 - 1;
            return m54322b(true);
        }
        this.f13963e = i2 - 1;
        return m54322b(false);
    }

    /* renamed from: t */
    private final void m54286t(int i) throws IOException {
        this.f14034az = JsonToken.FIELD_NAME;
        m54312bj();
        if (i == 34) {
            this.f14232aH = true;
            this.f13972n = JsonToken.VALUE_STRING;
        } else if (i == 45) {
            this.f13972n = m54345aK();
        } else if (i == 91) {
            this.f13972n = JsonToken.START_ARRAY;
        } else if (i == 102) {
            m54337aS();
            this.f13972n = JsonToken.VALUE_FALSE;
        } else if (i == 110) {
            m54336aT();
            this.f13972n = JsonToken.VALUE_NULL;
        } else if (i == 116) {
            m54338aR();
            this.f13972n = JsonToken.VALUE_TRUE;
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
                    this.f13972n = m54300i(i);
                    return;
                default:
                    this.f13972n = m54295m(i);
                    return;
            }
        } else {
            this.f13972n = JsonToken.START_OBJECT;
        }
    }

    /* renamed from: a */
    private final boolean m54362a(int i, AbstractC4813i iVar) throws IOException {
        JsonToken jsonToken;
        String j = m54299j(i);
        this.f13971m.m54532a(j);
        boolean equals = j.equals(iVar.getValue());
        this.f14034az = JsonToken.FIELD_NAME;
        int bb = m54320bb();
        m54312bj();
        if (bb == 34) {
            this.f14232aH = true;
            this.f13972n = JsonToken.VALUE_STRING;
            return equals;
        }
        if (bb == 45) {
            jsonToken = m54345aK();
        } else if (bb == 91) {
            jsonToken = JsonToken.START_ARRAY;
        } else if (bb == 102) {
            m54337aS();
            jsonToken = JsonToken.VALUE_FALSE;
        } else if (bb == 110) {
            m54336aT();
            jsonToken = JsonToken.VALUE_NULL;
        } else if (bb == 116) {
            m54338aR();
            jsonToken = JsonToken.VALUE_TRUE;
        } else if (bb != 123) {
            switch (bb) {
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
                    jsonToken = m54300i(bb);
                    break;
                default:
                    jsonToken = m54295m(bb);
                    break;
            }
        } else {
            jsonToken = JsonToken.START_OBJECT;
        }
        this.f13972n = jsonToken;
        return equals;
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
            } else if (!this.f14232aH) {
                return this.f13973o.m53905h();
            } else {
                this.f14232aH = false;
                return m54341aO();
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
    protected JsonToken m54300i(int i) throws IOException {
        char[] n = this.f13973o.m53899n();
        if (i == 48) {
            i = m54333aW();
        }
        n[0] = (char) i;
        int min = Math.min(this.f13964f, (this.f13963e + n.length) - 1);
        int i2 = 1;
        int i3 = 1;
        while (this.f13963e < min) {
            byte[] bArr = this.f14237aM;
            int i4 = this.f13963e;
            this.f13963e = i4 + 1;
            int i5 = bArr[i4] & 255;
            if (i5 >= 48 && i5 <= 57) {
                i3++;
                i2++;
                n[i2] = (char) i5;
            } else if (i5 == 46 || i5 == 101 || i5 == 69) {
                return m54352a(n, i2, i5, false, i3);
            } else {
                this.f13963e--;
                this.f13973o.m53928a(i2);
                if (this.f13971m.m54242c()) {
                    m54285u(i5);
                }
                return m54777a(false, i3);
            }
        }
        return m54351a(n, i2, false, i3);
    }

    /* renamed from: aK */
    protected JsonToken m54345aK() throws IOException {
        char[] n = this.f13973o.m53899n();
        n[0] = '-';
        if (this.f13963e >= this.f13964f) {
            m54342aN();
        }
        byte[] bArr = this.f14237aM;
        int i = this.f13963e;
        this.f13963e = i + 1;
        int i2 = bArr[i] & 255;
        if (i2 <= 48) {
            if (i2 != 48) {
                return m54361a(i2, true);
            }
            i2 = m54333aW();
        } else if (i2 > 57) {
            return m54361a(i2, true);
        }
        int i3 = 2;
        n[1] = (char) i2;
        int min = Math.min(this.f13964f, (this.f13963e + n.length) - 2);
        int i4 = 1;
        while (this.f13963e < min) {
            byte[] bArr2 = this.f14237aM;
            int i5 = this.f13963e;
            this.f13963e = i5 + 1;
            int i6 = bArr2[i5] & 255;
            if (i6 >= 48 && i6 <= 57) {
                i4++;
                i3++;
                n[i3] = (char) i6;
            } else if (i6 == 46 || i6 == 101 || i6 == 69) {
                return m54352a(n, i3, i6, true, i4);
            } else {
                this.f13963e--;
                this.f13973o.m53928a(i3);
                if (this.f13971m.m54242c()) {
                    m54285u(i6);
                }
                return m54777a(true, i4);
            }
        }
        return m54351a(n, i3, true, i4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
        if (r3 == 46) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
        if (r3 == 101) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
        if (r3 != 69) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004f, code lost:
        r6.f13963e--;
        r6.f13973o.m53928a(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
        if (r6.f13971m.m54242c() == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0062, code lost:
        r7 = r6.f14237aM;
        r8 = r6.f13963e;
        r6.f13963e = r8 + 1;
        m54285u(r7[r8] & 255);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0075, code lost:
        return m54777a(r9, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007c, code lost:
        return m54352a(r1, r2, r3, r9, r5);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final com.fasterxml.jackson.core.JsonToken m54351a(char[] r7, int r8, boolean r9, int r10) throws java.io.IOException {
        /*
            r6 = this;
            r1 = r7
            r2 = r8
            r5 = r10
        L3:
            int r7 = r6.f13963e
            int r8 = r6.f13964f
            if (r7 < r8) goto L19
            boolean r7 = r6.m54346aJ()
            if (r7 != 0) goto L19
            com.fasterxml.jackson.core.util.h r7 = r6.f13973o
            r7.m53928a(r2)
            com.fasterxml.jackson.core.JsonToken r7 = r6.m54777a(r9, r5)
            return r7
        L19:
            byte[] r7 = r6.f14237aM
            int r8 = r6.f13963e
            int r10 = r8 + 1
            r6.f13963e = r10
            r7 = r7[r8]
            r3 = r7 & 255(0xff, float:3.57E-43)
            r7 = 57
            if (r3 > r7) goto L42
            r7 = 48
            if (r3 >= r7) goto L2e
            goto L42
        L2e:
            int r7 = r1.length
            if (r2 < r7) goto L39
            com.fasterxml.jackson.core.util.h r7 = r6.f13973o
            char[] r7 = r7.m53897p()
            r2 = 0
            r1 = r7
        L39:
            int r7 = r2 + 1
            char r8 = (char) r3
            r1[r2] = r8
            int r5 = r5 + 1
            r2 = r7
            goto L3
        L42:
            r7 = 46
            if (r3 == r7) goto L76
            r7 = 101(0x65, float:1.42E-43)
            if (r3 == r7) goto L76
            r7 = 69
            if (r3 != r7) goto L4f
            goto L76
        L4f:
            int r7 = r6.f13963e
            int r7 = r7 + (-1)
            r6.f13963e = r7
            com.fasterxml.jackson.core.util.h r7 = r6.f13973o
            r7.m53928a(r2)
            com.fasterxml.jackson.core.d.d r7 = r6.f13971m
            boolean r7 = r7.m54242c()
            if (r7 == 0) goto L71
            byte[] r7 = r6.f14237aM
            int r8 = r6.f13963e
            int r10 = r8 + 1
            r6.f13963e = r10
            r7 = r7[r8]
            r7 = r7 & 255(0xff, float:3.57E-43)
            r6.m54285u(r7)
        L71:
            com.fasterxml.jackson.core.JsonToken r7 = r6.m54777a(r9, r5)
            return r7
        L76:
            r0 = r6
            r4 = r9
            com.fasterxml.jackson.core.JsonToken r7 = r0.m54352a(r1, r2, r3, r4, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4793j.m54351a(char[], int, boolean, int):com.fasterxml.jackson.core.JsonToken");
    }

    /* renamed from: aW */
    private final int m54333aW() throws IOException {
        int i;
        if ((this.f13963e >= this.f13964f && !m54346aJ()) || (i = this.f14237aM[this.f13963e] & 255) < 48 || i > 57) {
            return 48;
        }
        if (!mo53951c(JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS)) {
            m54733f("Leading zeroes not allowed");
        }
        this.f13963e++;
        if (i == 48) {
            do {
                if (this.f13963e >= this.f13964f && !m54346aJ()) {
                    break;
                }
                i = this.f14237aM[this.f13963e] & 255;
                if (i < 48 || i > 57) {
                    return 48;
                }
                this.f13963e++;
            } while (i == 48);
        }
        return i;
    }

    /* renamed from: a */
    private final JsonToken m54352a(char[] cArr, int i, int i2, boolean z, int i3) throws IOException {
        boolean z2;
        int i4;
        int i5 = 0;
        if (i2 == 46) {
            if (i >= cArr.length) {
                cArr = this.f13973o.m53897p();
                i = 0;
            }
            i++;
            cArr[i] = (char) i2;
            int i6 = i2;
            char[] cArr2 = cArr;
            int i7 = 0;
            while (true) {
                if (this.f13963e >= this.f13964f && !m54346aJ()) {
                    z2 = true;
                    break;
                }
                byte[] bArr = this.f14237aM;
                int i8 = this.f13963e;
                this.f13963e = i8 + 1;
                i6 = bArr[i8] & 255;
                if (i6 < 48 || i6 > 57) {
                    break;
                }
                i7++;
                if (i >= cArr2.length) {
                    cArr2 = this.f13973o.m53897p();
                    i = 0;
                }
                i++;
                cArr2[i] = (char) i6;
            }
            z2 = false;
            if (i7 == 0) {
                m54740b(i6, "Decimal point not followed by a digit");
            }
            i2 = i6;
            i4 = i7;
            cArr = cArr2;
        } else {
            i4 = 0;
            z2 = false;
        }
        if (i2 == 101 || i2 == 69) {
            if (i >= cArr.length) {
                cArr = this.f13973o.m53897p();
                i = 0;
            }
            int i9 = i + 1;
            cArr[i] = (char) i2;
            if (this.f13963e >= this.f13964f) {
                m54342aN();
            }
            byte[] bArr2 = this.f14237aM;
            int i10 = this.f13963e;
            this.f13963e = i10 + 1;
            int i11 = bArr2[i10] & 255;
            if (i11 == 45 || i11 == 43) {
                if (i9 >= cArr.length) {
                    cArr = this.f13973o.m53897p();
                    i9 = 0;
                }
                i9++;
                cArr[i9] = (char) i11;
                if (this.f13963e >= this.f13964f) {
                    m54342aN();
                }
                byte[] bArr3 = this.f14237aM;
                int i12 = this.f13963e;
                this.f13963e = i12 + 1;
                i11 = bArr3[i12] & 255;
            }
            i2 = i11;
            char[] cArr3 = cArr;
            int i13 = 0;
            while (i2 >= 48 && i2 <= 57) {
                i13++;
                if (i9 >= cArr3.length) {
                    cArr3 = this.f13973o.m53897p();
                    i9 = 0;
                }
                int i14 = i9 + 1;
                cArr3[i9] = (char) i2;
                if (this.f13963e >= this.f13964f && !m54346aJ()) {
                    i5 = i13;
                    i = i14;
                    z2 = true;
                    break;
                }
                byte[] bArr4 = this.f14237aM;
                int i15 = this.f13963e;
                this.f13963e = i15 + 1;
                i2 = bArr4[i15] & 255;
                i9 = i14;
            }
            i5 = i13;
            i = i9;
            if (i5 == 0) {
                m54740b(i2, "Exponent indicator not followed by a digit");
            }
        }
        if (!z2) {
            this.f13963e--;
            if (this.f13971m.m54242c()) {
                m54285u(i2);
            }
        }
        this.f13973o.m53928a(i);
        return m54757b(z, i3, i4, i5);
    }

    /* renamed from: u */
    private final void m54285u(int i) throws IOException {
        this.f13963e++;
        if (i == 9) {
            return;
        }
        if (i == 10) {
            this.f13966h++;
            this.f13967i = this.f13963e;
        } else if (i == 13) {
            m54335aU();
        } else if (i != 32) {
            m54734f(i);
        }
    }

    /* renamed from: j */
    protected final String m54299j(int i) throws IOException {
        if (i != 34) {
            return m54297l(i);
        }
        if (this.f13963e + 13 > this.f13964f) {
            return m54344aL();
        }
        byte[] bArr = this.f14237aM;
        int[] iArr = f14226aC;
        int i2 = this.f13963e;
        this.f13963e = i2 + 1;
        int i3 = bArr[i2] & 255;
        if (iArr[i3] != 0) {
            return i3 == 34 ? "" : m54325b(0, i3, 0);
        }
        int i4 = this.f13963e;
        this.f13963e = i4 + 1;
        int i5 = bArr[i4] & 255;
        if (iArr[i5] == 0) {
            int i6 = (i3 << 8) | i5;
            int i7 = this.f13963e;
            this.f13963e = i7 + 1;
            int i8 = bArr[i7] & 255;
            if (iArr[i8] == 0) {
                int i9 = (i6 << 8) | i8;
                int i10 = this.f13963e;
                this.f13963e = i10 + 1;
                int i11 = bArr[i10] & 255;
                if (iArr[i11] == 0) {
                    int i12 = (i9 << 8) | i11;
                    int i13 = this.f13963e;
                    this.f13963e = i13 + 1;
                    int i14 = bArr[i13] & 255;
                    if (iArr[i14] == 0) {
                        this.f14239aP = i12;
                        return m54298k(i14);
                    } else if (i14 == 34) {
                        return m54302f(i12, 4);
                    } else {
                        return m54325b(i12, i14, 4);
                    }
                } else if (i11 == 34) {
                    return m54302f(i9, 3);
                } else {
                    return m54325b(i9, i11, 3);
                }
            } else if (i8 == 34) {
                return m54302f(i6, 2);
            } else {
                return m54325b(i6, i8, 2);
            }
        } else if (i5 == 34) {
            return m54302f(i3, 1);
        } else {
            return m54325b(i3, i5, 1);
        }
    }

    /* renamed from: k */
    protected final String m54298k(int i) throws IOException {
        byte[] bArr = this.f14237aM;
        int[] iArr = f14226aC;
        int i2 = this.f13963e;
        this.f13963e = i2 + 1;
        int i3 = bArr[i2] & 255;
        if (iArr[i3] == 0) {
            int i4 = (i << 8) | i3;
            int i5 = this.f13963e;
            this.f13963e = i5 + 1;
            int i6 = bArr[i5] & 255;
            if (iArr[i6] == 0) {
                int i7 = (i4 << 8) | i6;
                int i8 = this.f13963e;
                this.f13963e = i8 + 1;
                int i9 = bArr[i8] & 255;
                if (iArr[i9] == 0) {
                    int i10 = (i7 << 8) | i9;
                    int i11 = this.f13963e;
                    this.f13963e = i11 + 1;
                    int i12 = bArr[i11] & 255;
                    if (iArr[i12] == 0) {
                        return m54304d(i12, i10);
                    }
                    if (i12 == 34) {
                        return m54308c(this.f14239aP, i10, 4);
                    }
                    return m54364a(this.f14239aP, i10, i12, 4);
                } else if (i9 == 34) {
                    return m54308c(this.f14239aP, i7, 3);
                } else {
                    return m54364a(this.f14239aP, i7, i9, 3);
                }
            } else if (i6 == 34) {
                return m54308c(this.f14239aP, i4, 2);
            } else {
                return m54364a(this.f14239aP, i4, i6, 2);
            }
        } else if (i3 == 34) {
            return m54308c(this.f14239aP, i, 1);
        } else {
            return m54364a(this.f14239aP, i, i3, 1);
        }
    }

    /* renamed from: d */
    protected final String m54304d(int i, int i2) throws IOException {
        byte[] bArr = this.f14237aM;
        int[] iArr = f14226aC;
        int i3 = this.f13963e;
        this.f13963e = i3 + 1;
        int i4 = bArr[i3] & 255;
        if (iArr[i4] == 0) {
            int i5 = (i << 8) | i4;
            int i6 = this.f13963e;
            this.f13963e = i6 + 1;
            int i7 = bArr[i6] & 255;
            if (iArr[i7] == 0) {
                int i8 = (i5 << 8) | i7;
                int i9 = this.f13963e;
                this.f13963e = i9 + 1;
                int i10 = bArr[i9] & 255;
                if (iArr[i10] == 0) {
                    int i11 = (i8 << 8) | i10;
                    int i12 = this.f13963e;
                    this.f13963e = i12 + 1;
                    int i13 = bArr[i12] & 255;
                    if (iArr[i13] == 0) {
                        return m54365a(i13, i2, i11);
                    }
                    if (i13 == 34) {
                        return m54324b(this.f14239aP, i2, i11, 4);
                    }
                    return m54363a(this.f14239aP, i2, i11, i13, 4);
                } else if (i10 == 34) {
                    return m54324b(this.f14239aP, i2, i8, 3);
                } else {
                    return m54363a(this.f14239aP, i2, i8, i10, 3);
                }
            } else if (i7 == 34) {
                return m54324b(this.f14239aP, i2, i5, 2);
            } else {
                return m54363a(this.f14239aP, i2, i5, i7, 2);
            }
        } else if (i4 == 34) {
            return m54324b(this.f14239aP, i2, i, 1);
        } else {
            return m54363a(this.f14239aP, i2, i, i4, 1);
        }
    }

    /* renamed from: a */
    protected final String m54365a(int i, int i2, int i3) throws IOException {
        int[] iArr = this.f14231aG;
        iArr[0] = this.f14239aP;
        iArr[1] = i2;
        iArr[2] = i3;
        byte[] bArr = this.f14237aM;
        int[] iArr2 = f14226aC;
        int i4 = i;
        int i5 = 3;
        while (this.f13963e + 4 <= this.f13964f) {
            int i6 = this.f13963e;
            this.f13963e = i6 + 1;
            int i7 = bArr[i6] & 255;
            if (iArr2[i7] == 0) {
                int i8 = i7 | (i4 << 8);
                int i9 = this.f13963e;
                this.f13963e = i9 + 1;
                int i10 = bArr[i9] & 255;
                if (iArr2[i10] == 0) {
                    int i11 = (i8 << 8) | i10;
                    int i12 = this.f13963e;
                    this.f13963e = i12 + 1;
                    int i13 = bArr[i12] & 255;
                    if (iArr2[i13] == 0) {
                        int i14 = (i11 << 8) | i13;
                        int i15 = this.f13963e;
                        this.f13963e = i15 + 1;
                        i4 = bArr[i15] & 255;
                        if (iArr2[i4] == 0) {
                            int[] iArr3 = this.f14231aG;
                            if (i5 >= iArr3.length) {
                                this.f14231aG = m54775a(iArr3, i5);
                            }
                            i5++;
                            this.f14231aG[i5] = i14;
                        } else if (i4 == 34) {
                            return m54349a(this.f14231aG, i5, i14, 4);
                        } else {
                            return m54348a(this.f14231aG, i5, i14, i4, 4);
                        }
                    } else if (i13 == 34) {
                        return m54349a(this.f14231aG, i5, i11, 3);
                    } else {
                        return m54348a(this.f14231aG, i5, i11, i13, 3);
                    }
                } else if (i10 == 34) {
                    return m54349a(this.f14231aG, i5, i8, 2);
                } else {
                    return m54348a(this.f14231aG, i5, i8, i10, 2);
                }
            } else if (i7 == 34) {
                return m54349a(this.f14231aG, i5, i4, 1);
            } else {
                return m54348a(this.f14231aG, i5, i4, i7, 1);
            }
        }
        return m54348a(this.f14231aG, i5, 0, i4, 0);
    }

    /* renamed from: aL */
    protected String m54344aL() throws IOException {
        if (this.f13963e >= this.f13964f && !m54346aJ()) {
            m54751a(": was expecting closing '\"' for name", JsonToken.FIELD_NAME);
        }
        byte[] bArr = this.f14237aM;
        int i = this.f13963e;
        this.f13963e = i + 1;
        int i2 = bArr[i] & 255;
        return i2 == 34 ? "" : m54348a(this.f14231aG, 0, 0, i2, 0);
    }

    /* renamed from: b */
    private final String m54325b(int i, int i2, int i3) throws IOException {
        return m54348a(this.f14231aG, 0, i, i2, i3);
    }

    /* renamed from: a */
    private final String m54364a(int i, int i2, int i3, int i4) throws IOException {
        int[] iArr = this.f14231aG;
        iArr[0] = i;
        return m54348a(iArr, 1, i2, i3, i4);
    }

    /* renamed from: a */
    private final String m54363a(int i, int i2, int i3, int i4, int i5) throws IOException {
        int[] iArr = this.f14231aG;
        iArr[0] = i;
        iArr[1] = i2;
        return m54348a(iArr, 2, i3, i4, i5);
    }

    /* renamed from: a */
    protected final String m54348a(int[] iArr, int i, int i2, int i3, int i4) throws IOException {
        int[] iArr2 = f14226aC;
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
                            iArr = m54775a(iArr, iArr.length);
                            this.f14231aG = iArr;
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
                                iArr = m54775a(iArr, iArr.length);
                                this.f14231aG = iArr;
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
                    iArr = m54775a(iArr, iArr.length);
                    this.f14231aG = iArr;
                }
                i++;
                iArr[i] = i2;
                i2 = i3;
                i4 = 1;
            }
            if (this.f13963e >= this.f13964f && !m54346aJ()) {
                m54751a(" in field name", JsonToken.FIELD_NAME);
            }
            byte[] bArr = this.f14237aM;
            int i7 = this.f13963e;
            this.f13963e = i7 + 1;
            i3 = bArr[i7] & 255;
        }
        if (i4 > 0) {
            if (i >= iArr.length) {
                iArr = m54775a(iArr, iArr.length);
                this.f14231aG = iArr;
            }
            i++;
            iArr[i] = m54301g(i2, i4);
        }
        String a = this.f14230aF.m54220a(iArr, i);
        return a == null ? m54350a(iArr, i, i4) : a;
    }

    /* renamed from: l */
    protected String m54297l(int i) throws IOException {
        if (i == 39 && mo53951c(JsonParser.Feature.ALLOW_SINGLE_QUOTES)) {
            return m54343aM();
        }
        if (!mo53951c(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES)) {
            m54737c((char) m54294n(i), "was expecting double-quote to start field name");
        }
        int[] d = C4814a.m54125d();
        if (d[i] != 0) {
            m54737c(i, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        int[] iArr = this.f14231aG;
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i2 < 4) {
                i2++;
                i5 = (i5 << 8) | i3;
            } else {
                if (i4 >= iArr.length) {
                    iArr = m54775a(iArr, iArr.length);
                    this.f14231aG = iArr;
                }
                i4++;
                iArr[i4] = i5;
                i5 = i3;
                i2 = 1;
            }
            if (this.f13963e >= this.f13964f && !m54346aJ()) {
                m54751a(" in field name", JsonToken.FIELD_NAME);
            }
            i3 = this.f14237aM[this.f13963e] & 255;
            if (d[i3] != 0) {
                break;
            }
            this.f13963e++;
        }
        if (i2 > 0) {
            if (i4 >= iArr.length) {
                int[] a = m54775a(iArr, iArr.length);
                this.f14231aG = a;
                iArr = a;
            }
            i4++;
            iArr[i4] = i5;
        }
        String a2 = this.f14230aF.m54220a(iArr, i4);
        return a2 == null ? m54350a(iArr, i4, i2) : a2;
    }

    /* renamed from: aM */
    protected String m54343aM() throws IOException {
        int i;
        if (this.f13963e >= this.f13964f && !m54346aJ()) {
            m54751a(": was expecting closing ''' for field name", JsonToken.FIELD_NAME);
        }
        byte[] bArr = this.f14237aM;
        int i2 = this.f13963e;
        this.f13963e = i2 + 1;
        int i3 = bArr[i2] & 255;
        if (i3 == 39) {
            return "";
        }
        int[] iArr = this.f14231aG;
        int[] iArr2 = f14226aC;
        int[] iArr3 = iArr;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i3 != 39) {
            if (!(iArr2[i3] == 0 || i3 == 34)) {
                if (i3 != 92) {
                    m54736d(i3, "name");
                } else {
                    i3 = mo54327az();
                }
                if (i3 > 127) {
                    if (i4 >= 4) {
                        if (i5 >= iArr3.length) {
                            iArr3 = m54775a(iArr3, iArr3.length);
                            this.f14231aG = iArr3;
                        }
                        i5++;
                        iArr3[i5] = i6;
                        i4 = 0;
                        i6 = 0;
                    }
                    if (i3 < 2048) {
                        i6 = (i6 << 8) | (i3 >> 6) | 192;
                        i4++;
                    } else {
                        int i7 = (i6 << 8) | (i3 >> 12) | 224;
                        int i8 = i4 + 1;
                        if (i8 >= 4) {
                            if (i5 >= iArr3.length) {
                                int[] a = m54775a(iArr3, iArr3.length);
                                this.f14231aG = a;
                                iArr3 = a;
                            }
                            i5++;
                            iArr3[i5] = i7;
                            i8 = 0;
                            i7 = 0;
                        }
                        i6 = (i7 << 8) | ((i3 >> 6) & 63) | 128;
                        i4 = i8 + 1;
                    }
                    i3 = (i3 & 63) | 128;
                }
            }
            if (i4 < 4) {
                i4++;
                i6 = i3 | (i6 << 8);
            } else {
                if (i5 >= iArr3.length) {
                    iArr3 = m54775a(iArr3, iArr3.length);
                    this.f14231aG = iArr3;
                }
                i5++;
                iArr3[i5] = i6;
                i6 = i3;
                i4 = 1;
            }
            if (this.f13963e >= this.f13964f && !m54346aJ()) {
                m54751a(" in field name", JsonToken.FIELD_NAME);
            }
            byte[] bArr2 = this.f14237aM;
            int i9 = this.f13963e;
            this.f13963e = i9 + 1;
            i3 = bArr2[i9] & 255;
        }
        if (i4 > 0) {
            if (i5 >= iArr3.length) {
                int[] a2 = m54775a(iArr3, iArr3.length);
                this.f14231aG = a2;
                iArr3 = a2;
            }
            i = i5 + 1;
            iArr3[i5] = m54301g(i6, i4);
        } else {
            i = i5;
        }
        String a3 = this.f14230aF.m54220a(iArr3, i);
        return a3 == null ? m54350a(iArr3, i, i4) : a3;
    }

    /* renamed from: f */
    private final String m54302f(int i, int i2) throws JsonParseException {
        int g = m54301g(i, i2);
        String c = this.f14230aF.m54210c(g);
        if (c != null) {
            return c;
        }
        int[] iArr = this.f14231aG;
        iArr[0] = g;
        return m54350a(iArr, 1, i2);
    }

    /* renamed from: c */
    private final String m54308c(int i, int i2, int i3) throws JsonParseException {
        int g = m54301g(i2, i3);
        String a = this.f14230aF.m54231a(i, g);
        if (a != null) {
            return a;
        }
        int[] iArr = this.f14231aG;
        iArr[0] = i;
        iArr[1] = g;
        return m54350a(iArr, 2, i3);
    }

    /* renamed from: b */
    private final String m54324b(int i, int i2, int i3, int i4) throws JsonParseException {
        int g = m54301g(i3, i4);
        String a = this.f14230aF.m54230a(i, i2, g);
        if (a != null) {
            return a;
        }
        int[] iArr = this.f14231aG;
        iArr[0] = i;
        iArr[1] = i2;
        iArr[2] = m54301g(g, i4);
        return m54350a(iArr, 3, i4);
    }

    /* renamed from: a */
    private final String m54349a(int[] iArr, int i, int i2, int i3) throws JsonParseException {
        if (i >= iArr.length) {
            iArr = m54775a(iArr, iArr.length);
            this.f14231aG = iArr;
        }
        int i4 = i + 1;
        iArr[i] = m54301g(i2, i3);
        String a = this.f14230aF.m54220a(iArr, i4);
        return a == null ? m54350a(iArr, i4, i3) : a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e3  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String m54350a(int[] r17, int r18, int r19) throws com.fasterxml.jackson.core.JsonParseException {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4793j.m54350a(int[], int, int):java.lang.String");
    }

    /* renamed from: aN */
    protected void m54342aN() throws IOException {
        if (!m54346aJ()) {
            m54743aG();
        }
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b
    /* renamed from: aD */
    protected void mo54347aD() throws IOException {
        int i = this.f13963e;
        if (i >= this.f13964f) {
            m54342aN();
            i = this.f13963e;
        }
        int i2 = 0;
        char[] n = this.f13973o.m53899n();
        int[] iArr = f14228aO;
        int min = Math.min(this.f13964f, n.length + i);
        byte[] bArr = this.f14237aM;
        while (true) {
            if (i >= min) {
                break;
            }
            int i3 = bArr[i] & 255;
            if (iArr[i3] == 0) {
                i++;
                i2++;
                n[i2] = (char) i3;
            } else if (i3 == 34) {
                this.f13963e = i + 1;
                this.f13973o.m53928a(i2);
                return;
            }
        }
        this.f13963e = i;
        m54353a(n, i2);
    }

    /* renamed from: aO */
    protected String m54341aO() throws IOException {
        int i = this.f13963e;
        if (i >= this.f13964f) {
            m54342aN();
            i = this.f13963e;
        }
        int i2 = 0;
        char[] n = this.f13973o.m53899n();
        int[] iArr = f14228aO;
        int min = Math.min(this.f13964f, n.length + i);
        byte[] bArr = this.f14237aM;
        while (true) {
            if (i >= min) {
                break;
            }
            int i3 = bArr[i] & 255;
            if (iArr[i3] == 0) {
                i++;
                i2++;
                n[i2] = (char) i3;
            } else if (i3 == 34) {
                this.f13963e = i + 1;
                return this.f13973o.m53920b(i2);
            }
        }
        this.f13963e = i;
        m54353a(n, i2);
        return this.f13973o.m53905h();
    }

    /* renamed from: a */
    private final void m54353a(char[] cArr, int i) throws IOException {
        int[] iArr = f14228aO;
        byte[] bArr = this.f14237aM;
        while (true) {
            int i2 = this.f13963e;
            if (i2 >= this.f13964f) {
                m54342aN();
                i2 = this.f13963e;
            }
            if (i >= cArr.length) {
                cArr = this.f13973o.m53897p();
                i = 0;
            }
            int min = Math.min(this.f13964f, (cArr.length - i) + i2);
            while (true) {
                if (i2 >= min) {
                    this.f13963e = i2;
                    break;
                }
                int i3 = i2 + 1;
                int i4 = bArr[i2] & 255;
                if (iArr[i4] != 0) {
                    this.f13963e = i3;
                    if (i4 == 34) {
                        this.f13973o.m53928a(i);
                        return;
                    }
                    int i5 = iArr[i4];
                    if (i5 == 1) {
                        i4 = mo54327az();
                    } else if (i5 == 2) {
                        i4 = m54284v(i4);
                    } else if (i5 == 3) {
                        i4 = this.f13964f - this.f13963e >= 2 ? m54282x(i4) : m54283w(i4);
                    } else if (i5 == 4) {
                        int y = m54281y(i4);
                        int i6 = i + 1;
                        cArr[i] = (char) (55296 | (y >> 10));
                        if (i6 >= cArr.length) {
                            cArr = this.f13973o.m53897p();
                            i6 = 0;
                        }
                        i4 = (y & 1023) | AbstractC4772a.f13943d;
                        i = i6;
                    } else if (i4 < 32) {
                        m54736d(i4, "string value");
                    } else {
                        m54293o(i4);
                    }
                    if (i >= cArr.length) {
                        cArr = this.f13973o.m53897p();
                        i = 0;
                    }
                    i++;
                    cArr[i] = (char) i4;
                } else {
                    i++;
                    cArr[i] = (char) i4;
                    i2 = i3;
                }
            }
        }
    }

    /* renamed from: aP */
    protected void m54340aP() throws IOException {
        this.f14232aH = false;
        int[] iArr = f14228aO;
        byte[] bArr = this.f14237aM;
        while (true) {
            int i = this.f13963e;
            int i2 = this.f13964f;
            if (i >= i2) {
                m54342aN();
                i = this.f13963e;
                i2 = this.f13964f;
            }
            while (true) {
                if (i >= i2) {
                    this.f13963e = i;
                    break;
                }
                int i3 = i + 1;
                int i4 = bArr[i] & 255;
                if (iArr[i4] != 0) {
                    this.f13963e = i3;
                    if (i4 != 34) {
                        int i5 = iArr[i4];
                        if (i5 == 1) {
                            mo54327az();
                        } else if (i5 == 2) {
                            m54315bg();
                        } else if (i5 == 3) {
                            m54314bh();
                        } else if (i5 == 4) {
                            m54280z(i4);
                        } else if (i4 < 32) {
                            m54736d(i4, "string value");
                        } else {
                            m54293o(i4);
                        }
                    } else {
                        return;
                    }
                } else {
                    i = i3;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x001b, code lost:
        if (r4 != 44) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
        if (r3.f13971m.m54244b() == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0051, code lost:
        if (mo53951c(com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_MISSING_VALUES) == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0053, code lost:
        r3.f13963e--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005a, code lost:
        return com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a8  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.fasterxml.jackson.core.JsonToken m54295m(int r4) throws java.io.IOException {
        /*
            r3 = this;
            r0 = 39
            if (r4 == r0) goto L95
            r0 = 73
            r1 = 1
            if (r4 == r0) goto L7b
            r0 = 78
            if (r4 == r0) goto L61
            r0 = 93
            if (r4 == r0) goto L42
            r0 = 125(0x7d, float:1.75E-43)
            if (r4 == r0) goto L5b
            r0 = 43
            if (r4 == r0) goto L1f
            r0 = 44
            if (r4 == r0) goto L4b
            goto La2
        L1f:
            int r4 = r3.f13963e
            int r0 = r3.f13964f
            if (r4 < r0) goto L30
            boolean r4 = r3.m54346aJ()
            if (r4 != 0) goto L30
            com.fasterxml.jackson.core.JsonToken r4 = com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT
            r3.m54739b(r4)
        L30:
            byte[] r4 = r3.f14237aM
            int r0 = r3.f13963e
            int r1 = r0 + 1
            r3.f13963e = r1
            r4 = r4[r0]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r0 = 0
            com.fasterxml.jackson.core.JsonToken r4 = r3.m54361a(r4, r0)
            return r4
        L42:
            com.fasterxml.jackson.core.d.d r0 = r3.f13971m
            boolean r0 = r0.m54244b()
            if (r0 != 0) goto L4b
            goto La2
        L4b:
            com.fasterxml.jackson.core.JsonParser$Feature r0 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_MISSING_VALUES
            boolean r0 = r3.mo53951c(r0)
            if (r0 == 0) goto L5b
            int r4 = r3.f13963e
            int r4 = r4 - r1
            r3.f13963e = r4
            com.fasterxml.jackson.core.JsonToken r4 = com.fasterxml.jackson.core.JsonToken.VALUE_NULL
            return r4
        L5b:
            java.lang.String r0 = "expected a value"
            r3.m54737c(r4, r0)
            goto L95
        L61:
            java.lang.String r0 = "NaN"
            r3.m54356a(r0, r1)
            com.fasterxml.jackson.core.JsonParser$Feature r1 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS
            boolean r1 = r3.mo53951c(r1)
            if (r1 == 0) goto L75
            r1 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            com.fasterxml.jackson.core.JsonToken r4 = r3.m54778a(r0, r1)
            return r4
        L75:
            java.lang.String r0 = "Non-standard token 'NaN': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"
            r3.m54727j(r0)
            goto La2
        L7b:
            java.lang.String r0 = "Infinity"
            r3.m54356a(r0, r1)
            com.fasterxml.jackson.core.JsonParser$Feature r1 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS
            boolean r1 = r3.mo53951c(r1)
            if (r1 == 0) goto L8f
            r1 = 9218868437227405312(0x7ff0000000000000, double:Infinity)
            com.fasterxml.jackson.core.JsonToken r4 = r3.m54778a(r0, r1)
            return r4
        L8f:
            java.lang.String r0 = "Non-standard token 'Infinity': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"
            r3.m54727j(r0)
            goto La2
        L95:
            com.fasterxml.jackson.core.JsonParser$Feature r0 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_SINGLE_QUOTES
            boolean r0 = r3.mo53951c(r0)
            if (r0 == 0) goto La2
            com.fasterxml.jackson.core.JsonToken r4 = r3.m54339aQ()
            return r4
        La2:
            boolean r0 = java.lang.Character.isJavaIdentifierStart(r4)
            if (r0 == 0) goto Lbf
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = ""
            r0.append(r1)
            char r1 = (char) r4
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "('true', 'false' or 'null')"
            r3.m54354a(r0, r1)
        Lbf:
            java.lang.String r0 = "expected a valid value (number, String, array, object, 'true', 'false' or 'null')"
            r3.m54737c(r4, r0)
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4793j.m54295m(int):com.fasterxml.jackson.core.JsonToken");
    }

    /* renamed from: aQ */
    protected JsonToken m54339aQ() throws IOException {
        char[] n = this.f13973o.m53899n();
        int[] iArr = f14228aO;
        byte[] bArr = this.f14237aM;
        int i = 0;
        while (true) {
            if (this.f13963e >= this.f13964f) {
                m54342aN();
            }
            if (i >= n.length) {
                n = this.f13973o.m53897p();
                i = 0;
            }
            int i2 = this.f13964f;
            int length = this.f13963e + (n.length - i);
            if (length < i2) {
                i2 = length;
            }
            while (this.f13963e < i2) {
                int i3 = this.f13963e;
                this.f13963e = i3 + 1;
                int i4 = bArr[i3] & 255;
                if (i4 != 39 && iArr[i4] == 0) {
                    i++;
                    n[i] = (char) i4;
                } else if (i4 == 39) {
                    this.f13973o.m53928a(i);
                    return JsonToken.VALUE_STRING;
                } else {
                    int i5 = iArr[i4];
                    if (i5 == 1) {
                        i4 = mo54327az();
                    } else if (i5 == 2) {
                        i4 = m54284v(i4);
                    } else if (i5 != 3) {
                        if (i5 != 4) {
                            if (i4 < 32) {
                                m54736d(i4, "string value");
                            }
                            m54293o(i4);
                        } else {
                            int y = m54281y(i4);
                            int i6 = i + 1;
                            n[i] = (char) (55296 | (y >> 10));
                            if (i6 >= n.length) {
                                n = this.f13973o.m53897p();
                                i6 = 0;
                            }
                            i4 = 56320 | (y & 1023);
                            i = i6;
                        }
                    } else if (this.f13964f - this.f13963e >= 2) {
                        i4 = m54282x(i4);
                    } else {
                        i4 = m54283w(i4);
                    }
                    if (i >= n.length) {
                        n = this.f13973o.m53897p();
                        i = 0;
                    }
                    i++;
                    n[i] = (char) i4;
                }
            }
        }
    }

    /* renamed from: a */
    protected JsonToken m54361a(int i, boolean z) throws IOException {
        String str;
        while (i == 73) {
            if (this.f13963e >= this.f13964f && !m54346aJ()) {
                m54739b(JsonToken.VALUE_NUMBER_FLOAT);
            }
            byte[] bArr = this.f14237aM;
            int i2 = this.f13963e;
            this.f13963e = i2 + 1;
            i = bArr[i2];
            if (i != 78) {
                if (i != 110) {
                    break;
                }
                str = z ? "-Infinity" : "+Infinity";
            } else {
                str = z ? "-INF" : "+INF";
            }
            m54356a(str, 3);
            if (mo53951c(JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS)) {
                return m54778a(str, z ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY);
            }
            m54749a("Non-standard token '%s': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow", (Object) str);
        }
        m54740b(i, "expected digit (0-9) to follow minus sign, for valid numeric value");
        return null;
    }

    /* renamed from: aR */
    protected final void m54338aR() throws IOException {
        int i;
        int i2 = this.f13963e;
        if (i2 + 3 < this.f13964f) {
            byte[] bArr = this.f14237aM;
            int i3 = i2 + 1;
            if (bArr[i2] == 114) {
                int i4 = i3 + 1;
                if (bArr[i3] == 117) {
                    int i5 = i4 + 1;
                    if (bArr[i4] == 101 && ((i = bArr[i5] & 255) < 48 || i == 93 || i == 125)) {
                        this.f13963e = i5;
                        return;
                    }
                }
            }
        }
        m54305c("true", 1);
    }

    /* renamed from: aS */
    protected final void m54337aS() throws IOException {
        int i;
        int i2 = this.f13963e;
        if (i2 + 4 < this.f13964f) {
            byte[] bArr = this.f14237aM;
            int i3 = i2 + 1;
            if (bArr[i2] == 97) {
                int i4 = i3 + 1;
                if (bArr[i3] == 108) {
                    int i5 = i4 + 1;
                    if (bArr[i4] == 115) {
                        int i6 = i5 + 1;
                        if (bArr[i5] == 101 && ((i = bArr[i6] & 255) < 48 || i == 93 || i == 125)) {
                            this.f13963e = i6;
                            return;
                        }
                    }
                }
            }
        }
        m54305c(Bugly.SDK_IS_DEV, 1);
    }

    /* renamed from: aT */
    protected final void m54336aT() throws IOException {
        int i;
        int i2 = this.f13963e;
        if (i2 + 3 < this.f13964f) {
            byte[] bArr = this.f14237aM;
            int i3 = i2 + 1;
            if (bArr[i2] == 117) {
                int i4 = i3 + 1;
                if (bArr[i3] == 108) {
                    int i5 = i4 + 1;
                    if (bArr[i4] == 108 && ((i = bArr[i5] & 255) < 48 || i == 93 || i == 125)) {
                        this.f13963e = i5;
                        return;
                    }
                }
            }
        }
        m54305c(Constants.f8361n, 1);
    }

    /* renamed from: a */
    protected final void m54356a(String str, int i) throws IOException {
        int length = str.length();
        if (this.f13963e + length >= this.f13964f) {
            m54305c(str, i);
            return;
        }
        do {
            if (this.f14237aM[this.f13963e] != str.charAt(i)) {
                m54296l(str.substring(0, i));
            }
            this.f13963e++;
            i++;
        } while (i < length);
        int i2 = this.f14237aM[this.f13963e] & 255;
        if (i2 >= 48 && i2 != 93 && i2 != 125) {
            m54355a(str, i, i2);
        }
    }

    /* renamed from: c */
    private final void m54305c(String str, int i) throws IOException {
        int i2;
        int length = str.length();
        do {
            if ((this.f13963e >= this.f13964f && !m54346aJ()) || this.f14237aM[this.f13963e] != str.charAt(i)) {
                m54296l(str.substring(0, i));
            }
            this.f13963e++;
            i++;
        } while (i < length);
        if ((this.f13963e < this.f13964f || m54346aJ()) && (i2 = this.f14237aM[this.f13963e] & 255) >= 48 && i2 != 93 && i2 != 125) {
            m54355a(str, i, i2);
        }
    }

    /* renamed from: a */
    private final void m54355a(String str, int i, int i2) throws IOException {
        if (Character.isJavaIdentifierPart((char) m54294n(i2))) {
            m54296l(str.substring(0, i));
        }
    }

    /* renamed from: aX */
    private final int m54332aX() throws IOException {
        while (this.f13963e < this.f13964f) {
            byte[] bArr = this.f14237aM;
            int i = this.f13963e;
            this.f13963e = i + 1;
            int i2 = bArr[i] & 255;
            if (i2 > 32) {
                if (i2 != 47 && i2 != 35) {
                    return i2;
                }
                this.f13963e--;
                return m54331aY();
            } else if (i2 != 32) {
                if (i2 == 10) {
                    this.f13966h++;
                    this.f13967i = this.f13963e;
                } else if (i2 == 13) {
                    m54335aU();
                } else if (i2 != 9) {
                    m54732g(i2);
                }
            }
        }
        return m54331aY();
    }

    /* renamed from: aY */
    private final int m54331aY() throws IOException {
        int i;
        while (true) {
            if (this.f13963e < this.f13964f || m54346aJ()) {
                byte[] bArr = this.f14237aM;
                int i2 = this.f13963e;
                this.f13963e = i2 + 1;
                i = bArr[i2] & 255;
                if (i > 32) {
                    if (i == 47) {
                        m54319bc();
                    } else if (i != 35 || !m54317be()) {
                        break;
                    }
                } else if (i != 32) {
                    if (i == 10) {
                        this.f13966h++;
                        this.f13967i = this.f13963e;
                    } else if (i == 13) {
                        m54335aU();
                    } else if (i != 9) {
                        m54732g(i);
                    }
                }
            } else {
                throw m54795d("Unexpected end-of-input within/between " + this.f13971m.m54239f() + " entries");
            }
        }
        return i;
    }

    /* renamed from: aZ */
    private final int m54330aZ() throws IOException {
        if (this.f13963e >= this.f13964f && !m54346aJ()) {
            return m54767ar();
        }
        byte[] bArr = this.f14237aM;
        int i = this.f13963e;
        this.f13963e = i + 1;
        int i2 = bArr[i] & 255;
        if (i2 <= 32) {
            if (i2 != 32) {
                if (i2 == 10) {
                    this.f13966h++;
                    this.f13967i = this.f13963e;
                } else if (i2 == 13) {
                    m54335aU();
                } else if (i2 != 9) {
                    m54732g(i2);
                }
            }
            while (this.f13963e < this.f13964f) {
                byte[] bArr2 = this.f14237aM;
                int i3 = this.f13963e;
                this.f13963e = i3 + 1;
                int i4 = bArr2[i3] & 255;
                if (i4 > 32) {
                    if (i4 != 47 && i4 != 35) {
                        return i4;
                    }
                    this.f13963e--;
                    return m54321ba();
                } else if (i4 != 32) {
                    if (i4 == 10) {
                        this.f13966h++;
                        this.f13967i = this.f13963e;
                    } else if (i4 == 13) {
                        m54335aU();
                    } else if (i4 != 9) {
                        m54732g(i4);
                    }
                }
            }
            return m54321ba();
        } else if (i2 != 47 && i2 != 35) {
            return i2;
        } else {
            this.f13963e--;
            return m54321ba();
        }
    }

    /* renamed from: ba */
    private final int m54321ba() throws IOException {
        int i;
        while (true) {
            if (this.f13963e >= this.f13964f && !m54346aJ()) {
                return m54767ar();
            }
            byte[] bArr = this.f14237aM;
            int i2 = this.f13963e;
            this.f13963e = i2 + 1;
            i = bArr[i2] & 255;
            if (i > 32) {
                if (i == 47) {
                    m54319bc();
                } else if (i != 35 || !m54317be()) {
                    break;
                }
            } else if (i != 32) {
                if (i == 10) {
                    this.f13966h++;
                    this.f13967i = this.f13963e;
                } else if (i == 13) {
                    m54335aU();
                } else if (i != 9) {
                    m54732g(i);
                }
            }
        }
        return i;
    }

    /* renamed from: bb */
    private final int m54320bb() throws IOException {
        if (this.f13963e + 4 >= this.f13964f) {
            return m54322b(false);
        }
        byte b = this.f14237aM[this.f13963e];
        if (b == 58) {
            byte[] bArr = this.f14237aM;
            int i = this.f13963e + 1;
            this.f13963e = i;
            byte b2 = bArr[i];
            if (b2 <= 32) {
                if (b2 == 32 || b2 == 9) {
                    byte[] bArr2 = this.f14237aM;
                    int i2 = this.f13963e + 1;
                    this.f13963e = i2;
                    byte b3 = bArr2[i2];
                    if (b3 > 32) {
                        if (b3 == 47 || b3 == 35) {
                            return m54322b(true);
                        }
                        this.f13963e++;
                        return b3;
                    }
                }
                return m54322b(true);
            } else if (b2 == 47 || b2 == 35) {
                return m54322b(true);
            } else {
                this.f13963e++;
                return b2;
            }
        } else {
            if (b == 32 || b == 9) {
                byte[] bArr3 = this.f14237aM;
                int i3 = this.f13963e + 1;
                this.f13963e = i3;
                b = bArr3[i3];
            }
            if (b != 58) {
                return m54322b(false);
            }
            byte[] bArr4 = this.f14237aM;
            int i4 = this.f13963e + 1;
            this.f13963e = i4;
            byte b4 = bArr4[i4];
            if (b4 <= 32) {
                if (b4 == 32 || b4 == 9) {
                    byte[] bArr5 = this.f14237aM;
                    int i5 = this.f13963e + 1;
                    this.f13963e = i5;
                    byte b5 = bArr5[i5];
                    if (b5 > 32) {
                        if (b5 == 47 || b5 == 35) {
                            return m54322b(true);
                        }
                        this.f13963e++;
                        return b5;
                    }
                }
                return m54322b(true);
            } else if (b4 == 47 || b4 == 35) {
                return m54322b(true);
            } else {
                this.f13963e++;
                return b4;
            }
        }
    }

    /* renamed from: b */
    private final int m54322b(boolean z) throws IOException {
        while (true) {
            if (this.f13963e < this.f13964f || m54346aJ()) {
                byte[] bArr = this.f14237aM;
                int i = this.f13963e;
                this.f13963e = i + 1;
                int i2 = bArr[i] & 255;
                if (i2 > 32) {
                    if (i2 == 47) {
                        m54319bc();
                    } else if (i2 != 35 || !m54317be()) {
                        if (z) {
                            return i2;
                        }
                        if (i2 != 58) {
                            m54737c(i2, "was expecting a colon to separate field name and value");
                        }
                        z = true;
                    }
                } else if (i2 != 32) {
                    if (i2 == 10) {
                        this.f13966h++;
                        this.f13967i = this.f13963e;
                    } else if (i2 == 13) {
                        m54335aU();
                    } else if (i2 != 9) {
                        m54732g(i2);
                    }
                }
            } else {
                m54751a(" within/between " + this.f13971m.m54239f() + " entries", (JsonToken) null);
                return -1;
            }
        }
    }

    /* renamed from: bc */
    private final void m54319bc() throws IOException {
        if (!mo53951c(JsonParser.Feature.ALLOW_COMMENTS)) {
            m54737c(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        if (this.f13963e >= this.f13964f && !m54346aJ()) {
            m54751a(" in a comment", (JsonToken) null);
        }
        byte[] bArr = this.f14237aM;
        int i = this.f13963e;
        this.f13963e = i + 1;
        int i2 = bArr[i] & 255;
        if (i2 == 47) {
            m54316bf();
        } else if (i2 == 42) {
            m54318bd();
        } else {
            m54737c(i2, "was expecting either '*' or '/' for a comment");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0045, code lost:
        m54751a(" in a comment", (com.fasterxml.jackson.core.JsonToken) null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004b, code lost:
        return;
     */
    /* renamed from: bd */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void m54318bd() throws java.io.IOException {
        /*
            r4 = this;
            int[] r0 = com.fasterxml.jackson.core.p168io.C4814a.m54124e()
        L4:
            int r1 = r4.f13963e
            int r2 = r4.f13964f
            if (r1 < r2) goto L10
            boolean r1 = r4.m54346aJ()
            if (r1 == 0) goto L45
        L10:
            byte[] r1 = r4.f14237aM
            int r2 = r4.f13963e
            int r3 = r2 + 1
            r4.f13963e = r3
            r1 = r1[r2]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r2 = r0[r1]
            if (r2 == 0) goto L4
            r3 = 2
            if (r2 == r3) goto L74
            r3 = 3
            if (r2 == r3) goto L70
            r3 = 4
            if (r2 == r3) goto L6c
            r3 = 10
            if (r2 == r3) goto L61
            r3 = 13
            if (r2 == r3) goto L5d
            r3 = 42
            if (r2 == r3) goto L39
            r4.m54293o(r1)
            goto L4
        L39:
            int r1 = r4.f13963e
            int r2 = r4.f13964f
            if (r1 < r2) goto L4c
            boolean r1 = r4.m54346aJ()
            if (r1 != 0) goto L4c
        L45:
            r0 = 0
            java.lang.String r1 = " in a comment"
            r4.m54751a(r1, r0)
            return
        L4c:
            byte[] r1 = r4.f14237aM
            int r2 = r4.f13963e
            r1 = r1[r2]
            r2 = 47
            if (r1 != r2) goto L4
            int r0 = r4.f13963e
            int r0 = r0 + 1
            r4.f13963e = r0
            return
        L5d:
            r4.m54335aU()
            goto L4
        L61:
            int r1 = r4.f13966h
            int r1 = r1 + 1
            r4.f13966h = r1
            int r1 = r4.f13963e
            r4.f13967i = r1
            goto L4
        L6c:
            r4.m54280z(r1)
            goto L4
        L70:
            r4.m54314bh()
            goto L4
        L74:
            r4.m54315bg()
            goto L4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4793j.m54318bd():void");
    }

    /* renamed from: be */
    private final boolean m54317be() throws IOException {
        if (!mo53951c(JsonParser.Feature.ALLOW_YAML_COMMENTS)) {
            return false;
        }
        m54316bf();
        return true;
    }

    /* renamed from: bf */
    private final void m54316bf() throws IOException {
        int[] e = C4814a.m54124e();
        while (true) {
            if (this.f13963e < this.f13964f || m54346aJ()) {
                byte[] bArr = this.f14237aM;
                int i = this.f13963e;
                this.f13963e = i + 1;
                int i2 = bArr[i] & 255;
                int i3 = e[i2];
                if (i3 != 0) {
                    if (i3 == 2) {
                        m54315bg();
                    } else if (i3 == 3) {
                        m54314bh();
                    } else if (i3 == 4) {
                        m54280z(i2);
                    } else if (i3 == 10) {
                        this.f13966h++;
                        this.f13967i = this.f13963e;
                        return;
                    } else if (i3 == 13) {
                        m54335aU();
                        return;
                    } else if (i3 != 42 && i3 < 0) {
                        m54293o(i2);
                    }
                }
            } else {
                return;
            }
        }
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b
    /* renamed from: az */
    protected char mo54327az() throws IOException {
        if (this.f13963e >= this.f13964f && !m54346aJ()) {
            m54751a(" in character escape sequence", JsonToken.VALUE_STRING);
        }
        byte[] bArr = this.f14237aM;
        int i = this.f13963e;
        this.f13963e = i + 1;
        byte b = bArr[i];
        if (b == 34 || b == 47 || b == 92) {
            return (char) b;
        }
        if (b == 98) {
            return '\b';
        }
        if (b == 102) {
            return '\f';
        }
        if (b == 110) {
            return '\n';
        }
        if (b == 114) {
            return '\r';
        }
        if (b == 116) {
            return '\t';
        }
        if (b != 117) {
            return m54752a((char) m54294n(b));
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            if (this.f13963e >= this.f13964f && !m54346aJ()) {
                m54751a(" in character escape sequence", JsonToken.VALUE_STRING);
            }
            byte[] bArr2 = this.f14237aM;
            int i4 = this.f13963e;
            this.f13963e = i4 + 1;
            byte b2 = bArr2[i4];
            int a = C4814a.m54129a(b2);
            if (a < 0) {
                m54737c(b2, "expected a hex-digit for character escape sequence");
            }
            i2 = (i2 << 4) | a;
        }
        return (char) i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected int m54294n(int r7) throws java.io.IOException {
        /*
            r6 = this;
            r7 = r7 & 255(0xff, float:3.57E-43)
            r0 = 127(0x7f, float:1.78E-43)
            if (r7 <= r0) goto L68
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
            r6.m54292p(r0)
            goto L10
        L2c:
            int r3 = r6.m54313bi()
            r4 = r3 & 192(0xc0, float:2.69E-43)
            r5 = 128(0x80, float:1.794E-43)
            if (r4 == r5) goto L3b
            r4 = r3 & 255(0xff, float:3.57E-43)
            r6.m54290q(r4)
        L3b:
            int r7 = r7 << 6
            r3 = r3 & 63
            r7 = r7 | r3
            if (r0 <= r2) goto L68
            int r2 = r6.m54313bi()
            r3 = r2 & 192(0xc0, float:2.69E-43)
            if (r3 == r5) goto L4f
            r3 = r2 & 255(0xff, float:3.57E-43)
            r6.m54290q(r3)
        L4f:
            int r7 = r7 << 6
            r2 = r2 & 63
            r7 = r7 | r2
            if (r0 <= r1) goto L68
            int r0 = r6.m54313bi()
            r1 = r0 & 192(0xc0, float:2.69E-43)
            if (r1 == r5) goto L63
            r1 = r0 & 255(0xff, float:3.57E-43)
            r6.m54290q(r1)
        L63:
            int r7 = r7 << 6
            r0 = r0 & 63
            r7 = r7 | r0
        L68:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4793j.m54294n(int):int");
    }

    /* renamed from: v */
    private final int m54284v(int i) throws IOException {
        if (this.f13963e >= this.f13964f) {
            m54342aN();
        }
        byte[] bArr = this.f14237aM;
        int i2 = this.f13963e;
        this.f13963e = i2 + 1;
        byte b = bArr[i2];
        if ((b & 192) != 128) {
            m54303e(b & 255, this.f13963e);
        }
        return ((i & 31) << 6) | (b & 63);
    }

    /* renamed from: w */
    private final int m54283w(int i) throws IOException {
        if (this.f13963e >= this.f13964f) {
            m54342aN();
        }
        int i2 = i & 15;
        byte[] bArr = this.f14237aM;
        int i3 = this.f13963e;
        this.f13963e = i3 + 1;
        byte b = bArr[i3];
        if ((b & 192) != 128) {
            m54303e(b & 255, this.f13963e);
        }
        int i4 = (i2 << 6) | (b & 63);
        if (this.f13963e >= this.f13964f) {
            m54342aN();
        }
        byte[] bArr2 = this.f14237aM;
        int i5 = this.f13963e;
        this.f13963e = i5 + 1;
        byte b2 = bArr2[i5];
        if ((b2 & 192) != 128) {
            m54303e(b2 & 255, this.f13963e);
        }
        return (i4 << 6) | (b2 & 63);
    }

    /* renamed from: x */
    private final int m54282x(int i) throws IOException {
        int i2 = i & 15;
        byte[] bArr = this.f14237aM;
        int i3 = this.f13963e;
        this.f13963e = i3 + 1;
        byte b = bArr[i3];
        if ((b & 192) != 128) {
            m54303e(b & 255, this.f13963e);
        }
        int i4 = (i2 << 6) | (b & 63);
        byte[] bArr2 = this.f14237aM;
        int i5 = this.f13963e;
        this.f13963e = i5 + 1;
        byte b2 = bArr2[i5];
        if ((b2 & 192) != 128) {
            m54303e(b2 & 255, this.f13963e);
        }
        return (i4 << 6) | (b2 & 63);
    }

    /* renamed from: y */
    private final int m54281y(int i) throws IOException {
        if (this.f13963e >= this.f13964f) {
            m54342aN();
        }
        byte[] bArr = this.f14237aM;
        int i2 = this.f13963e;
        this.f13963e = i2 + 1;
        byte b = bArr[i2];
        if ((b & 192) != 128) {
            m54303e(b & 255, this.f13963e);
        }
        int i3 = ((i & 7) << 6) | (b & 63);
        if (this.f13963e >= this.f13964f) {
            m54342aN();
        }
        byte[] bArr2 = this.f14237aM;
        int i4 = this.f13963e;
        this.f13963e = i4 + 1;
        byte b2 = bArr2[i4];
        if ((b2 & 192) != 128) {
            m54303e(b2 & 255, this.f13963e);
        }
        int i5 = (i3 << 6) | (b2 & 63);
        if (this.f13963e >= this.f13964f) {
            m54342aN();
        }
        byte[] bArr3 = this.f14237aM;
        int i6 = this.f13963e;
        this.f13963e = i6 + 1;
        byte b3 = bArr3[i6];
        if ((b3 & 192) != 128) {
            m54303e(b3 & 255, this.f13963e);
        }
        return ((i5 << 6) | (b3 & 63)) - 65536;
    }

    /* renamed from: bg */
    private final void m54315bg() throws IOException {
        if (this.f13963e >= this.f13964f) {
            m54342aN();
        }
        byte[] bArr = this.f14237aM;
        int i = this.f13963e;
        this.f13963e = i + 1;
        byte b = bArr[i];
        if ((b & 192) != 128) {
            m54303e(b & 255, this.f13963e);
        }
    }

    /* renamed from: bh */
    private final void m54314bh() throws IOException {
        if (this.f13963e >= this.f13964f) {
            m54342aN();
        }
        byte[] bArr = this.f14237aM;
        int i = this.f13963e;
        this.f13963e = i + 1;
        byte b = bArr[i];
        if ((b & 192) != 128) {
            m54303e(b & 255, this.f13963e);
        }
        if (this.f13963e >= this.f13964f) {
            m54342aN();
        }
        byte[] bArr2 = this.f14237aM;
        int i2 = this.f13963e;
        this.f13963e = i2 + 1;
        byte b2 = bArr2[i2];
        if ((b2 & 192) != 128) {
            m54303e(b2 & 255, this.f13963e);
        }
    }

    /* renamed from: z */
    private final void m54280z(int i) throws IOException {
        if (this.f13963e >= this.f13964f) {
            m54342aN();
        }
        byte[] bArr = this.f14237aM;
        int i2 = this.f13963e;
        this.f13963e = i2 + 1;
        byte b = bArr[i2];
        if ((b & 192) != 128) {
            m54303e(b & 255, this.f13963e);
        }
        if (this.f13963e >= this.f13964f) {
            m54342aN();
        }
        byte[] bArr2 = this.f14237aM;
        int i3 = this.f13963e;
        this.f13963e = i3 + 1;
        byte b2 = bArr2[i3];
        if ((b2 & 192) != 128) {
            m54303e(b2 & 255, this.f13963e);
        }
        if (this.f13963e >= this.f13964f) {
            m54342aN();
        }
        byte[] bArr3 = this.f14237aM;
        int i4 = this.f13963e;
        this.f13963e = i4 + 1;
        byte b3 = bArr3[i4];
        if ((b3 & 192) != 128) {
            m54303e(b3 & 255, this.f13963e);
        }
    }

    /* renamed from: aU */
    protected final void m54335aU() throws IOException {
        if ((this.f13963e < this.f13964f || m54346aJ()) && this.f14237aM[this.f13963e] == 10) {
            this.f13963e++;
        }
        this.f13966h++;
        this.f13967i = this.f13963e;
    }

    /* renamed from: bi */
    private int m54313bi() throws IOException {
        if (this.f13963e >= this.f13964f) {
            m54342aN();
        }
        byte[] bArr = this.f14237aM;
        int i = this.f13963e;
        this.f13963e = i + 1;
        return bArr[i] & 255;
    }

    /* renamed from: b */
    protected void m54323b(String str, int i) throws IOException {
        this.f13963e = i;
        m54354a(str, "'null', 'true', 'false' or NaN");
    }

    /* renamed from: l */
    protected void m54296l(String str) throws IOException {
        m54354a(str, "'null', 'true', 'false' or NaN");
    }

    /* renamed from: a */
    protected void m54354a(String str, String str2) throws IOException {
        StringBuilder sb = new StringBuilder(str);
        while (true) {
            if (this.f13963e >= this.f13964f && !m54346aJ()) {
                break;
            }
            byte[] bArr = this.f14237aM;
            int i = this.f13963e;
            this.f13963e = i + 1;
            char n = (char) m54294n(bArr[i]);
            if (Character.isJavaIdentifierPart(n)) {
                sb.append(n);
                if (sb.length() >= 256) {
                    sb.append("...");
                    break;
                }
            } else {
                break;
            }
        }
        m54748a("Unrecognized token '%s': was expecting %s", sb, str2);
    }

    /* renamed from: o */
    protected void m54293o(int i) throws JsonParseException {
        if (i < 32) {
            m54732g(i);
        }
        m54292p(i);
    }

    /* renamed from: p */
    protected void m54292p(int i) throws JsonParseException {
        m54727j("Invalid UTF-8 start byte 0x" + Integer.toHexString(i));
    }

    /* renamed from: q */
    protected void m54290q(int i) throws JsonParseException {
        m54727j("Invalid UTF-8 middle byte 0x" + Integer.toHexString(i));
    }

    /* renamed from: e */
    protected void m54303e(int i, int i2) throws JsonParseException {
        this.f13963e = i2;
        m54290q(i);
    }

    /* renamed from: c */
    protected final byte[] m54307c(Base64Variant base64Variant) throws IOException {
        C4832c as = m54766as();
        while (true) {
            if (this.f13963e >= this.f13964f) {
                m54342aN();
            }
            byte[] bArr = this.f14237aM;
            int i = this.f13963e;
            this.f13963e = i + 1;
            int i2 = bArr[i] & 255;
            if (i2 > 32) {
                int decodeBase64Char = base64Variant.decodeBase64Char(i2);
                if (decodeBase64Char < 0) {
                    if (i2 == 34) {
                        return as.m54011d();
                    }
                    decodeBase64Char = m54780a(base64Variant, i2, 0);
                    if (decodeBase64Char < 0) {
                        continue;
                    }
                }
                if (this.f13963e >= this.f13964f) {
                    m54342aN();
                }
                byte[] bArr2 = this.f14237aM;
                int i3 = this.f13963e;
                this.f13963e = i3 + 1;
                int i4 = bArr2[i3] & 255;
                int decodeBase64Char2 = base64Variant.decodeBase64Char(i4);
                if (decodeBase64Char2 < 0) {
                    decodeBase64Char2 = m54780a(base64Variant, i4, 1);
                }
                int i5 = (decodeBase64Char << 6) | decodeBase64Char2;
                if (this.f13963e >= this.f13964f) {
                    m54342aN();
                }
                byte[] bArr3 = this.f14237aM;
                int i6 = this.f13963e;
                this.f13963e = i6 + 1;
                int i7 = bArr3[i6] & 255;
                int decodeBase64Char3 = base64Variant.decodeBase64Char(i7);
                if (decodeBase64Char3 < 0) {
                    if (decodeBase64Char3 != -2) {
                        if (i7 == 34) {
                            as.m54016a(i5 >> 4);
                            if (base64Variant.usesPadding()) {
                                this.f13963e--;
                                m54759b(base64Variant);
                            }
                            return as.m54011d();
                        }
                        decodeBase64Char3 = m54780a(base64Variant, i7, 2);
                    }
                    if (decodeBase64Char3 == -2) {
                        if (this.f13963e >= this.f13964f) {
                            m54342aN();
                        }
                        byte[] bArr4 = this.f14237aM;
                        int i8 = this.f13963e;
                        this.f13963e = i8 + 1;
                        int i9 = bArr4[i8] & 255;
                        if (base64Variant.usesPaddingChar(i9) || m54780a(base64Variant, i9, 3) == -2) {
                            as.m54016a(i5 >> 4);
                        } else {
                            throw m54779a(base64Variant, i9, 3, "expected padding character '" + base64Variant.getPaddingChar() + "'");
                        }
                    }
                }
                int i10 = (i5 << 6) | decodeBase64Char3;
                if (this.f13963e >= this.f13964f) {
                    m54342aN();
                }
                byte[] bArr5 = this.f14237aM;
                int i11 = this.f13963e;
                this.f13963e = i11 + 1;
                int i12 = bArr5[i11] & 255;
                int decodeBase64Char4 = base64Variant.decodeBase64Char(i12);
                if (decodeBase64Char4 < 0) {
                    if (decodeBase64Char4 != -2) {
                        if (i12 == 34) {
                            as.m54014b(i10 >> 2);
                            if (base64Variant.usesPadding()) {
                                this.f13963e--;
                                m54759b(base64Variant);
                            }
                            return as.m54011d();
                        }
                        decodeBase64Char4 = m54780a(base64Variant, i12, 3);
                    }
                    if (decodeBase64Char4 == -2) {
                        as.m54014b(i10 >> 2);
                    }
                }
                as.m54012c((i10 << 6) | decodeBase64Char4);
            }
        }
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b, com.fasterxml.jackson.core.JsonParser
    /* renamed from: j */
    public JsonLocation mo52550j() {
        if (this.f14034az != JsonToken.FIELD_NAME) {
            return new JsonLocation(m54774aA(), this.f13968j - 1, -1L, this.f13969k, this.f13970l);
        }
        return new JsonLocation(m54774aA(), this.f13965g + (this.f14233aI - 1), -1L, this.f14234aJ, this.f14235aK);
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b, com.fasterxml.jackson.core.JsonParser
    /* renamed from: k */
    public JsonLocation mo52549k() {
        return new JsonLocation(m54774aA(), this.f13965g + this.f13963e, -1L, this.f13966h, (this.f13963e - this.f13967i) + 1);
    }

    /* renamed from: bj */
    private final void m54312bj() {
        this.f13969k = this.f13966h;
        int i = this.f13963e;
        this.f13968j = this.f13965g + i;
        this.f13970l = i - this.f13967i;
    }

    /* renamed from: bk */
    private final void m54311bk() {
        this.f14234aJ = this.f13966h;
        int i = this.f13963e;
        this.f14233aI = i;
        this.f14235aK = i - this.f13967i;
    }

    /* renamed from: A */
    private final JsonToken m54366A(int i) throws JsonParseException {
        if (i == 125) {
            m54309bm();
            JsonToken jsonToken = JsonToken.END_OBJECT;
            this.f14034az = jsonToken;
            return jsonToken;
        }
        m54310bl();
        JsonToken jsonToken2 = JsonToken.END_ARRAY;
        this.f14034az = jsonToken2;
        return jsonToken2;
    }

    /* renamed from: bl */
    private final void m54310bl() throws JsonParseException {
        m54312bj();
        if (!this.f13971m.m54244b()) {
            m54783a(93, '}');
        }
        this.f13971m = this.f13971m.m54528p();
    }

    /* renamed from: bm */
    private final void m54309bm() throws JsonParseException {
        m54312bj();
        if (!this.f13971m.m54241d()) {
            m54783a(125, ']');
        }
        this.f13971m = this.f13971m.m54528p();
    }
}
