package com.google.android.exoplayer2.text.p174a;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.SubtitleInputBuffer;
import com.google.android.exoplayer2.text.SubtitleOutputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.text.Typography;
import kotlinx.coroutines.scheduling.C6359n;

/* renamed from: com.google.android.exoplayer2.text.a.c */
/* loaded from: classes.dex */
public final class Cea708Decoder extends CeaDecoder {

    /* renamed from: A */
    private static final int f17048A = 130;

    /* renamed from: B */
    private static final int f17049B = 131;

    /* renamed from: C */
    private static final int f17050C = 132;

    /* renamed from: D */
    private static final int f17051D = 133;

    /* renamed from: E */
    private static final int f17052E = 134;

    /* renamed from: F */
    private static final int f17053F = 135;

    /* renamed from: G */
    private static final int f17054G = 136;

    /* renamed from: H */
    private static final int f17055H = 137;

    /* renamed from: I */
    private static final int f17056I = 138;

    /* renamed from: J */
    private static final int f17057J = 139;

    /* renamed from: K */
    private static final int f17058K = 140;

    /* renamed from: L */
    private static final int f17059L = 141;

    /* renamed from: M */
    private static final int f17060M = 142;

    /* renamed from: N */
    private static final int f17061N = 143;

    /* renamed from: O */
    private static final int f17062O = 144;

    /* renamed from: P */
    private static final int f17063P = 145;

    /* renamed from: Q */
    private static final int f17064Q = 146;

    /* renamed from: R */
    private static final int f17065R = 151;

    /* renamed from: S */
    private static final int f17066S = 152;

    /* renamed from: T */
    private static final int f17067T = 153;

    /* renamed from: U */
    private static final int f17068U = 154;

    /* renamed from: V */
    private static final int f17069V = 155;

    /* renamed from: W */
    private static final int f17070W = 156;

    /* renamed from: X */
    private static final int f17071X = 157;

    /* renamed from: Y */
    private static final int f17072Y = 158;

    /* renamed from: Z */
    private static final int f17073Z = 159;

    /* renamed from: a */
    private static final String f17074a = "Cea708Decoder";

    /* renamed from: aA */
    private static final int f17075aA = 127;

    /* renamed from: aa */
    private static final int f17076aa = 127;

    /* renamed from: ab */
    private static final int f17077ab = 32;

    /* renamed from: ac */
    private static final int f17078ac = 33;

    /* renamed from: ad */
    private static final int f17079ad = 37;

    /* renamed from: ae */
    private static final int f17080ae = 42;

    /* renamed from: af */
    private static final int f17081af = 44;

    /* renamed from: ag */
    private static final int f17082ag = 48;

    /* renamed from: ah */
    private static final int f17083ah = 49;

    /* renamed from: ai */
    private static final int f17084ai = 50;

    /* renamed from: aj */
    private static final int f17085aj = 51;

    /* renamed from: ak */
    private static final int f17086ak = 52;

    /* renamed from: al */
    private static final int f17087al = 53;

    /* renamed from: am */
    private static final int f17088am = 57;

    /* renamed from: an */
    private static final int f17089an = 58;

    /* renamed from: ao */
    private static final int f17090ao = 60;

    /* renamed from: ap */
    private static final int f17091ap = 61;

    /* renamed from: aq */
    private static final int f17092aq = 63;

    /* renamed from: ar */
    private static final int f17093ar = 118;

    /* renamed from: as */
    private static final int f17094as = 119;

    /* renamed from: at */
    private static final int f17095at = 120;

    /* renamed from: au */
    private static final int f17096au = 121;

    /* renamed from: av */
    private static final int f17097av = 122;

    /* renamed from: aw */
    private static final int f17098aw = 123;

    /* renamed from: ax */
    private static final int f17099ax = 124;

    /* renamed from: ay */
    private static final int f17100ay = 125;

    /* renamed from: az */
    private static final int f17101az = 126;

    /* renamed from: b */
    private static final int f17102b = 8;

    /* renamed from: c */
    private static final int f17103c = 2;

    /* renamed from: d */
    private static final int f17104d = 3;

    /* renamed from: e */
    private static final int f17105e = 4;

    /* renamed from: f */
    private static final int f17106f = 31;

    /* renamed from: g */
    private static final int f17107g = 127;

    /* renamed from: h */
    private static final int f17108h = 159;

    /* renamed from: i */
    private static final int f17109i = 255;

    /* renamed from: j */
    private static final int f17110j = 31;

    /* renamed from: k */
    private static final int f17111k = 127;

    /* renamed from: l */
    private static final int f17112l = 159;

    /* renamed from: m */
    private static final int f17113m = 255;

    /* renamed from: n */
    private static final int f17114n = 0;

