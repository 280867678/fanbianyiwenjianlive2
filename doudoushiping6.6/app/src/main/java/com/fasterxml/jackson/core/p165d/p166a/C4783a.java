package com.fasterxml.jackson.core.p165d.p166a;

import com.amazonaws.services.p092s3.internal.Constants;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.p162a.AbstractC4768a;
import com.fasterxml.jackson.core.p163b.AbstractC4772a;
import com.fasterxml.jackson.core.p167e.C4796a;
import com.fasterxml.jackson.core.p168io.C4814a;
import com.fasterxml.jackson.core.p168io.C4816c;
import com.fasterxml.jackson.core.util.C4837h;
import com.fasterxml.jackson.core.util.C4840j;
import com.tencent.bugly.Bugly;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: com.fasterxml.jackson.core.d.a.a */
/* loaded from: classes3.dex */
public class C4783a extends AbstractC4784b implements AbstractC4768a {

    /* renamed from: aC */
    protected byte[] f14080aC = f14009ab;

    /* renamed from: aD */
    protected int f14081aD;

    /* renamed from: bS */
    private static final int[] f14079bS = C4814a.m54127b();

    /* renamed from: aB */
    protected static final int[] f14078aB = C4814a.m54130a();

    /* renamed from: aJ */
    public AbstractC4768a mo54592g() {
        return this;
    }

    public C4783a(C4816c cVar, int i, C4796a aVar) {
        super(cVar, i, aVar);
    }

    @Override // com.fasterxml.jackson.core.p162a.AbstractC4770c
    /* renamed from: q_ */
    public final boolean mo54581q_() {
        return this.f13963e >= this.f13964f && !this.f14140bI;
    }

    @Override // com.fasterxml.jackson.core.p162a.AbstractC4768a
    /* renamed from: a */
    public void mo54628a(byte[] bArr, int i, int i2) throws IOException {
        if (this.f13963e < this.f13964f) {
            m54749a("Still have %d undecoded bytes, should not call 'feedInput'", Integer.valueOf(this.f13964f - this.f13963e));
        }
        if (i2 < i) {
            m54748a("Input end (%d) may not be before start (%d)", Integer.valueOf(i2), Integer.valueOf(i));
        }
        if (this.f14140bI) {
            m54727j("Already closed, can not feed more input");
        }
        this.f13965g += this.f14081aD;
        this.f13967i = i - (this.f13964f - this.f13967i);
        this.f14080aC = bArr;
        this.f13963e = i;
        this.f13964f = i2;
        this.f14081aD = i2 - i;
    }

    @Override // com.fasterxml.jackson.core.p162a.AbstractC4770c
    /* renamed from: b */
    public void mo54609b() {
        this.f14140bI = true;
    }

    @Override // com.fasterxml.jackson.core.p165d.p166a.AbstractC4784b, com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public int mo54357a(OutputStream outputStream) throws IOException {
        int i = this.f13964f - this.f13963e;
        if (i > 0) {
            outputStream.write(this.f14080aC, this.f13963e, i);
        }
        return i;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4773b
    /* renamed from: az */
    protected char mo54327az() throws IOException {
        C4840j.m53883b();
        return ' ';
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
    /* renamed from: n */
    public JsonToken mo52548n() throws IOException {
        if (this.f13963e >= this.f13964f) {
            if (this.f13962d) {
                return null;
            }
            if (!this.f14140bI) {
                return JsonToken.NOT_AVAILABLE;
            }
            if (this.f14034az == JsonToken.NOT_AVAILABLE) {
                return m54623aL();
            }
            return m54563be();
        } else if (this.f14034az == JsonToken.NOT_AVAILABLE) {
            return m54624aK();
        } else {
            this.f13978t = 0;
            this.f13968j = this.f13965g + this.f13963e;
            this.f13977s = null;
            byte[] bArr = this.f14080aC;
            int i = this.f13963e;
            this.f13963e = i + 1;
            int i2 = bArr[i] & 255;
            switch (this.f14136bE) {
                case 0:
                    return m54583p(i2);
                case 1:
                    return m54578t(i2);
                case 2:
                    return m54580r(i2);
                case 3:
                    return m54579s(i2);
                case 4:
                    return m54576v(i2);
                case 5:
                    return m54578t(i2);
                case 6:
                    return m54577u(i2);
                default:
                    C4840j.m53883b();
                    return null;
            }
        }
    }

    /* renamed from: aK */
    protected final JsonToken m54624aK() throws IOException {
        int i = this.f14138bG;
        if (i == 1) {
            return m54582q(this.f14132bA);
        }
        if (i == 4) {
            byte[] bArr = this.f14080aC;
            int i2 = this.f13963e;
            this.f13963e = i2 + 1;
            return m54580r(bArr[i2] & 255);
        } else if (i != 5) {
            switch (i) {
                case 7:
                    return m54599c(this.f14146by, this.f14132bA, this.f14133bB);
                case 8:
                    return m54612aW();
                case 9:
                    return m54594e(this.f14146by, this.f14132bA, this.f14133bB);
                case 10:
                    return m54596d(this.f14146by, this.f14132bA, this.f14133bB);
                default:
                    switch (i) {
                        case 12:
                            byte[] bArr2 = this.f14080aC;
                            int i3 = this.f13963e;
                            this.f13963e = i3 + 1;
                            return m54578t(bArr2[i3] & 255);
                        case 13:
                            byte[] bArr3 = this.f14080aC;
                            int i4 = this.f13963e;
                            this.f13963e = i4 + 1;
                            return m54577u(bArr3[i4] & 255);
                        case 14:
                            byte[] bArr4 = this.f14080aC;
                            int i5 = this.f13963e;
                            this.f13963e = i5 + 1;
                            return m54576v(bArr4[i5] & 255);
                        case 15:
                            byte[] bArr5 = this.f14080aC;
                            int i6 = this.f13963e;
                            this.f13963e = i6 + 1;
                            return m54575w(bArr5[i6] & 255);
                        case 16:
                            return m54629a(Constants.f8361n, this.f14132bA, JsonToken.VALUE_NULL);
                        case 17:
                            return m54629a("true", this.f14132bA, JsonToken.VALUE_TRUE);
                        case 18:
                            return m54629a(Bugly.SDK_IS_DEV, this.f14132bA, JsonToken.VALUE_FALSE);
                        case 19:
                            return m54597d(this.f14141bP, this.f14132bA);
                        default:
                            switch (i) {
                                case 23:
                                    byte[] bArr6 = this.f14080aC;
                                    int i7 = this.f13963e;
                                    this.f13963e = i7 + 1;
                                    return m54587j(bArr6[i7] & 255);
                                case 24:
                                    return m54615aT();
                                case 25:
                                    return m54614aU();
                                case 26:
                                    return m54627a(this.f13973o.m53916c(), this.f13973o.m53898o());
                                default:
                                    switch (i) {
                                        case 30:
                                            return m54613aV();
                                        case 31:
                                            byte[] bArr7 = this.f14080aC;
                                            int i8 = this.f13963e;
                                            this.f13963e = i8 + 1;
                                            return m54598c(true, bArr7[i8] & 255);
                                        case 32:
                                            byte[] bArr8 = this.f14080aC;
                                            int i9 = this.f13963e;
                                            this.f13963e = i9 + 1;
                                            return m54598c(false, bArr8[i9] & 255);
                                        default:
                                            switch (i) {
                                                case 40:
                                                    return m54603bh();
                                                case 41:
                                                    int j = m54586j(this.f14134bC, this.f14135bD);
                                                    if (j < 0) {
                                                        return JsonToken.NOT_AVAILABLE;
                                                    }
                                                    this.f13973o.m53921b((char) j);
                                                    if (this.f14139bH == 45) {
                                                        return m54602bi();
                                                    }
                                                    return m54603bh();
                                                case 42:
                                                    C4837h hVar = this.f13973o;
                                                    int i10 = this.f14132bA;
                                                    byte[] bArr9 = this.f14080aC;
                                                    int i11 = this.f13963e;
                                                    this.f13963e = i11 + 1;
                                                    hVar.m53921b((char) m54585k(i10, bArr9[i11]));
                                                    if (this.f14139bH == 45) {
                                                        return m54602bi();
                                                    }
                                                    return m54603bh();
                                                case 43:
                                                    int i12 = this.f14132bA;
                                                    int i13 = this.f14133bB;
                                                    byte[] bArr10 = this.f14080aC;
                                                    int i14 = this.f13963e;
                                                    this.f13963e = i14 + 1;
                                                    if (!m54593f(i12, i13, bArr10[i14])) {
                                                        return JsonToken.NOT_AVAILABLE;
                                                    }
                                                    if (this.f14139bH == 45) {
                                                        return m54602bi();
                                                    }
                                                    return m54603bh();
                                                case 44:
                                                    int i15 = this.f14132bA;
                                                    int i16 = this.f14133bB;
                                                    byte[] bArr11 = this.f14080aC;
                                                    int i17 = this.f13963e;
                                                    this.f13963e = i17 + 1;
                                                    if (!m54591g(i15, i16, bArr11[i17])) {
                                                        return JsonToken.NOT_AVAILABLE;
                                                    }
                                                    if (this.f14139bH == 45) {
                                                        return m54602bi();
                                                    }
                                                    return m54603bh();
                                                case 45:
                                                    return m54602bi();
                                                default:
                                                    switch (i) {
                                                        case 50:
                                                            return m54619aP();
                                                        case 51:
                                                            return m54573y(this.f14132bA);
                                                        case 52:
                                                            return m54630a(this.f14132bA, true);
                                                        case 53:
                                                            return m54630a(this.f14132bA, false);
                                                        case 54:
                                                            return m54634A(this.f14132bA);
                                                        case 55:
                                                            return m54572z(this.f14132bA);
                                                        default:
                                                            C4840j.m53883b();
                                                            return null;
                                                    }
                                            }
                                    }
                            }
                    }
            }
        } else {
            byte[] bArr12 = this.f14080aC;
            int i18 = this.f13963e;
            this.f13963e = i18 + 1;
            return m54579s(bArr12[i18] & 255);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: aL */
    protected final JsonToken m54623aL() throws IOException {
        JsonToken jsonToken = this.f14034az;
        int i = this.f14138bG;
        if (i == 3) {
            return m54563be();
        }
        if (i == 12) {
            return m54563be();
        }
        if (i == 50) {
            return m54618aQ();
        }
        switch (i) {
            case 16:
                return m54606b(Constants.f8361n, this.f14132bA, JsonToken.VALUE_NULL);
            case 17:
                return m54606b("true", this.f14132bA, JsonToken.VALUE_TRUE);
            case 18:
                return m54606b(Bugly.SDK_IS_DEV, this.f14132bA, JsonToken.VALUE_FALSE);
            case 19:
                return m54595e(this.f14141bP, this.f14132bA);
            default:
                switch (i) {
                    case 24:
                    case 25:
                        return m54559e(0, "0");
                    case 26:
                        int o = this.f13973o.m53898o();
                        if (this.f13984z) {
                            o--;
                        }
                        this.f13958A = o;
                        return m54560d(JsonToken.VALUE_NUMBER_INT);
                    default:
                        switch (i) {
                            case 30:
                                this.f13960C = 0;
                                return m54560d(JsonToken.VALUE_NUMBER_FLOAT);
                            case 31:
                                m54751a(": was expecting fraction after exponent marker", JsonToken.VALUE_NUMBER_FLOAT);
                                m54751a(": was expecting closing '*/' for comment", JsonToken.NOT_AVAILABLE);
                                return m54563be();
                            case 32:
                                return m54560d(JsonToken.VALUE_NUMBER_FLOAT);
                            default:
                                switch (i) {
                                    case 52:
                                    case 53:
                                        m54751a(": was expecting closing '*/' for comment", JsonToken.NOT_AVAILABLE);
                                        break;
                                    case 54:
                                    case 55:
                                        break;
                                    default:
                                        m54751a(": was expecting rest of token (internal state: " + this.f14138bG + ")", this.f14034az);
                                        return jsonToken;
                                }
                                return m54563be();
                        }
                }
        }
    }

    /* renamed from: p */
    private final JsonToken m54583p(int i) throws IOException {
        int i2 = i & 255;
        if (i2 == 239 && this.f14138bG != 1) {
            return m54582q(1);
        }
        while (i2 <= 32) {
            if (i2 != 32) {
                if (i2 == 10) {
                    this.f13966h++;
                    this.f13967i = this.f13963e;
                } else if (i2 == 13) {
                    this.f14143bR++;
                    this.f13967i = this.f13963e;
                } else if (i2 != 9) {
                    m54732g(i2);
                }
            }
            if (this.f13963e >= this.f13964f) {
                this.f14138bG = 3;
                if (this.f13962d) {
                    return null;
                }
                if (this.f14140bI) {
                    return m54563be();
                }
                return JsonToken.NOT_AVAILABLE;
            }
            byte[] bArr = this.f14080aC;
            int i3 = this.f13963e;
            this.f13963e = i3 + 1;
            i2 = bArr[i3] & 255;
        }
        return m54578t(i2);
    }

    /* renamed from: q */
    private final JsonToken m54582q(int i) throws IOException {
        while (this.f13963e < this.f13964f) {
            byte[] bArr = this.f14080aC;
            int i2 = this.f13963e;
            this.f13963e = i2 + 1;
            int i3 = bArr[i2] & 255;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.f13965g -= 3;
                        return m54583p(i3);
                    }
                } else if (i3 != 191) {
                    m54749a("Unexpected byte 0x%02x following 0xEF 0xBB; should get 0xBF as third byte of UTF-8 BOM", Integer.valueOf(i3));
                }
            } else if (i3 != 187) {
                m54749a("Unexpected byte 0x%02x following 0xEF; should get 0xBB as second byte UTF-8 BOM", Integer.valueOf(i3));
            }
            i++;
        }
        this.f14132bA = i;
        this.f14138bG = 1;
        JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
        this.f14034az = jsonToken;
        return jsonToken;
    }

