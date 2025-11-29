package com.fasterxml.jackson.core.p165d.p166a;

import com.fasterxml.jackson.core.AbstractC4811g;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.p163b.AbstractC4773b;
import com.fasterxml.jackson.core.p165d.C4787d;
import com.fasterxml.jackson.core.p167e.C4796a;
import com.fasterxml.jackson.core.p168io.C4816c;
import com.fasterxml.jackson.core.util.C4832c;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;

/* renamed from: com.fasterxml.jackson.core.d.a.b */
/* loaded from: classes3.dex */
public abstract class AbstractC4784b extends AbstractC4773b {

    /* renamed from: aE */
    protected static final int f14082aE = 0;

    /* renamed from: aF */
    protected static final int f14083aF = 1;

    /* renamed from: aG */
    protected static final int f14084aG = 2;

    /* renamed from: aH */
    protected static final int f14085aH = 3;

    /* renamed from: aI */
    protected static final int f14086aI = 4;

    /* renamed from: aJ */
    protected static final int f14087aJ = 5;

    /* renamed from: aK */
    protected static final int f14088aK = 6;

    /* renamed from: aL */
    protected static final int f14089aL = 7;

    /* renamed from: aM */
    protected static final int f14090aM = 1;

    /* renamed from: aN */
    protected static final int f14091aN = 2;

    /* renamed from: aO */
    protected static final int f14092aO = 3;

    /* renamed from: aP */
    protected static final int f14093aP = 4;

    /* renamed from: aQ */
    protected static final int f14094aQ = 5;

    /* renamed from: aR */
    protected static final int f14095aR = 7;

    /* renamed from: aS */
    protected static final int f14096aS = 8;

    /* renamed from: aT */
    protected static final int f14097aT = 9;

    /* renamed from: aU */
    protected static final int f14098aU = 10;

    /* renamed from: aV */
    protected static final int f14099aV = 12;

    /* renamed from: aW */
    protected static final int f14100aW = 13;

    /* renamed from: aX */
    protected static final int f14101aX = 14;

    /* renamed from: aY */
    protected static final int f14102aY = 15;

    /* renamed from: aZ */
    protected static final int f14103aZ = 16;

    /* renamed from: bJ */
    protected static final int f14104bJ = 0;

    /* renamed from: bK */
    protected static final int f14105bK = 1;

    /* renamed from: bL */
    protected static final int f14106bL = 2;

    /* renamed from: bM */
    protected static final int f14107bM = 3;

    /* renamed from: bN */
    protected static final String[] f14108bN = {"NaN", "Infinity", "+Infinity", "-Infinity"};

    /* renamed from: bO */
    protected static final double[] f14109bO = {Double.NaN, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY};

    /* renamed from: ba */
    protected static final int f14110ba = 17;

    /* renamed from: bb */
    protected static final int f14111bb = 18;

    /* renamed from: bc */
    protected static final int f14112bc = 19;

    /* renamed from: bd */
    protected static final int f14113bd = 23;

    /* renamed from: be */
    protected static final int f14114be = 24;

    /* renamed from: bf */
    protected static final int f14115bf = 25;

    /* renamed from: bg */
    protected static final int f14116bg = 26;

    /* renamed from: bh */
    protected static final int f14117bh = 30;

    /* renamed from: bi */
    protected static final int f14118bi = 31;

    /* renamed from: bj */
    protected static final int f14119bj = 32;

    /* renamed from: bk */
    protected static final int f14120bk = 40;

    /* renamed from: bl */
    protected static final int f14121bl = 41;

    /* renamed from: bm */
    protected static final int f14122bm = 42;

    /* renamed from: bn */
    protected static final int f14123bn = 43;

    /* renamed from: bo */
    protected static final int f14124bo = 44;

    /* renamed from: bp */
    protected static final int f14125bp = 45;

    /* renamed from: bq */
    protected static final int f14126bq = 50;

    /* renamed from: br */
    protected static final int f14127br = 51;

    /* renamed from: bs */
    protected static final int f14128bs = 52;

