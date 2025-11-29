package com.fasterxml.jackson.core.p165d;

import com.amazonaws.services.p092s3.internal.Constants;
import com.fasterxml.jackson.core.AbstractC4811g;
import com.fasterxml.jackson.core.AbstractC4813i;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.p163b.AbstractC4773b;
import com.fasterxml.jackson.core.p167e.C4798b;
import com.fasterxml.jackson.core.p168io.C4814a;
import com.fasterxml.jackson.core.p168io.C4816c;
import com.fasterxml.jackson.core.util.C4832c;
import com.fasterxml.jackson.core.util.C4837h;
import com.tencent.bugly.Bugly;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;

/* renamed from: com.fasterxml.jackson.core.d.g */
/* loaded from: classes3.dex */
public class C4790g extends AbstractC4773b {

    /* renamed from: aB */
    protected static final int f14179aB = JsonParser.Feature.ALLOW_TRAILING_COMMA.getMask();

    /* renamed from: aC */
    protected static final int[] f14180aC = C4814a.m54130a();

    /* renamed from: aD */
    protected Reader f14181aD;

    /* renamed from: aE */
    protected char[] f14182aE;

    /* renamed from: aF */
    protected boolean f14183aF;

    /* renamed from: aG */
    protected AbstractC4811g f14184aG;

    /* renamed from: aH */
    protected final C4798b f14185aH;

    /* renamed from: aI */
    protected final int f14186aI;

    /* renamed from: aJ */
    protected boolean f14187aJ;

    /* renamed from: aK */
    protected long f14188aK;

    /* renamed from: aL */
    protected int f14189aL;

    /* renamed from: aM */
    protected int f14190aM;

    public C4790g(C4816c cVar, int i, Reader reader, AbstractC4811g gVar, C4798b bVar, char[] cArr, int i2, int i3, boolean z) {
        super(cVar, i);
        this.f14181aD = reader;
        this.f14182aE = cArr;
        this.f13963e = i2;
        this.f13964f = i3;
        this.f14184aG = gVar;
        this.f14185aH = bVar;
        this.f14186aI = bVar.m54162f();
        this.f14183aF = z;
    }