    /* renamed from: r */
    private final JsonToken m54580r(int i) throws IOException {
        String bg;
        if (i > 32 || (i = m54574x(i)) > 0) {
            m54562bf();
            if (i != 34) {
                if (i == 125) {
                    return m54564bd();
                }
                return m54632C(i);
            } else if (this.f13963e + 13 > this.f13964f || (bg = m54604bg()) == null) {
                return m54599c(0, 0, 0);
            } else {
                return m54551m(bg);
            }
        } else {
            this.f14138bG = 4;
            return this.f14034az;
        }
    }

    /* renamed from: s */
    private final JsonToken m54579s(int i) throws IOException {
        String bg;
        if (i > 32 || (i = m54574x(i)) > 0) {
            if (i != 44) {
                if (i == 125) {
                    return m54564bd();
                }
                if (i == 35) {
                    return m54572z(5);
                }
                if (i == 47) {
                    return m54573y(5);
                }
                m54737c(i, "was expecting comma to separate " + this.f13971m.m54239f() + " entries");
            }
            int i2 = this.f13963e;
            if (i2 >= this.f13964f) {
                this.f14138bG = 4;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this.f14034az = jsonToken;
                return jsonToken;
            }
            int i3 = this.f14080aC[i2];
            this.f13963e = i2 + 1;
            if (i3 > 32 || (i3 = m54574x(i3)) > 0) {
                m54562bf();
                if (i3 != 34) {
                    if (i3 != 125 || !JsonParser.Feature.ALLOW_TRAILING_COMMA.enabledIn(this.f13926a)) {
                        return m54632C(i3);
                    }
                    return m54564bd();
                } else if (this.f13963e + 13 > this.f13964f || (bg = m54604bg()) == null) {
                    return m54599c(0, 0, 0);
                } else {
                    return m54551m(bg);
                }
            } else {
                this.f14138bG = 4;
                return this.f14034az;
            }
        } else {
            this.f14138bG = 5;
            return this.f14034az;
        }
    }

    /* renamed from: t */
    private final JsonToken m54578t(int i) throws IOException {
        if (i > 32 || (i = m54574x(i)) > 0) {
            m54562bf();
            if (i == 34) {
                return m54611aX();
            }
            if (i == 35) {
                return m54572z(12);
            }
            if (i == 45) {
                return m54617aR();
            }
            if (i == 91) {
                return m54567ba();
            }
            if (i == 93) {
                return m54565bc();
            }
            if (i == 102) {
                return m54622aM();
            }
            if (i == 110) {
                return m54620aO();
            }
            if (i == 116) {
                return m54621aN();
            }
            if (i == 123) {
                return m54566bb();
            }
            if (i == 125) {
                return m54564bd();
            }
            switch (i) {
                case 47:
                    return m54573y(12);
                case 48:
                    return m54616aS();
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                    return m54589i(i);
                default:
                    return m54605b(false, i);
            }
        } else {
            this.f14138bG = 12;
            return this.f14034az;
        }
    }

    /* renamed from: u */
    private final JsonToken m54577u(int i) throws IOException {
        if (i > 32 || (i = m54574x(i)) > 0) {
            if (i != 44) {
                if (i == 93) {
                    return m54565bc();
                }
                if (i == 125) {
                    return m54564bd();
                }
                if (i == 47) {
                    return m54573y(13);
                }
                if (i == 35) {
                    return m54572z(13);
                }
                m54737c(i, "was expecting comma to separate " + this.f13971m.m54239f() + " entries");
            }
            int i2 = this.f13963e;
            if (i2 >= this.f13964f) {
                this.f14138bG = 15;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this.f14034az = jsonToken;
                return jsonToken;
            }
            int i3 = this.f14080aC[i2];
            this.f13963e = i2 + 1;
            if (i3 > 32 || (i3 = m54574x(i3)) > 0) {
                m54562bf();
                if (i3 == 34) {
                    return m54611aX();
                }
                if (i3 == 35) {
                    return m54572z(15);
                }
                if (i3 == 45) {
                    return m54617aR();
                }
                if (i3 == 91) {
                    return m54567ba();
                }
                if (i3 != 93) {
                    if (i3 == 102) {
                        return m54622aM();
                    }
                    if (i3 == 110) {
                        return m54620aO();
                    }
                    if (i3 == 116) {
                        return m54621aN();
                    }
                    if (i3 == 123) {
                        return m54566bb();
                    }
                    if (i3 != 125) {
                        switch (i3) {
                            case 47:
                                return m54573y(15);
                            case 48:
                                return m54616aS();
                            case 49:
                            case 50:
                            case 51:
                            case 52:
                            case 53:
                            case 54:
                            case 55:
                            case 56:
                            case 57:
                                return m54589i(i3);
                        }
                    } else if (mo53951c(JsonParser.Feature.ALLOW_TRAILING_COMMA)) {
                        return m54564bd();
                    }
                } else if (mo53951c(JsonParser.Feature.ALLOW_TRAILING_COMMA)) {
                    return m54565bc();
                }
                return m54605b(true, i3);
            }
            this.f14138bG = 15;
            return this.f14034az;
        }
        this.f14138bG = 13;
        return this.f14034az;
    }

