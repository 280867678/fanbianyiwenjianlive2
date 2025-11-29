package com.google.android.exoplayer2.text.p209a;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import com.google.android.exoplayer2.text.AbstractC6632e;
import com.google.android.exoplayer2.text.AbstractC6666i;
import com.google.android.exoplayer2.text.C6610b;
import com.google.android.exoplayer2.text.C6650h;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6835q;
import com.google.android.exoplayer2.util.C6836r;
import com.tencent.tinker.android.p396dx.instruction.Opcodes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.text.C19749ac;

/* renamed from: com.google.android.exoplayer2.text.a.c */
/* loaded from: classes4.dex */
public final class C6601c extends AbstractC6604d {

    /* renamed from: A */
    private static final int f21166A = 130;

    /* renamed from: B */
    private static final int f21167B = 131;

    /* renamed from: C */
    private static final int f21168C = 132;

    /* renamed from: D */
    private static final int f21169D = 133;

    /* renamed from: E */
    private static final int f21170E = 134;

    /* renamed from: F */
    private static final int f21171F = 135;

    /* renamed from: G */
    private static final int f21172G = 136;

    /* renamed from: H */
    private static final int f21173H = 137;

    /* renamed from: I */
    private static final int f21174I = 138;

    /* renamed from: J */
    private static final int f21175J = 139;

    /* renamed from: K */
    private static final int f21176K = 140;

    /* renamed from: L */
    private static final int f21177L = 141;

    /* renamed from: M */
    private static final int f21178M = 142;

    /* renamed from: N */
    private static final int f21179N = 143;

    /* renamed from: O */
    private static final int f21180O = 144;

    /* renamed from: P */
    private static final int f21181P = 145;

    /* renamed from: Q */
    private static final int f21182Q = 146;

    /* renamed from: R */
    private static final int f21183R = 151;

    /* renamed from: S */
    private static final int f21184S = 152;

    /* renamed from: T */
    private static final int f21185T = 153;

    /* renamed from: U */
    private static final int f21186U = 154;

    /* renamed from: V */
    private static final int f21187V = 155;

    /* renamed from: W */
    private static final int f21188W = 156;

    /* renamed from: X */
    private static final int f21189X = 157;

    /* renamed from: Y */
    private static final int f21190Y = 158;

    /* renamed from: Z */
    private static final int f21191Z = 159;

    /* renamed from: a */
    private static final String f21192a = "Cea708Decoder";

    /* renamed from: aA */
    private static final int f21193aA = 127;

    /* renamed from: aa */
    private static final int f21194aa = 127;

    /* renamed from: ab */
    private static final int f21195ab = 32;

    /* renamed from: ac */
    private static final int f21196ac = 33;

    /* renamed from: ad */
    private static final int f21197ad = 37;

    /* renamed from: ae */
    private static final int f21198ae = 42;

    /* renamed from: af */
    private static final int f21199af = 44;

    /* renamed from: ag */
    private static final int f21200ag = 48;

    /* renamed from: ah */
    private static final int f21201ah = 49;

    /* renamed from: ai */
    private static final int f21202ai = 50;

    /* renamed from: aj */
    private static final int f21203aj = 51;

    /* renamed from: ak */
    private static final int f21204ak = 52;

    /* renamed from: al */
    private static final int f21205al = 53;

    /* renamed from: am */
    private static final int f21206am = 57;

    /* renamed from: an */
    private static final int f21207an = 58;

    /* renamed from: ao */
    private static final int f21208ao = 60;

    /* renamed from: ap */
    private static final int f21209ap = 61;

    /* renamed from: aq */
    private static final int f21210aq = 63;

    /* renamed from: ar */
    private static final int f21211ar = 118;

    /* renamed from: as */
    private static final int f21212as = 119;

    /* renamed from: at */
    private static final int f21213at = 120;

    /* renamed from: au */
    private static final int f21214au = 121;

    /* renamed from: av */
    private static final int f21215av = 122;

    /* renamed from: aw */
    private static final int f21216aw = 123;

    /* renamed from: ax */
    private static final int f21217ax = 124;

    /* renamed from: ay */
    private static final int f21218ay = 125;

    /* renamed from: az */
    private static final int f21219az = 126;

    /* renamed from: b */
    private static final int f21220b = 8;

    /* renamed from: c */
    private static final int f21221c = 2;

    /* renamed from: d */
    private static final int f21222d = 3;

    /* renamed from: e */
    private static final int f21223e = 4;

    /* renamed from: f */
    private static final int f21224f = 31;

    /* renamed from: g */
    private static final int f21225g = 127;

