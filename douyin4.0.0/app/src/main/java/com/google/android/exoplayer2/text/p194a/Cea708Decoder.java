package com.google.android.exoplayer2.text.p194a;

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
import kotlinx.coroutines.scheduling.C7427n;

/* renamed from: com.google.android.exoplayer2.text.a.c */
/* loaded from: classes.dex */
public final class Cea708Decoder extends CeaDecoder {

    /* renamed from: A */
    private static final int f19074A = 130;

    /* renamed from: B */
    private static final int f19075B = 131;

    /* renamed from: C */
    private static final int f19076C = 132;

    /* renamed from: D */
    private static final int f19077D = 133;

    /* renamed from: E */
    private static final int f19078E = 134;

    /* renamed from: F */
    private static final int f19079F = 135;

    /* renamed from: G */
    private static final int f19080G = 136;

    /* renamed from: H */
    private static final int f19081H = 137;

    /* renamed from: I */
    private static final int f19082I = 138;

    /* renamed from: J */
    private static final int f19083J = 139;

    /* renamed from: K */
    private static final int f19084K = 140;

    /* renamed from: L */
    private static final int f19085L = 141;

    /* renamed from: M */
    private static final int f19086M = 142;

    /* renamed from: N */
    private static final int f19087N = 143;

    /* renamed from: O */
    private static final int f19088O = 144;

    /* renamed from: P */
    private static final int f19089P = 145;

    /* renamed from: Q */
    private static final int f19090Q = 146;

    /* renamed from: R */
    private static final int f19091R = 151;

    /* renamed from: S */
    private static final int f19092S = 152;

    /* renamed from: T */
    private static final int f19093T = 153;

    /* renamed from: U */
    private static final int f19094U = 154;

    /* renamed from: V */
    private static final int f19095V = 155;

    /* renamed from: W */
    private static final int f19096W = 156;

    /* renamed from: X */
    private static final int f19097X = 157;

    /* renamed from: Y */
    private static final int f19098Y = 158;

    /* renamed from: Z */
    private static final int f19099Z = 159;

    /* renamed from: a */
    private static final String f19100a = "Cea708Decoder";

    /* renamed from: aA */
    private static final int f19101aA = 127;

    /* renamed from: aa */
    private static final int f19102aa = 127;

    /* renamed from: ab */
    private static final int f19103ab = 32;

    /* renamed from: ac */
    private static final int f19104ac = 33;

    /* renamed from: ad */
    private static final int f19105ad = 37;

    /* renamed from: ae */
    private static final int f19106ae = 42;

    /* renamed from: af */
    private static final int f19107af = 44;

    /* renamed from: ag */
    private static final int f19108ag = 48;

    /* renamed from: ah */
    private static final int f19109ah = 49;

    /* renamed from: ai */
    private static final int f19110ai = 50;

    /* renamed from: aj */
    private static final int f19111aj = 51;

    /* renamed from: ak */
    private static final int f19112ak = 52;

    /* renamed from: al */
    private static final int f19113al = 53;

    /* renamed from: am */
    private static final int f19114am = 57;

    /* renamed from: an */
    private static final int f19115an = 58;

    /* renamed from: ao */
    private static final int f19116ao = 60;

    /* renamed from: ap */
    private static final int f19117ap = 61;

    /* renamed from: aq */
    private static final int f19118aq = 63;

    /* renamed from: ar */
    private static final int f19119ar = 118;

    /* renamed from: as */
    private static final int f19120as = 119;

    /* renamed from: at */
    private static final int f19121at = 120;

    /* renamed from: au */
    private static final int f19122au = 121;

    /* renamed from: av */
    private static final int f19123av = 122;

    /* renamed from: aw */
    private static final int f19124aw = 123;

    /* renamed from: ax */
    private static final int f19125ax = 124;

    /* renamed from: ay */
    private static final int f19126ay = 125;

    /* renamed from: az */
    private static final int f19127az = 126;

    /* renamed from: b */
    private static final int f19128b = 8;

    /* renamed from: c */
    private static final int f19129c = 2;

    /* renamed from: d */
    private static final int f19130d = 3;

    /* renamed from: e */
    private static final int f19131e = 4;

    /* renamed from: f */
    private static final int f19132f = 31;

    /* renamed from: g */
    private static final int f19133g = 127;

    /* renamed from: h */
    private static final int f19134h = 159;

    /* renamed from: i */
    private static final int f19135i = 255;

    /* renamed from: j */
    private static final int f19136j = 31;

    /* renamed from: k */
    private static final int f19137k = 127;

    /* renamed from: l */
    private static final int f19138l = 159;

    /* renamed from: m */
    private static final int f19139m = 255;