    /* renamed from: v */
    private final JsonToken m54576v(int i) throws IOException {
        if (i > 32 || (i = m54574x(i)) > 0) {
            if (i != 58) {
                if (i == 47) {
                    return m54573y(14);
                }
                if (i == 35) {
                    return m54572z(14);
                }
                m54737c(i, "was expecting a colon to separate field name and value");
            }
            int i2 = this.f13963e;
            if (i2 >= this.f13964f) {
                this.f14138bG = 12;
                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                this.f14034az = jsonToken;
                return jsonToken;
            }
            int i3 = this.f14080aC[i2];
            this.f13963e = i2 + 1;
            if (i3 > 32 || (i3 = m54574x(i3)) > 0) {
                m54562bf();
                if (i3 == 34) {
                    return m54611aX();
                }
                if (i3 == 35) {
                    return m54572z(12);
                }
                if (i3 == 45) {
                    return m54617aR();
                }
                if (i3 == 91) {
                    return m54567ba();
                }
                if (i3 == 102) {
                    return m54622aM();
                }
                if (i3 == 110) {
                    return m54620aO();
                }
                if (i3 == 116) {
                    return m54621aN();
                }
                if (i3 == 123) {
                    return m54566bb();
                }
                switch (i3) {
                    case 47:
                        return m54573y(12);
                    case 48:
                        return m54616aS();
                    case 49:
                    case 50:
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                        return m54589i(i3);
                    default:
                        return m54605b(false, i3);
                }
            } else {
                this.f14138bG = 12;
                return this.f14034az;
            }
        } else {
            this.f14138bG = 14;
            return this.f14034az;
        }
    }