    /* renamed from: o */
    private static final int f17115o = 3;

    /* renamed from: p */
    private static final int f17116p = 8;

    /* renamed from: q */
    private static final int f17117q = 12;

    /* renamed from: r */
    private static final int f17118r = 13;

    /* renamed from: s */
    private static final int f17119s = 14;

    /* renamed from: t */
    private static final int f17120t = 16;

    /* renamed from: u */
    private static final int f17121u = 17;

    /* renamed from: v */
    private static final int f17122v = 23;

    /* renamed from: w */
    private static final int f17123w = 24;

    /* renamed from: x */
    private static final int f17124x = 31;

    /* renamed from: y */
    private static final int f17125y = 128;

    /* renamed from: z */
    private static final int f17126z = 129;

    /* renamed from: aB */
    private final ParsableByteArray f17127aB = new ParsableByteArray();

    /* renamed from: aC */
    private final ParsableBitArray f17128aC = new ParsableBitArray();

    /* renamed from: aD */
    private final int f17129aD;

    /* renamed from: aE */
    private final C2404a[] f17130aE;

    /* renamed from: aF */
    private C2404a f17131aF;

    /* renamed from: aG */
    private List<Cue> f17132aG;

    /* renamed from: aH */
    private List<Cue> f17133aH;

    /* renamed from: aI */
    private C2405b f17134aI;

    /* renamed from: aJ */
    private int f17135aJ;

    @Override // com.google.android.exoplayer2.text.p174a.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: a */
    public String mo21243a() {
        return f17074a;
    }

    @Override // com.google.android.exoplayer2.text.p174a.CeaDecoder, com.google.android.exoplayer2.text.SubtitleDecoder
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo21194a(long j) {
        super.mo21194a(j);
    }

    @Override // com.google.android.exoplayer2.text.p174a.CeaDecoder
    /* renamed from: b */
    public /* bridge */ /* synthetic */ void mo21237b(SubtitleInputBuffer fVar) throws SubtitleDecoderException {
        super.mo21239a(fVar);
    }

    @Override // com.google.android.exoplayer2.text.p174a.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: e */
    public /* bridge */ /* synthetic */ void mo21234e() {
        super.mo21234e();
    }

    @Override // com.google.android.exoplayer2.text.p174a.CeaDecoder
    /* renamed from: h */
    public /* bridge */ /* synthetic */ SubtitleOutputBuffer mo21231h() throws SubtitleDecoderException {
        return super.mo21236c();
    }

    @Override // com.google.android.exoplayer2.text.p174a.CeaDecoder
    /* renamed from: i */
    public /* bridge */ /* synthetic */ SubtitleInputBuffer mo21230i() throws SubtitleDecoderException {
        return super.mo21238b();
    }

    public Cea708Decoder(int i) {
        this.f17129aD = i == -1 ? 1 : i;
        this.f17130aE = new C2404a[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.f17130aE[i2] = new C2404a();
        }
        this.f17131aF = this.f17130aE[0];
        m21261q();
    }

    @Override // com.google.android.exoplayer2.text.p174a.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: d */
    public void mo21235d() {
        super.mo21235d();
        this.f17132aG = null;
        this.f17133aH = null;
        this.f17135aJ = 0;
        this.f17131aF = this.f17130aE[this.f17135aJ];
        m21261q();
        this.f17134aI = null;
    }

    @Override // com.google.android.exoplayer2.text.p174a.CeaDecoder
    /* renamed from: f */
    protected boolean mo21233f() {
        return this.f17132aG != this.f17133aH;
    }

    @Override // com.google.android.exoplayer2.text.p174a.CeaDecoder
    /* renamed from: g */
    protected Subtitle mo21232g() {
        List<Cue> list = this.f17132aG;
        this.f17133aH = list;
        return new CeaSubtitle(list);
    }