    /* renamed from: n */
    private static final int f19140n = 0;

    /* renamed from: o */
    private static final int f19141o = 3;

    /* renamed from: p */
    private static final int f19142p = 8;

    /* renamed from: q */
    private static final int f19143q = 12;

    /* renamed from: r */
    private static final int f19144r = 13;

    /* renamed from: s */
    private static final int f19145s = 14;

    /* renamed from: t */
    private static final int f19146t = 16;

    /* renamed from: u */
    private static final int f19147u = 17;

    /* renamed from: v */
    private static final int f19148v = 23;

    /* renamed from: w */
    private static final int f19149w = 24;

    /* renamed from: x */
    private static final int f19150x = 31;

    /* renamed from: y */
    private static final int f19151y = 128;

    /* renamed from: z */
    private static final int f19152z = 129;

    /* renamed from: aB */
    private final ParsableByteArray f19153aB = new ParsableByteArray();

    /* renamed from: aC */
    private final ParsableBitArray f19154aC = new ParsableBitArray();

    /* renamed from: aD */
    private final int f19155aD;

    /* renamed from: aE */
    private final C2766a[] f19156aE;

    /* renamed from: aF */
    private C2766a f19157aF;

    /* renamed from: aG */
    private List<Cue> f19158aG;

    /* renamed from: aH */
    private List<Cue> f19159aH;

    /* renamed from: aI */
    private C2767b f19160aI;

    /* renamed from: aJ */
    private int f19161aJ;

    @Override // com.google.android.exoplayer2.text.p194a.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: a */
    public String mo23828a() {
        return f19100a;
    }

    @Override // com.google.android.exoplayer2.text.p194a.CeaDecoder, com.google.android.exoplayer2.text.SubtitleDecoder
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo23779a(long j) {
        super.mo23779a(j);
    }

    @Override // com.google.android.exoplayer2.text.p194a.CeaDecoder
    /* renamed from: b */
    public /* bridge */ /* synthetic */ void mo23822b(SubtitleInputBuffer fVar) throws SubtitleDecoderException {
        super.mo23824a(fVar);
    }

    @Override // com.google.android.exoplayer2.text.p194a.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: e */
    public /* bridge */ /* synthetic */ void mo23819e() {
        super.mo23819e();
    }

    @Override // com.google.android.exoplayer2.text.p194a.CeaDecoder
    /* renamed from: h */
    public /* bridge */ /* synthetic */ SubtitleOutputBuffer mo23816h() throws SubtitleDecoderException {
        return super.mo23821c();
    }

    @Override // com.google.android.exoplayer2.text.p194a.CeaDecoder
    /* renamed from: i */
    public /* bridge */ /* synthetic */ SubtitleInputBuffer mo23815i() throws SubtitleDecoderException {
        return super.mo23823b();
    }

    public Cea708Decoder(int i) {
        this.f19155aD = i == -1 ? 1 : i;
        this.f19156aE = new C2766a[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.f19156aE[i2] = new C2766a();
        }
        this.f19157aF = this.f19156aE[0];
        m23846q();
    }

    @Override // com.google.android.exoplayer2.text.p194a.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: d */
    public void mo23820d() {
        super.mo23820d();
        this.f19158aG = null;
        this.f19159aH = null;
        this.f19161aJ = 0;
        this.f19157aF = this.f19156aE[this.f19161aJ];
        m23846q();
        this.f19160aI = null;
    }

    @Override // com.google.android.exoplayer2.text.p194a.CeaDecoder
    /* renamed from: f */
    protected boolean mo23818f() {
        return this.f19158aG != this.f19159aH;
    }

    @Override // com.google.android.exoplayer2.text.p194a.CeaDecoder
    /* renamed from: g */
    protected Subtitle mo23817g() {
        List<Cue> list = this.f19158aG;
        this.f19159aH = list;
        return new CeaSubtitle(list);
    }