    /* renamed from: bt */
    protected static final int f14129bt = 53;

    /* renamed from: bu */
    protected static final int f14130bu = 54;

    /* renamed from: bv */
    protected static final int f14131bv = 55;

    /* renamed from: bA */
    protected int f14132bA;

    /* renamed from: bB */
    protected int f14133bB;

    /* renamed from: bC */
    protected int f14134bC;

    /* renamed from: bD */
    protected int f14135bD;

    /* renamed from: bG */
    protected int f14138bG;

    /* renamed from: bH */
    protected int f14139bH;

    /* renamed from: bP */
    protected int f14141bP;

    /* renamed from: bw */
    protected final C4796a f14144bw;

    /* renamed from: by */
    protected int f14146by;

    /* renamed from: bz */
    protected int f14147bz;

    /* renamed from: bx */
    protected int[] f14145bx = new int[8];

    /* renamed from: bI */
    protected boolean f14140bI = false;

    /* renamed from: bQ */
    protected int f14142bQ = 0;

    /* renamed from: bR */
    protected int f14143bR = 1;

    /* renamed from: bE */
    protected int f14136bE = 0;

    /* renamed from: bF */
    protected int f14137bF = 1;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public static final int m54556g(int i, int i2) {
        return i2 == 4 ? i : i | ((-1) << (i2 << 3));
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public abstract int mo54357a(OutputStream outputStream) throws IOException;

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public AbstractC4811g mo52570a() {
        return null;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: f */
    public boolean mo54558f() {
        return true;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: r_ */
    public Object mo53944r_() {
        return null;
    }

    public AbstractC4784b(C4816c cVar, int i, C4796a aVar) {
        super(cVar, i);
        this.f14144bw = aVar;
        this.f14034az = null;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public void mo52566a(AbstractC4811g gVar) {
        throw new UnsupportedOperationException("Can not use ObjectMapper with non-blocking parser");
    }

    /* renamed from: aZ */
    protected C4796a m54568aZ() {
        return this.f14144bw;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b
    /* renamed from: ap */
    public void mo54328ap() throws IOException {
        super.mo54328ap();
        this.f14144bw.m54218b();
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b
    /* renamed from: ao */
    protected void mo54329ao() throws IOException {
        this.f14142bQ = 0;
        this.f13964f = 0;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b, com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: K */
    public boolean mo52580K() {
        if (this.f14034az == JsonToken.VALUE_STRING) {
            return this.f13973o.m53909f();
        }
        if (this.f14034az == JsonToken.FIELD_NAME) {
            return this.f13975q;
        }
        return false;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b, com.fasterxml.jackson.core.JsonParser
    /* renamed from: k */
    public JsonLocation mo52549k() {
        int i = (this.f13963e - this.f13967i) + 1;
        return new JsonLocation(m54774aA(), this.f13965g + (this.f13963e - this.f14142bQ), -1L, Math.max(this.f13966h, this.f14143bR), i);
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b, com.fasterxml.jackson.core.JsonParser
    /* renamed from: j */
    public JsonLocation mo52550j() {
        return new JsonLocation(m54774aA(), this.f13968j, -1L, this.f13969k, this.f13970l);
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: G */
    public String mo52584G() throws IOException {
        if (this.f14034az == JsonToken.VALUE_STRING) {
            return this.f13973o.m53905h();
        }
        return m54561c(this.f14034az);
    }

    /* renamed from: c */
    protected final String m54561c(JsonToken jsonToken) {
        int id;
        if (jsonToken == null || (id = jsonToken.m54793id()) == -1) {
            return null;
        }
        if (id == 5) {
            return this.f13971m.mo52522k();
        }
        if (id == 6 || id == 7 || id == 8) {
            return this.f13973o.m53905h();
        }
        return jsonToken.asString();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: b */
    public int mo53954b(Writer writer) throws IOException {
        JsonToken jsonToken = this.f14034az;
        if (jsonToken == JsonToken.VALUE_STRING) {
            return this.f13973o.m53927a(writer);
        }
        if (jsonToken == JsonToken.FIELD_NAME) {
            String k = this.f13971m.mo52522k();
            writer.write(k);
            return k.length();
        } else if (jsonToken == null) {
            return 0;
        } else {
            if (jsonToken.isNumeric()) {
                return this.f13973o.m53927a(writer);
            }
            if (jsonToken == JsonToken.NOT_AVAILABLE) {
                m54727j("Current token not available: can not call this method");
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
            return this.f13973o.m53905h();
        }
        if (this.f14034az == JsonToken.FIELD_NAME) {
            return mo52585E();
        }
        return super.mo53950c((String) null);
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: c */
    public String mo53950c(String str) throws IOException {
        if (this.f14034az == JsonToken.VALUE_STRING) {
            return this.f13973o.m53905h();
        }
        if (this.f14034az == JsonToken.FIELD_NAME) {
            return mo52585E();
        }
        return super.mo53950c(str);
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: H */
    public char[] mo52583H() throws IOException {
        if (this.f14034az == null) {
            return null;
        }
        int id = this.f14034az.m54793id();
        if (id == 5) {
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
        } else if (id == 6 || id == 7 || id == 8) {
            return this.f13973o.m53907g();
        } else {
            return this.f14034az.asCharArray();
        }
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
        if (id == 6 || id == 7 || id == 8) {
            return this.f13973o.m53913d();
        }
        return this.f14034az.asCharArray().length;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: J */
    public int mo52581J() throws IOException {
        int id;
        if (this.f14034az == null || (id = this.f14034az.m54793id()) == 5 || (id != 6 && id != 7 && id != 8)) {
            return 0;
        }
        return this.f13973o.m53911e();
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b, com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public byte[] mo52569a(Base64Variant base64Variant) throws IOException {
        if (this.f14034az != JsonToken.VALUE_STRING) {
            m54749a("Current token (%s) not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary", (Object) this.f14034az);
        }
        if (this.f13977s == null) {
            C4832c as = m54766as();
            m54750a(mo52584G(), as, base64Variant);
            this.f13977s = as.m54011d();
        }
        return this.f13977s;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public int mo52568a(Base64Variant base64Variant, OutputStream outputStream) throws IOException {
        byte[] a = mo52569a(base64Variant);
        outputStream.write(a);
        return a.length;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: W */
    public Object mo52571W() throws IOException {
        if (this.f14034az == JsonToken.VALUE_EMBEDDED_OBJECT) {
            return this.f13977s;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ba */
    public final JsonToken m54567ba() throws IOException {
        this.f13971m = this.f13971m.m54537a(-1, -1);
        this.f14136bE = 5;
        this.f14137bF = 6;
        JsonToken jsonToken = JsonToken.START_ARRAY;
        this.f14034az = jsonToken;
        return jsonToken;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: bb */
    public final JsonToken m54566bb() throws IOException {
        this.f13971m = this.f13971m.m54531b(-1, -1);
        this.f14136bE = 2;
        this.f14137bF = 3;
        JsonToken jsonToken = JsonToken.START_OBJECT;
        this.f14034az = jsonToken;
        return jsonToken;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: bc */
    public final JsonToken m54565bc() throws IOException {
        int i;
        if (!this.f13971m.m54244b()) {
            m54783a(93, '}');
        }
        C4787d o = this.f13971m.mo52526a();
        this.f13971m = o;
        if (o.m54241d()) {
            i = 3;
        } else {
            i = o.m54244b() ? 6 : 1;
        }
        this.f14136bE = i;
        this.f14137bF = i;
        JsonToken jsonToken = JsonToken.END_ARRAY;
        this.f14034az = jsonToken;
        return jsonToken;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: bd */
    public final JsonToken m54564bd() throws IOException {
        int i;
        if (!this.f13971m.m54241d()) {
            m54783a(125, ']');
        }
        C4787d o = this.f13971m.mo52526a();
        this.f13971m = o;
        if (o.m54241d()) {
            i = 3;
        } else {
            i = o.m54244b() ? 6 : 1;
        }
        this.f14136bE = i;
        this.f14137bF = i;
        JsonToken jsonToken = JsonToken.END_OBJECT;
        this.f14034az = jsonToken;
        return jsonToken;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public final String m54557f(int i, int i2) throws JsonParseException {
        int g = m54556g(i, i2);
        String c = this.f14144bw.m54210c(g);
        if (c != null) {
            return c;
        }
        int[] iArr = this.f14145bx;
        iArr[0] = g;
        return m54569a(iArr, 1, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final String m54571a(int i, int i2, int i3) throws JsonParseException {
        int g = m54556g(i2, i3);
        String a = this.f14144bw.m54231a(i, g);
        if (a != null) {
            return a;
        }
        int[] iArr = this.f14145bx;
        iArr[0] = i;
        iArr[1] = g;
        return m54569a(iArr, 2, i3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final String m54570a(int i, int i2, int i3, int i4) throws JsonParseException {
        int g = m54556g(i3, i4);
        String a = this.f14144bw.m54230a(i, i2, g);
        if (a != null) {
            return a;
        }
        int[] iArr = this.f14145bx;
        iArr[0] = i;
        iArr[1] = i2;
        iArr[2] = m54556g(g, i4);
        return m54569a(iArr, 3, i4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e3  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m54569a(int[] r17, int r18, int r19) throws com.fasterxml.jackson.core.JsonParseException {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.p166a.AbstractC4784b.m54569a(int[], int, int):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: be */
    public final JsonToken m54563be() throws IOException {
        this.f14136bE = 7;
        if (!this.f13971m.m54242c()) {
            mo52557aq();
        }
        close();
        this.f14034az = null;
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public final JsonToken m54551m(String str) throws IOException {
        this.f14136bE = 4;
        this.f13971m.m54532a(str);
        JsonToken jsonToken = JsonToken.FIELD_NAME;
        this.f14034az = jsonToken;
        return jsonToken;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public final JsonToken m54560d(JsonToken jsonToken) throws IOException {
        this.f14136bE = this.f14137bF;
        this.f14034az = jsonToken;
        return jsonToken;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public final JsonToken m54559e(int i, String str) throws IOException {
        this.f13973o.m53926a(str);
        this.f13958A = str.length();
        this.f13978t = 1;
        this.f13979u = i;
        this.f14136bE = this.f14137bF;
        JsonToken jsonToken = JsonToken.VALUE_NUMBER_INT;
        this.f14034az = jsonToken;
        return jsonToken;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: k */
    public final JsonToken m54554k(int i) throws IOException {
        String str = f14108bN[i];
        this.f13973o.m53926a(str);
        if (!mo53951c(JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS)) {
            m54749a("Non-standard token '%s': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow", str);
        }
        this.f13958A = 0;
        this.f13978t = 8;
        this.f13981w = f14109bO[i];
        this.f14136bE = this.f14137bF;
        JsonToken jsonToken = JsonToken.VALUE_NUMBER_FLOAT;
        this.f14034az = jsonToken;
        return jsonToken;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l */
    public final String m54553l(int i) {
        return f14108bN[i];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: bf */
    public final void m54562bf() {
        this.f13969k = Math.max(this.f13966h, this.f14143bR);
        int i = this.f13963e;
        this.f13970l = i - this.f13967i;
        this.f13968j = this.f13965g + (i - this.f14142bQ);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public void m54552m(int i) throws JsonParseException {
        if (i < 32) {
            m54732g(i);
        }
        m54550n(i);
    }

    /* renamed from: n */
    protected void m54550n(int i) throws JsonParseException {
        m54727j("Invalid UTF-8 start byte 0x" + Integer.toHexString(i));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public void m54555h(int i, int i2) throws JsonParseException {
        this.f13963e = i2;
        m54549o(i);
    }

    /* renamed from: o */
    protected void m54549o(int i) throws JsonParseException {
        m54727j("Invalid UTF-8 middle byte 0x" + Integer.toHexString(i));
    }
}