    /* renamed from: w */
    private final JsonToken m54575w(int i) throws IOException {
        if (i > 32 || (i = m54574x(i)) > 0) {
            m54562bf();
            if (i == 34) {
                return m54611aX();
            }
            if (i == 35) {
                return m54572z(15);
            }
            if (i == 45) {
                return m54617aR();
            }
            if (i == 91) {
                return m54567ba();
            }
            if (i != 93) {
                if (i == 102) {
                    return m54622aM();
                }
                if (i == 110) {
                    return m54620aO();
                }
                if (i == 116) {
                    return m54621aN();
                }
                if (i == 123) {
                    return m54566bb();
                }
                if (i != 125) {
                    switch (i) {
                        case 47:
                            return m54573y(15);
                        case 48:
                            return m54616aS();
                        case 49:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                            return m54589i(i);
                    }
                } else if (mo53951c(JsonParser.Feature.ALLOW_TRAILING_COMMA)) {
                    return m54564bd();
                }
            } else if (mo53951c(JsonParser.Feature.ALLOW_TRAILING_COMMA)) {
                return m54565bc();
            }
            return m54605b(true, i);
        }
        this.f14138bG = 15;
        return this.f14034az;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x001b, code lost:
        if (r3 != 44) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002a, code lost:
        if (r1.f13971m.m54244b() == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0033, code lost:
        if (mo53951c(com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_MISSING_VALUES) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0035, code lost:
        r1.f13963e--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0040, code lost:
        return m54560d(com.fasterxml.jackson.core.JsonToken.VALUE_NULL);
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.fasterxml.jackson.core.JsonToken m54605b(boolean r2, int r3) throws java.io.IOException {
        /*
            r1 = this;
            r2 = 39
            if (r3 == r2) goto L4c
            r2 = 73
            r0 = 1
            if (r3 == r2) goto L47
            r2 = 78
            if (r3 == r2) goto L41
            r2 = 93
            if (r3 == r2) goto L24
            r2 = 125(0x7d, float:1.75E-43)
            if (r3 == r2) goto L59
            r2 = 43
            if (r3 == r2) goto L1e
            r2 = 44
            if (r3 == r2) goto L2d
            goto L59
        L1e:
            r2 = 2
            com.fasterxml.jackson.core.JsonToken r2 = r1.m54597d(r2, r0)
            return r2
        L24:
            com.fasterxml.jackson.core.d.d r2 = r1.f13971m
            boolean r2 = r2.m54244b()
            if (r2 != 0) goto L2d
            goto L59
        L2d:
            com.fasterxml.jackson.core.JsonParser$Feature r2 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_MISSING_VALUES
            boolean r2 = r1.mo53951c(r2)
            if (r2 == 0) goto L59
            int r2 = r1.f13963e
            int r2 = r2 - r0
            r1.f13963e = r2
            com.fasterxml.jackson.core.JsonToken r2 = com.fasterxml.jackson.core.JsonToken.VALUE_NULL
            com.fasterxml.jackson.core.JsonToken r2 = r1.m54560d(r2)
            return r2
        L41:
            r2 = 0
            com.fasterxml.jackson.core.JsonToken r2 = r1.m54597d(r2, r0)
            return r2
        L47:
            com.fasterxml.jackson.core.JsonToken r2 = r1.m54597d(r0, r0)
            return r2
        L4c:
            com.fasterxml.jackson.core.JsonParser$Feature r2 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_SINGLE_QUOTES
            boolean r2 = r1.mo53951c(r2)
            if (r2 == 0) goto L59
            com.fasterxml.jackson.core.JsonToken r2 = r1.m54610aY()
            return r2
        L59:
            java.lang.String r2 = "expected a valid value (number, String, array, object, 'true', 'false' or 'null')"
            r1.m54737c(r3, r2)
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.p166a.C4783a.m54605b(boolean, int):com.fasterxml.jackson.core.JsonToken");
    }

    /* renamed from: x */
    private final int m54574x(int i) throws IOException {
        do {
            if (i != 32) {
                if (i == 10) {
                    this.f13966h++;
                    this.f13967i = this.f13963e;
                } else if (i == 13) {
                    this.f14143bR++;
                    this.f13967i = this.f13963e;
                } else if (i != 9) {
                    m54732g(i);
                }
            }
            if (this.f13963e >= this.f13964f) {
                this.f14034az = JsonToken.NOT_AVAILABLE;
                return 0;
            }
            byte[] bArr = this.f14080aC;
            int i2 = this.f13963e;
            this.f13963e = i2 + 1;
            i = bArr[i2] & 255;
        } while (i <= 32);
        return i;
    }

    /* renamed from: y */
    private final JsonToken m54573y(int i) throws IOException {
        if (!JsonParser.Feature.ALLOW_COMMENTS.enabledIn(this.f13926a)) {
            m54737c(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        if (this.f13963e >= this.f13964f) {
            this.f14132bA = i;
            this.f14138bG = 51;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this.f14034az = jsonToken;
            return jsonToken;
        }
        byte[] bArr = this.f14080aC;
        int i2 = this.f13963e;
        this.f13963e = i2 + 1;
        byte b = bArr[i2];
        if (b == 42) {
            return m54630a(i, false);
        }
        if (b == 47) {
            return m54634A(i);
        }
        m54737c(b & 255, "was expecting either '*' or '/' for a comment");
        return null;
    }

    /* renamed from: z */
    private final JsonToken m54572z(int i) throws IOException {
        if (!JsonParser.Feature.ALLOW_YAML_COMMENTS.enabledIn(this.f13926a)) {
            m54737c(35, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_YAML_COMMENTS' not enabled for parser)");
        }
        while (this.f13963e < this.f13964f) {
            byte[] bArr = this.f14080aC;
            int i2 = this.f13963e;
            this.f13963e = i2 + 1;
            int i3 = bArr[i2] & 255;
            if (i3 < 32) {
                if (i3 == 10) {
                    this.f13966h++;
                    this.f13967i = this.f13963e;
                } else if (i3 == 13) {
                    this.f14143bR++;
                    this.f13967i = this.f13963e;
                } else if (i3 != 9) {
                    m54732g(i3);
                }
                return m54633B(i);
            }
        }
        this.f14138bG = 55;
        this.f14132bA = i;
        JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
        this.f14034az = jsonToken;
        return jsonToken;
    }

    /* renamed from: A */
    private final JsonToken m54634A(int i) throws IOException {
        while (this.f13963e < this.f13964f) {
            byte[] bArr = this.f14080aC;
            int i2 = this.f13963e;
            this.f13963e = i2 + 1;
            int i3 = bArr[i2] & 255;
            if (i3 < 32) {
                if (i3 == 10) {
                    this.f13966h++;
                    this.f13967i = this.f13963e;
                } else if (i3 == 13) {
                    this.f14143bR++;
                    this.f13967i = this.f13963e;
                } else if (i3 != 9) {
                    m54732g(i3);
                }
                return m54633B(i);
            }
        }
        this.f14138bG = 54;
        this.f14132bA = i;
        JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
        this.f14034az = jsonToken;
        return jsonToken;
    }

    /* renamed from: a */
    private final JsonToken m54630a(int i, boolean z) throws IOException {
        while (this.f13963e < this.f13964f) {
            byte[] bArr = this.f14080aC;
            int i2 = this.f13963e;
            this.f13963e = i2 + 1;
            int i3 = bArr[i2] & 255;
            if (i3 < 32) {
                if (i3 == 10) {
                    this.f13966h++;
                    this.f13967i = this.f13963e;
                } else if (i3 == 13) {
                    this.f14143bR++;
                    this.f13967i = this.f13963e;
                } else if (i3 != 9) {
                    m54732g(i3);
                }
            } else if (i3 == 42) {
                z = true;
            } else if (i3 == 47 && z) {
                return m54633B(i);
            }
            z = false;
        }
        this.f14138bG = z ? 52 : 53;
        this.f14132bA = i;
        JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
        this.f14034az = jsonToken;
        return jsonToken;
    }

    /* renamed from: B */
    private final JsonToken m54633B(int i) throws IOException {
        if (this.f13963e >= this.f13964f) {
            this.f14138bG = i;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this.f14034az = jsonToken;
            return jsonToken;
        }
        byte[] bArr = this.f14080aC;
        int i2 = this.f13963e;
        this.f13963e = i2 + 1;
        int i3 = bArr[i2] & 255;
        if (i == 4) {
            return m54580r(i3);
        }
        if (i == 5) {
            return m54579s(i3);
        }
        switch (i) {
            case 12:
                return m54578t(i3);
            case 13:
                return m54577u(i3);
            case 14:
                return m54576v(i3);
            case 15:
                return m54575w(i3);
            default:
                C4840j.m53883b();
                return null;
        }
    }

    /* renamed from: aM */
    protected JsonToken m54622aM() throws IOException {
        int i;
        int i2 = this.f13963e;
        if (i2 + 4 < this.f13964f) {
            byte[] bArr = this.f14080aC;
            int i3 = i2 + 1;
            if (bArr[i2] == 97) {
                int i4 = i3 + 1;
                if (bArr[i3] == 108) {
                    int i5 = i4 + 1;
                    if (bArr[i4] == 115) {
                        int i6 = i5 + 1;
                        if (bArr[i5] == 101 && ((i = bArr[i6] & 255) < 48 || i == 93 || i == 125)) {
                            this.f13963e = i6;
                            return m54560d(JsonToken.VALUE_FALSE);
                        }
                    }
                }
            }
        }
        this.f14138bG = 18;
        return m54629a(Bugly.SDK_IS_DEV, 1, JsonToken.VALUE_FALSE);
    }

    /* renamed from: aN */
    protected JsonToken m54621aN() throws IOException {
        int i;
        int i2 = this.f13963e;
        if (i2 + 3 < this.f13964f) {
            byte[] bArr = this.f14080aC;
            int i3 = i2 + 1;
            if (bArr[i2] == 114) {
                int i4 = i3 + 1;
                if (bArr[i3] == 117) {
                    int i5 = i4 + 1;
                    if (bArr[i4] == 101 && ((i = bArr[i5] & 255) < 48 || i == 93 || i == 125)) {
                        this.f13963e = i5;
                        return m54560d(JsonToken.VALUE_TRUE);
                    }
                }
            }
        }
        this.f14138bG = 17;
        return m54629a("true", 1, JsonToken.VALUE_TRUE);
    }

    /* renamed from: aO */
    protected JsonToken m54620aO() throws IOException {
        int i;
        int i2 = this.f13963e;
        if (i2 + 3 < this.f13964f) {
            byte[] bArr = this.f14080aC;
            int i3 = i2 + 1;
            if (bArr[i2] == 117) {
                int i4 = i3 + 1;
                if (bArr[i3] == 108) {
                    int i5 = i4 + 1;
                    if (bArr[i4] == 108 && ((i = bArr[i5] & 255) < 48 || i == 93 || i == 125)) {
                        this.f13963e = i5;
                        return m54560d(JsonToken.VALUE_NULL);
                    }
                }
            }
        }
        this.f14138bG = 16;
        return m54629a(Constants.f8361n, 1, JsonToken.VALUE_NULL);
    }

    /* renamed from: a */
    protected JsonToken m54629a(String str, int i, JsonToken jsonToken) throws IOException {
        int length = str.length();
        while (this.f13963e < this.f13964f) {
            byte b = this.f14080aC[this.f13963e];
            if (i == length) {
                if (b < 48 || b == 93 || b == 125) {
                    return m54560d(jsonToken);
                }
            } else if (b == str.charAt(i)) {
                i++;
                this.f13963e++;
            }
            this.f14138bG = 50;
            this.f13973o.m53925a(str, 0, i);
            return m54619aP();
        }
        this.f14132bA = i;
        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
        this.f14034az = jsonToken2;
        return jsonToken2;
    }

    /* renamed from: b */
    protected JsonToken m54606b(String str, int i, JsonToken jsonToken) throws IOException {
        if (i == str.length()) {
            this.f14034az = jsonToken;
            return jsonToken;
        }
        this.f13973o.m53925a(str, 0, i);
        return m54618aQ();
    }

    /* renamed from: d */
    protected JsonToken m54597d(int i, int i2) throws IOException {
        String l = m54553l(i);
        int length = l.length();
        while (this.f13963e < this.f13964f) {
            byte b = this.f14080aC[this.f13963e];
            if (i2 == length) {
                if (b < 48 || b == 93 || b == 125) {
                    return m54554k(i);
                }
            } else if (b == l.charAt(i2)) {
                i2++;
                this.f13963e++;
            }
            this.f14138bG = 50;
            this.f13973o.m53925a(l, 0, i2);
            return m54619aP();
        }
        this.f14141bP = i;
        this.f14132bA = i2;
        this.f14138bG = 19;
        JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
        this.f14034az = jsonToken;
        return jsonToken;
    }

    /* renamed from: e */
    protected JsonToken m54595e(int i, int i2) throws IOException {
        String l = m54553l(i);
        if (i2 == l.length()) {
            return m54554k(i);
        }
        this.f13973o.m53925a(l, 0, i2);
        return m54618aQ();
    }

    /* renamed from: aP */
    protected JsonToken m54619aP() throws IOException {
        while (this.f13963e < this.f13964f) {
            byte[] bArr = this.f14080aC;
            int i = this.f13963e;
            this.f13963e = i + 1;
            char c = (char) bArr[i];
            if (Character.isJavaIdentifierPart(c)) {
                this.f13973o.m53921b(c);
                if (this.f13973o.m53913d() >= 256) {
                }
            }
            return m54584l(this.f13973o.m53905h());
        }
        JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
        this.f14034az = jsonToken;
        return jsonToken;
    }

    /* renamed from: aQ */
    protected JsonToken m54618aQ() throws IOException {
        return m54584l(this.f13973o.m53905h());
    }

    /* renamed from: l */
    protected JsonToken m54584l(String str) throws IOException {
        m54748a("Unrecognized token '%s': was expecting %s", this.f13973o.m53905h(), "'null', 'true' or 'false'");
        return JsonToken.NOT_AVAILABLE;
    }

    /* renamed from: i */
    protected JsonToken m54589i(int i) throws IOException {
        this.f13984z = false;
        char[] n = this.f13973o.m53899n();
        n[0] = (char) i;
        if (this.f13963e >= this.f13964f) {
            this.f14138bG = 26;
            this.f13973o.m53928a(1);
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this.f14034az = jsonToken;
            return jsonToken;
        }
        int i2 = this.f14080aC[this.f13963e] & 255;
        int i3 = 1;
        while (true) {
            if (i2 < 48) {
                if (i2 == 46) {
                    this.f13958A = i3;
                    this.f13963e++;
                    return m54626a(n, i3, i2);
                }
            } else if (i2 <= 57) {
                if (i3 >= n.length) {
                    n = this.f13973o.m53896q();
                }
                int i4 = i3 + 1;
                n[i3] = (char) i2;
                int i5 = this.f13963e + 1;
                this.f13963e = i5;
                if (i5 >= this.f13964f) {
                    this.f14138bG = 26;
                    this.f13973o.m53928a(i4);
                    JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
                    this.f14034az = jsonToken2;
                    return jsonToken2;
                }
                i2 = this.f14080aC[this.f13963e] & 255;
                i3 = i4;
            } else if (i2 == 101 || i2 == 69) {
                this.f13958A = i3;
                this.f13963e++;
                return m54626a(n, i3, i2);
            }
        }
        this.f13958A = i3;
        this.f13973o.m53928a(i3);
        return m54560d(JsonToken.VALUE_NUMBER_INT);
    }

    /* renamed from: aR */
    protected JsonToken m54617aR() throws IOException {
        this.f13984z = true;
        if (this.f13963e >= this.f13964f) {
            this.f14138bG = 23;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this.f14034az = jsonToken;
            return jsonToken;
        }
        byte[] bArr = this.f14080aC;
        int i = this.f13963e;
        this.f13963e = i + 1;
        int i2 = bArr[i] & 255;
        int i3 = 2;
        if (i2 <= 48) {
            if (i2 == 48) {
                return m54614aU();
            }
            m54740b(i2, "expected digit (0-9) to follow minus sign, for valid numeric value");
        } else if (i2 > 57) {
            if (i2 == 73) {
                return m54597d(3, 2);
            }
            m54740b(i2, "expected digit (0-9) to follow minus sign, for valid numeric value");
        }
        char[] n = this.f13973o.m53899n();
        n[0] = '-';
        n[1] = (char) i2;
        if (this.f13963e >= this.f13964f) {
            this.f14138bG = 26;
            this.f13973o.m53928a(2);
            this.f13958A = 1;
            JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
            this.f14034az = jsonToken2;
            return jsonToken2;
        }
        int i4 = this.f14080aC[this.f13963e];
        while (true) {
            if (i4 < 48) {
                if (i4 == 46) {
                    this.f13958A = i3 - 1;
                    this.f13963e++;
                    return m54626a(n, i3, i4);
                }
            } else if (i4 <= 57) {
                if (i3 >= n.length) {
                    n = this.f13973o.m53896q();
                }
                int i5 = i3 + 1;
                n[i3] = (char) i4;
                int i6 = this.f13963e + 1;
                this.f13963e = i6;
                if (i6 >= this.f13964f) {
                    this.f14138bG = 26;
                    this.f13973o.m53928a(i5);
                    JsonToken jsonToken3 = JsonToken.NOT_AVAILABLE;
                    this.f14034az = jsonToken3;
                    return jsonToken3;
                }
                i4 = this.f14080aC[this.f13963e] & 255;
                i3 = i5;
            } else if (i4 == 101 || i4 == 69) {
                this.f13958A = i3 - 1;
                this.f13963e++;
                return m54626a(n, i3, i4);
            }
        }
        this.f13958A = i3 - 1;
        this.f13973o.m53928a(i3);
        return m54560d(JsonToken.VALUE_NUMBER_INT);
    }

    /* renamed from: aS */
    protected JsonToken m54616aS() throws IOException {
        int i = this.f13963e;
        if (i >= this.f13964f) {
            this.f14138bG = 24;
            JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
            this.f14034az = jsonToken;
            return jsonToken;
        }
        int i2 = i + 1;
        int i3 = this.f14080aC[i] & 255;
        if (i3 < 48) {
            if (i3 == 46) {
                this.f13963e = i2;
                this.f13958A = 1;
                char[] n = this.f13973o.m53899n();
                n[0] = '0';
                return m54626a(n, 1, i3);
            }
        } else if (i3 <= 57) {
            return m54615aT();
        } else {
            if (i3 == 101 || i3 == 69) {
                this.f13963e = i2;
                this.f13958A = 1;
                char[] n2 = this.f13973o.m53899n();
                n2[0] = '0';
                return m54626a(n2, 1, i3);
            } else if (!(i3 == 93 || i3 == 125)) {
                m54740b(i3, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
            }
        }
        return m54559e(0, "0");
    }

    /* renamed from: j */
    protected JsonToken m54587j(int i) throws IOException {
        if (i <= 48) {
            if (i == 48) {
                return m54614aU();
            }
            m54740b(i, "expected digit (0-9) to follow minus sign, for valid numeric value");
        } else if (i > 57) {
            if (i == 73) {
                return m54597d(3, 2);
            }
            m54740b(i, "expected digit (0-9) to follow minus sign, for valid numeric value");
        }
        char[] n = this.f13973o.m53899n();
        n[0] = '-';
        n[1] = (char) i;
        this.f13958A = 1;
        return m54627a(n, 2);
    }

    /* renamed from: aT */
    protected JsonToken m54615aT() throws IOException {
        while (this.f13963e < this.f13964f) {
            byte[] bArr = this.f14080aC;
            int i = this.f13963e;
            this.f13963e = i + 1;
            int i2 = bArr[i] & 255;
            if (i2 < 48) {
                if (i2 == 46) {
                    char[] n = this.f13973o.m53899n();
                    n[0] = '0';
                    this.f13958A = 1;
                    return m54626a(n, 1, i2);
                }
            } else if (i2 <= 57) {
                if (!mo53951c(JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS)) {
                    m54733f("Leading zeroes not allowed");
                    continue;
                }
                if (i2 != 48) {
                    char[] n2 = this.f13973o.m53899n();
                    n2[0] = (char) i2;
                    this.f13958A = 1;
                    return m54627a(n2, 1);
                }
            } else if (i2 == 101 || i2 == 69) {
                char[] n3 = this.f13973o.m53899n();
                n3[0] = '0';
                this.f13958A = 1;
                return m54626a(n3, 1, i2);
            } else if (!(i2 == 93 || i2 == 125)) {
                m54740b(i2, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
            }
            this.f13963e--;
            return m54559e(0, "0");
        }
        this.f14138bG = 24;
        JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
        this.f14034az = jsonToken;
        return jsonToken;
    }

    /* renamed from: aU */
    protected JsonToken m54614aU() throws IOException {
        while (this.f13963e < this.f13964f) {
            byte[] bArr = this.f14080aC;
            int i = this.f13963e;
            this.f13963e = i + 1;
            int i2 = bArr[i] & 255;
            if (i2 < 48) {
                if (i2 == 46) {
                    char[] n = this.f13973o.m53899n();
                    n[0] = '-';
                    n[1] = '0';
                    this.f13958A = 1;
                    return m54626a(n, 2, i2);
                }
            } else if (i2 <= 57) {
                if (!mo53951c(JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS)) {
                    m54733f("Leading zeroes not allowed");
                    continue;
                }
                if (i2 != 48) {
                    char[] n2 = this.f13973o.m53899n();
                    n2[0] = '-';
                    n2[1] = (char) i2;
                    this.f13958A = 1;
                    return m54627a(n2, 2);
                }
            } else if (i2 == 101 || i2 == 69) {
                char[] n3 = this.f13973o.m53899n();
                n3[0] = '-';
                n3[1] = '0';
                this.f13958A = 1;
                return m54626a(n3, 2, i2);
            } else if (!(i2 == 93 || i2 == 125)) {
                m54740b(i2, "expected digit (0-9), decimal point (.) or exponent indicator (e/E) to follow '0'");
            }
            this.f13963e--;
            return m54559e(0, "0");
        }
        this.f14138bG = 25;
        JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
        this.f14034az = jsonToken;
        return jsonToken;
    }

    /* renamed from: a */
    protected JsonToken m54627a(char[] cArr, int i) throws IOException {
        int i2 = this.f13984z ? -1 : 0;
        while (this.f13963e < this.f13964f) {
            int i3 = this.f14080aC[this.f13963e] & 255;
            if (i3 < 48) {
                if (i3 == 46) {
                    this.f13958A = i2 + i;
                    this.f13963e++;
                    return m54626a(cArr, i, i3);
                }
            } else if (i3 <= 57) {
                this.f13963e++;
                if (i >= cArr.length) {
                    cArr = this.f13973o.m53896q();
                }
                i++;
                cArr[i] = (char) i3;
            } else if (i3 == 101 || i3 == 69) {
                this.f13958A = i2 + i;
                this.f13963e++;
                return m54626a(cArr, i, i3);
            }
            this.f13958A = i2 + i;
            this.f13973o.m53928a(i);
            return m54560d(JsonToken.VALUE_NUMBER_INT);
        }
        this.f14138bG = 26;
        this.f13973o.m53928a(i);
        JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
        this.f14034az = jsonToken;
        return jsonToken;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x010a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x00fb -> B:39:0x00a4). Please submit an issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.fasterxml.jackson.core.JsonToken m54626a(char[] r8, int r9, int r10) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.p166a.C4783a.m54626a(char[], int, int):com.fasterxml.jackson.core.JsonToken");
    }

    /* renamed from: aV */
    protected JsonToken m54613aV() throws IOException {
        byte b;
        int i = this.f13959B;
        char[] c = this.f13973o.m53916c();
        int o = this.f13973o.m53898o();
        while (true) {
            byte[] bArr = this.f14080aC;
            int i2 = this.f13963e;
            this.f13963e = i2 + 1;
            b = bArr[i2];
            if (b < 48 || b > 57) {
                break;
            }
            i++;
            if (o >= c.length) {
                c = this.f13973o.m53896q();
            }
            int i3 = o + 1;
            c[o] = (char) b;
            if (this.f13963e >= this.f13964f) {
                this.f13973o.m53928a(i3);
                this.f13959B = i;
                return JsonToken.NOT_AVAILABLE;
            }
            o = i3;
        }
        if (i == 0) {
            m54740b(b, "Decimal point not followed by a digit");
        }
        this.f13959B = i;
        this.f13973o.m53928a(o);
        if (b == 101 || b == 69) {
            this.f13973o.m53921b((char) b);
            this.f13960C = 0;
            if (this.f13963e >= this.f13964f) {
                this.f14138bG = 31;
                return JsonToken.NOT_AVAILABLE;
            }
            this.f14138bG = 32;
            byte[] bArr2 = this.f14080aC;
            int i4 = this.f13963e;
            this.f13963e = i4 + 1;
            return m54598c(true, bArr2[i4] & 255);
        }
        this.f13963e--;
        this.f13973o.m53928a(o);
        this.f13960C = 0;
        return m54560d(JsonToken.VALUE_NUMBER_FLOAT);
    }

    /* renamed from: c */
    protected JsonToken m54598c(boolean z, int i) throws IOException {
        if (z) {
            this.f14138bG = 32;
            if (i == 45 || i == 43) {
                this.f13973o.m53921b((char) i);
                if (this.f13963e >= this.f13964f) {
                    this.f14138bG = 32;
                    this.f13960C = 0;
                    return JsonToken.NOT_AVAILABLE;
                }
                byte[] bArr = this.f14080aC;
                int i2 = this.f13963e;
                this.f13963e = i2 + 1;
                i = bArr[i2];
            }
        }
        char[] c = this.f13973o.m53916c();
        int o = this.f13973o.m53898o();
        int i3 = this.f13960C;
        while (i >= 48 && i <= 57) {
            i3++;
            if (o >= c.length) {
                c = this.f13973o.m53896q();
            }
            int i4 = o + 1;
            c[o] = (char) i;
            if (this.f13963e >= this.f13964f) {
                this.f13973o.m53928a(i4);
                this.f13960C = i3;
                return JsonToken.NOT_AVAILABLE;
            }
            byte[] bArr2 = this.f14080aC;
            int i5 = this.f13963e;
            this.f13963e = i5 + 1;
            i = bArr2[i5];
            o = i4;
        }
        int i6 = i & 255;
        if (i3 == 0) {
            m54740b(i6, "Exponent indicator not followed by a digit");
        }
        this.f13963e--;
        this.f13973o.m53928a(o);
        this.f13960C = i3;
        return m54560d(JsonToken.VALUE_NUMBER_FLOAT);
    }

    /* renamed from: bg */
    private final String m54604bg() throws IOException {
        byte[] bArr = this.f14080aC;
        int[] iArr = f14078aB;
        int i = this.f13963e;
        int i2 = i + 1;
        int i3 = bArr[i] & 255;
        if (iArr[i3] == 0) {
            int i4 = i2 + 1;
            int i5 = bArr[i2] & 255;
            if (iArr[i5] == 0) {
                int i6 = (i3 << 8) | i5;
                int i7 = i4 + 1;
                int i8 = bArr[i4] & 255;
                if (iArr[i8] == 0) {
                    int i9 = (i6 << 8) | i8;
                    int i10 = i7 + 1;
                    int i11 = bArr[i7] & 255;
                    if (iArr[i11] == 0) {
                        int i12 = (i9 << 8) | i11;
                        int i13 = i10 + 1;
                        int i14 = bArr[i10] & 255;
                        if (iArr[i14] == 0) {
                            this.f14147bz = i12;
                            return m54588i(i13, i14);
                        } else if (i14 != 34) {
                            return null;
                        } else {
                            this.f13963e = i13;
                            return m54557f(i12, 4);
                        }
                    } else if (i11 != 34) {
                        return null;
                    } else {
                        this.f13963e = i10;
                        return m54557f(i9, 3);
                    }
                } else if (i8 != 34) {
                    return null;
                } else {
                    this.f13963e = i7;
                    return m54557f(i6, 2);
                }
            } else if (i5 != 34) {
                return null;
            } else {
                this.f13963e = i4;
                return m54557f(i3, 1);
            }
        } else if (i3 != 34) {
            return null;
        } else {
            this.f13963e = i2;
            return "";
        }
    }

    /* renamed from: i */
    private final String m54588i(int i, int i2) throws IOException {
        byte[] bArr = this.f14080aC;
        int[] iArr = f14078aB;
        int i3 = i + 1;
        int i4 = bArr[i] & 255;
        if (iArr[i4] == 0) {
            int i5 = i4 | (i2 << 8);
            int i6 = i3 + 1;
            int i7 = bArr[i3] & 255;
            if (iArr[i7] == 0) {
                int i8 = (i5 << 8) | i7;
                int i9 = i6 + 1;
                int i10 = bArr[i6] & 255;
                if (iArr[i10] == 0) {
                    int i11 = (i8 << 8) | i10;
                    int i12 = i9 + 1;
                    int i13 = bArr[i9] & 255;
                    if (iArr[i13] == 0) {
                        return m54608b(i12, i13, i11);
                    }
                    if (i13 != 34) {
                        return null;
                    }
                    this.f13963e = i12;
                    return m54571a(this.f14147bz, i11, 4);
                } else if (i10 != 34) {
                    return null;
                } else {
                    this.f13963e = i9;
                    return m54571a(this.f14147bz, i8, 3);
                }
            } else if (i7 != 34) {
                return null;
            } else {
                this.f13963e = i6;
                return m54571a(this.f14147bz, i5, 2);
            }
        } else if (i4 != 34) {
            return null;
        } else {
            this.f13963e = i3;
            return m54571a(this.f14147bz, i2, 1);
        }
    }

    /* renamed from: b */
    private final String m54608b(int i, int i2, int i3) throws IOException {
        byte[] bArr = this.f14080aC;
        int[] iArr = f14078aB;
        int i4 = i + 1;
        int i5 = bArr[i] & 255;
        if (iArr[i5] == 0) {
            int i6 = i5 | (i2 << 8);
            int i7 = i4 + 1;
            int i8 = bArr[i4] & 255;
            if (iArr[i8] == 0) {
                int i9 = (i6 << 8) | i8;
                int i10 = i7 + 1;
                int i11 = bArr[i7] & 255;
                if (iArr[i11] == 0) {
                    int i12 = (i9 << 8) | i11;
                    int i13 = i10 + 1;
                    if ((bArr[i10] & 255) != 34) {
                        return null;
                    }
                    this.f13963e = i13;
                    return m54570a(this.f14147bz, i3, i12, 4);
                } else if (i11 != 34) {
                    return null;
                } else {
                    this.f13963e = i10;
                    return m54570a(this.f14147bz, i3, i9, 3);
                }
            } else if (i8 != 34) {
                return null;
            } else {
                this.f13963e = i7;
                return m54570a(this.f14147bz, i3, i6, 2);
            }
        } else if (i5 != 34) {
            return null;
        } else {
            this.f13963e = i4;
            return m54570a(this.f14147bz, i3, i2, 1);
        }
    }

    /* renamed from: c */
    private final JsonToken m54599c(int i, int i2, int i3) throws IOException {
        int i4;
        int[] iArr = this.f14145bx;
        int[] iArr2 = f14078aB;
        while (this.f13963e < this.f13964f) {
            byte[] bArr = this.f14080aC;
            int i5 = this.f13963e;
            this.f13963e = i5 + 1;
            int i6 = bArr[i5] & 255;
            if (iArr2[i6] == 0) {
                if (i3 < 4) {
                    i3++;
                    i2 = (i2 << 8) | i6;
                } else {
                    if (i >= iArr.length) {
                        int[] a = m54775a(iArr, iArr.length);
                        this.f14145bx = a;
                        iArr = a;
                    }
                    i4 = i + 1;
                    iArr[i] = i2;
                    i = i4;
                    i2 = i6;
                    i3 = 1;
                }
            } else if (i6 == 34) {
                if (i3 > 0) {
                    if (i >= iArr.length) {
                        iArr = m54775a(iArr, iArr.length);
                        this.f14145bx = iArr;
                    }
                    i++;
                    iArr[i] = m54556g(i2, i3);
                } else if (i == 0) {
                    return m54551m("");
                }
                String a2 = this.f14144bw.m54220a(iArr, i);
                if (a2 == null) {
                    a2 = m54569a(iArr, i, i3);
                }
                return m54551m(a2);
            } else {
                if (i6 != 92) {
                    m54736d(i6, "name");
                } else {
                    i6 = m54601bj();
                    if (i6 < 0) {
                        this.f14138bG = 8;
                        this.f14139bH = 7;
                        this.f14146by = i;
                        this.f14132bA = i2;
                        this.f14133bB = i3;
                        JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                        this.f14034az = jsonToken;
                        return jsonToken;
                    }
                }
                if (i >= iArr.length) {
                    iArr = m54775a(iArr, iArr.length);
                    this.f14145bx = iArr;
                }
                if (i6 > 127) {
                    if (i3 >= 4) {
                        i++;
                        iArr[i] = i2;
                        i2 = 0;
                        i3 = 0;
                    }
                    if (i6 < 2048) {
                        i2 = (i2 << 8) | (i6 >> 6) | 192;
                        i3++;
                    } else {
                        int i7 = (i2 << 8) | (i6 >> 12) | 224;
                        int i8 = i3 + 1;
                        if (i8 >= 4) {
                            i++;
                            iArr[i] = i7;
                            i7 = 0;
                            i8 = 0;
                        }
                        i2 = (i7 << 8) | ((i6 >> 6) & 63) | 128;
                        i3 = i8 + 1;
                    }
                    i6 = (i6 & 63) | 128;
                }
                if (i3 < 4) {
                    i3++;
                    i2 = (i2 << 8) | i6;
                } else {
                    i4 = i + 1;
                    iArr[i] = i2;
                    i = i4;
                    i2 = i6;
                    i3 = 1;
                }
            }
        }
        this.f14146by = i;
        this.f14132bA = i2;
        this.f14133bB = i3;
        this.f14138bG = 7;
        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
        this.f14034az = jsonToken2;
        return jsonToken2;
    }

    /* renamed from: C */
    private JsonToken m54632C(int i) throws IOException {
        if (i != 35) {
            if (i != 39) {
                if (i == 47) {
                    return m54573y(4);
                }
                if (i == 93) {
                    return m54565bc();
                }
            } else if (mo53951c(JsonParser.Feature.ALLOW_SINGLE_QUOTES)) {
                return m54594e(0, 0, 0);
            }
        } else if (JsonParser.Feature.ALLOW_YAML_COMMENTS.enabledIn(this.f13926a)) {
            return m54572z(4);
        }
        if (!mo53951c(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES)) {
            m54737c((char) i, "was expecting double-quote to start field name");
        }
        if (C4814a.m54125d()[i] != 0) {
            m54737c(i, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        return m54596d(0, i, 1);
    }

    /* renamed from: d */
    private JsonToken m54596d(int i, int i2, int i3) throws IOException {
        int[] iArr = this.f14145bx;
        int[] d = C4814a.m54125d();
        while (this.f13963e < this.f13964f) {
            int i4 = this.f14080aC[this.f13963e] & 255;
            if (d[i4] != 0) {
                if (i3 > 0) {
                    if (i >= iArr.length) {
                        iArr = m54775a(iArr, iArr.length);
                        this.f14145bx = iArr;
                    }
                    i++;
                    iArr[i] = i2;
                }
                String a = this.f14144bw.m54220a(iArr, i);
                if (a == null) {
                    a = m54569a(iArr, i, i3);
                }
                return m54551m(a);
            }
            this.f13963e++;
            if (i3 < 4) {
                i3++;
                i2 = (i2 << 8) | i4;
            } else {
                if (i >= iArr.length) {
                    iArr = m54775a(iArr, iArr.length);
                    this.f14145bx = iArr;
                }
                i++;
                iArr[i] = i2;
                i2 = i4;
                i3 = 1;
            }
        }
        this.f14146by = i;
        this.f14132bA = i2;
        this.f14133bB = i3;
        this.f14138bG = 10;
        JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
        this.f14034az = jsonToken;
        return jsonToken;
    }

    /* renamed from: e */
    private JsonToken m54594e(int i, int i2, int i3) throws IOException {
        int[] iArr = this.f14145bx;
        int[] iArr2 = f14078aB;
        while (this.f13963e < this.f13964f) {
            byte[] bArr = this.f14080aC;
            int i4 = this.f13963e;
            this.f13963e = i4 + 1;
            int i5 = bArr[i4] & 255;
            if (i5 == 39) {
                if (i3 > 0) {
                    if (i >= iArr.length) {
                        iArr = m54775a(iArr, iArr.length);
                        this.f14145bx = iArr;
                    }
                    i++;
                    iArr[i] = m54556g(i2, i3);
                } else if (i == 0) {
                    return m54551m("");
                }
                String a = this.f14144bw.m54220a(iArr, i);
                if (a == null) {
                    a = m54569a(iArr, i, i3);
                }
                return m54551m(a);
            }
            if (!(i5 == 34 || iArr2[i5] == 0)) {
                if (i5 != 92) {
                    m54736d(i5, "name");
                } else {
                    i5 = m54601bj();
                    if (i5 < 0) {
                        this.f14138bG = 8;
                        this.f14139bH = 9;
                        this.f14146by = i;
                        this.f14132bA = i2;
                        this.f14133bB = i3;
                        JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                        this.f14034az = jsonToken;
                        return jsonToken;
                    }
                }
                if (i5 > 127) {
                    if (i3 >= 4) {
                        if (i >= iArr.length) {
                            iArr = m54775a(iArr, iArr.length);
                            this.f14145bx = iArr;
                        }
                        i++;
                        iArr[i] = i2;
                        i2 = 0;
                        i3 = 0;
                    }
                    if (i5 < 2048) {
                        i2 = (i2 << 8) | (i5 >> 6) | 192;
                        i3++;
                    } else {
                        int i6 = (i2 << 8) | (i5 >> 12) | 224;
                        int i7 = i3 + 1;
                        if (i7 >= 4) {
                            if (i >= iArr.length) {
                                int[] a2 = m54775a(iArr, iArr.length);
                                this.f14145bx = a2;
                                iArr = a2;
                            }
                            i++;
                            iArr[i] = i6;
                            i6 = 0;
                            i7 = 0;
                        }
                        i2 = (i6 << 8) | ((i5 >> 6) & 63) | 128;
                        i3 = i7 + 1;
                    }
                    i5 = (i5 & 63) | 128;
                }
            }
            if (i3 < 4) {
                i3++;
                i2 = (i2 << 8) | i5;
            } else {
                if (i >= iArr.length) {
                    iArr = m54775a(iArr, iArr.length);
                    this.f14145bx = iArr;
                }
                i++;
                iArr[i] = i2;
                i2 = i5;
                i3 = 1;
            }
        }
        this.f14146by = i;
        this.f14132bA = i2;
        this.f14133bB = i3;
        this.f14138bG = 9;
        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
        this.f14034az = jsonToken2;
        return jsonToken2;
    }

    /* renamed from: aW */
    protected final JsonToken m54612aW() throws IOException {
        int i;
        int i2;
        int j = m54586j(this.f14134bC, this.f14135bD);
        if (j < 0) {
            this.f14138bG = 8;
            return JsonToken.NOT_AVAILABLE;
        }
        if (this.f14146by >= this.f14145bx.length) {
            this.f14145bx = m54775a(this.f14145bx, 32);
        }
        int i3 = this.f14132bA;
        int i4 = this.f14133bB;
        int i5 = 1;
        if (j > 127) {
            if (i4 >= 4) {
                int[] iArr = this.f14145bx;
                int i6 = this.f14146by;
                this.f14146by = i6 + 1;
                iArr[i6] = i3;
                i3 = 0;
                i4 = 0;
            }
            if (j < 2048) {
                i = i3 << 8;
                i2 = (j >> 6) | 192;
            } else {
                int i7 = (i3 << 8) | (j >> 12) | 224;
                i4++;
                if (i4 >= 4) {
                    int[] iArr2 = this.f14145bx;
                    int i8 = this.f14146by;
                    this.f14146by = i8 + 1;
                    iArr2[i8] = i7;
                    i7 = 0;
                    i4 = 0;
                }
                i = i7 << 8;
                i2 = ((j >> 6) & 63) | 128;
            }
            i3 = i | i2;
            i4++;
            j = (j & 63) | 128;
        }
        if (i4 < 4) {
            i5 = 1 + i4;
            j |= i3 << 8;
        } else {
            int[] iArr3 = this.f14145bx;
            int i9 = this.f14146by;
            this.f14146by = i9 + 1;
            iArr3[i9] = i3;
        }
        if (this.f14139bH == 9) {
            return m54594e(this.f14146by, j, i5);
        }
        return m54599c(this.f14146by, j, i5);
    }

    /* renamed from: j */
    private int m54586j(int i, int i2) throws IOException {
        if (this.f13963e >= this.f13964f) {
            this.f14134bC = i;
            this.f14135bD = i2;
            return -1;
        }
        byte[] bArr = this.f14080aC;
        int i3 = this.f13963e;
        this.f13963e = i3 + 1;
        byte b = bArr[i3];
        if (i2 == -1) {
            if (b == 34 || b == 47 || b == 92) {
                return b;
            }
            if (b == 98) {
                return 8;
            }
            if (b == 102) {
                return 12;
            }
            if (b == 110) {
                return 10;
            }
            if (b == 114) {
                return 13;
            }
            if (b == 116) {
                return 9;
            }
            if (b != 117) {
                return m54752a((char) b);
            }
            if (this.f13963e >= this.f13964f) {
                this.f14135bD = 0;
                this.f14134bC = 0;
                return -1;
            }
            byte[] bArr2 = this.f14080aC;
            int i4 = this.f13963e;
            this.f13963e = i4 + 1;
            b = bArr2[i4];
            i2 = 0;
        }
        while (true) {
            int i5 = b & 255;
            int a = C4814a.m54129a(i5);
            if (a < 0) {
                m54737c(i5, "expected a hex-digit for character escape sequence");
            }
            i = (i << 4) | a;
            i2++;
            if (i2 == 4) {
                return i;
            }
            if (this.f13963e >= this.f13964f) {
                this.f14135bD = i2;
                this.f14134bC = i;
                return -1;
            }
            byte[] bArr3 = this.f14080aC;
            int i6 = this.f13963e;
            this.f13963e = i6 + 1;
            b = bArr3[i6];
        }
    }

    /* renamed from: aX */
    protected JsonToken m54611aX() throws IOException {
        int i = this.f13963e;
        char[] n = this.f13973o.m53899n();
        int[] iArr = f14079bS;
        int min = Math.min(this.f13964f, n.length + i);
        byte[] bArr = this.f14080aC;
        int i2 = 0;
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
                return m54560d(JsonToken.VALUE_STRING);
            }
        }
        this.f13973o.m53928a(i2);
        this.f13963e = i;
        return m54603bh();
    }

    /* renamed from: bh */
    private final JsonToken m54603bh() throws IOException {
        int i;
        int[] iArr = f14079bS;
        byte[] bArr = this.f14080aC;
        char[] c = this.f13973o.m53916c();
        int o = this.f13973o.m53898o();
        int i2 = this.f13963e;
        int i3 = this.f13964f - 5;
        while (i2 < this.f13964f) {
            if (o >= c.length) {
                c = this.f13973o.m53897p();
                o = 0;
            }
            int min = Math.min(this.f13964f, (c.length - o) + i2);
            while (true) {
                if (i2 < min) {
                    int i4 = i2 + 1;
                    int i5 = bArr[i2] & 255;
                    if (iArr[i5] == 0) {
                        o++;
                        c[o] = (char) i5;
                        i2 = i4;
                    } else if (i5 == 34) {
                        this.f13963e = i4;
                        this.f13973o.m53928a(o);
                        return m54560d(JsonToken.VALUE_STRING);
                    } else {
                        boolean z = true;
                        if (i4 >= i3) {
                            this.f13963e = i4;
                            this.f13973o.m53928a(o);
                            int i6 = iArr[i5];
                            if (i4 >= this.f13964f) {
                                z = false;
                            }
                            if (!m54631a(i5, i6, z)) {
                                this.f14139bH = 40;
                                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                                this.f14034az = jsonToken;
                                return jsonToken;
                            }
                            c = this.f13973o.m53916c();
                            o = this.f13973o.m53898o();
                            i2 = this.f13963e;
                        } else {
                            int i7 = iArr[i5];
                            if (i7 == 1) {
                                this.f13963e = i4;
                                i5 = m54600bk();
                                i = this.f13963e;
                            } else if (i7 == 2) {
                                i = i4 + 1;
                                i5 = m54585k(i5, this.f14080aC[i4]);
                            } else if (i7 == 3) {
                                byte[] bArr2 = this.f14080aC;
                                int i8 = i4 + 1;
                                byte b = bArr2[i4];
                                i = i8 + 1;
                                i5 = m54590h(i5, b, bArr2[i8]);
                            } else if (i7 != 4) {
                                if (i5 < 32) {
                                    m54736d(i5, "string value");
                                } else {
                                    m54552m(i5);
                                }
                                i = i4;
                            } else {
                                byte[] bArr3 = this.f14080aC;
                                int i9 = i4 + 1;
                                byte b2 = bArr3[i4];
                                int i10 = i9 + 1;
                                byte b3 = bArr3[i9];
                                i = i10 + 1;
                                int b4 = m54607b(i5, b2, b3, bArr3[i10]);
                                int i11 = o + 1;
                                c[o] = (char) (55296 | (b4 >> 10));
                                if (i11 >= c.length) {
                                    c = this.f13973o.m53897p();
                                    i11 = 0;
                                }
                                i5 = (b4 & 1023) | AbstractC4772a.f13943d;
                                o = i11;
                            }
                            if (o >= c.length) {
                                c = this.f13973o.m53897p();
                                o = 0;
                            }
                            o++;
                            c[o] = (char) i5;
                            i2 = i;
                        }
                    }
                }
            }
        }
        this.f13963e = i2;
        this.f14138bG = 40;
        this.f13973o.m53928a(o);
        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
        this.f14034az = jsonToken2;
        return jsonToken2;
    }

    /* renamed from: aY */
    protected JsonToken m54610aY() throws IOException {
        int i = this.f13963e;
        char[] n = this.f13973o.m53899n();
        int[] iArr = f14079bS;
        int min = Math.min(this.f13964f, n.length + i);
        byte[] bArr = this.f14080aC;
        int i2 = 0;
        while (i < min) {
            int i3 = bArr[i] & 255;
            if (i3 == 39) {
                this.f13963e = i + 1;
                this.f13973o.m53928a(i2);
                return m54560d(JsonToken.VALUE_STRING);
            } else if (iArr[i3] != 0) {
                break;
            } else {
                i++;
                i2++;
                n[i2] = (char) i3;
            }
        }
        this.f13973o.m53928a(i2);
        this.f13963e = i;
        return m54602bi();
    }

    /* renamed from: bi */
    private final JsonToken m54602bi() throws IOException {
        int i;
        int[] iArr = f14079bS;
        byte[] bArr = this.f14080aC;
        char[] c = this.f13973o.m53916c();
        int o = this.f13973o.m53898o();
        int i2 = this.f13963e;
        int i3 = this.f13964f - 5;
        while (i2 < this.f13964f) {
            if (o >= c.length) {
                c = this.f13973o.m53897p();
                o = 0;
            }
            int min = Math.min(this.f13964f, (c.length - o) + i2);
            while (true) {
                if (i2 < min) {
                    int i4 = i2 + 1;
                    int i5 = bArr[i2] & 255;
                    if (iArr[i5] != 0 && i5 != 34) {
                        boolean z = true;
                        if (i4 >= i3) {
                            this.f13963e = i4;
                            this.f13973o.m53928a(o);
                            int i6 = iArr[i5];
                            if (i4 >= this.f13964f) {
                                z = false;
                            }
                            if (!m54631a(i5, i6, z)) {
                                this.f14139bH = 45;
                                JsonToken jsonToken = JsonToken.NOT_AVAILABLE;
                                this.f14034az = jsonToken;
                                return jsonToken;
                            }
                            c = this.f13973o.m53916c();
                            o = this.f13973o.m53898o();
                            i2 = this.f13963e;
                        } else {
                            int i7 = iArr[i5];
                            if (i7 == 1) {
                                this.f13963e = i4;
                                i5 = m54600bk();
                                i = this.f13963e;
                            } else if (i7 == 2) {
                                i = i4 + 1;
                                i5 = m54585k(i5, this.f14080aC[i4]);
                            } else if (i7 == 3) {
                                byte[] bArr2 = this.f14080aC;
                                int i8 = i4 + 1;
                                byte b = bArr2[i4];
                                i = i8 + 1;
                                i5 = m54590h(i5, b, bArr2[i8]);
                            } else if (i7 != 4) {
                                if (i5 < 32) {
                                    m54736d(i5, "string value");
                                } else {
                                    m54552m(i5);
                                }
                                i = i4;
                            } else {
                                byte[] bArr3 = this.f14080aC;
                                int i9 = i4 + 1;
                                byte b2 = bArr3[i4];
                                int i10 = i9 + 1;
                                byte b3 = bArr3[i9];
                                i = i10 + 1;
                                int b4 = m54607b(i5, b2, b3, bArr3[i10]);
                                int i11 = o + 1;
                                c[o] = (char) (55296 | (b4 >> 10));
                                if (i11 >= c.length) {
                                    c = this.f13973o.m53897p();
                                    i11 = 0;
                                }
                                i5 = (b4 & 1023) | AbstractC4772a.f13943d;
                                o = i11;
                            }
                            if (o >= c.length) {
                                c = this.f13973o.m53897p();
                                o = 0;
                            }
                            o++;
                            c[o] = (char) i5;
                            i2 = i;
                        }
                    } else if (i5 == 39) {
                        this.f13963e = i4;
                        this.f13973o.m53928a(o);
                        return m54560d(JsonToken.VALUE_STRING);
                    } else {
                        o++;
                        c[o] = (char) i5;
                        i2 = i4;
                    }
                }
            }
        }
        this.f13963e = i2;
        this.f14138bG = 45;
        this.f13973o.m53928a(o);
        JsonToken jsonToken2 = JsonToken.NOT_AVAILABLE;
        this.f14034az = jsonToken2;
        return jsonToken2;
    }

    /* renamed from: a */
    private final boolean m54631a(int i, int i2, boolean z) throws IOException {
        if (i2 == 1) {
            int j = m54586j(0, -1);
            if (j < 0) {
                this.f14138bG = 41;
                return false;
            }
            this.f13973o.m53921b((char) j);
            return true;
        } else if (i2 != 2) {
            if (i2 == 3) {
                int i3 = i & 15;
                if (z) {
                    byte[] bArr = this.f14080aC;
                    int i4 = this.f13963e;
                    this.f13963e = i4 + 1;
                    return m54593f(i3, 1, bArr[i4]);
                }
                this.f14138bG = 43;
                this.f14132bA = i3;
                this.f14133bB = 1;
                return false;
            } else if (i2 != 4) {
                if (i < 32) {
                    m54736d(i, "string value");
                } else {
                    m54552m(i);
                }
                this.f13973o.m53921b((char) i);
                return true;
            } else {
                int i5 = i & 7;
                if (z) {
                    byte[] bArr2 = this.f14080aC;
                    int i6 = this.f13963e;
                    this.f13963e = i6 + 1;
                    return m54591g(i5, 1, bArr2[i6]);
                }
                this.f14132bA = i5;
                this.f14133bB = 1;
                this.f14138bG = 44;
                return false;
            }
        } else if (z) {
            byte[] bArr3 = this.f14080aC;
            int i7 = this.f13963e;
            this.f13963e = i7 + 1;
            this.f13973o.m53921b((char) m54585k(i, bArr3[i7]));
            return true;
        } else {
            this.f14138bG = 42;
            this.f14132bA = i;
            return false;
        }
    }

    /* renamed from: f */
    private final boolean m54593f(int i, int i2, int i3) throws IOException {
        if (i2 == 1) {
            if ((i3 & 192) != 128) {
                m54555h(i3 & 255, this.f13963e);
            }
            i = (i << 6) | (i3 & 63);
            if (this.f13963e >= this.f13964f) {
                this.f14138bG = 43;
                this.f14132bA = i;
                this.f14133bB = 2;
                return false;
            }
            byte[] bArr = this.f14080aC;
            int i4 = this.f13963e;
            this.f13963e = i4 + 1;
            i3 = bArr[i4];
        }
        if ((i3 & 192) != 128) {
            m54555h(i3 & 255, this.f13963e);
        }
        this.f13973o.m53921b((char) ((i << 6) | (i3 & 63)));
        return true;
    }

    /* renamed from: g */
    private final boolean m54591g(int i, int i2, int i3) throws IOException {
        if (i2 == 1) {
            if ((i3 & 192) != 128) {
                m54555h(i3 & 255, this.f13963e);
            }
            i = (i << 6) | (i3 & 63);
            if (this.f13963e >= this.f13964f) {
                this.f14138bG = 44;
                this.f14132bA = i;
                this.f14133bB = 2;
                return false;
            }
            byte[] bArr = this.f14080aC;
            int i4 = this.f13963e;
            this.f13963e = i4 + 1;
            i3 = bArr[i4];
            i2 = 2;
        }
        if (i2 == 2) {
            if ((i3 & 192) != 128) {
                m54555h(i3 & 255, this.f13963e);
            }
            i = (i << 6) | (i3 & 63);
            if (this.f13963e >= this.f13964f) {
                this.f14138bG = 44;
                this.f14132bA = i;
                this.f14133bB = 3;
                return false;
            }
            byte[] bArr2 = this.f14080aC;
            int i5 = this.f13963e;
            this.f13963e = i5 + 1;
            i3 = bArr2[i5];
        }
        if ((i3 & 192) != 128) {
            m54555h(i3 & 255, this.f13963e);
        }
        int i6 = ((i << 6) | (i3 & 63)) - 65536;
        this.f13973o.m53921b((char) (55296 | (i6 >> 10)));
        this.f13973o.m53921b((char) ((i6 & 1023) | AbstractC4772a.f13943d));
        return true;
    }

    /* renamed from: bj */
    private final int m54601bj() throws IOException {
        if (this.f13964f - this.f13963e < 5) {
            return m54586j(0, -1);
        }
        return m54600bk();
    }

    /* renamed from: bk */
    private final int m54600bk() throws IOException {
        byte[] bArr = this.f14080aC;
        int i = this.f13963e;
        this.f13963e = i + 1;
        byte b = bArr[i];
        if (b == 34 || b == 47 || b == 92) {
            return (char) b;
        }
        if (b == 98) {
            return 8;
        }
        if (b == 102) {
            return 12;
        }
        if (b == 110) {
            return 10;
        }
        if (b == 114) {
            return 13;
        }
        if (b == 116) {
            return 9;
        }
        if (b != 117) {
            return m54752a((char) b);
        }
        byte[] bArr2 = this.f14080aC;
        int i2 = this.f13963e;
        this.f13963e = i2 + 1;
        byte b2 = bArr2[i2];
        int a = C4814a.m54129a(b2);
        if (a >= 0) {
            byte[] bArr3 = this.f14080aC;
            int i3 = this.f13963e;
            this.f13963e = i3 + 1;
            b2 = bArr3[i3];
            int a2 = C4814a.m54129a(b2);
            if (a2 >= 0) {
                int i4 = (a << 4) | a2;
                byte[] bArr4 = this.f14080aC;
                int i5 = this.f13963e;
                this.f13963e = i5 + 1;
                byte b3 = bArr4[i5];
                int a3 = C4814a.m54129a(b3);
                if (a3 >= 0) {
                    int i6 = (i4 << 4) | a3;
                    byte[] bArr5 = this.f14080aC;
                    int i7 = this.f13963e;
                    this.f13963e = i7 + 1;
                    b3 = bArr5[i7];
                    int a4 = C4814a.m54129a(b3);
                    if (a4 >= 0) {
                        return (i6 << 4) | a4;
                    }
                }
                b2 = b3;
            }
        }
        m54737c(b2 & 255, "expected a hex-digit for character escape sequence");
        return -1;
    }

    /* renamed from: k */
    private final int m54585k(int i, int i2) throws IOException {
        if ((i2 & 192) != 128) {
            m54555h(i2 & 255, this.f13963e);
        }
        return ((i & 31) << 6) | (i2 & 63);
    }

    /* renamed from: h */
    private final int m54590h(int i, int i2, int i3) throws IOException {
        int i4 = i & 15;
        if ((i2 & 192) != 128) {
            m54555h(i2 & 255, this.f13963e);
        }
        int i5 = (i4 << 6) | (i2 & 63);
        if ((i3 & 192) != 128) {
            m54555h(i3 & 255, this.f13963e);
        }
        return (i5 << 6) | (i3 & 63);
    }

    /* renamed from: b */
    private final int m54607b(int i, int i2, int i3, int i4) throws IOException {
        if ((i2 & 192) != 128) {
            m54555h(i2 & 255, this.f13963e);
        }
        int i5 = ((i & 7) << 6) | (i2 & 63);
        if ((i3 & 192) != 128) {
            m54555h(i3 & 255, this.f13963e);
        }
        int i6 = (i5 << 6) | (i3 & 63);
        if ((i4 & 192) != 128) {
            m54555h(i4 & 255, this.f13963e);
        }
        return ((i6 << 6) | (i4 & 63)) - 65536;
    }
}