    @Override // com.google.android.exoplayer2.text.p194a.CeaDecoder
    /* renamed from: a */
    protected void mo23826a(SubtitleInputBuffer fVar) {
        this.f19153aB.m22780a(fVar.f15695e.array(), fVar.f15695e.limit());
        while (this.f19153aB.m22778b() >= 3) {
            int h = this.f19153aB.m22767h() & 7;
            int i = h & 3;
            boolean z = false;
            boolean z2 = (h & 4) == 4;
            byte h2 = (byte) this.f19153aB.m22767h();
            byte h3 = (byte) this.f19153aB.m22767h();
            if (i == 2 || i == 3) {
                if (z2) {
                    if (i == 3) {
                        m23853j();
                        int i2 = (h2 & 192) >> 6;
                        int i3 = h2 & 63;
                        if (i3 == 0) {
                            i3 = 64;
                        }
                        this.f19160aI = new C2767b(i2, i3);
                        byte[] bArr = this.f19160aI.f19219c;
                        C2767b bVar = this.f19160aI;
                        int i4 = bVar.f19220d;
                        bVar.f19220d = i4 + 1;
                        bArr[i4] = h3;
                    } else {
                        if (i == 2) {
                            z = true;
                        }
                        Assertions.m22987a(z);
                        C2767b bVar2 = this.f19160aI;
                        if (bVar2 == null) {
                            Log.e(f19100a, "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = bVar2.f19219c;
                            C2767b bVar3 = this.f19160aI;
                            int i5 = bVar3.f19220d;
                            bVar3.f19220d = i5 + 1;
                            bArr2[i5] = h2;
                            byte[] bArr3 = this.f19160aI.f19219c;
                            C2767b bVar4 = this.f19160aI;
                            int i6 = bVar4.f19220d;
                            bVar4.f19220d = i6 + 1;
                            bArr3[i6] = h3;
                        }
                    }
                    if (this.f19160aI.f19220d == (this.f19160aI.f19218b * 2) - 1) {
                        m23853j();
                    }
                }
            }
        }
    }

    /* renamed from: j */
    private void m23853j() {
        if (this.f19160aI != null) {
            m23852k();
            this.f19160aI = null;
        }
    }

    /* renamed from: k */
    private void m23852k() {
        if (this.f19160aI.f19220d != (this.f19160aI.f19218b * 2) - 1) {
            Log.w(f19100a, "DtvCcPacket ended prematurely; size is " + ((this.f19160aI.f19218b * 2) - 1) + ", but current index is " + this.f19160aI.f19220d + " (sequence number " + this.f19160aI.f19217a + "); ignoring packet");
            return;
        }
        this.f19154aC.m22803a(this.f19160aI.f19219c, this.f19160aI.f19220d);
        int c = this.f19154aC.m22797c(3);
        int c2 = this.f19154aC.m22797c(5);
        if (c == 7) {
            this.f19154aC.m22800b(2);
            c += this.f19154aC.m22797c(6);
        }
        if (c2 == 0) {
            if (c != 0) {
                Log.w(f19100a, "serviceNumber is non-zero (" + c + ") when blockSize is 0");
            }
        } else if (c == this.f19155aD) {
            boolean z = false;
            while (this.f19154aC.m22808a() > 0) {
                int c3 = this.f19154aC.m22797c(8);
                if (c3 == 16) {
                    int c4 = this.f19154aC.m22797c(8);
                    if (c4 <= 31) {
                        m23860c(c4);
                    } else if (c4 <= 127) {
                        m23856g(c4);
                        z = true;
                    } else if (c4 <= 159) {
                        m23859d(c4);
                    } else if (c4 <= 255) {
                        m23855h(c4);
                        z = true;
                    } else {
                        Log.w(f19100a, "Invalid extended command: " + c4);
                    }
                } else if (c3 <= 31) {
                    m23862a(c3);
                } else if (c3 <= 127) {
                    m23858e(c3);
                    z = true;
                } else if (c3 <= 159) {
                    m23861b(c3);
                    z = true;
                } else if (c3 <= 255) {
                    m23857f(c3);
                    z = true;
                } else {
                    Log.w(f19100a, "Invalid base command: " + c3);
                }
            }
            if (z) {
                this.f19158aG = m23847p();
            }
        }
    }

    /* renamed from: a */
    private void m23862a(int i) {
        if (i == 0) {
            return;
        }
        if (i == 3) {
            this.f19158aG = m23847p();
        } else if (i != 8) {
            switch (i) {
                case 12:
                    m23846q();
                    return;
                case 13:
                    this.f19157aF.m23844a('\n');
                    return;
                case 14:
                    return;
                default:
                    if (i >= 17 && i <= 23) {
                        Log.w(f19100a, "Currently unsupported COMMAND_EXT1 Command: " + i);
                        this.f19154aC.m22800b(8);
                        return;
                    } else if (i < 24 || i > 31) {
                        Log.w(f19100a, "Invalid C0 command: " + i);
                        return;
                    } else {
                        Log.w(f19100a, "Currently unsupported COMMAND_P16 Command: " + i);
                        this.f19154aC.m22800b(16);
                        return;
                    }
            }
        } else {
            this.f19157aF.m23831f();
        }
    }

    /* renamed from: b */
    private void m23861b(int i) {
        C2766a aVar;
        int i2 = 1;
        switch (i) {
            case 128:
            case 129:
            case 130:
            case f19075B /* 131 */:
            case f19076C /* 132 */:
            case f19077D /* 133 */:
            case 134:
            case 135:
                int i3 = i - 128;
                if (this.f19161aJ != i3) {
                    this.f19161aJ = i3;
                    this.f19157aF = this.f19156aE[i3];
                    return;
                }
                return;
            case f19080G /* 136 */:
                while (i2 <= 8) {
                    if (this.f19154aC.m22794e()) {
                        this.f19156aE[8 - i2].m23834c();
                    }
                    i2++;
                }
                return;
            case f19081H /* 137 */:
                for (int i4 = 1; i4 <= 8; i4++) {
                    if (this.f19154aC.m22794e()) {
                        this.f19156aE[8 - i4].m23838a(true);
                    }
                }
                return;
            case 138:
                while (i2 <= 8) {
                    if (this.f19154aC.m22794e()) {
                        this.f19156aE[8 - i2].m23838a(false);
                    }
                    i2++;
                }
                return;
            case f19083J /* 139 */:
                for (int i5 = 1; i5 <= 8; i5++) {
                    if (this.f19154aC.m22794e()) {
                        this.f19156aE[8 - i5].m23838a(!aVar.m23832e());
                    }
                }
                return;
            case f19084K /* 140 */:
                while (i2 <= 8) {
                    if (this.f19154aC.m22794e()) {
                        this.f19156aE[8 - i2].m23836b();
                    }
                    i2++;
                }
                return;
            case f19085L /* 141 */:
                this.f19154aC.m22800b(8);
                return;
            case f19086M /* 142 */:
                return;
            case f19087N /* 143 */:
                m23846q();
                return;
            case 144:
                if (!this.f19157aF.m23833d()) {
                    this.f19154aC.m22800b(16);
                    return;
                } else {
                    m23851l();
                    return;
                }
            case f19089P /* 145 */:
                if (!this.f19157aF.m23833d()) {
                    this.f19154aC.m22800b(24);
                    return;
                } else {
                    m23850m();
                    return;
                }
            case f19090Q /* 146 */:
                if (!this.f19157aF.m23833d()) {
                    this.f19154aC.m22800b(16);
                    return;
                } else {
                    m23849n();
                    return;
                }
            default:
                switch (i) {
                    case f19091R /* 151 */:
                        if (!this.f19157aF.m23833d()) {
                            this.f19154aC.m22800b(32);
                            return;
                        } else {
                            m23848o();
                            return;
                        }
                    case f19092S /* 152 */:
                    case f19093T /* 153 */:
                    case f19094U /* 154 */:
                    case f19095V /* 155 */:
                    case f19096W /* 156 */:
                    case f19097X /* 157 */:
                    case f19098Y /* 158 */:
                    case 159:
                        int i6 = i - 152;
                        m23854i(i6);
                        if (this.f19161aJ != i6) {
                            this.f19161aJ = i6;
                            this.f19157aF = this.f19156aE[i6];
                            return;
                        }
                        return;
                    default:
                        Log.w(f19100a, "Invalid C1 command: " + i);
                        return;
                }
        }
    }

    /* renamed from: c */
    private void m23860c(int i) {
        if (i > 7) {
            if (i <= 15) {
                this.f19154aC.m22800b(8);
            } else if (i <= 23) {
                this.f19154aC.m22800b(16);
            } else if (i <= 31) {
                this.f19154aC.m22800b(24);
            }
        }
    }

    /* renamed from: d */
    private void m23859d(int i) {
        if (i <= 135) {
            this.f19154aC.m22800b(32);
        } else if (i <= f19087N) {
            this.f19154aC.m22800b(40);
        } else if (i <= 159) {
            this.f19154aC.m22800b(2);
            this.f19154aC.m22800b(this.f19154aC.m22797c(6) * 8);
        }
    }

    /* renamed from: e */
    private void m23858e(int i) {
        if (i == 127) {
            this.f19157aF.m23844a((char) 9835);
        } else {
            this.f19157aF.m23844a((char) (i & 255));
        }
    }

    /* renamed from: f */
    private void m23857f(int i) {
        this.f19157aF.m23844a((char) (i & 255));
    }

    /* renamed from: g */
    private void m23856g(int i) {
        if (i == 37) {
            this.f19157aF.m23844a(Typography.ellipsis);
        } else if (i == 42) {
            this.f19157aF.m23844a((char) 352);
        } else if (i == 44) {
            this.f19157aF.m23844a((char) 338);
        } else if (i != 63) {
            switch (i) {
                case 32:
                    this.f19157aF.m23844a(' ');
                    return;
                case 33:
                    this.f19157aF.m23844a(Typography.nbsp);
                    return;
                default:
                    switch (i) {
                        case 48:
                            this.f19157aF.m23844a((char) 9608);
                            return;
                        case 49:
                            this.f19157aF.m23844a(Typography.leftSingleQuote);
                            return;
                        case 50:
                            this.f19157aF.m23844a(Typography.rightSingleQuote);
                            return;
                        case 51:
                            this.f19157aF.m23844a(Typography.leftDoubleQuote);
                            return;
                        case 52:
                            this.f19157aF.m23844a(Typography.rightDoubleQuote);
                            return;
                        case 53:
                            this.f19157aF.m23844a(Typography.bullet);
                            return;
                        default:
                            switch (i) {
                                case 57:
                                    this.f19157aF.m23844a(Typography.f35382tm);
                                    return;
                                case 58:
                                    this.f19157aF.m23844a((char) 353);
                                    return;
                                default:
                                    switch (i) {
                                        case 60:
                                            this.f19157aF.m23844a((char) 339);
                                            return;
                                        case 61:
                                            this.f19157aF.m23844a((char) 8480);
                                            return;
                                        default:
                                            switch (i) {
                                                case 118:
                                                    this.f19157aF.m23844a((char) 8539);
                                                    return;
                                                case 119:
                                                    this.f19157aF.m23844a((char) 8540);
                                                    return;
                                                case 120:
                                                    this.f19157aF.m23844a((char) 8541);
                                                    return;
                                                case 121:
                                                    this.f19157aF.m23844a((char) 8542);
                                                    return;
                                                case 122:
                                                    this.f19157aF.m23844a((char) 9474);
                                                    return;
                                                case 123:
                                                    this.f19157aF.m23844a((char) 9488);
                                                    return;
                                                case 124:
                                                    this.f19157aF.m23844a((char) 9492);
                                                    return;
                                                case f19126ay /* 125 */:
                                                    this.f19157aF.m23844a((char) 9472);
                                                    return;
                                                case f19127az /* 126 */:
                                                    this.f19157aF.m23844a((char) 9496);
                                                    return;
                                                case C7427n.f36217c /* 127 */:
                                                    this.f19157aF.m23844a((char) 9484);
                                                    return;
                                                default:
                                                    Log.w(f19100a, "Invalid G2 character: " + i);
                                                    return;
                                            }
                                    }
                            }
                    }
            }
        } else {
            this.f19157aF.m23844a((char) 376);
        }
    }

    /* renamed from: h */
    private void m23855h(int i) {
        if (i == 160) {
            this.f19157aF.m23844a((char) 13252);
            return;
        }
        Log.w(f19100a, "Invalid G3 character: " + i);
        this.f19157aF.m23844a('_');
    }

    /* renamed from: l */
    private void m23851l() {
        this.f19157aF.m23840a(this.f19154aC.m22797c(4), this.f19154aC.m22797c(2), this.f19154aC.m22797c(2), this.f19154aC.m22794e(), this.f19154aC.m22794e(), this.f19154aC.m22797c(3), this.f19154aC.m22797c(3));
    }

    /* renamed from: m */
    private void m23850m() {
        int a = C2766a.m23841a(this.f19154aC.m22797c(2), this.f19154aC.m22797c(2), this.f19154aC.m22797c(2), this.f19154aC.m22797c(2));
        int a2 = C2766a.m23841a(this.f19154aC.m22797c(2), this.f19154aC.m22797c(2), this.f19154aC.m22797c(2), this.f19154aC.m22797c(2));
        this.f19154aC.m22800b(2);
        this.f19157aF.m23842a(a, a2, C2766a.m23835b(this.f19154aC.m22797c(2), this.f19154aC.m22797c(2), this.f19154aC.m22797c(2)));
    }

    /* renamed from: n */
    private void m23849n() {
        this.f19154aC.m22800b(4);
        int c = this.f19154aC.m22797c(4);
        this.f19154aC.m22800b(2);
        this.f19157aF.m23843a(c, this.f19154aC.m22797c(6));
    }

    /* renamed from: o */
    private void m23848o() {
        int a = C2766a.m23841a(this.f19154aC.m22797c(2), this.f19154aC.m22797c(2), this.f19154aC.m22797c(2), this.f19154aC.m22797c(2));
        int c = this.f19154aC.m22797c(2);
        int b = C2766a.m23835b(this.f19154aC.m22797c(2), this.f19154aC.m22797c(2), this.f19154aC.m22797c(2));
        int i = this.f19154aC.m22794e() ? c | 4 : c;
        boolean e = this.f19154aC.m22794e();
        int c2 = this.f19154aC.m22797c(2);
        int c3 = this.f19154aC.m22797c(2);
        int c4 = this.f19154aC.m22797c(2);
        this.f19154aC.m22800b(8);
        this.f19157aF.m23839a(a, b, e, i, c2, c3, c4);
    }

    /* renamed from: i */
    private void m23854i(int i) {
        C2766a aVar = this.f19156aE[i];
        this.f19154aC.m22800b(2);
        boolean e = this.f19154aC.m22794e();
        boolean e2 = this.f19154aC.m22794e();
        boolean e3 = this.f19154aC.m22794e();
        int c = this.f19154aC.m22797c(3);
        boolean e4 = this.f19154aC.m22794e();
        int c2 = this.f19154aC.m22797c(7);
        int c3 = this.f19154aC.m22797c(8);
        int c4 = this.f19154aC.m22797c(4);
        int c5 = this.f19154aC.m22797c(4);
        this.f19154aC.m22800b(2);
        int c6 = this.f19154aC.m22797c(6);
        this.f19154aC.m22800b(2);
        aVar.m23837a(e, e2, e3, c, e4, c2, c3, c5, c6, c4, this.f19154aC.m22797c(3), this.f19154aC.m22797c(3));
    }

    /* renamed from: p */
    private List<Cue> m23847p() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            if (!this.f19156aE[i].m23845a() && this.f19156aE[i].m23832e()) {
                arrayList.add(this.f19156aE[i].m23829h());
            }
        }
        Collections.sort(arrayList);
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: q */
    private void m23846q() {
        for (int i = 0; i < 8; i++) {
            this.f19156aE[i].m23836b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Cea708Decoder.java */
    /* renamed from: com.google.android.exoplayer2.text.a.c$b */
    /* loaded from: classes.dex */
    public static final class C2767b {

        /* renamed from: a */
        public final int f19217a;

        /* renamed from: b */
        public final int f19218b;

        /* renamed from: c */
        public final byte[] f19219c;

        /* renamed from: d */
        int f19220d = 0;

        public C2767b(int i, int i2) {
            this.f19217a = i;
            this.f19218b = i2;
            this.f19219c = new byte[(i2 * 2) - 1];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Cea708Decoder.java */
    /* renamed from: com.google.android.exoplayer2.text.a.c$a */
    /* loaded from: classes.dex */
    public static final class C2766a {

        /* renamed from: D */
        private static final int[] f19165D;

        /* renamed from: G */
        private static final int[] f19168G;

        /* renamed from: d */
        private static final int f19172d = 99;

        /* renamed from: e */
        private static final int f19173e = 74;

        /* renamed from: f */
        private static final int f19174f = 209;

        /* renamed from: g */
        private static final int f19175g = 4;

        /* renamed from: h */
        private static final int f19176h = 15;

        /* renamed from: i */
        private static final int f19177i = 0;

        /* renamed from: j */
        private static final int f19178j = 1;

        /* renamed from: k */
        private static final int f19179k = 2;

        /* renamed from: l */
        private static final int f19180l = 3;

        /* renamed from: m */
        private static final int f19181m = 0;

        /* renamed from: n */
        private static final int f19182n = 1;

        /* renamed from: o */
        private static final int f19183o = 2;

        /* renamed from: p */
        private static final int f19184p = 3;

        /* renamed from: q */
        private static final int f19185q = 0;

        /* renamed from: r */
        private static final int f19186r = 3;

        /* renamed from: s */
        private static final int f19187s = 1;

        /* renamed from: t */
        private static final int f19188t = 0;

        /* renamed from: u */
        private static final int f19189u = 1;

        /* renamed from: v */
        private static final int f19190v = 2;

        /* renamed from: w */
        private static final int f19191w = 3;

        /* renamed from: x */
        private static final int f19192x = 4;

        /* renamed from: y */
        private static final int f19193y = 1;

        /* renamed from: H */
        private final List<SpannableString> f19195H = new ArrayList();

        /* renamed from: I */
        private final SpannableStringBuilder f19196I = new SpannableStringBuilder();

        /* renamed from: J */
        private boolean f19197J;

        /* renamed from: K */
        private boolean f19198K;

        /* renamed from: L */
        private int f19199L;

        /* renamed from: M */
        private boolean f19200M;

        /* renamed from: N */
        private int f19201N;

        /* renamed from: O */
        private int f19202O;

        /* renamed from: P */
        private int f19203P;

        /* renamed from: Q */
        private int f19204Q;

        /* renamed from: R */
        private boolean f19205R;

        /* renamed from: S */
        private int f19206S;

        /* renamed from: T */
        private int f19207T;

        /* renamed from: U */
        private int f19208U;

        /* renamed from: V */
        private int f19209V;

        /* renamed from: W */
        private int f19210W;

        /* renamed from: X */
        private int f19211X;

        /* renamed from: Y */
        private int f19212Y;

        /* renamed from: Z */
        private int f19213Z;

        /* renamed from: aa */
        private int f19214aa;

        /* renamed from: ab */
        private int f19215ab;

        /* renamed from: ac */
        private int f19216ac;

        /* renamed from: a */
        public static final int f19169a = m23841a(2, 2, 2, 0);

        /* renamed from: b */
        public static final int f19170b = m23841a(0, 0, 0, 0);

        /* renamed from: c */
        public static final int f19171c = m23841a(0, 0, 0, 3);

        /* renamed from: z */
        private static final int[] f19194z = {0, 0, 0, 0, 0, 2, 0};

        /* renamed from: A */
        private static final int[] f19162A = {0, 0, 0, 0, 0, 0, 2};

        /* renamed from: B */
        private static final int[] f19163B = {3, 3, 3, 3, 3, 3, 1};

        /* renamed from: C */
        private static final boolean[] f19164C = {false, false, false, true, true, true, false};

        /* renamed from: E */
        private static final int[] f19166E = {0, 1, 2, 3, 4, 3, 4};

        /* renamed from: F */
        private static final int[] f19167F = {0, 0, 0, 0, 0, 3, 3};

        static {
            int i = f19170b;
            int i2 = f19171c;
            f19165D = new int[]{i, i2, i, i, i2, i, i};
            f19168G = new int[]{i, i, i, i, i, i2, i2};
        }

        public C2766a() {
            m23836b();
        }

        /* renamed from: a */
        public boolean m23845a() {
            return !m23833d() || (this.f19195H.isEmpty() && this.f19196I.length() == 0);
        }

        /* renamed from: b */
        public void m23836b() {
            m23834c();
            this.f19197J = false;
            this.f19198K = false;
            this.f19199L = 4;
            this.f19200M = false;
            this.f19201N = 0;
            this.f19202O = 0;
            this.f19203P = 0;
            this.f19204Q = 15;
            this.f19205R = true;
            this.f19206S = 0;
            this.f19207T = 0;
            this.f19208U = 0;
            int i = f19170b;
            this.f19209V = i;
            this.f19213Z = f19169a;
            this.f19215ab = i;
        }

        /* renamed from: c */
        public void m23834c() {
            this.f19195H.clear();
            this.f19196I.clear();
            this.f19210W = -1;
            this.f19211X = -1;
            this.f19212Y = -1;
            this.f19214aa = -1;
            this.f19216ac = 0;
        }

        /* renamed from: d */
        public boolean m23833d() {
            return this.f19197J;
        }

        /* renamed from: a */
        public void m23838a(boolean z) {
            this.f19198K = z;
        }

        /* renamed from: e */
        public boolean m23832e() {
            return this.f19198K;
        }

        /* renamed from: a */
        public void m23837a(boolean z, boolean z2, boolean z3, int i, boolean z4, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.f19197J = true;
            this.f19198K = z;
            this.f19205R = z2;
            this.f19199L = i;
            this.f19200M = z4;
            this.f19201N = i2;
            this.f19202O = i3;
            this.f19203P = i6;
            int i9 = i4 + 1;
            if (this.f19204Q != i9) {
                this.f19204Q = i9;
                while (true) {
                    if ((!z2 || this.f19195H.size() < this.f19204Q) && this.f19195H.size() < 15) {
                        break;
                    }
                    this.f19195H.remove(0);
                }
            }
            if (!(i7 == 0 || this.f19207T == i7)) {
                this.f19207T = i7;
                int i10 = i7 - 1;
                m23839a(f19165D[i10], f19171c, f19164C[i10], 0, f19162A[i10], f19163B[i10], f19194z[i10]);
            }
            if (i8 != 0 && this.f19208U != i8) {
                this.f19208U = i8;
                int i11 = i8 - 1;
                m23840a(0, 1, 1, false, false, f19167F[i11], f19166E[i11]);
                m23842a(f19169a, f19168G[i11], f19170b);
            }
        }

        /* renamed from: a */
        public void m23839a(int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
            this.f19209V = i;
            this.f19206S = i6;
        }

        /* renamed from: a */
        public void m23840a(int i, int i2, int i3, boolean z, boolean z2, int i4, int i5) {
            if (this.f19210W != -1) {
                if (!z) {
                    this.f19196I.setSpan(new StyleSpan(2), this.f19210W, this.f19196I.length(), 33);
                    this.f19210W = -1;
                }
            } else if (z) {
                this.f19210W = this.f19196I.length();
            }
            if (this.f19211X != -1) {
                if (!z2) {
                    this.f19196I.setSpan(new UnderlineSpan(), this.f19211X, this.f19196I.length(), 33);
                    this.f19211X = -1;
                }
            } else if (z2) {
                this.f19211X = this.f19196I.length();
            }
        }

        /* renamed from: a */
        public void m23842a(int i, int i2, int i3) {
            int i4;
            int i5;
            if (!(this.f19212Y == -1 || (i5 = this.f19213Z) == i)) {
                this.f19196I.setSpan(new ForegroundColorSpan(i5), this.f19212Y, this.f19196I.length(), 33);
            }
            if (i != f19169a) {
                this.f19212Y = this.f19196I.length();
                this.f19213Z = i;
            }
            if (!(this.f19214aa == -1 || (i4 = this.f19215ab) == i2)) {
                this.f19196I.setSpan(new BackgroundColorSpan(i4), this.f19214aa, this.f19196I.length(), 33);
            }
            if (i2 != f19170b) {
                this.f19214aa = this.f19196I.length();
                this.f19215ab = i2;
            }
        }

        /* renamed from: a */
        public void m23843a(int i, int i2) {
            if (this.f19216ac != i) {
                m23844a('\n');
            }
            this.f19216ac = i;
        }

        /* renamed from: f */
        public void m23831f() {
            int length = this.f19196I.length();
            if (length > 0) {
                this.f19196I.delete(length - 1, length);
            }
        }

        /* renamed from: a */
        public void m23844a(char c) {
            if (c == '\n') {
                this.f19195H.add(m23830g());
                this.f19196I.clear();
                if (this.f19210W != -1) {
                    this.f19210W = 0;
                }
                if (this.f19211X != -1) {
                    this.f19211X = 0;
                }
                if (this.f19212Y != -1) {
                    this.f19212Y = 0;
                }
                if (this.f19214aa != -1) {
                    this.f19214aa = 0;
                }
                while (true) {
                    if ((this.f19205R && this.f19195H.size() >= this.f19204Q) || this.f19195H.size() >= 15) {
                        this.f19195H.remove(0);
                    } else {
                        return;
                    }
                }
            } else {
                this.f19196I.append(c);
            }
        }

        /* renamed from: g */
        public SpannableString m23830g() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f19196I);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f19210W != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f19210W, length, 33);
                }
                if (this.f19211X != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f19211X, length, 33);
                }
                if (this.f19212Y != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f19213Z), this.f19212Y, length, 33);
                }
                if (this.f19214aa != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f19215ab), this.f19214aa, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* renamed from: h */
        public Cea708Cue m23829h() {
            Layout.Alignment alignment;
            float f;
            float f2;
            int i;
            int i2;
            if (m23845a()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            boolean z = false;
            for (int i3 = 0; i3 < this.f19195H.size(); i3++) {
                spannableStringBuilder.append((CharSequence) this.f19195H.get(i3));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m23830g());
            switch (this.f19206S) {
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
                    throw new IllegalArgumentException("Unexpected justification value: " + this.f19206S);
            }
            if (this.f19200M) {
                f2 = this.f19202O / 99.0f;
                f = this.f19201N / 99.0f;
            } else {
                f2 = this.f19202O / 209.0f;
                f = this.f19201N / 74.0f;
            }
            float f3 = (f2 * 0.9f) + 0.05f;
            float f4 = (f * 0.9f) + 0.05f;
            int i4 = this.f19203P;
            if (i4 % 3 == 0) {
                i = 0;
            } else {
                i = i4 % 3 == 1 ? 1 : 2;
            }
            int i5 = this.f19203P;
            if (i5 / 3 == 0) {
                i2 = 0;
            } else {
                i2 = i5 / 3 == 1 ? 1 : 2;
            }
            if (this.f19209V != f19170b) {
                z = true;
            }
            return new Cea708Cue(spannableStringBuilder, alignment, f4, 0, i, f3, i2, Float.MIN_VALUE, z, this.f19209V, this.f19199L);
        }

        /* renamed from: b */
        public static int m23835b(int i, int i2, int i3) {
            return m23841a(i, i2, i3, 0);
        }

        /* renamed from: a */
        public static int m23841a(int i, int i2, int i3, int i4) {
            int i5;
            Assertions.m22992a(i, 0, 4);
            Assertions.m22992a(i2, 0, 4);
            Assertions.m22992a(i3, 0, 4);
            Assertions.m22992a(i4, 0, 4);
            int i6 = 255;
            switch (i4) {
                case 0:
                case 1:
                    i5 = 255;
                    break;
                case 2:
                    i5 = C7427n.f36217c;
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