    /* renamed from: h */
    private static final int f21226h = 159;

    /* renamed from: i */
    private static final int f21227i = 255;

    /* renamed from: j */
    private static final int f21228j = 31;

    /* renamed from: k */
    private static final int f21229k = 127;

    /* renamed from: l */
    private static final int f21230l = 159;

    /* renamed from: m */
    private static final int f21231m = 255;

    /* renamed from: n */
    private static final int f21232n = 0;

    /* renamed from: o */
    private static final int f21233o = 3;

    /* renamed from: p */
    private static final int f21234p = 8;

    /* renamed from: q */
    private static final int f21235q = 12;

    /* renamed from: r */
    private static final int f21236r = 13;

    /* renamed from: s */
    private static final int f21237s = 14;

    /* renamed from: t */
    private static final int f21238t = 16;

    /* renamed from: u */
    private static final int f21239u = 17;

    /* renamed from: v */
    private static final int f21240v = 23;

    /* renamed from: w */
    private static final int f21241w = 24;

    /* renamed from: x */
    private static final int f21242x = 31;

    /* renamed from: y */
    private static final int f21243y = 128;

    /* renamed from: z */
    private static final int f21244z = 129;

    /* renamed from: aB */
    private final C6836r f21245aB = new C6836r();

    /* renamed from: aC */
    private final C6835q f21246aC = new C6835q();

    /* renamed from: aD */
    private final int f21247aD;

    /* renamed from: aE */
    private final C6602a[] f21248aE;

    /* renamed from: aF */
    private C6602a f21249aF;

    /* renamed from: aG */
    private List<C6610b> f21250aG;

    /* renamed from: aH */
    private List<C6610b> f21251aH;

    /* renamed from: aI */
    private C6603b f21252aI;

    /* renamed from: aJ */
    private int f21253aJ;

    @Override // com.google.android.exoplayer2.text.p209a.AbstractC6604d, com.google.android.exoplayer2.p194c.AbstractC6031c
    /* renamed from: a */
    public String mo48638a() {
        return f21192a;
    }

    @Override // com.google.android.exoplayer2.text.p209a.AbstractC6604d, com.google.android.exoplayer2.text.AbstractC6635f
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo48609a(long j) {
        super.mo48609a(j);
    }

    @Override // com.google.android.exoplayer2.text.p209a.AbstractC6604d
    /* renamed from: b */
    public /* bridge */ /* synthetic */ void mo48671b(C6650h hVar) throws SubtitleDecoderException {
        super.mo48673a(hVar);
    }

    @Override // com.google.android.exoplayer2.text.p209a.AbstractC6604d, com.google.android.exoplayer2.p194c.AbstractC6031c
    /* renamed from: e */
    public /* bridge */ /* synthetic */ void mo48668e() {
        super.mo48668e();
    }

    @Override // com.google.android.exoplayer2.text.p209a.AbstractC6604d
    /* renamed from: h */
    public /* bridge */ /* synthetic */ AbstractC6666i mo48665h() throws SubtitleDecoderException {
        return super.mo48670c();
    }

    @Override // com.google.android.exoplayer2.text.p209a.AbstractC6604d
    /* renamed from: i */
    public /* bridge */ /* synthetic */ C6650h mo48664i() throws SubtitleDecoderException {
        return super.mo48672b();
    }

    public C6601c(int i) {
        this.f21247aD = i == -1 ? 1 : i;
        this.f21248aE = new C6602a[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.f21248aE[i2] = new C6602a();
        }
        this.f21249aF = this.f21248aE[0];
        m48694q();
    }

    @Override // com.google.android.exoplayer2.text.p209a.AbstractC6604d, com.google.android.exoplayer2.p194c.AbstractC6031c
    /* renamed from: d */
    public void mo48669d() {
        super.mo48669d();
        this.f21250aG = null;
        this.f21251aH = null;
        this.f21253aJ = 0;
        this.f21249aF = this.f21248aE[this.f21253aJ];
        m48694q();
        this.f21252aI = null;
    }

    @Override // com.google.android.exoplayer2.text.p209a.AbstractC6604d
    /* renamed from: f */
    protected boolean mo48667f() {
        return this.f21250aG != this.f21251aH;
    }

    @Override // com.google.android.exoplayer2.text.p209a.AbstractC6604d
    /* renamed from: g */
    protected AbstractC6632e mo48666g() {
        List<C6610b> list = this.f21250aG;
        this.f21251aH = list;
        return new C6608e(list);
    }