    public C4790g(C4816c cVar, int i, Reader reader, AbstractC4811g gVar, C4798b bVar) {
        super(cVar, i);
        this.f14181aD = reader;
        this.f14182aE = cVar.m54096h();
        this.f13963e = 0;
        this.f13964f = 0;
        this.f14184aG = gVar;
        this.f14185aH = bVar;
        this.f14186aI = bVar.m54162f();
        this.f14183aF = true;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public AbstractC4811g mo52570a() {
        return this.f14184aG;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public void mo52566a(AbstractC4811g gVar) {
        this.f14184aG = gVar;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public int mo54508a(Writer writer) throws IOException {
        int i = this.f13964f - this.f13963e;
        if (i < 1) {
            return 0;
        }
        writer.write(this.f14182aE, this.f13963e, i);
        return i;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: r_ */
    public Object mo53944r_() {
        return this.f14181aD;
    }

    @Deprecated
    /* renamed from: l */
    protected char m54468l(String str) throws IOException {
        return m54486b(str, (JsonToken) null);
    }

    /* renamed from: b */
    protected char m54486b(String str, JsonToken jsonToken) throws IOException {
        if (this.f13963e >= this.f13964f && !m54503aK()) {
            m54751a(str, jsonToken);
        }
        char[] cArr = this.f14182aE;
        int i = this.f13963e;
        this.f13963e = i + 1;
        return cArr[i];
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b
    /* renamed from: ao */
    protected void mo54329ao() throws IOException {
        if (this.f14181aD != null) {
            if (this.f13961c.m54106c() || mo53951c(JsonParser.Feature.AUTO_CLOSE_SOURCE)) {
                this.f14181aD.close();
            }
            this.f14181aD = null;
        }
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b
    /* renamed from: ap */
    protected void mo54328ap() throws IOException {
        char[] cArr;
        super.mo54328ap();
        this.f14185aH.m54173b();
        if (this.f14183aF && (cArr = this.f14182aE) != null) {
            this.f14182aE = null;
            this.f13961c.m54113a(cArr);
        }
    }

    /* renamed from: aJ */
    protected void m54504aJ() throws IOException {
        if (!m54503aK()) {
            m54743aG();
        }
    }

    /* renamed from: aK */
    protected boolean m54503aK() throws IOException {
        int i = this.f13964f;
        long j = i;
        this.f13965g += j;
        this.f13967i -= i;
        this.f14188aK -= j;
        Reader reader = this.f14181aD;
        if (reader != null) {
            char[] cArr = this.f14182aE;
            int read = reader.read(cArr, 0, cArr.length);
            if (read > 0) {
                this.f13963e = 0;
                this.f13964f = read;
                return true;
            }
            mo54329ao();
            if (read == 0) {
                throw new IOException("Reader returned 0 characters when trying to read " + this.f13964f);
            }
        }
        return false;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: G */
    public final String mo52584G() throws IOException {
        JsonToken jsonToken = this.f14034az;
        if (jsonToken != JsonToken.VALUE_STRING) {
            return m54474c(jsonToken);
        }
        if (this.f14187aJ) {
            this.f14187aJ = false;
            mo54347aD();
        }
        return this.f13973o.m53905h();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: b */
    public int mo53954b(Writer writer) throws IOException {
        JsonToken jsonToken = this.f14034az;
        if (jsonToken == JsonToken.VALUE_STRING) {
            if (this.f14187aJ) {
                this.f14187aJ = false;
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
    public final String mo53959ac() throws IOException {
        if (this.f14034az == JsonToken.VALUE_STRING) {
            if (this.f14187aJ) {
                this.f14187aJ = false;
                mo54347aD();
            }
            return this.f13973o.m53905h();
        } else if (this.f14034az == JsonToken.FIELD_NAME) {
            return mo52585E();
        } else {
            return super.mo53950c((String) null);
        }
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: c */
    public final String mo53950c(String str) throws IOException {
        if (this.f14034az == JsonToken.VALUE_STRING) {
            if (this.f14187aJ) {
                this.f14187aJ = false;
                mo54347aD();
            }
            return this.f13973o.m53905h();
        } else if (this.f14034az == JsonToken.FIELD_NAME) {
            return mo52585E();
        } else {
            return super.mo53950c(str);
        }
    }

    /* renamed from: c */
    protected final String m54474c(JsonToken jsonToken) {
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
    public final char[] mo52583H() throws IOException {
        if (this.f14034az == null) {
            return null;
        }
        int id = this.f14034az.m54793id();
        if (id != 5) {
            if (id != 6) {
                if (!(id == 7 || id == 8)) {
                    return this.f14034az.asCharArray();
                }
            } else if (this.f14187aJ) {
                this.f14187aJ = false;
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
    public final int mo52582I() throws IOException {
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
        } else if (this.f14187aJ) {
            this.f14187aJ = false;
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
    public final int mo52581J() throws java.io.IOException {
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
            boolean r0 = r3.f14187aJ
            if (r0 == 0) goto L22
            r3.f14187aJ = r1
            r3.mo54347aD()
        L22:
            com.fasterxml.jackson.core.util.h r0 = r3.f13973o
            int r0 = r0.m53911e()
            return r0
        L29:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4790g.mo52581J():int");
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b, com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public byte[] mo52569a(Base64Variant base64Variant) throws IOException {
        if (this.f14034az == JsonToken.VALUE_EMBEDDED_OBJECT && this.f13977s != null) {
            return this.f13977s;
        }
        if (this.f14034az != JsonToken.VALUE_STRING) {
            m54727j("Current token (" + this.f14034az + ") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary");
        }
        if (this.f14187aJ) {
            try {
                this.f13977s = m54475c(base64Variant);
                this.f14187aJ = false;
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
        if (!this.f14187aJ || this.f14034az != JsonToken.VALUE_STRING) {
            byte[] a = mo52569a(base64Variant);
            outputStream.write(a);
            return a.length;
        }
        byte[] g = this.f13961c.m54097g();
        try {
            return m54509a(base64Variant, outputStream, g);
        } finally {
            this.f13961c.m54104c(g);
        }
    }

    /* renamed from: a */
    protected int m54509a(Base64Variant base64Variant, OutputStream outputStream, byte[] bArr) throws IOException {
        int i = 3;
        int length = bArr.length - 3;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (this.f13963e >= this.f13964f) {
                m54504aJ();
            }
            char[] cArr = this.f14182aE;
            int i4 = this.f13963e;
            this.f13963e = i4 + 1;
            char c = cArr[i4];
            if (c > ' ') {
                int decodeBase64Char = base64Variant.decodeBase64Char(c);
                if (decodeBase64Char < 0) {
                    if (c == '\"') {
                        break;
                    }
                    decodeBase64Char = m54781a(base64Variant, c, 0);
                    if (decodeBase64Char < 0) {
                    }
                }
                if (i3 > length) {
                    i2 += i3;
                    outputStream.write(bArr, 0, i3);
                    i3 = 0;
                }
                if (this.f13963e >= this.f13964f) {
                    m54504aJ();
                }
                char[] cArr2 = this.f14182aE;
                int i5 = this.f13963e;
                this.f13963e = i5 + 1;
                char c2 = cArr2[i5];
                int decodeBase64Char2 = base64Variant.decodeBase64Char(c2);
                if (decodeBase64Char2 < 0) {
                    decodeBase64Char2 = m54781a(base64Variant, c2, 1);
                }
                int i6 = (decodeBase64Char << 6) | decodeBase64Char2;
                if (this.f13963e >= this.f13964f) {
                    m54504aJ();
                }
                char[] cArr3 = this.f14182aE;
                int i7 = this.f13963e;
                this.f13963e = i7 + 1;
                char c3 = cArr3[i7];
                int decodeBase64Char3 = base64Variant.decodeBase64Char(c3);
                if (decodeBase64Char3 < 0) {
                    if (decodeBase64Char3 != -2) {
                        if (c3 == '\"') {
                            i3++;
                            bArr[i3] = (byte) (i6 >> 4);
                            if (base64Variant.usesPadding()) {
                                this.f13963e--;
                                m54759b(base64Variant);
                            }
                        } else {
                            decodeBase64Char3 = m54781a(base64Variant, c3, 2);
                        }
                    }
                    if (decodeBase64Char3 == -2) {
                        if (this.f13963e >= this.f13964f) {
                            m54504aJ();
                        }
                        char[] cArr4 = this.f14182aE;
                        int i8 = this.f13963e;
                        this.f13963e = i8 + 1;
                        char c4 = cArr4[i8];
                        if (base64Variant.usesPaddingChar(c4) || m54781a(base64Variant, c4, i) == -2) {
                            i3++;
                            bArr[i3] = (byte) (i6 >> 4);
                        } else {
                            throw m54779a(base64Variant, c4, i, "expected padding character '" + base64Variant.getPaddingChar() + "'");
                        }
                    }
                }
                int i9 = (i6 << 6) | decodeBase64Char3;
                if (this.f13963e >= this.f13964f) {
                    m54504aJ();
                }
                char[] cArr5 = this.f14182aE;
                int i10 = this.f13963e;
                this.f13963e = i10 + 1;
                char c5 = cArr5[i10];
                int decodeBase64Char4 = base64Variant.decodeBase64Char(c5);
                if (decodeBase64Char4 < 0) {
                    if (decodeBase64Char4 != -2) {
                        if (c5 == '\"') {
                            int i11 = i9 >> 2;
                            int i12 = i3 + 1;
                            bArr[i3] = (byte) (i11 >> 8);
                            i3 = i12 + 1;
                            bArr[i12] = (byte) i11;
                            if (base64Variant.usesPadding()) {
                                this.f13963e--;
                                m54759b(base64Variant);
                            }
                        } else {
                            decodeBase64Char4 = m54781a(base64Variant, c5, 3);
                        }
                    }
                    if (decodeBase64Char4 == -2) {
                        int i13 = i9 >> 2;
                        int i14 = i3 + 1;
                        bArr[i3] = (byte) (i13 >> 8);
                        i3 = i14 + 1;
                        bArr[i14] = (byte) i13;
                        i = 3;
                    }
                }
                int i15 = (i9 << 6) | decodeBase64Char4;
                int i16 = i3 + 1;
                bArr[i3] = (byte) (i15 >> 16);
                int i17 = i16 + 1;
                bArr[i16] = (byte) (i15 >> 8);
                i3 = i17 + 1;
                bArr[i17] = (byte) i15;
                i = 3;
            }
            i = 3;
        }
        this.f14187aJ = false;
        if (i3 <= 0) {
            return i2;
        }
        int i18 = i2 + i3;
        outputStream.write(bArr, 0, i3);
        return i18;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: n */
    public final JsonToken mo52548n() throws IOException {
        JsonToken jsonToken;
        if (this.f14034az == JsonToken.FIELD_NAME) {
            return m54495aS();
        }
        this.f13978t = 0;
        if (this.f14187aJ) {
            m54497aQ();
        }
        int aX = m54490aX();
        if (aX < 0) {
            close();
            this.f14034az = null;
            return null;
        }
        this.f13977s = null;
        if (aX == 93 || aX == 125) {
            m54462q(aX);
            return this.f14034az;
        }
        if (this.f13971m.m54526r()) {
            aX = m54463p(aX);
            if ((this.f13926a & f14179aB) != 0 && (aX == 93 || aX == 125)) {
                m54462q(aX);
                return this.f14034az;
            }
        }
        boolean d = this.f13971m.m54241d();
        if (d) {
            m54476bh();
            this.f13971m.m54532a(aX == 34 ? m54501aM() : m54471j(aX));
            this.f14034az = JsonToken.FIELD_NAME;
            aX = m54492aV();
        }
        m54477bg();
        if (aX == 34) {
            this.f14187aJ = true;
            jsonToken = JsonToken.VALUE_STRING;
        } else if (aX == 45) {
            jsonToken = m54502aL();
        } else if (aX == 91) {
            if (!d) {
                this.f13971m = this.f13971m.m54537a(this.f13969k, this.f13970l);
            }
            jsonToken = JsonToken.START_ARRAY;
        } else if (aX == 102) {
            m54479be();
            jsonToken = JsonToken.VALUE_FALSE;
        } else if (aX != 110) {
            if (aX != 116) {
                if (aX == 123) {
                    if (!d) {
                        this.f13971m = this.f13971m.m54531b(this.f13969k, this.f13970l);
                    }
                    jsonToken = JsonToken.START_OBJECT;
                } else if (aX != 125) {
                    switch (aX) {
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
                            jsonToken = m54472i(aX);
                            break;
                        default:
                            jsonToken = m54470k(aX);
                            break;
                    }
                } else {
                    m54737c(aX, "expected a value");
                }
            }
            m54480bd();
            jsonToken = JsonToken.VALUE_TRUE;
        } else {
            m54478bf();
            jsonToken = JsonToken.VALUE_NULL;
        }
        if (d) {
            this.f13972n = jsonToken;
            return this.f14034az;
        }
        this.f14034az = jsonToken;
        return jsonToken;
    }

    /* renamed from: aS */
    private final JsonToken m54495aS() {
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
        if (this.f14187aJ) {
            this.f14187aJ = false;
            mo54347aD();
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public boolean mo54358a(AbstractC4813i iVar) throws IOException {
        int i = 0;
        this.f13978t = 0;
        if (this.f14034az == JsonToken.FIELD_NAME) {
            m54495aS();
            return false;
        }
        if (this.f14187aJ) {
            m54497aQ();
        }
        int aX = m54490aX();
        if (aX < 0) {
            close();
            this.f14034az = null;
            return false;
        }
        this.f13977s = null;
        if (aX == 93 || aX == 125) {
            m54462q(aX);
            return false;
        }
        if (this.f13971m.m54526r()) {
            aX = m54463p(aX);
            if ((this.f13926a & f14179aB) != 0 && (aX == 93 || aX == 125)) {
                m54462q(aX);
                return false;
            }
        }
        if (!this.f13971m.m54241d()) {
            m54477bg();
            m54467m(aX);
            return false;
        }
        m54476bh();
        if (aX == 34) {
            char[] asQuotedChars = iVar.asQuotedChars();
            int length = asQuotedChars.length;
            if (this.f13963e + length + 4 < this.f13964f) {
                int i2 = this.f13963e + length;
                if (this.f14182aE[i2] == '\"') {
                    int i3 = this.f13963e;
                    while (i3 != i2) {
                        if (asQuotedChars[i] == this.f14182aE[i3]) {
                            i++;
                            i3++;
                        }
                    }
                    this.f13971m.m54532a(iVar.getValue());
                    m54469l(m54464o(i3 + 1));
                    return true;
                }
            }
        }
        return m54473e(aX, iVar.getValue());
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: p */
    public String mo52547p() throws IOException {
        JsonToken jsonToken;
        this.f13978t = 0;
        if (this.f14034az == JsonToken.FIELD_NAME) {
            m54495aS();
            return null;
        }
        if (this.f14187aJ) {
            m54497aQ();
        }
        int aX = m54490aX();
        if (aX < 0) {
            close();
            this.f14034az = null;
            return null;
        }
        this.f13977s = null;
        if (aX == 93 || aX == 125) {
            m54462q(aX);
            return null;
        }
        if (this.f13971m.m54526r()) {
            aX = m54463p(aX);
            if ((this.f13926a & f14179aB) != 0 && (aX == 93 || aX == 125)) {
                m54462q(aX);
                return null;
            }
        }
        if (!this.f13971m.m54241d()) {
            m54477bg();
            m54467m(aX);
            return null;
        }
        m54476bh();
        String aM = aX == 34 ? m54501aM() : m54471j(aX);
        this.f13971m.m54532a(aM);
        this.f14034az = JsonToken.FIELD_NAME;
        int aV = m54492aV();
        m54477bg();
        if (aV == 34) {
            this.f14187aJ = true;
            this.f13972n = JsonToken.VALUE_STRING;
            return aM;
        }
        if (aV == 45) {
            jsonToken = m54502aL();
        } else if (aV == 91) {
            jsonToken = JsonToken.START_ARRAY;
        } else if (aV == 102) {
            m54479be();
            jsonToken = JsonToken.VALUE_FALSE;
        } else if (aV == 110) {
            m54478bf();
            jsonToken = JsonToken.VALUE_NULL;
        } else if (aV == 116) {
            m54480bd();
            jsonToken = JsonToken.VALUE_TRUE;
        } else if (aV != 123) {
            switch (aV) {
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
                    jsonToken = m54472i(aV);
                    break;
                default:
                    jsonToken = m54470k(aV);
                    break;
            }
        } else {
            jsonToken = JsonToken.START_OBJECT;
        }
        this.f13972n = jsonToken;
        return aM;
    }

    /* renamed from: l */
    private final void m54469l(int i) throws IOException {
        this.f14034az = JsonToken.FIELD_NAME;
        m54477bg();
        if (i == 34) {
            this.f14187aJ = true;
            this.f13972n = JsonToken.VALUE_STRING;
        } else if (i == 45) {
            this.f13972n = m54502aL();
        } else if (i == 91) {
            this.f13972n = JsonToken.START_ARRAY;
        } else if (i == 102) {
            m54507a(Bugly.SDK_IS_DEV, 1);
            this.f13972n = JsonToken.VALUE_FALSE;
        } else if (i == 110) {
            m54507a(Constants.f8361n, 1);
            this.f13972n = JsonToken.VALUE_NULL;
        } else if (i == 116) {
            m54507a("true", 1);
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
                    this.f13972n = m54472i(i);
                    return;
                default:
                    this.f13972n = m54470k(i);
                    return;
            }
        } else {
            this.f13972n = JsonToken.START_OBJECT;
        }
    }

    /* renamed from: e */
    protected boolean m54473e(int i, String str) throws IOException {
        JsonToken jsonToken;
        String aM = i == 34 ? m54501aM() : m54471j(i);
        this.f13971m.m54532a(aM);
        this.f14034az = JsonToken.FIELD_NAME;
        int aV = m54492aV();
        m54477bg();
        if (aV == 34) {
            this.f14187aJ = true;
            this.f13972n = JsonToken.VALUE_STRING;
            return str.equals(aM);
        }
        if (aV == 45) {
            jsonToken = m54502aL();
        } else if (aV == 91) {
            jsonToken = JsonToken.START_ARRAY;
        } else if (aV == 102) {
            m54479be();
            jsonToken = JsonToken.VALUE_FALSE;
        } else if (aV == 110) {
            m54478bf();
            jsonToken = JsonToken.VALUE_NULL;
        } else if (aV == 116) {
            m54480bd();
            jsonToken = JsonToken.VALUE_TRUE;
        } else if (aV != 123) {
            switch (aV) {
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
                    jsonToken = m54472i(aV);
                    break;
                default:
                    jsonToken = m54470k(aV);
                    break;
            }
        } else {
            jsonToken = JsonToken.START_OBJECT;
        }
        this.f13972n = jsonToken;
        return str.equals(aM);
    }

    /* renamed from: m */
    private final JsonToken m54467m(int i) throws IOException {
        if (i == 34) {
            this.f14187aJ = true;
            JsonToken jsonToken = JsonToken.VALUE_STRING;
            this.f14034az = jsonToken;
            return jsonToken;
        }
        if (i != 44) {
            if (i == 45) {
                JsonToken aL = m54502aL();
                this.f14034az = aL;
                return aL;
            } else if (i == 91) {
                this.f13971m = this.f13971m.m54537a(this.f13969k, this.f13970l);
                JsonToken jsonToken2 = JsonToken.START_ARRAY;
                this.f14034az = jsonToken2;
                return jsonToken2;
            } else if (i != 93) {
                if (i == 102) {
                    m54507a(Bugly.SDK_IS_DEV, 1);
                    JsonToken jsonToken3 = JsonToken.VALUE_FALSE;
                    this.f14034az = jsonToken3;
                    return jsonToken3;
                } else if (i == 110) {
                    m54507a(Constants.f8361n, 1);
                    JsonToken jsonToken4 = JsonToken.VALUE_NULL;
                    this.f14034az = jsonToken4;
                    return jsonToken4;
                } else if (i == 116) {
                    m54507a("true", 1);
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
                            JsonToken i2 = m54472i(i);
                            this.f14034az = i2;
                            return i2;
                    }
                    JsonToken k = m54470k(i);
                    this.f14034az = k;
                    return k;
                } else {
                    this.f13971m = this.f13971m.m54531b(this.f13969k, this.f13970l);
                    JsonToken jsonToken6 = JsonToken.START_OBJECT;
                    this.f14034az = jsonToken6;
                    return jsonToken6;
                }
            }
        }
        if (mo53951c(JsonParser.Feature.ALLOW_MISSING_VALUES)) {
            this.f13963e--;
            JsonToken jsonToken7 = JsonToken.VALUE_NULL;
            this.f14034az = jsonToken7;
            return jsonToken7;
        }
        JsonToken k2 = m54470k(i);
        this.f14034az = k2;
        return k2;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: q */
    public final String mo54291q() throws IOException {
        if (this.f14034az == JsonToken.FIELD_NAME) {
            this.f13975q = false;
            JsonToken jsonToken = this.f13972n;
            this.f13972n = null;
            this.f14034az = jsonToken;
            if (jsonToken == JsonToken.VALUE_STRING) {
                if (this.f14187aJ) {
                    this.f14187aJ = false;
                    mo54347aD();
                }
                return this.f13973o.m53905h();
            }
            if (jsonToken == JsonToken.START_ARRAY) {
                this.f13971m = this.f13971m.m54537a(this.f13969k, this.f13970l);
            } else if (jsonToken == JsonToken.START_OBJECT) {
                this.f13971m = this.f13971m.m54531b(this.f13969k, this.f13970l);
            }
            return null;
        } else if (mo52548n() == JsonToken.VALUE_STRING) {
            return mo52584G();
        } else {
            return null;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: b */
    public final int mo54326b(int i) throws IOException {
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
    public final long mo54360a(long j) throws IOException {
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
    public final Boolean mo54289r() throws IOException {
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
        if (n != null) {
            int id = n.m54793id();
            if (id == 9) {
                return Boolean.TRUE;
            }
            if (id == 10) {
                return Boolean.FALSE;
            }
        }
        return null;
    }

    /* renamed from: i */
    protected final JsonToken m54472i(int i) throws IOException {
        int i2 = this.f13963e;
        int i3 = i2 - 1;
        int i4 = this.f13964f;
        if (i == 48) {
            return m54484b(false, i3);
        }
        int i5 = 1;
        while (i2 < i4) {
            int i6 = i2 + 1;
            char c = this.f14182aE[i2];
            if (c >= '0' && c <= '9') {
                i5++;
                i2 = i6;
            } else if (c == '.' || c == 'e' || c == 'E') {
                this.f13963e = i6;
                return m54512a(c, i3, i6, false, i5);
            } else {
                int i7 = i6 - 1;
                this.f13963e = i7;
                if (this.f13971m.m54242c()) {
                    m54465n(c);
                }
                this.f13973o.m53923a(this.f14182aE, i3, i7 - i3);
                return m54777a(false, i5);
            }
        }
        this.f13963e = i3;
        return m54484b(false, i3);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r7v0 ??, r7v1 ??, r7v19 ??, r7v2 ??, r7v7 ??, r7v12 ??, r7v14 ??, r7v9 ??, r7v6 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x006e -> B:27:0x004e). Please submit an issue!!! */
    /* renamed from: a */
    private final com.fasterxml.jackson.core.JsonToken m54512a(
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r7v0 ??, r7v1 ??, r7v19 ??, r7v2 ??, r7v7 ??, r7v12 ??, r7v14 ??, r7v9 ??, r7v6 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r7v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:227)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:212)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:165)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:364)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:304)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:270)
        	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.util.ArrayList.forEach(ArrayList.java:1257)
        	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:390)
        	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */

    /* renamed from: aL */
    protected final JsonToken m54502aL() throws IOException {
        int i = this.f13963e;
        int i2 = i - 1;
        int i3 = this.f13964f;
        if (i >= i3) {
            return m54484b(true, i2);
        }
        int i4 = i + 1;
        char c = this.f14182aE[i];
        if (c > '9' || c < '0') {
            this.f13963e = i4;
            return m54510a((int) c, true);
        } else if (c == '0') {
            return m54484b(true, i2);
        } else {
            int i5 = 1;
            while (i4 < i3) {
                int i6 = i4 + 1;
                char c2 = this.f14182aE[i4];
                if (c2 >= '0' && c2 <= '9') {
                    i5++;
                    i4 = i6;
                } else if (c2 == '.' || c2 == 'e' || c2 == 'E') {
                    this.f13963e = i6;
                    return m54512a(c2, i2, i6, true, i5);
                } else {
                    int i7 = i6 - 1;
                    this.f13963e = i7;
                    if (this.f13971m.m54242c()) {
                        m54465n(c2);
                    }
                    this.f13973o.m53923a(this.f14182aE, i2, i7 - i2);
                    return m54777a(true, i5);
                }
            }
            return m54484b(true, i2);
        }
    }

    /* renamed from: b */
    private final JsonToken m54484b(boolean z, int i) throws IOException {
        int i2;
        char c;
        boolean z2;
        int i3;
        char c2;
        this.f13963e = z ? i + 1 : i;
        char[] n = this.f13973o.m53899n();
        int i4 = 0;
        if (z) {
            n[0] = '-';
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (this.f13963e < this.f13964f) {
            char[] cArr = this.f14182aE;
            int i5 = this.f13963e;
            this.f13963e = i5 + 1;
            c = cArr[i5];
        } else {
            c = m54486b("No digit following minus sign", JsonToken.VALUE_NUMBER_INT);
        }
        if (c == '0') {
            c = m54494aT();
        }
        char[] cArr2 = n;
        int i6 = 0;
        while (c >= '0' && c <= '9') {
            i6++;
            if (i2 >= cArr2.length) {
                cArr2 = this.f13973o.m53897p();
                i2 = 0;
            }
            int i7 = i2 + 1;
            cArr2[i2] = c;
            if (this.f13963e >= this.f13964f && !m54503aK()) {
                i2 = i7;
                c = 0;
                z2 = true;
                break;
            }
            char[] cArr3 = this.f14182aE;
            int i8 = this.f13963e;
            this.f13963e = i8 + 1;
            c = cArr3[i8];
            i2 = i7;
        }
        z2 = false;
        if (i6 == 0) {
            return m54510a(c, z);
        }
        if (c == '.') {
            if (i2 >= cArr2.length) {
                cArr2 = this.f13973o.m53897p();
                i2 = 0;
            }
            int i9 = i2 + 1;
            cArr2[i2] = c;
            int i10 = 0;
            while (true) {
                if (this.f13963e >= this.f13964f && !m54503aK()) {
                    z2 = true;
                    break;
                }
                char[] cArr4 = this.f14182aE;
                int i11 = this.f13963e;
                this.f13963e = i11 + 1;
                c = cArr4[i11];
                if (c < '0' || c > '9') {
                    break;
                }
                i10++;
                if (i9 >= cArr2.length) {
                    cArr2 = this.f13973o.m53897p();
                    i9 = 0;
                }
                i9++;
                cArr2[i9] = c;
            }
            if (i10 == 0) {
                m54740b(c, "Decimal point not followed by a digit");
            }
            i2 = i9;
            i3 = i10;
        } else {
            i3 = 0;
        }
        if (c == 'e' || c == 'E') {
            if (i2 >= cArr2.length) {
                cArr2 = this.f13973o.m53897p();
                i2 = 0;
            }
            int i12 = i2 + 1;
            cArr2[i2] = c;
            if (this.f13963e < this.f13964f) {
                char[] cArr5 = this.f14182aE;
                int i13 = this.f13963e;
                this.f13963e = i13 + 1;
                c2 = cArr5[i13];
            } else {
                c2 = m54468l("expected a digit for number exponent");
            }
            if (c2 == '-' || c2 == '+') {
                if (i12 >= cArr2.length) {
                    cArr2 = this.f13973o.m53897p();
                    i12 = 0;
                }
                i12++;
                cArr2[i12] = c2;
                if (this.f13963e < this.f13964f) {
                    char[] cArr6 = this.f14182aE;
                    int i14 = this.f13963e;
                    this.f13963e = i14 + 1;
                    c2 = cArr6[i14];
                } else {
                    c2 = m54468l("expected a digit for number exponent");
                }
            }
            c = c2;
            int i15 = 0;
            while (c <= '9' && c >= '0') {
                i15++;
                if (i12 >= cArr2.length) {
                    cArr2 = this.f13973o.m53897p();
                    i12 = 0;
                }
                i2 = i12 + 1;
                cArr2[i12] = c;
                if (this.f13963e >= this.f13964f && !m54503aK()) {
                    i4 = i15;
                    z2 = true;
                    break;
                }
                char[] cArr7 = this.f14182aE;
                int i16 = this.f13963e;
                this.f13963e = i16 + 1;
                c = cArr7[i16];
                i12 = i2;
            }
            i4 = i15;
            i2 = i12;
            if (i4 == 0) {
                m54740b(c, "Exponent indicator not followed by a digit");
            }
        }
        if (!z2) {
            this.f13963e--;
            if (this.f13971m.m54242c()) {
                m54465n(c);
            }
        }
        this.f13973o.m53928a(i2);
        return m54776a(z, i6, i3, i4);
    }

    /* renamed from: aT */
    private final char m54494aT() throws IOException {
        char c;
        if (this.f13963e >= this.f13964f || ((c = this.f14182aE[this.f13963e]) >= '0' && c <= '9')) {
            return m54493aU();
        }
        return '0';
    }

    /* renamed from: aU */
    private char m54493aU() throws IOException {
        char c;
        if ((this.f13963e >= this.f13964f && !m54503aK()) || (c = this.f14182aE[this.f13963e]) < '0' || c > '9') {
            return '0';
        }
        if (!mo53951c(JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS)) {
            m54733f("Leading zeroes not allowed");
        }
        this.f13963e++;
        if (c == '0') {
            do {
                if (this.f13963e >= this.f13964f && !m54503aK()) {
                    break;
                }
                c = this.f14182aE[this.f13963e];
                if (c < '0' || c > '9') {
                    return '0';
                }
                this.f13963e++;
            } while (c == '0');
        }
        return c;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r9v0 ??, r9v1 ??, r9v5 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    /* renamed from: a */
    protected com.fasterxml.jackson.core.JsonToken m54510a(
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r9v0 ??, r9v1 ??, r9v5 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r9v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:227)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:212)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:165)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:364)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:304)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:270)
        	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.util.ArrayList.forEach(ArrayList.java:1257)
        	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:390)
        	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */

    /* renamed from: n */
    private final void m54465n(int i) throws IOException {
        this.f13963e++;
        if (i == 9) {
            return;
        }
        if (i == 10) {
            this.f13966h++;
            this.f13967i = this.f13963e;
        } else if (i == 13) {
            m54496aR();
        } else if (i != 32) {
            m54734f(i);
        }
    }

    /* renamed from: aM */
    protected final String m54501aM() throws IOException {
        int i = this.f13963e;
        int i2 = this.f14186aI;
        int[] iArr = f14180aC;
        while (true) {
            if (i >= this.f13964f) {
                break;
            }
            char c = this.f14182aE[i];
            if (c >= iArr.length || iArr[c] == 0) {
                i2 = (i2 * 33) + c;
                i++;
            } else if (c == '\"') {
                int i3 = this.f13963e;
                this.f13963e = i + 1;
                return this.f14185aH.m54176a(this.f14182aE, i3, i - i3, i2);
            }
        }
        int i4 = this.f13963e;
        this.f13963e = i;
        return m54513a(i4, i2, 34);
    }

    /* renamed from: a */
    private String m54513a(int i, int i2, int i3) throws IOException {
        this.f13973o.m53923a(this.f14182aE, i, this.f13963e - i);
        char[] m = this.f13973o.m53900m();
        int o = this.f13973o.m53898o();
        while (true) {
            if (this.f13963e >= this.f13964f && !m54503aK()) {
                m54751a(" in field name", JsonToken.FIELD_NAME);
            }
            char[] cArr = this.f14182aE;
            int i4 = this.f13963e;
            this.f13963e = i4 + 1;
            char c = cArr[i4];
            if (c <= '\\') {
                if (c == '\\') {
                    c = mo54327az();
                } else if (c <= i3) {
                    if (c == i3) {
                        this.f13973o.m53928a(o);
                        C4837h hVar = this.f13973o;
                        return this.f14185aH.m54176a(hVar.m53907g(), hVar.m53911e(), hVar.m53913d(), i2);
                    } else if (c < ' ') {
                        m54736d(c, "name");
                    }
                }
            }
            i2 = (i2 * 33) + c;
            int i5 = o + 1;
            m[o] = c;
            if (i5 >= m.length) {
                m = this.f13973o.m53897p();
                o = 0;
            } else {
                o = i5;
            }
        }
    }

    /* renamed from: j */
    protected String m54471j(int i) throws IOException {
        boolean z;
        if (i == 39 && mo53951c(JsonParser.Feature.ALLOW_SINGLE_QUOTES)) {
            return m54500aN();
        }
        if (!mo53951c(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES)) {
            m54737c(i, "was expecting double-quote to start field name");
        }
        int[] c = C4814a.m54126c();
        int length = c.length;
        if (i < length) {
            z = c[i] == 0;
        } else {
            z = Character.isJavaIdentifierPart((char) i);
        }
        if (!z) {
            m54737c(i, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        int i2 = this.f13963e;
        int i3 = this.f14186aI;
        int i4 = this.f13964f;
        if (i2 < i4) {
            do {
                char c2 = this.f14182aE[i2];
                if (c2 < length) {
                    if (c[c2] != 0) {
                        int i5 = this.f13963e - 1;
                        this.f13963e = i2;
                        return this.f14185aH.m54176a(this.f14182aE, i5, i2 - i5, i3);
                    }
                } else if (!Character.isJavaIdentifierPart(c2)) {
                    int i6 = this.f13963e - 1;
                    this.f13963e = i2;
                    return this.f14185aH.m54176a(this.f14182aE, i6, i2 - i6, i3);
                }
                i3 = (i3 * 33) + c2;
                i2++;
            } while (i2 < i4);
            this.f13963e = i2;
            return m54511a(this.f13963e - 1, i3, c);
        }
        this.f13963e = i2;
        return m54511a(this.f13963e - 1, i3, c);
    }

    /* renamed from: aN */
    protected String m54500aN() throws IOException {
        int i = this.f13963e;
        int i2 = this.f14186aI;
        int i3 = this.f13964f;
        if (i < i3) {
            int[] iArr = f14180aC;
            int length = iArr.length;
            do {
                char c = this.f14182aE[i];
                if (c != '\'') {
                    if (c < length && iArr[c] != 0) {
                        break;
                    }
                    i2 = (i2 * 33) + c;
                    i++;
                } else {
                    int i4 = this.f13963e;
                    this.f13963e = i + 1;
                    return this.f14185aH.m54176a(this.f14182aE, i4, i - i4, i2);
                }
            } while (i < i3);
        }
        int i5 = this.f13963e;
        this.f13963e = i;
        return m54513a(i5, i2, 39);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0017, code lost:
        if (r4 != 44) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0042, code lost:
        if (r3.f13971m.m54244b() == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
        if (mo53951c(com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_MISSING_VALUES) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
        r3.f13963e--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
        return com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.fasterxml.jackson.core.JsonToken m54470k(int r4) throws java.io.IOException {
        /*
            r3 = this;
            r0 = 39
            if (r4 == r0) goto L89
            r0 = 73
            r1 = 1
            if (r4 == r0) goto L6f
            r0 = 78
            if (r4 == r0) goto L55
            r0 = 93
            if (r4 == r0) goto L3c
            r0 = 43
            if (r4 == r0) goto L1b
            r0 = 44
            if (r4 == r0) goto L45
            goto L96
        L1b:
            int r4 = r3.f13963e
            int r0 = r3.f13964f
            if (r4 < r0) goto L2c
            boolean r4 = r3.m54503aK()
            if (r4 != 0) goto L2c
            com.fasterxml.jackson.core.JsonToken r4 = com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT
            r3.m54739b(r4)
        L2c:
            char[] r4 = r3.f14182aE
            int r0 = r3.f13963e
            int r1 = r0 + 1
            r3.f13963e = r1
            char r4 = r4[r0]
            r0 = 0
            com.fasterxml.jackson.core.JsonToken r4 = r3.m54510a(r4, r0)
            return r4
        L3c:
            com.fasterxml.jackson.core.d.d r0 = r3.f13971m
            boolean r0 = r0.m54244b()
            if (r0 != 0) goto L45
            goto L96
        L45:
            com.fasterxml.jackson.core.JsonParser$Feature r0 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_MISSING_VALUES
            boolean r0 = r3.mo53951c(r0)
            if (r0 == 0) goto L96
            int r4 = r3.f13963e
            int r4 = r4 - r1
            r3.f13963e = r4
            com.fasterxml.jackson.core.JsonToken r4 = com.fasterxml.jackson.core.JsonToken.VALUE_NULL
            return r4
        L55:
            java.lang.String r0 = "NaN"
            r3.m54507a(r0, r1)
            com.fasterxml.jackson.core.JsonParser$Feature r1 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS
            boolean r1 = r3.mo53951c(r1)
            if (r1 == 0) goto L69
            r1 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            com.fasterxml.jackson.core.JsonToken r4 = r3.m54778a(r0, r1)
            return r4
        L69:
            java.lang.String r0 = "Non-standard token 'NaN': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"
            r3.m54727j(r0)
            goto L96
        L6f:
            java.lang.String r0 = "Infinity"
            r3.m54507a(r0, r1)
            com.fasterxml.jackson.core.JsonParser$Feature r1 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS
            boolean r1 = r3.mo53951c(r1)
            if (r1 == 0) goto L83
            r1 = 9218868437227405312(0x7ff0000000000000, double:Infinity)
            com.fasterxml.jackson.core.JsonToken r4 = r3.m54778a(r0, r1)
            return r4
        L83:
            java.lang.String r0 = "Non-standard token 'Infinity': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"
            r3.m54727j(r0)
            goto L96
        L89:
            com.fasterxml.jackson.core.JsonParser$Feature r0 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_SINGLE_QUOTES
            boolean r0 = r3.mo53951c(r0)
            if (r0 == 0) goto L96
            com.fasterxml.jackson.core.JsonToken r4 = r3.m54499aO()
            return r4
        L96:
            boolean r0 = java.lang.Character.isJavaIdentifierStart(r4)
            if (r0 == 0) goto Lb3
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = ""
            r0.append(r1)
            char r1 = (char) r4
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "('true', 'false' or 'null')"
            r3.m54505a(r0, r1)
        Lb3:
            java.lang.String r0 = "expected a valid value (number, String, array, object, 'true', 'false' or 'null')"
            r3.m54737c(r4, r0)
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4790g.m54470k(int):com.fasterxml.jackson.core.JsonToken");
    }

    /* renamed from: aO */
    protected JsonToken m54499aO() throws IOException {
        char[] n = this.f13973o.m53899n();
        int o = this.f13973o.m53898o();
        while (true) {
            if (this.f13963e >= this.f13964f && !m54503aK()) {
                m54751a(": was expecting closing quote for a string value", JsonToken.VALUE_STRING);
            }
            char[] cArr = this.f14182aE;
            int i = this.f13963e;
            this.f13963e = i + 1;
            char c = cArr[i];
            if (c <= '\\') {
                if (c == '\\') {
                    c = mo54327az();
                } else if (c <= '\'') {
                    if (c == '\'') {
                        this.f13973o.m53928a(o);
                        return JsonToken.VALUE_STRING;
                    } else if (c < ' ') {
                        m54736d(c, "string value");
                    }
                }
            }
            if (o >= n.length) {
                n = this.f13973o.m53897p();
                o = 0;
            }
            o++;
            n[o] = c;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0061 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m54511a(int r5, int r6, int[] r7) throws java.io.IOException {
        /*
            r4 = this;
            com.fasterxml.jackson.core.util.h r0 = r4.f13973o
            char[] r1 = r4.f14182aE
            int r2 = r4.f13963e
            int r2 = r2 - r5
            r0.m53923a(r1, r5, r2)
            com.fasterxml.jackson.core.util.h r5 = r4.f13973o
            char[] r5 = r5.m53900m()
            com.fasterxml.jackson.core.util.h r0 = r4.f13973o
            int r0 = r0.m53898o()
            int r1 = r7.length
        L17:
            int r2 = r4.f13963e
            int r3 = r4.f13964f
            if (r2 < r3) goto L24
            boolean r2 = r4.m54503aK()
            if (r2 != 0) goto L24
            goto L37
        L24:
            char[] r2 = r4.f14182aE
            int r3 = r4.f13963e
            char r2 = r2[r3]
            if (r2 > r1) goto L31
            r3 = r7[r2]
            if (r3 == 0) goto L51
            goto L37
        L31:
            boolean r3 = java.lang.Character.isJavaIdentifierPart(r2)
            if (r3 != 0) goto L51
        L37:
            com.fasterxml.jackson.core.util.h r5 = r4.f13973o
            r5.m53928a(r0)
            com.fasterxml.jackson.core.util.h r5 = r4.f13973o
            char[] r7 = r5.m53907g()
            int r0 = r5.m53911e()
            int r5 = r5.m53913d()
            com.fasterxml.jackson.core.e.b r1 = r4.f14185aH
            java.lang.String r5 = r1.m54176a(r7, r0, r5, r6)
            return r5
        L51:
            int r3 = r4.f13963e
            int r3 = r3 + 1
            r4.f13963e = r3
            int r6 = r6 * 33
            int r6 = r6 + r2
            int r3 = r0 + 1
            r5[r0] = r2
            int r0 = r5.length
            if (r3 < r0) goto L69
            com.fasterxml.jackson.core.util.h r5 = r4.f13973o
            char[] r5 = r5.m53897p()
            r0 = 0
            goto L17
        L69:
            r0 = r3
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4790g.m54511a(int, int, int[]):java.lang.String");
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b
    /* renamed from: aD */
    protected final void mo54347aD() throws IOException {
        int i = this.f13963e;
        int i2 = this.f13964f;
        if (i < i2) {
            int[] iArr = f14180aC;
            int length = iArr.length;
            while (true) {
                char c = this.f14182aE[i];
                if (c >= length || iArr[c] == 0) {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                } else if (c == '\"') {
                    this.f13973o.m53923a(this.f14182aE, this.f13963e, i - this.f13963e);
                    this.f13963e = i + 1;
                    return;
                }
            }
        }
        this.f13973o.m53917b(this.f14182aE, this.f13963e, i - this.f13963e);
        this.f13963e = i;
        m54498aP();
    }

    /* renamed from: aP */
    protected void m54498aP() throws IOException {
        char[] m = this.f13973o.m53900m();
        int o = this.f13973o.m53898o();
        int[] iArr = f14180aC;
        int length = iArr.length;
        while (true) {
            if (this.f13963e >= this.f13964f && !m54503aK()) {
                m54751a(": was expecting closing quote for a string value", JsonToken.VALUE_STRING);
            }
            char[] cArr = this.f14182aE;
            int i = this.f13963e;
            this.f13963e = i + 1;
            char c = cArr[i];
            if (c < length && iArr[c] != 0) {
                if (c == '\"') {
                    this.f13973o.m53928a(o);
                    return;
                } else if (c == '\\') {
                    c = mo54327az();
                } else if (c < ' ') {
                    m54736d(c, "string value");
                }
            }
            if (o >= m.length) {
                m = this.f13973o.m53897p();
                o = 0;
            }
            o++;
            m[o] = c;
        }
    }

    /* renamed from: aQ */
    protected final void m54497aQ() throws IOException {
        this.f14187aJ = false;
        int i = this.f13963e;
        int i2 = this.f13964f;
        char[] cArr = this.f14182aE;
        while (true) {
            if (i >= i2) {
                this.f13963e = i;
                if (!m54503aK()) {
                    m54751a(": was expecting closing quote for a string value", JsonToken.VALUE_STRING);
                }
                i = this.f13963e;
                i2 = this.f13964f;
            }
            int i3 = i + 1;
            char c = cArr[i];
            if (c <= '\\') {
                if (c == '\\') {
                    this.f13963e = i3;
                    mo54327az();
                    i = this.f13963e;
                    i2 = this.f13964f;
                } else if (c <= '\"') {
                    if (c == '\"') {
                        this.f13963e = i3;
                        return;
                    } else if (c < ' ') {
                        this.f13963e = i3;
                        m54736d(c, "string value");
                    }
                }
            }
            i = i3;
        }
    }

    /* renamed from: aR */
    protected final void m54496aR() throws IOException {
        if ((this.f13963e < this.f13964f || m54503aK()) && this.f14182aE[this.f13963e] == '\n') {
            this.f13963e++;
        }
        this.f13966h++;
        this.f13967i = this.f13963e;
    }

    /* renamed from: aV */
    private final int m54492aV() throws IOException {
        if (this.f13963e + 4 >= this.f13964f) {
            return m54485b(false);
        }
        char c = this.f14182aE[this.f13963e];
        if (c == ':') {
            char[] cArr = this.f14182aE;
            int i = this.f13963e + 1;
            this.f13963e = i;
            char c2 = cArr[i];
            if (c2 <= ' ') {
                if (c2 == ' ' || c2 == '\t') {
                    char[] cArr2 = this.f14182aE;
                    int i2 = this.f13963e + 1;
                    this.f13963e = i2;
                    char c3 = cArr2[i2];
                    if (c3 > ' ') {
                        if (c3 == '/' || c3 == '#') {
                            return m54485b(true);
                        }
                        this.f13963e++;
                        return c3;
                    }
                }
                return m54485b(true);
            } else if (c2 == '/' || c2 == '#') {
                return m54485b(true);
            } else {
                this.f13963e++;
                return c2;
            }
        } else {
            if (c == ' ' || c == '\t') {
                char[] cArr3 = this.f14182aE;
                int i3 = this.f13963e + 1;
                this.f13963e = i3;
                c = cArr3[i3];
            }
            if (c != ':') {
                return m54485b(false);
            }
            char[] cArr4 = this.f14182aE;
            int i4 = this.f13963e + 1;
            this.f13963e = i4;
            char c4 = cArr4[i4];
            if (c4 <= ' ') {
                if (c4 == ' ' || c4 == '\t') {
                    char[] cArr5 = this.f14182aE;
                    int i5 = this.f13963e + 1;
                    this.f13963e = i5;
                    char c5 = cArr5[i5];
                    if (c5 > ' ') {
                        if (c5 == '/' || c5 == '#') {
                            return m54485b(true);
                        }
                        this.f13963e++;
                        return c5;
                    }
                }
                return m54485b(true);
            } else if (c4 == '/' || c4 == '#') {
                return m54485b(true);
            } else {
                this.f13963e++;
                return c4;
            }
        }
    }

    /* renamed from: b */
    private final int m54485b(boolean z) throws IOException {
        while (true) {
            if (this.f13963e < this.f13964f || m54503aK()) {
                char[] cArr = this.f14182aE;
                int i = this.f13963e;
                this.f13963e = i + 1;
                char c = cArr[i];
                if (c > ' ') {
                    if (c == '/') {
                        m54488aZ();
                    } else if (c != '#' || !m54482bb()) {
                        if (z) {
                            return c;
                        }
                        if (c != ':') {
                            m54737c(c, "was expecting a colon to separate field name and value");
                        }
                        z = true;
                    }
                } else if (c < ' ') {
                    if (c == '\n') {
                        this.f13966h++;
                        this.f13967i = this.f13963e;
                    } else if (c == '\r') {
                        m54496aR();
                    } else if (c != '\t') {
                        m54732g(c);
                    }
                }
            } else {
                m54751a(" within/between " + this.f13971m.m54239f() + " entries", (JsonToken) null);
                return -1;
            }
        }
    }

    /* renamed from: o */
    private final int m54464o(int i) throws IOException {
        int i2;
        char[] cArr = this.f14182aE;
        int i3 = i + 1;
        char c = cArr[i];
        if (c == ':') {
            int i4 = i3 + 1;
            char c2 = cArr[i3];
            if (c2 > ' ') {
                if (!(c2 == '/' || c2 == '#')) {
                    this.f13963e = i4;
                    return c2;
                }
            } else if (c2 == ' ' || c2 == '\t') {
                int i5 = i4 + 1;
                char c3 = this.f14182aE[i4];
                if (c3 <= ' ' || c3 == '/' || c3 == '#') {
                    i4 = i5;
                } else {
                    this.f13963e = i5;
                    return c3;
                }
            }
            this.f13963e = i4 - 1;
            return m54485b(true);
        }
        if (c == ' ' || c == '\t') {
            i2 = i3 + 1;
            c = this.f14182aE[i3];
        } else {
            i2 = i3;
        }
        boolean z = c == ':';
        if (z) {
            int i6 = i2 + 1;
            char c4 = this.f14182aE[i2];
            if (c4 > ' ') {
                if (!(c4 == '/' || c4 == '#')) {
                    this.f13963e = i6;
                    return c4;
                }
            } else if (c4 == ' ' || c4 == '\t') {
                int i7 = i6 + 1;
                char c5 = this.f14182aE[i6];
                if (c5 <= ' ' || c5 == '/' || c5 == '#') {
                    i2 = i7;
                } else {
                    this.f13963e = i7;
                    return c5;
                }
            }
            i2 = i6;
        }
        this.f13963e = i2 - 1;
        return m54485b(z);
    }

    /* renamed from: p */
    private final int m54463p(int i) throws IOException {
        if (i != 44) {
            m54737c(i, "was expecting comma to separate " + this.f13971m.m54239f() + " entries");
        }
        while (this.f13963e < this.f13964f) {
            char[] cArr = this.f14182aE;
            int i2 = this.f13963e;
            this.f13963e = i2 + 1;
            char c = cArr[i2];
            if (c > ' ') {
                if (c != '/' && c != '#') {
                    return c;
                }
                this.f13963e--;
                return m54491aW();
            } else if (c < ' ') {
                if (c == '\n') {
                    this.f13966h++;
                    this.f13967i = this.f13963e;
                } else if (c == '\r') {
                    m54496aR();
                } else if (c != '\t') {
                    m54732g(c);
                }
            }
        }
        return m54491aW();
    }

    /* renamed from: aW */
    private final int m54491aW() throws IOException {
        char c;
        while (true) {
            if (this.f13963e < this.f13964f || m54503aK()) {
                char[] cArr = this.f14182aE;
                int i = this.f13963e;
                this.f13963e = i + 1;
                c = cArr[i];
                if (c > ' ') {
                    if (c == '/') {
                        m54488aZ();
                    } else if (c != '#' || !m54482bb()) {
                        break;
                    }
                } else if (c < ' ') {
                    if (c == '\n') {
                        this.f13966h++;
                        this.f13967i = this.f13963e;
                    } else if (c == '\r') {
                        m54496aR();
                    } else if (c != '\t') {
                        m54732g(c);
                    }
                }
            } else {
                throw m54795d("Unexpected end-of-input within/between " + this.f13971m.m54239f() + " entries");
            }
        }
        return c;
    }

    /* renamed from: aX */
    private final int m54490aX() throws IOException {
        if (this.f13963e >= this.f13964f && !m54503aK()) {
            return m54767ar();
        }
        char[] cArr = this.f14182aE;
        int i = this.f13963e;
        this.f13963e = i + 1;
        char c = cArr[i];
        if (c <= ' ') {
            if (c != ' ') {
                if (c == '\n') {
                    this.f13966h++;
                    this.f13967i = this.f13963e;
                } else if (c == '\r') {
                    m54496aR();
                } else if (c != '\t') {
                    m54732g(c);
                }
            }
            while (this.f13963e < this.f13964f) {
                char[] cArr2 = this.f14182aE;
                int i2 = this.f13963e;
                this.f13963e = i2 + 1;
                char c2 = cArr2[i2];
                if (c2 > ' ') {
                    if (c2 != '/' && c2 != '#') {
                        return c2;
                    }
                    this.f13963e--;
                    return m54489aY();
                } else if (c2 != ' ') {
                    if (c2 == '\n') {
                        this.f13966h++;
                        this.f13967i = this.f13963e;
                    } else if (c2 == '\r') {
                        m54496aR();
                    } else if (c2 != '\t') {
                        m54732g(c2);
                    }
                }
            }
            return m54489aY();
        } else if (c != '/' && c != '#') {
            return c;
        } else {
            this.f13963e--;
            return m54489aY();
        }
    }

    /* renamed from: aY */
    private int m54489aY() throws IOException {
        char c;
        while (true) {
            if (this.f13963e >= this.f13964f && !m54503aK()) {
                return m54767ar();
            }
            char[] cArr = this.f14182aE;
            int i = this.f13963e;
            this.f13963e = i + 1;
            c = cArr[i];
            if (c > ' ') {
                if (c == '/') {
                    m54488aZ();
                } else if (c != '#' || !m54482bb()) {
                    break;
                }
            } else if (c != ' ') {
                if (c == '\n') {
                    this.f13966h++;
                    this.f13967i = this.f13963e;
                } else if (c == '\r') {
                    m54496aR();
                } else if (c != '\t') {
                    m54732g(c);
                }
            }
        }
        return c;
    }

    /* renamed from: aZ */
    private void m54488aZ() throws IOException {
        if (!mo53951c(JsonParser.Feature.ALLOW_COMMENTS)) {
            m54737c(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        if (this.f13963e >= this.f13964f && !m54503aK()) {
            m54751a(" in a comment", (JsonToken) null);
        }
        char[] cArr = this.f14182aE;
        int i = this.f13963e;
        this.f13963e = i + 1;
        char c = cArr[i];
        if (c == '/') {
            m54481bc();
        } else if (c == '*') {
            m54483ba();
        } else {
            m54737c(c, "was expecting either '*' or '/' for a comment");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
        m54751a(" in a comment", (com.fasterxml.jackson.core.JsonToken) null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
        return;
     */
    /* renamed from: ba */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m54483ba() throws java.io.IOException {
        /*
            r3 = this;
        L0:
            int r0 = r3.f13963e
            int r1 = r3.f13964f
            if (r0 < r1) goto Lc
            boolean r0 = r3.m54503aK()
            if (r0 == 0) goto L28
        Lc:
            char[] r0 = r3.f14182aE
            int r1 = r3.f13963e
            int r2 = r1 + 1
            r3.f13963e = r2
            char r0 = r0[r1]
            r1 = 42
            if (r0 > r1) goto L0
            if (r0 != r1) goto L40
            int r0 = r3.f13963e
            int r1 = r3.f13964f
            if (r0 < r1) goto L2f
            boolean r0 = r3.m54503aK()
            if (r0 != 0) goto L2f
        L28:
            r0 = 0
            java.lang.String r1 = " in a comment"
            r3.m54751a(r1, r0)
            return
        L2f:
            char[] r0 = r3.f14182aE
            int r1 = r3.f13963e
            char r0 = r0[r1]
            r1 = 47
            if (r0 != r1) goto L0
            int r0 = r3.f13963e
            int r0 = r0 + 1
            r3.f13963e = r0
            return
        L40:
            r1 = 32
            if (r0 >= r1) goto L0
            r1 = 10
            if (r0 != r1) goto L53
            int r0 = r3.f13966h
            int r0 = r0 + 1
            r3.f13966h = r0
            int r0 = r3.f13963e
            r3.f13967i = r0
            goto L0
        L53:
            r1 = 13
            if (r0 != r1) goto L5b
            r3.m54496aR()
            goto L0
        L5b:
            r1 = 9
            if (r0 == r1) goto L0
            r3.m54732g(r0)
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4790g.m54483ba():void");
    }

    /* renamed from: bb */
    private boolean m54482bb() throws IOException {
        if (!mo53951c(JsonParser.Feature.ALLOW_YAML_COMMENTS)) {
            return false;
        }
        m54481bc();
        return true;
    }

    /* renamed from: bc */
    private void m54481bc() throws IOException {
        while (true) {
            if (this.f13963e < this.f13964f || m54503aK()) {
                char[] cArr = this.f14182aE;
                int i = this.f13963e;
                this.f13963e = i + 1;
                char c = cArr[i];
                if (c < ' ') {
                    if (c == '\n') {
                        this.f13966h++;
                        this.f13967i = this.f13963e;
                        return;
                    } else if (c == '\r') {
                        m54496aR();
                        return;
                    } else if (c != '\t') {
                        m54732g(c);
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
        if (this.f13963e >= this.f13964f && !m54503aK()) {
            m54751a(" in character escape sequence", JsonToken.VALUE_STRING);
        }
        char[] cArr = this.f14182aE;
        int i = this.f13963e;
        this.f13963e = i + 1;
        char c = cArr[i];
        if (c == '\"' || c == '/' || c == '\\') {
            return c;
        }
        if (c == 'b') {
            return '\b';
        }
        if (c == 'f') {
            return '\f';
        }
        if (c == 'n') {
            return '\n';
        }
        if (c == 'r') {
            return '\r';
        }
        if (c == 't') {
            return '\t';
        }
        if (c != 'u') {
            return m54752a(c);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            if (this.f13963e >= this.f13964f && !m54503aK()) {
                m54751a(" in character escape sequence", JsonToken.VALUE_STRING);
            }
            char[] cArr2 = this.f14182aE;
            int i4 = this.f13963e;
            this.f13963e = i4 + 1;
            char c2 = cArr2[i4];
            int a = C4814a.m54129a(c2);
            if (a < 0) {
                m54737c(c2, "expected a hex-digit for character escape sequence");
            }
            i2 = (i2 << 4) | a;
        }
        return (char) i2;
    }

    /* renamed from: bd */
    private final void m54480bd() throws IOException {
        int i;
        char c;
        int i2 = this.f13963e;
        if (i2 + 3 < this.f13964f) {
            char[] cArr = this.f14182aE;
            if (cArr[i2] == 'r') {
                int i3 = i2 + 1;
                if (cArr[i3] == 'u') {
                    int i4 = i3 + 1;
                    if (cArr[i4] == 'e' && ((c = cArr[(i = i4 + 1)]) < '0' || c == ']' || c == '}')) {
                        this.f13963e = i;
                        return;
                    }
                }
            }
        }
        m54507a("true", 1);
    }

    /* renamed from: be */
    private final void m54479be() throws IOException {
        int i;
        char c;
        int i2 = this.f13963e;
        if (i2 + 4 < this.f13964f) {
            char[] cArr = this.f14182aE;
            if (cArr[i2] == 'a') {
                int i3 = i2 + 1;
                if (cArr[i3] == 'l') {
                    int i4 = i3 + 1;
                    if (cArr[i4] == 's') {
                        int i5 = i4 + 1;
                        if (cArr[i5] == 'e' && ((c = cArr[(i = i5 + 1)]) < '0' || c == ']' || c == '}')) {
                            this.f13963e = i;
                            return;
                        }
                    }
                }
            }
        }
        m54507a(Bugly.SDK_IS_DEV, 1);
    }

    /* renamed from: bf */
    private final void m54478bf() throws IOException {
        int i;
        char c;
        int i2 = this.f13963e;
        if (i2 + 3 < this.f13964f) {
            char[] cArr = this.f14182aE;
            if (cArr[i2] == 'u') {
                int i3 = i2 + 1;
                if (cArr[i3] == 'l') {
                    int i4 = i3 + 1;
                    if (cArr[i4] == 'l' && ((c = cArr[(i = i4 + 1)]) < '0' || c == ']' || c == '}')) {
                        this.f13963e = i;
                        return;
                    }
                }
            }
        }
        m54507a(Constants.f8361n, 1);
    }

    /* renamed from: a */
    protected final void m54507a(String str, int i) throws IOException {
        int length = str.length();
        if (this.f13963e + length >= this.f13964f) {
            m54487b(str, i);
            return;
        }
        do {
            if (this.f14182aE[this.f13963e] != str.charAt(i)) {
                m54466m(str.substring(0, i));
            }
            this.f13963e++;
            i++;
        } while (i < length);
        char c = this.f14182aE[this.f13963e];
        if (c >= '0' && c != ']' && c != '}') {
            m54506a(str, i, c);
        }
    }

    /* renamed from: b */
    private final void m54487b(String str, int i) throws IOException {
        char c;
        int length = str.length();
        do {
            if ((this.f13963e >= this.f13964f && !m54503aK()) || this.f14182aE[this.f13963e] != str.charAt(i)) {
                m54466m(str.substring(0, i));
            }
            this.f13963e++;
            i++;
        } while (i < length);
        if ((this.f13963e < this.f13964f || m54503aK()) && (c = this.f14182aE[this.f13963e]) >= '0' && c != ']' && c != '}') {
            m54506a(str, i, c);
        }
    }

    /* renamed from: a */
    private final void m54506a(String str, int i, int i2) throws IOException {
        if (Character.isJavaIdentifierPart((char) i2)) {
            m54466m(str.substring(0, i));
        }
    }

    /* renamed from: c */
    protected byte[] m54475c(Base64Variant base64Variant) throws IOException {
        C4832c as = m54766as();
        while (true) {
            if (this.f13963e >= this.f13964f) {
                m54504aJ();
            }
            char[] cArr = this.f14182aE;
            int i = this.f13963e;
            this.f13963e = i + 1;
            char c = cArr[i];
            if (c > ' ') {
                int decodeBase64Char = base64Variant.decodeBase64Char(c);
                if (decodeBase64Char < 0) {
                    if (c == '\"') {
                        return as.m54011d();
                    }
                    decodeBase64Char = m54781a(base64Variant, c, 0);
                    if (decodeBase64Char < 0) {
                        continue;
                    }
                }
                if (this.f13963e >= this.f13964f) {
                    m54504aJ();
                }
                char[] cArr2 = this.f14182aE;
                int i2 = this.f13963e;
                this.f13963e = i2 + 1;
                char c2 = cArr2[i2];
                int decodeBase64Char2 = base64Variant.decodeBase64Char(c2);
                if (decodeBase64Char2 < 0) {
                    decodeBase64Char2 = m54781a(base64Variant, c2, 1);
                }
                int i3 = (decodeBase64Char << 6) | decodeBase64Char2;
                if (this.f13963e >= this.f13964f) {
                    m54504aJ();
                }
                char[] cArr3 = this.f14182aE;
                int i4 = this.f13963e;
                this.f13963e = i4 + 1;
                char c3 = cArr3[i4];
                int decodeBase64Char3 = base64Variant.decodeBase64Char(c3);
                if (decodeBase64Char3 < 0) {
                    if (decodeBase64Char3 != -2) {
                        if (c3 == '\"') {
                            as.m54016a(i3 >> 4);
                            if (base64Variant.usesPadding()) {
                                this.f13963e--;
                                m54759b(base64Variant);
                            }
                            return as.m54011d();
                        }
                        decodeBase64Char3 = m54781a(base64Variant, c3, 2);
                    }
                    if (decodeBase64Char3 == -2) {
                        if (this.f13963e >= this.f13964f) {
                            m54504aJ();
                        }
                        char[] cArr4 = this.f14182aE;
                        int i5 = this.f13963e;
                        this.f13963e = i5 + 1;
                        char c4 = cArr4[i5];
                        if (base64Variant.usesPaddingChar(c4) || m54781a(base64Variant, c4, 3) == -2) {
                            as.m54016a(i3 >> 4);
                        } else {
                            throw m54779a(base64Variant, c4, 3, "expected padding character '" + base64Variant.getPaddingChar() + "'");
                        }
                    }
                }
                int i6 = (i3 << 6) | decodeBase64Char3;
                if (this.f13963e >= this.f13964f) {
                    m54504aJ();
                }
                char[] cArr5 = this.f14182aE;
                int i7 = this.f13963e;
                this.f13963e = i7 + 1;
                char c5 = cArr5[i7];
                int decodeBase64Char4 = base64Variant.decodeBase64Char(c5);
                if (decodeBase64Char4 < 0) {
                    if (decodeBase64Char4 != -2) {
                        if (c5 == '\"') {
                            as.m54014b(i6 >> 2);
                            if (base64Variant.usesPadding()) {
                                this.f13963e--;
                                m54759b(base64Variant);
                            }
                            return as.m54011d();
                        }
                        decodeBase64Char4 = m54781a(base64Variant, c5, 3);
                    }
                    if (decodeBase64Char4 == -2) {
                        as.m54014b(i6 >> 2);
                    }
                }
                as.m54012c((i6 << 6) | decodeBase64Char4);
            }
        }
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b, com.fasterxml.jackson.core.JsonParser
    /* renamed from: j */
    public JsonLocation mo52550j() {
        if (this.f14034az != JsonToken.FIELD_NAME) {
            return new JsonLocation(m54774aA(), -1L, this.f13968j - 1, this.f13969k, this.f13970l);
        }
        return new JsonLocation(m54774aA(), -1L, this.f13965g + (this.f14188aK - 1), this.f14189aL, this.f14190aM);
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b, com.fasterxml.jackson.core.JsonParser
    /* renamed from: k */
    public JsonLocation mo52549k() {
        return new JsonLocation(m54774aA(), -1L, this.f13963e + this.f13965g, this.f13966h, (this.f13963e - this.f13967i) + 1);
    }

    /* renamed from: bg */
    private final void m54477bg() {
        int i = this.f13963e;
        this.f13968j = this.f13965g + i;
        this.f13969k = this.f13966h;
        this.f13970l = i - this.f13967i;
    }

    /* renamed from: bh */
    private final void m54476bh() {
        int i = this.f13963e;
        this.f14188aK = i;
        this.f14189aL = this.f13966h;
        this.f14190aM = i - this.f13967i;
    }

    /* renamed from: m */
    protected void m54466m(String str) throws IOException {
        m54505a(str, "'null', 'true', 'false' or NaN");
    }

    /* renamed from: a */
    protected void m54505a(String str, String str2) throws IOException {
        StringBuilder sb = new StringBuilder(str);
        while (true) {
            if (this.f13963e >= this.f13964f && !m54503aK()) {
                break;
            }
            char c = this.f14182aE[this.f13963e];
            if (Character.isJavaIdentifierPart(c)) {
                this.f13963e++;
                sb.append(c);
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

    /* renamed from: q */
    private void m54462q(int i) throws JsonParseException {
        if (i == 93) {
            m54477bg();
            if (!this.f13971m.m54244b()) {
                m54783a(i, '}');
            }
            this.f13971m = this.f13971m.m54528p();
            this.f14034az = JsonToken.END_ARRAY;
        }
        if (i == 125) {
            m54477bg();
            if (!this.f13971m.m54241d()) {
                m54783a(i, ']');
            }
            this.f13971m = this.f13971m.m54528p();
            this.f14034az = JsonToken.END_OBJECT;
        }
    }
}