    @Override // com.google.android.exoplayer2.text.p174a.CeaDecoder
    /* renamed from: a */
    protected void mo21241a(SubtitleInputBuffer fVar) {
        this.f17127aB.m20195a(fVar.f13669e.array(), fVar.f13669e.limit());
        while (this.f17127aB.m20193b() >= 3) {
            int h = this.f17127aB.m20182h() & 7;
            int i = h & 3;
            boolean z = false;
            boolean z2 = (h & 4) == 4;
            byte h2 = (byte) this.f17127aB.m20182h();
            byte h3 = (byte) this.f17127aB.m20182h();
            if (i == 2 || i == 3) {
                if (z2) {
                    if (i == 3) {
                        m21268j();
                        int i2 = (h2 & 192) >> 6;
                        int i3 = h2 & 63;
                        if (i3 == 0) {
                            i3 = 64;
                        }
                        this.f17134aI = new C2405b(i2, i3);
                        byte[] bArr = this.f17134aI.f17193c;
                        C2405b bVar = this.f17134aI;
                        int i4 = bVar.f17194d;
                        bVar.f17194d = i4 + 1;
                        bArr[i4] = h3;
                    } else {
                        if (i == 2) {
                            z = true;
                        }
                        Assertions.m20402a(z);
                        C2405b bVar2 = this.f17134aI;
                        if (bVar2 == null) {
                            Log.e(f17074a, "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = bVar2.f17193c;
                            C2405b bVar3 = this.f17134aI;
                            int i5 = bVar3.f17194d;
                            bVar3.f17194d = i5 + 1;
                            bArr2[i5] = h2;
                            byte[] bArr3 = this.f17134aI.f17193c;
                            C2405b bVar4 = this.f17134aI;
                            int i6 = bVar4.f17194d;
                            bVar4.f17194d = i6 + 1;
                            bArr3[i6] = h3;
                        }
                    }
                    if (this.f17134aI.f17194d == (this.f17134aI.f17192b * 2) - 1) {
                        m21268j();
                    }
                }
            }
        }
    }

    /* renamed from: j */
    private void m21268j() {
        if (this.f17134aI != null) {
            m21267k();
            this.f17134aI = null;
        }
    }

    /* renamed from: k */
    private void m21267k() {
        if (this.f17134aI.f17194d != (this.f17134aI.f17192b * 2) - 1) {
            Log.w(f17074a, "DtvCcPacket ended prematurely; size is " + ((this.f17134aI.f17192b * 2) - 1) + ", but current index is " + this.f17134aI.f17194d + " (sequence number " + this.f17134aI.f17191a + "); ignoring packet");
            return;
        }
        this.f17128aC.m20218a(this.f17134aI.f17193c, this.f17134aI.f17194d);
        int c = this.f17128aC.m20212c(3);
        int c2 = this.f17128aC.m20212c(5);
        if (c == 7) {
            this.f17128aC.m20215b(2);
            c += this.f17128aC.m20212c(6);
        }
        if (c2 == 0) {
            if (c != 0) {
                Log.w(f17074a, "serviceNumber is non-zero (" + c + ") when blockSize is 0");
            }
        } else if (c == this.f17129aD) {
            boolean z = false;
            while (this.f17128aC.m20223a() > 0) {
                int c3 = this.f17128aC.m20212c(8);
                if (c3 == 16) {
                    int c4 = this.f17128aC.m20212c(8);
                    if (c4 <= 31) {
                        m21275c(c4);
                    } else if (c4 <= 127) {
                        m21271g(c4);
                        z = true;
                    } else if (c4 <= 159) {
                        m21274d(c4);
                    } else if (c4 <= 255) {
                        m21270h(c4);
                        z = true;
                    } else {
                        Log.w(f17074a, "Invalid extended command: " + c4);
                    }
                } else if (c3 <= 31) {
                    m21277a(c3);
                } else if (c3 <= 127) {
                    m21273e(c3);
                    z = true;
                } else if (c3 <= 159) {
                    m21276b(c3);
                    z = true;
                } else if (c3 <= 255) {
                    m21272f(c3);
                    z = true;
                } else {
                    Log.w(f17074a, "Invalid base command: " + c3);
                }
            }
            if (z) {
                this.f17132aG = m21262p();
            }
        }
    }

    /* renamed from: a */
    private void m21277a(int i) {
        if (i == 0) {
            return;
        }
        if (i == 3) {
            this.f17132aG = m21262p();
        } else if (i != 8) {
            switch (i) {
                case 12:
                    m21261q();
                    return;
                case 13:
                    this.f17131aF.m21259a('\n');
                    return;
                case 14:
                    return;
                default:
                    if (i >= 17 && i <= 23) {
                        Log.w(f17074a, "Currently unsupported COMMAND_EXT1 Command: " + i);
                        this.f17128aC.m20215b(8);
                        return;
                    } else if (i < 24 || i > 31) {
                        Log.w(f17074a, "Invalid C0 command: " + i);
                        return;
                    } else {
                        Log.w(f17074a, "Currently unsupported COMMAND_P16 Command: " + i);
                        this.f17128aC.m20215b(16);
                        return;
                    }
            }
        } else {
            this.f17131aF.m21246f();
        }
    }

    /* renamed from: b */
    private void m21276b(int i) {
        C2404a aVar;
        int i2 = 1;
        switch (i) {
            case 128:
            case 129:
            case 130:
            case f17049B /* 131 */:
            case f17050C /* 132 */:
            case f17051D /* 133 */:
            case 134:
            case 135:
                int i3 = i - 128;
                if (this.f17135aJ != i3) {
                    this.f17135aJ = i3;
                    this.f17131aF = this.f17130aE[i3];
                    return;
                }
                return;
            case f17054G /* 136 */:
                while (i2 <= 8) {
                    if (this.f17128aC.m20209e()) {
                        this.f17130aE[8 - i2].m21249c();
                    }
                    i2++;
                }
                return;
            case f17055H /* 137 */:
                for (int i4 = 1; i4 <= 8; i4++) {
                    if (this.f17128aC.m20209e()) {
                        this.f17130aE[8 - i4].m21253a(true);
                    }
                }
                return;
            case 138:
                while (i2 <= 8) {
                    if (this.f17128aC.m20209e()) {
                        this.f17130aE[8 - i2].m21253a(false);
                    }
                    i2++;
                }
                return;
            case f17057J /* 139 */:
                for (int i5 = 1; i5 <= 8; i5++) {
                    if (this.f17128aC.m20209e()) {
                        this.f17130aE[8 - i5].m21253a(!aVar.m21247e());
                    }
                }
                return;
            case f17058K /* 140 */:
                while (i2 <= 8) {
                    if (this.f17128aC.m20209e()) {
                        this.f17130aE[8 - i2].m21251b();
                    }
                    i2++;
                }
                return;
            case f17059L /* 141 */:
                this.f17128aC.m20215b(8);
                return;
            case f17060M /* 142 */:
                return;
            case f17061N /* 143 */:
                m21261q();
                return;
            case 144:
                if (!this.f17131aF.m21248d()) {
                    this.f17128aC.m20215b(16);
                    return;
                } else {
                    m21266l();
                    return;
                }
            case f17063P /* 145 */:
                if (!this.f17131aF.m21248d()) {
                    this.f17128aC.m20215b(24);
                    return;
                } else {
                    m21265m();
                    return;
                }
            case f17064Q /* 146 */:
                if (!this.f17131aF.m21248d()) {
                    this.f17128aC.m20215b(16);
                    return;
                } else {
                    m21264n();
                    return;
                }
            default:
                switch (i) {
                    case f17065R /* 151 */:
                        if (!this.f17131aF.m21248d()) {
                            this.f17128aC.m20215b(32);
                            return;
                        } else {
                            m21263o();
                            return;
                        }
                    case f17066S /* 152 */:
                    case f17067T /* 153 */:
                    case f17068U /* 154 */:
                    case f17069V /* 155 */:
                    case f17070W /* 156 */:
                    case f17071X /* 157 */:
                    case f17072Y /* 158 */:
                    case 159:
                        int i6 = i - 152;
                        m21269i(i6);
                        if (this.f17135aJ != i6) {
                            this.f17135aJ = i6;
                            this.f17131aF = this.f17130aE[i6];
                            return;
                        }
                        return;
                    default:
                        Log.w(f17074a, "Invalid C1 command: " + i);
                        return;
                }
        }
    }

    /* renamed from: c */
    private void m21275c(int i) {
        if (i > 7) {
            if (i <= 15) {
                this.f17128aC.m20215b(8);
            } else if (i <= 23) {
                this.f17128aC.m20215b(16);
            } else if (i <= 31) {
                this.f17128aC.m20215b(24);
            }
        }
    }

    /* renamed from: d */
    private void m21274d(int i) {
        if (i <= 135) {
            this.f17128aC.m20215b(32);
        } else if (i <= f17061N) {
            this.f17128aC.m20215b(40);
        } else if (i <= 159) {
            this.f17128aC.m20215b(2);
            this.f17128aC.m20215b(this.f17128aC.m20212c(6) * 8);
        }
    }

    /* renamed from: e */
    private void m21273e(int i) {
        if (i == 127) {
            this.f17131aF.m21259a((char) 9835);
        } else {
            this.f17131aF.m21259a((char) (i & 255));
        }
    }

    /* renamed from: f */
    private void m21272f(int i) {
        this.f17131aF.m21259a((char) (i & 255));
    }

    /* renamed from: g */
    private void m21271g(int i) {
        if (i == 37) {
            this.f17131aF.m21259a(Typography.ellipsis);
        } else if (i == 42) {
            this.f17131aF.m21259a((char) 352);
        } else if (i == 44) {
            this.f17131aF.m21259a((char) 338);
        } else if (i != 63) {
            switch (i) {
                case 32:
                    this.f17131aF.m21259a(' ');
                    return;
                case 33:
                    this.f17131aF.m21259a(Typography.nbsp);
                    return;
                default:
                    switch (i) {
                        case 48:
                            this.f17131aF.m21259a((char) 9608);
                            return;
                        case 49:
                            this.f17131aF.m21259a(Typography.leftSingleQuote);
                            return;
                        case 50:
                            this.f17131aF.m21259a(Typography.rightSingleQuote);
                            return;
                        case 51:
                            this.f17131aF.m21259a(Typography.leftDoubleQuote);
                            return;
                        case 52:
                            this.f17131aF.m21259a(Typography.rightDoubleQuote);
                            return;
                        case 53:
                            this.f17131aF.m21259a(Typography.bullet);
                            return;
                        default:
                            switch (i) {
                                case 57:
                                    this.f17131aF.m21259a(Typography.f31866tm);
                                    return;
                                case 58:
                                    this.f17131aF.m21259a((char) 353);
                                    return;
                                default:
                                    switch (i) {
                                        case 60:
                                            this.f17131aF.m21259a((char) 339);
                                            return;
                                        case 61:
                                            this.f17131aF.m21259a((char) 8480);
                                            return;
                                        default:
                                            switch (i) {
                                                case 118:
                                                    this.f17131aF.m21259a((char) 8539);
                                                    return;
                                                case 119:
                                                    this.f17131aF.m21259a((char) 8540);
                                                    return;
                                                case 120:
                                                    this.f17131aF.m21259a((char) 8541);
                                                    return;
                                                case 121:
                                                    this.f17131aF.m21259a((char) 8542);
                                                    return;
                                                case 122:
                                                    this.f17131aF.m21259a((char) 9474);
                                                    return;
                                                case 123:
                                                    this.f17131aF.m21259a((char) 9488);
                                                    return;
                                                case 124:
                                                    this.f17131aF.m21259a((char) 9492);
                                                    return;
                                                case f17100ay /* 125 */:
                                                    this.f17131aF.m21259a((char) 9472);
                                                    return;
                                                case f17101az /* 126 */:
                                                    this.f17131aF.m21259a((char) 9496);
                                                    return;
                                                case C6359n.f32699c /* 127 */:
                                                    this.f17131aF.m21259a((char) 9484);
                                                    return;
                                                default:
                                                    Log.w(f17074a, "Invalid G2 character: " + i);
                                                    return;
                                            }
                                    }
                            }
                    }
            }
        } else {
            this.f17131aF.m21259a((char) 376);
        }
    }

    /* renamed from: h */
    private void m21270h(int i) {
        if (i == 160) {
            this.f17131aF.m21259a((char) 13252);
            return;
        }
        Log.w(f17074a, "Invalid G3 character: " + i);
        this.f17131aF.m21259a('_');
    }

    /* renamed from: l */
    private void m21266l() {
        this.f17131aF.m21255a(this.f17128aC.m20212c(4), this.f17128aC.m20212c(2), this.f17128aC.m20212c(2), this.f17128aC.m20209e(), this.f17128aC.m20209e(), this.f17128aC.m20212c(3), this.f17128aC.m20212c(3));
    }

    /* renamed from: m */
    private void m21265m() {
        int a = C2404a.m21256a(this.f17128aC.m20212c(2), this.f17128aC.m20212c(2), this.f17128aC.m20212c(2), this.f17128aC.m20212c(2));
        int a2 = C2404a.m21256a(this.f17128aC.m20212c(2), this.f17128aC.m20212c(2), this.f17128aC.m20212c(2), this.f17128aC.m20212c(2));
        this.f17128aC.m20215b(2);
        this.f17131aF.m21257a(a, a2, C2404a.m21250b(this.f17128aC.m20212c(2), this.f17128aC.m20212c(2), this.f17128aC.m20212c(2)));
    }

    /* renamed from: n */
    private void m21264n() {
        this.f17128aC.m20215b(4);
        int c = this.f17128aC.m20212c(4);
        this.f17128aC.m20215b(2);
        this.f17131aF.m21258a(c, this.f17128aC.m20212c(6));
    }

    /* renamed from: o */
    private void m21263o() {
        int a = C2404a.m21256a(this.f17128aC.m20212c(2), this.f17128aC.m20212c(2), this.f17128aC.m20212c(2), this.f17128aC.m20212c(2));
        int c = this.f17128aC.m20212c(2);
        int b = C2404a.m21250b(this.f17128aC.m20212c(2), this.f17128aC.m20212c(2), this.f17128aC.m20212c(2));
        int i = this.f17128aC.m20209e() ? c | 4 : c;
        boolean e = this.f17128aC.m20209e();
        int c2 = this.f17128aC.m20212c(2);
        int c3 = this.f17128aC.m20212c(2);
        int c4 = this.f17128aC.m20212c(2);
        this.f17128aC.m20215b(8);
        this.f17131aF.m21254a(a, b, e, i, c2, c3, c4);
    }

    /* renamed from: i */
    private void m21269i(int i) {
        C2404a aVar = this.f17130aE[i];
        this.f17128aC.m20215b(2);
        boolean e = this.f17128aC.m20209e();
        boolean e2 = this.f17128aC.m20209e();
        boolean e3 = this.f17128aC.m20209e();
        int c = this.f17128aC.m20212c(3);
        boolean e4 = this.f17128aC.m20209e();
        int c2 = this.f17128aC.m20212c(7);
        int c3 = this.f17128aC.m20212c(8);
        int c4 = this.f17128aC.m20212c(4);
        int c5 = this.f17128aC.m20212c(4);
        this.f17128aC.m20215b(2);
        int c6 = this.f17128aC.m20212c(6);
        this.f17128aC.m20215b(2);
        aVar.m21252a(e, e2, e3, c, e4, c2, c3, c5, c6, c4, this.f17128aC.m20212c(3), this.f17128aC.m20212c(3));
    }

    /* renamed from: p */
    private List<Cue> m21262p() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            if (!this.f17130aE[i].m21260a() && this.f17130aE[i].m21247e()) {
                arrayList.add(this.f17130aE[i].m21244h());
            }
        }
        Collections.sort(arrayList);
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: q */
    private void m21261q() {
        for (int i = 0; i < 8; i++) {
            this.f17130aE[i].m21251b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Cea708Decoder.java */
    /* renamed from: com.google.android.exoplayer2.text.a.c$b */
    /* loaded from: classes.dex */
    public static final class C2405b {

        /* renamed from: a */
        public final int f17191a;

        /* renamed from: b */
        public final int f17192b;

        /* renamed from: c */
        public final byte[] f17193c;

        /* renamed from: d */
        int f17194d = 0;

        public C2405b(int i, int i2) {
            this.f17191a = i;
            this.f17192b = i2;
            this.f17193c = new byte[(i2 * 2) - 1];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Cea708Decoder.java */
    /* renamed from: com.google.android.exoplayer2.text.a.c$a */
    /* loaded from: classes.dex */
    public static final class C2404a {

        /* renamed from: D */
        private static final int[] f17139D;

        /* renamed from: G */
        private static final int[] f17142G;

        /* renamed from: d */
        private static final int f17146d = 99;

        /* renamed from: e */
        private static final int f17147e = 74;

        /* renamed from: f */
        private static final int f17148f = 209;

        /* renamed from: g */
        private static final int f17149g = 4;

        /* renamed from: h */
        private static final int f17150h = 15;

        /* renamed from: i */
        private static final int f17151i = 0;

        /* renamed from: j */
        private static final int f17152j = 1;

        /* renamed from: k */
        private static final int f17153k = 2;

        /* renamed from: l */
        private static final int f17154l = 3;

        /* renamed from: m */
        private static final int f17155m = 0;

        /* renamed from: n */
        private static final int f17156n = 1;

        /* renamed from: o */
        private static final int f17157o = 2;

        /* renamed from: p */
        private static final int f17158p = 3;

        /* renamed from: q */
        private static final int f17159q = 0;

        /* renamed from: r */
        private static final int f17160r = 3;

        /* renamed from: s */
        private static final int f17161s = 1;

        /* renamed from: t */
        private static final int f17162t = 0;

        /* renamed from: u */
        private static final int f17163u = 1;

        /* renamed from: v */
        private static final int f17164v = 2;

        /* renamed from: w */
        private static final int f17165w = 3;

        /* renamed from: x */
        private static final int f17166x = 4;

        /* renamed from: y */
        private static final int f17167y = 1;

        /* renamed from: H */
        private final List<SpannableString> f17169H = new ArrayList();

        /* renamed from: I */
        private final SpannableStringBuilder f17170I = new SpannableStringBuilder();

        /* renamed from: J */
        private boolean f17171J;

        /* renamed from: K */
        private boolean f17172K;

        /* renamed from: L */
        private int f17173L;

        /* renamed from: M */
        private boolean f17174M;

        /* renamed from: N */
        private int f17175N;

        /* renamed from: O */
        private int f17176O;

        /* renamed from: P */
        private int f17177P;

        /* renamed from: Q */
        private int f17178Q;

        /* renamed from: R */
        private boolean f17179R;

        /* renamed from: S */
        private int f17180S;

        /* renamed from: T */
        private int f17181T;

        /* renamed from: U */
        private int f17182U;

        /* renamed from: V */
        private int f17183V;

        /* renamed from: W */
        private int f17184W;

        /* renamed from: X */
        private int f17185X;

        /* renamed from: Y */
        private int f17186Y;

        /* renamed from: Z */
        private int f17187Z;

        /* renamed from: aa */
        private int f17188aa;

        /* renamed from: ab */
        private int f17189ab;

        /* renamed from: ac */
        private int f17190ac;

        /* renamed from: a */
        public static final int f17143a = m21256a(2, 2, 2, 0);

        /* renamed from: b */
        public static final int f17144b = m21256a(0, 0, 0, 0);

        /* renamed from: c */
        public static final int f17145c = m21256a(0, 0, 0, 3);

        /* renamed from: z */
        private static final int[] f17168z = {0, 0, 0, 0, 0, 2, 0};

        /* renamed from: A */
        private static final int[] f17136A = {0, 0, 0, 0, 0, 0, 2};

        /* renamed from: B */
        private static final int[] f17137B = {3, 3, 3, 3, 3, 3, 1};

        /* renamed from: C */
        private static final boolean[] f17138C = {false, false, false, true, true, true, false};

        /* renamed from: E */
        private static final int[] f17140E = {0, 1, 2, 3, 4, 3, 4};

        /* renamed from: F */
        private static final int[] f17141F = {0, 0, 0, 0, 0, 3, 3};

        static {
            int i = f17144b;
            int i2 = f17145c;
            f17139D = new int[]{i, i2, i, i, i2, i, i};
            f17142G = new int[]{i, i, i, i, i, i2, i2};
        }

        public C2404a() {
            m21251b();
        }

        /* renamed from: a */
        public boolean m21260a() {
            return !m21248d() || (this.f17169H.isEmpty() && this.f17170I.length() == 0);
        }

        /* renamed from: b */
        public void m21251b() {
            m21249c();
            this.f17171J = false;
            this.f17172K = false;
            this.f17173L = 4;
            this.f17174M = false;
            this.f17175N = 0;
            this.f17176O = 0;
            this.f17177P = 0;
            this.f17178Q = 15;
            this.f17179R = true;
            this.f17180S = 0;
            this.f17181T = 0;
            this.f17182U = 0;
            int i = f17144b;
            this.f17183V = i;
            this.f17187Z = f17143a;
            this.f17189ab = i;
        }

        /* renamed from: c */
        public void m21249c() {
            this.f17169H.clear();
            this.f17170I.clear();
            this.f17184W = -1;
            this.f17185X = -1;
            this.f17186Y = -1;
            this.f17188aa = -1;
            this.f17190ac = 0;
        }

        /* renamed from: d */
        public boolean m21248d() {
            return this.f17171J;
        }

        /* renamed from: a */
        public void m21253a(boolean z) {
            this.f17172K = z;
        }

        /* renamed from: e */
        public boolean m21247e() {
            return this.f17172K;
        }

        /* renamed from: a */
        public void m21252a(boolean z, boolean z2, boolean z3, int i, boolean z4, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.f17171J = true;
            this.f17172K = z;
            this.f17179R = z2;
            this.f17173L = i;
            this.f17174M = z4;
            this.f17175N = i2;
            this.f17176O = i3;
            this.f17177P = i6;
            int i9 = i4 + 1;
            if (this.f17178Q != i9) {
                this.f17178Q = i9;
                while (true) {
                    if ((!z2 || this.f17169H.size() < this.f17178Q) && this.f17169H.size() < 15) {
                        break;
                    }
                    this.f17169H.remove(0);
                }
            }
            if (!(i7 == 0 || this.f17181T == i7)) {
                this.f17181T = i7;
                int i10 = i7 - 1;
                m21254a(f17139D[i10], f17145c, f17138C[i10], 0, f17136A[i10], f17137B[i10], f17168z[i10]);
            }
            if (i8 != 0 && this.f17182U != i8) {
                this.f17182U = i8;
                int i11 = i8 - 1;
                m21255a(0, 1, 1, false, false, f17141F[i11], f17140E[i11]);
                m21257a(f17143a, f17142G[i11], f17144b);
            }
        }

        /* renamed from: a */
        public void m21254a(int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
            this.f17183V = i;
            this.f17180S = i6;
        }

        /* renamed from: a */
        public void m21255a(int i, int i2, int i3, boolean z, boolean z2, int i4, int i5) {
            if (this.f17184W != -1) {
                if (!z) {
                    this.f17170I.setSpan(new StyleSpan(2), this.f17184W, this.f17170I.length(), 33);
                    this.f17184W = -1;
                }
            } else if (z) {
                this.f17184W = this.f17170I.length();
            }
            if (this.f17185X != -1) {
                if (!z2) {
                    this.f17170I.setSpan(new UnderlineSpan(), this.f17185X, this.f17170I.length(), 33);
                    this.f17185X = -1;
                }
            } else if (z2) {
                this.f17185X = this.f17170I.length();
            }
        }

        /* renamed from: a */
        public void m21257a(int i, int i2, int i3) {
            int i4;
            int i5;
            if (!(this.f17186Y == -1 || (i5 = this.f17187Z) == i)) {
                this.f17170I.setSpan(new ForegroundColorSpan(i5), this.f17186Y, this.f17170I.length(), 33);
            }
            if (i != f17143a) {
                this.f17186Y = this.f17170I.length();
                this.f17187Z = i;
            }
            if (!(this.f17188aa == -1 || (i4 = this.f17189ab) == i2)) {
                this.f17170I.setSpan(new BackgroundColorSpan(i4), this.f17188aa, this.f17170I.length(), 33);
            }
            if (i2 != f17144b) {
                this.f17188aa = this.f17170I.length();
                this.f17189ab = i2;
            }
        }

        /* renamed from: a */
        public void m21258a(int i, int i2) {
            if (this.f17190ac != i) {
                m21259a('\n');
            }
            this.f17190ac = i;
        }

        /* renamed from: f */
        public void m21246f() {
            int length = this.f17170I.length();
            if (length > 0) {
                this.f17170I.delete(length - 1, length);
            }
        }

        /* renamed from: a */
        public void m21259a(char c) {
            if (c == '\n') {
                this.f17169H.add(m21245g());
                this.f17170I.clear();
                if (this.f17184W != -1) {
                    this.f17184W = 0;
                }
                if (this.f17185X != -1) {
                    this.f17185X = 0;
                }
                if (this.f17186Y != -1) {
                    this.f17186Y = 0;
                }
                if (this.f17188aa != -1) {
                    this.f17188aa = 0;
                }
                while (true) {
                    if ((this.f17179R && this.f17169H.size() >= this.f17178Q) || this.f17169H.size() >= 15) {
                        this.f17169H.remove(0);
                    } else {
                        return;
                    }
                }
            } else {
                this.f17170I.append(c);
            }
        }

        /* renamed from: g */
        public SpannableString m21245g() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f17170I);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f17184W != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f17184W, length, 33);
                }
                if (this.f17185X != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f17185X, length, 33);
                }
                if (this.f17186Y != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f17187Z), this.f17186Y, length, 33);
                }
                if (this.f17188aa != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f17189ab), this.f17188aa, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* renamed from: h */
        public Cea708Cue m21244h() {
            Layout.Alignment alignment;
            float f;
            float f2;
            int i;
            int i2;
            if (m21260a()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            boolean z = false;
            for (int i3 = 0; i3 < this.f17169H.size(); i3++) {
                spannableStringBuilder.append((CharSequence) this.f17169H.get(i3));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m21245g());
            switch (this.f17180S) {
                case 0:
                case 3:
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                    break;
                case 1:
                    alignment = Layout.Alignment.ALIGN_OPPOSITE;
                    break;
                case 2:
                    alignment = Layout.Alignment.ALIGN_CENTER;
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected justification value: " + this.f17180S);
            }
            if (this.f17174M) {
                f2 = this.f17176O / 99.0f;
                f = this.f17175N / 99.0f;
            } else {
                f2 = this.f17176O / 209.0f;
                f = this.f17175N / 74.0f;
            }
            float f3 = (f2 * 0.9f) + 0.05f;
            float f4 = (f * 0.9f) + 0.05f;
            int i4 = this.f17177P;
            if (i4 % 3 == 0) {
                i = 0;
            } else {
                i = i4 % 3 == 1 ? 1 : 2;
            }
            int i5 = this.f17177P;
            if (i5 / 3 == 0) {
                i2 = 0;
            } else {
                i2 = i5 / 3 == 1 ? 1 : 2;
            }
            if (this.f17183V != f17144b) {
                z = true;
            }
            return new Cea708Cue(spannableStringBuilder, alignment, f4, 0, i, f3, i2, Float.MIN_VALUE, z, this.f17183V, this.f17173L);
        }

        /* renamed from: b */
        public static int m21250b(int i, int i2, int i3) {
            return m21256a(i, i2, i3, 0);
        }

        /* renamed from: a */
        public static int m21256a(int i, int i2, int i3, int i4) {
            int i5;
            Assertions.m20407a(i, 0, 4);
            Assertions.m20407a(i2, 0, 4);
            Assertions.m20407a(i3, 0, 4);
            Assertions.m20407a(i4, 0, 4);
            int i6 = 255;
            switch (i4) {
                case 0:
                case 1:
                    i5 = 255;
                    break;
                case 2:
                    i5 = C6359n.f32699c;
                    break;
                case 3:
                    i5 = 0;
                    break;
                default:
                    i5 = 255;
                    break;
            }
            int i7 = i > 1 ? 255 : 0;
            int i8 = i2 > 1 ? 255 : 0;
            if (i3 <= 1) {
                i6 = 0;
            }
            return Color.argb(i5, i7, i8, i6);
        }
    }
}