    @Override // com.google.android.exoplayer2.text.p209a.AbstractC6604d
    /* renamed from: a */
    protected void mo48675a(C6650h hVar) {
        this.f21245aB.m47601a(hVar.f17825e.array(), hVar.f17825e.limit());
        while (this.f21245aB.m47599b() >= 3) {
            int h = this.f21245aB.m47588h() & 7;
            int i = h & 3;
            boolean z = false;
            boolean z2 = (h & 4) == 4;
            byte h2 = (byte) this.f21245aB.m47588h();
            byte h3 = (byte) this.f21245aB.m47588h();
            if (i == 2 || i == 3) {
                if (z2) {
                    if (i == 3) {
                        m48701j();
                        int i2 = (h2 & 192) >> 6;
                        int i3 = h2 & 63;
                        if (i3 == 0) {
                            i3 = 64;
                        }
                        this.f21252aI = new C6603b(i2, i3);
                        byte[] bArr = this.f21252aI.f21311c;
                        C6603b bVar = this.f21252aI;
                        int i4 = bVar.f21312d;
                        bVar.f21312d = i4 + 1;
                        bArr[i4] = h3;
                    } else {
                        if (i == 2) {
                            z = true;
                        }
                        C6808a.m47824a(z);
                        C6603b bVar2 = this.f21252aI;
                        if (bVar2 == null) {
                            Log.e(f21192a, "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = bVar2.f21311c;
                            C6603b bVar3 = this.f21252aI;
                            int i5 = bVar3.f21312d;
                            bVar3.f21312d = i5 + 1;
                            bArr2[i5] = h2;
                            byte[] bArr3 = this.f21252aI.f21311c;
                            C6603b bVar4 = this.f21252aI;
                            int i6 = bVar4.f21312d;
                            bVar4.f21312d = i6 + 1;
                            bArr3[i6] = h3;
                        }
                    }
                    if (this.f21252aI.f21312d == (this.f21252aI.f21310b * 2) - 1) {
                        m48701j();
                    }
                }
            }
        }
    }

    /* renamed from: j */
    private void m48701j() {
        if (this.f21252aI != null) {
            m48700k();
            this.f21252aI = null;
        }
    }

    /* renamed from: k */
    private void m48700k() {
        if (this.f21252aI.f21312d != (this.f21252aI.f21310b * 2) - 1) {
            Log.w(f21192a, "DtvCcPacket ended prematurely; size is " + ((this.f21252aI.f21310b * 2) - 1) + ", but current index is " + this.f21252aI.f21312d + " (sequence number " + this.f21252aI.f21309a + "); ignoring packet");
            return;
        }
        this.f21246aC.m47624a(this.f21252aI.f21311c, this.f21252aI.f21312d);
        int c = this.f21246aC.m47618c(3);
        int c2 = this.f21246aC.m47618c(5);
        if (c == 7) {
            this.f21246aC.m47621b(2);
            c += this.f21246aC.m47618c(6);
        }
        if (c2 == 0) {
            if (c != 0) {
                Log.w(f21192a, "serviceNumber is non-zero (" + c + ") when blockSize is 0");
            }
        } else if (c == this.f21247aD) {
            boolean z = false;
            while (this.f21246aC.m47629a() > 0) {
                int c3 = this.f21246aC.m47618c(8);
                if (c3 == 16) {
                    int c4 = this.f21246aC.m47618c(8);
                    if (c4 <= 31) {
                        m48708c(c4);
                    } else {
                        if (c4 <= 127) {
                            m48704g(c4);
                        } else if (c4 <= 159) {
                            m48707d(c4);
                        } else if (c4 <= 255) {
                            m48703h(c4);
                        } else {
                            Log.w(f21192a, "Invalid extended command: " + c4);
                        }
                        z = true;
                    }
                } else if (c3 <= 31) {
                    m48710a(c3);
                } else {
                    if (c3 <= 127) {
                        m48706e(c3);
                    } else if (c3 <= 159) {
                        m48709b(c3);
                    } else if (c3 <= 255) {
                        m48705f(c3);
                    } else {
                        Log.w(f21192a, "Invalid base command: " + c3);
                    }
                    z = true;
                }
            }
            if (z) {
                this.f21250aG = m48695p();
            }
        }
    }

    /* renamed from: a */
    private void m48710a(int i) {
        if (i == 0) {
            return;
        }
        if (i == 3) {
            this.f21250aG = m48695p();
        } else if (i != 8) {
            switch (i) {
                case 12:
                    m48694q();
                    return;
                case 13:
                    this.f21249aF.m48692a('\n');
                    return;
                case 14:
                    return;
                default:
                    if (i >= 17 && i <= 23) {
                        Log.w(f21192a, "Currently unsupported COMMAND_EXT1 Command: " + i);
                        this.f21246aC.m47621b(8);
                        return;
                    } else if (i < 24 || i > 31) {
                        Log.w(f21192a, "Invalid C0 command: " + i);
                        return;
                    } else {
                        Log.w(f21192a, "Currently unsupported COMMAND_P16 Command: " + i);
                        this.f21246aC.m47621b(16);
                        return;
                    }
            }
        } else {
            this.f21249aF.m48679f();
        }
    }

    /* renamed from: b */
    private void m48709b(int i) {
        C6602a aVar;
        int i2 = 1;
        switch (i) {
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
                int i3 = i - 128;
                if (this.f21253aJ != i3) {
                    this.f21253aJ = i3;
                    this.f21249aF = this.f21248aE[i3];
                    return;
                }
                return;
            case 136:
                while (i2 <= 8) {
                    if (this.f21246aC.m47615e()) {
                        this.f21248aE[8 - i2].m48682c();
                    }
                    i2++;
                }
                return;
            case 137:
                for (int i4 = 1; i4 <= 8; i4++) {
                    if (this.f21246aC.m47615e()) {
                        this.f21248aE[8 - i4].m48686a(true);
                    }
                }
                return;
            case 138:
                while (i2 <= 8) {
                    if (this.f21246aC.m47615e()) {
                        this.f21248aE[8 - i2].m48686a(false);
                    }
                    i2++;
                }
                return;
            case 139:
                for (int i5 = 1; i5 <= 8; i5++) {
                    if (this.f21246aC.m47615e()) {
                        this.f21248aE[8 - i5].m48686a(!aVar.m48680e());
                    }
                }
                return;
            case 140:
                while (i2 <= 8) {
                    if (this.f21246aC.m47615e()) {
                        this.f21248aE[8 - i2].m48684b();
                    }
                    i2++;
                }
                return;
            case 141:
                this.f21246aC.m47621b(8);
                return;
            case 142:
                return;
            case 143:
                m48694q();
                return;
            case 144:
                if (!this.f21249aF.m48681d()) {
                    this.f21246aC.m47621b(16);
                    return;
                } else {
                    m48699l();
                    return;
                }
            case 145:
                if (!this.f21249aF.m48681d()) {
                    this.f21246aC.m47621b(24);
                    return;
                } else {
                    m48698m();
                    return;
                }
            case 146:
                if (!this.f21249aF.m48681d()) {
                    this.f21246aC.m47621b(16);
                    return;
                } else {
                    m48697n();
                    return;
                }
            case 147:
            case 148:
            case 149:
            case 150:
            default:
                Log.w(f21192a, "Invalid C1 command: " + i);
                return;
            case 151:
                if (!this.f21249aF.m48681d()) {
                    this.f21246aC.m47621b(32);
                    return;
                } else {
                    m48696o();
                    return;
                }
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case Opcodes.REM_LONG /* 159 */:
                int i6 = i - 152;
                m48702i(i6);
                if (this.f21253aJ != i6) {
                    this.f21253aJ = i6;
                    this.f21249aF = this.f21248aE[i6];
                    return;
                }
                return;
        }
    }

    /* renamed from: c */
    private void m48708c(int i) {
        if (i > 7) {
            if (i <= 15) {
                this.f21246aC.m47621b(8);
            } else if (i <= 23) {
                this.f21246aC.m47621b(16);
            } else if (i <= 31) {
                this.f21246aC.m47621b(24);
            }
        }
    }

    /* renamed from: d */
    private void m48707d(int i) {
        if (i <= 135) {
            this.f21246aC.m47621b(32);
        } else if (i <= 143) {
            this.f21246aC.m47621b(40);
        } else if (i <= 159) {
            this.f21246aC.m47621b(2);
            this.f21246aC.m47621b(this.f21246aC.m47618c(6) * 8);
        }
    }

    /* renamed from: e */
    private void m48706e(int i) {
        if (i == 127) {
            this.f21249aF.m48692a((char) 9835);
        } else {
            this.f21249aF.m48692a((char) (i & 255));
        }
    }

    /* renamed from: f */
    private void m48705f(int i) {
        this.f21249aF.m48692a((char) (i & 255));
    }

    /* renamed from: g */
    private void m48704g(int i) {
        if (i == 32) {
            this.f21249aF.m48692a(' ');
        } else if (i == 33) {
            this.f21249aF.m48692a(C19749ac.f60356f);
        } else if (i == 37) {
            this.f21249aF.m48692a(C19749ac.f60341E);
        } else if (i == 42) {
            this.f21249aF.m48692a((char) 352);
        } else if (i == 44) {
            this.f21249aF.m48692a((char) 338);
        } else if (i == 63) {
            this.f21249aF.m48692a((char) 376);
        } else if (i == 57) {
            this.f21249aF.m48692a(C19749ac.f60345I);
        } else if (i == 58) {
            this.f21249aF.m48692a((char) 353);
        } else if (i == 60) {
            this.f21249aF.m48692a((char) 339);
        } else if (i != 61) {
            switch (i) {
                case 48:
                    this.f21249aF.m48692a((char) 9608);
                    return;
                case 49:
                    this.f21249aF.m48692a(C19749ac.f60372v);
                    return;
                case 50:
                    this.f21249aF.m48692a(C19749ac.f60373w);
                    return;
                case 51:
                    this.f21249aF.m48692a(C19749ac.f60375y);
                    return;
                case 52:
                    this.f21249aF.m48692a(C19749ac.f60376z);
                    return;
                case 53:
                    this.f21249aF.m48692a(C19749ac.f60340D);
                    return;
                default:
                    switch (i) {
                        case 118:
                            this.f21249aF.m48692a((char) 8539);
                            return;
                        case 119:
                            this.f21249aF.m48692a((char) 8540);
                            return;
                        case 120:
                            this.f21249aF.m48692a((char) 8541);
                            return;
                        case 121:
                            this.f21249aF.m48692a((char) 8542);
                            return;
                        case 122:
                            this.f21249aF.m48692a((char) 9474);
                            return;
                        case 123:
                            this.f21249aF.m48692a((char) 9488);
                            return;
                        case 124:
                            this.f21249aF.m48692a((char) 9492);
                            return;
                        case 125:
                            this.f21249aF.m48692a((char) 9472);
                            return;
                        case 126:
                            this.f21249aF.m48692a((char) 9496);
                            return;
                        case 127:
                            this.f21249aF.m48692a((char) 9484);
                            return;
                        default:
                            Log.w(f21192a, "Invalid G2 character: " + i);
                            return;
                    }
            }
        } else {
            this.f21249aF.m48692a((char) 8480);
        }
    }

    /* renamed from: h */
    private void m48703h(int i) {
        if (i == 160) {
            this.f21249aF.m48692a((char) 13252);
            return;
        }
        Log.w(f21192a, "Invalid G3 character: " + i);
        this.f21249aF.m48692a('_');
    }

    /* renamed from: l */
    private void m48699l() {
        this.f21249aF.m48688a(this.f21246aC.m47618c(4), this.f21246aC.m47618c(2), this.f21246aC.m47618c(2), this.f21246aC.m47615e(), this.f21246aC.m47615e(), this.f21246aC.m47618c(3), this.f21246aC.m47618c(3));
    }

    /* renamed from: m */
    private void m48698m() {
        int a = C6602a.m48689a(this.f21246aC.m47618c(2), this.f21246aC.m47618c(2), this.f21246aC.m47618c(2), this.f21246aC.m47618c(2));
        int a2 = C6602a.m48689a(this.f21246aC.m47618c(2), this.f21246aC.m47618c(2), this.f21246aC.m47618c(2), this.f21246aC.m47618c(2));
        this.f21246aC.m47621b(2);
        this.f21249aF.m48690a(a, a2, C6602a.m48683b(this.f21246aC.m47618c(2), this.f21246aC.m47618c(2), this.f21246aC.m47618c(2)));
    }

    /* renamed from: n */
    private void m48697n() {
        this.f21246aC.m47621b(4);
        int c = this.f21246aC.m47618c(4);
        this.f21246aC.m47621b(2);
        this.f21249aF.m48691a(c, this.f21246aC.m47618c(6));
    }

    /* renamed from: o */
    private void m48696o() {
        int a = C6602a.m48689a(this.f21246aC.m47618c(2), this.f21246aC.m47618c(2), this.f21246aC.m47618c(2), this.f21246aC.m47618c(2));
        int c = this.f21246aC.m47618c(2);
        int b = C6602a.m48683b(this.f21246aC.m47618c(2), this.f21246aC.m47618c(2), this.f21246aC.m47618c(2));
        if (this.f21246aC.m47615e()) {
            c |= 4;
        }
        boolean e = this.f21246aC.m47615e();
        int c2 = this.f21246aC.m47618c(2);
        int c3 = this.f21246aC.m47618c(2);
        int c4 = this.f21246aC.m47618c(2);
        this.f21246aC.m47621b(8);
        this.f21249aF.m48687a(a, b, e, c, c2, c3, c4);
    }

    /* renamed from: i */
    private void m48702i(int i) {
        C6602a aVar = this.f21248aE[i];
        this.f21246aC.m47621b(2);
        boolean e = this.f21246aC.m47615e();
        boolean e2 = this.f21246aC.m47615e();
        boolean e3 = this.f21246aC.m47615e();
        int c = this.f21246aC.m47618c(3);
        boolean e4 = this.f21246aC.m47615e();
        int c2 = this.f21246aC.m47618c(7);
        int c3 = this.f21246aC.m47618c(8);
        int c4 = this.f21246aC.m47618c(4);
        int c5 = this.f21246aC.m47618c(4);
        this.f21246aC.m47621b(2);
        int c6 = this.f21246aC.m47618c(6);
        this.f21246aC.m47621b(2);
        aVar.m48685a(e, e2, e3, c, e4, c2, c3, c5, c6, c4, this.f21246aC.m47618c(3), this.f21246aC.m47618c(3));
    }

    /* renamed from: p */
    private List<C6610b> m48695p() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            if (!this.f21248aE[i].m48693a() && this.f21248aE[i].m48680e()) {
                arrayList.add(this.f21248aE[i].m48677h());
            }
        }
        Collections.sort(arrayList);
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: q */
    private void m48694q() {
        for (int i = 0; i < 8; i++) {
            this.f21248aE[i].m48684b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.text.a.c$b */
    /* loaded from: classes4.dex */
    public static final class C6603b {

        /* renamed from: a */
        public final int f21309a;

        /* renamed from: b */
        public final int f21310b;

        /* renamed from: c */
        public final byte[] f21311c;

        /* renamed from: d */
        int f21312d = 0;

        public C6603b(int i, int i2) {
            this.f21309a = i;
            this.f21310b = i2;
            this.f21311c = new byte[(i2 * 2) - 1];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.text.a.c$a */
    /* loaded from: classes4.dex */
    public static final class C6602a {

        /* renamed from: D */
        private static final int[] f21257D;

        /* renamed from: G */
        private static final int[] f21260G;

        /* renamed from: d */
        private static final int f21264d = 99;

        /* renamed from: e */
        private static final int f21265e = 74;

        /* renamed from: f */
        private static final int f21266f = 209;

        /* renamed from: g */
        private static final int f21267g = 4;

        /* renamed from: h */
        private static final int f21268h = 15;

        /* renamed from: i */
        private static final int f21269i = 0;

        /* renamed from: j */
        private static final int f21270j = 1;

        /* renamed from: k */
        private static final int f21271k = 2;

        /* renamed from: l */
        private static final int f21272l = 3;

        /* renamed from: m */
        private static final int f21273m = 0;

        /* renamed from: n */
        private static final int f21274n = 1;

        /* renamed from: o */
        private static final int f21275o = 2;

        /* renamed from: p */
        private static final int f21276p = 3;

        /* renamed from: q */
        private static final int f21277q = 0;

        /* renamed from: r */
        private static final int f21278r = 3;

        /* renamed from: s */
        private static final int f21279s = 1;

        /* renamed from: t */
        private static final int f21280t = 0;

        /* renamed from: u */
        private static final int f21281u = 1;

        /* renamed from: v */
        private static final int f21282v = 2;

        /* renamed from: w */
        private static final int f21283w = 3;

        /* renamed from: x */
        private static final int f21284x = 4;

        /* renamed from: y */
        private static final int f21285y = 1;

        /* renamed from: H */
        private final List<SpannableString> f21287H = new ArrayList();

        /* renamed from: I */
        private final SpannableStringBuilder f21288I = new SpannableStringBuilder();

        /* renamed from: J */
        private boolean f21289J;

        /* renamed from: K */
        private boolean f21290K;

        /* renamed from: L */
        private int f21291L;

        /* renamed from: M */
        private boolean f21292M;

        /* renamed from: N */
        private int f21293N;

        /* renamed from: O */
        private int f21294O;

        /* renamed from: P */
        private int f21295P;

        /* renamed from: Q */
        private int f21296Q;

        /* renamed from: R */
        private boolean f21297R;

        /* renamed from: S */
        private int f21298S;

        /* renamed from: T */
        private int f21299T;

        /* renamed from: U */
        private int f21300U;

        /* renamed from: V */
        private int f21301V;

        /* renamed from: W */
        private int f21302W;

        /* renamed from: X */
        private int f21303X;

        /* renamed from: Y */
        private int f21304Y;

        /* renamed from: Z */
        private int f21305Z;

        /* renamed from: aa */
        private int f21306aa;

        /* renamed from: ab */
        private int f21307ab;

        /* renamed from: ac */
        private int f21308ac;

        /* renamed from: a */
        public static final int f21261a = m48689a(2, 2, 2, 0);

        /* renamed from: b */
        public static final int f21262b = m48689a(0, 0, 0, 0);

        /* renamed from: c */
        public static final int f21263c = m48689a(0, 0, 0, 3);

        /* renamed from: z */
        private static final int[] f21286z = {0, 0, 0, 0, 0, 2, 0};

        /* renamed from: A */
        private static final int[] f21254A = {0, 0, 0, 0, 0, 0, 2};

        /* renamed from: B */
        private static final int[] f21255B = {3, 3, 3, 3, 3, 3, 1};

        /* renamed from: C */
        private static final boolean[] f21256C = {false, false, false, true, true, true, false};

        /* renamed from: E */
        private static final int[] f21258E = {0, 1, 2, 3, 4, 3, 4};

        /* renamed from: F */
        private static final int[] f21259F = {0, 0, 0, 0, 0, 3, 3};

        static {
            int i = f21262b;
            int i2 = f21263c;
            f21257D = new int[]{i, i2, i, i, i2, i, i};
            f21260G = new int[]{i, i, i, i, i, i2, i2};
        }

        public C6602a() {
            m48684b();
        }

        /* renamed from: a */
        public boolean m48693a() {
            return !m48681d() || (this.f21287H.isEmpty() && this.f21288I.length() == 0);
        }

        /* renamed from: b */
        public void m48684b() {
            m48682c();
            this.f21289J = false;
            this.f21290K = false;
            this.f21291L = 4;
            this.f21292M = false;
            this.f21293N = 0;
            this.f21294O = 0;
            this.f21295P = 0;
            this.f21296Q = 15;
            this.f21297R = true;
            this.f21298S = 0;
            this.f21299T = 0;
            this.f21300U = 0;
            int i = f21262b;
            this.f21301V = i;
            this.f21305Z = f21261a;
            this.f21307ab = i;
        }

        /* renamed from: c */
        public void m48682c() {
            this.f21287H.clear();
            this.f21288I.clear();
            this.f21302W = -1;
            this.f21303X = -1;
            this.f21304Y = -1;
            this.f21306aa = -1;
            this.f21308ac = 0;
        }

        /* renamed from: d */
        public boolean m48681d() {
            return this.f21289J;
        }

        /* renamed from: a */
        public void m48686a(boolean z) {
            this.f21290K = z;
        }

        /* renamed from: e */
        public boolean m48680e() {
            return this.f21290K;
        }

        /* renamed from: a */
        public void m48685a(boolean z, boolean z2, boolean z3, int i, boolean z4, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.f21289J = true;
            this.f21290K = z;
            this.f21297R = z2;
            this.f21291L = i;
            this.f21292M = z4;
            this.f21293N = i2;
            this.f21294O = i3;
            this.f21295P = i6;
            int i9 = i4 + 1;
            if (this.f21296Q != i9) {
                this.f21296Q = i9;
                while (true) {
                    if ((!z2 || this.f21287H.size() < this.f21296Q) && this.f21287H.size() < 15) {
                        break;
                    }
                    this.f21287H.remove(0);
                }
            }
            if (!(i7 == 0 || this.f21299T == i7)) {
                this.f21299T = i7;
                int i10 = i7 - 1;
                m48687a(f21257D[i10], f21263c, f21256C[i10], 0, f21254A[i10], f21255B[i10], f21286z[i10]);
            }
            if (i8 != 0 && this.f21300U != i8) {
                this.f21300U = i8;
                int i11 = i8 - 1;
                m48688a(0, 1, 1, false, false, f21259F[i11], f21258E[i11]);
                m48690a(f21261a, f21260G[i11], f21262b);
            }
        }

        /* renamed from: a */
        public void m48687a(int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
            this.f21301V = i;
            this.f21298S = i6;
        }

        /* renamed from: a */
        public void m48688a(int i, int i2, int i3, boolean z, boolean z2, int i4, int i5) {
            if (this.f21302W != -1) {
                if (!z) {
                    this.f21288I.setSpan(new StyleSpan(2), this.f21302W, this.f21288I.length(), 33);
                    this.f21302W = -1;
                }
            } else if (z) {
                this.f21302W = this.f21288I.length();
            }
            if (this.f21303X != -1) {
                if (!z2) {
                    this.f21288I.setSpan(new UnderlineSpan(), this.f21303X, this.f21288I.length(), 33);
                    this.f21303X = -1;
                }
            } else if (z2) {
                this.f21303X = this.f21288I.length();
            }
        }

        /* renamed from: a */
        public void m48690a(int i, int i2, int i3) {
            int i4;
            int i5;
            if (!(this.f21304Y == -1 || (i5 = this.f21305Z) == i)) {
                this.f21288I.setSpan(new ForegroundColorSpan(i5), this.f21304Y, this.f21288I.length(), 33);
            }
            if (i != f21261a) {
                this.f21304Y = this.f21288I.length();
                this.f21305Z = i;
            }
            if (!(this.f21306aa == -1 || (i4 = this.f21307ab) == i2)) {
                this.f21288I.setSpan(new BackgroundColorSpan(i4), this.f21306aa, this.f21288I.length(), 33);
            }
            if (i2 != f21262b) {
                this.f21306aa = this.f21288I.length();
                this.f21307ab = i2;
            }
        }

        /* renamed from: a */
        public void m48691a(int i, int i2) {
            if (this.f21308ac != i) {
                m48692a('\n');
            }
            this.f21308ac = i;
        }

        /* renamed from: f */
        public void m48679f() {
            int length = this.f21288I.length();
            if (length > 0) {
                this.f21288I.delete(length - 1, length);
            }
        }

        /* renamed from: a */
        public void m48692a(char c) {
            if (c == '\n') {
                this.f21287H.add(m48678g());
                this.f21288I.clear();
                if (this.f21302W != -1) {
                    this.f21302W = 0;
                }
                if (this.f21303X != -1) {
                    this.f21303X = 0;
                }
                if (this.f21304Y != -1) {
                    this.f21304Y = 0;
                }
                if (this.f21306aa != -1) {
                    this.f21306aa = 0;
                }
                while (true) {
                    if ((this.f21297R && this.f21287H.size() >= this.f21296Q) || this.f21287H.size() >= 15) {
                        this.f21287H.remove(0);
                    } else {
                        return;
                    }
                }
            } else {
                this.f21288I.append(c);
            }
        }

        /* renamed from: g */
        public SpannableString m48678g() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f21288I);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f21302W != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f21302W, length, 33);
                }
                if (this.f21303X != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f21303X, length, 33);
                }
                if (this.f21304Y != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f21305Z), this.f21304Y, length, 33);
                }
                if (this.f21306aa != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f21307ab), this.f21306aa, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x009f  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00a1  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00ad  */
        /* renamed from: h */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.google.android.exoplayer2.text.p209a.C6600b m48677h() {
            /*
                Method dump skipped, instructions count: 196
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.p209a.C6601c.C6602a.m48677h():com.google.android.exoplayer2.text.a.b");
        }

        /* renamed from: b */
        public static int m48683b(int i, int i2, int i3) {
            return m48689a(i, i2, i3, 0);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static int m48689a(int r4, int r5, int r6, int r7) {
            /*
                r0 = 4
                r1 = 0
                com.google.android.exoplayer2.util.C6808a.m47829a(r4, r1, r0)
                com.google.android.exoplayer2.util.C6808a.m47829a(r5, r1, r0)
                com.google.android.exoplayer2.util.C6808a.m47829a(r6, r1, r0)
                com.google.android.exoplayer2.util.C6808a.m47829a(r7, r1, r0)
                r0 = 1
                r2 = 255(0xff, float:3.57E-43)
                if (r7 == 0) goto L1b
                if (r7 == r0) goto L1b
                r3 = 2
                if (r7 == r3) goto L20
                r3 = 3
                if (r7 == r3) goto L1e
            L1b:
                r7 = 255(0xff, float:3.57E-43)
                goto L22
            L1e:
                r7 = 0
                goto L22
            L20:
                r7 = 127(0x7f, float:1.78E-43)
            L22:
                if (r4 <= r0) goto L27
                r4 = 255(0xff, float:3.57E-43)
                goto L28
            L27:
                r4 = 0
            L28:
                if (r5 <= r0) goto L2d
                r5 = 255(0xff, float:3.57E-43)
                goto L2e
            L2d:
                r5 = 0
            L2e:
                if (r6 <= r0) goto L32
                r1 = 255(0xff, float:3.57E-43)
            L32:
                int r4 = android.graphics.Color.argb(r7, r4, r5, r1)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.p209a.C6601c.C6602a.m48689a(int, int, int, int):int");
        }
    }
}
