package com.google.android.exoplayer2.text.cea;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleInputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.tencent.smtt.sdk.TbsListener;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p013c.p017b.p018a.p019a.p048k.p049a.C0957a;

/* loaded from: classes.dex */
public final class Cea708Decoder extends CeaDecoder {

    /* renamed from: g */
    public final ParsableByteArray f18103g = new ParsableByteArray();

    /* renamed from: h */
    public final ParsableBitArray f18104h = new ParsableBitArray();

    /* renamed from: i */
    public int f18105i = -1;

    /* renamed from: j */
    public final boolean f18106j;

    /* renamed from: k */
    public final int f18107k;

    /* renamed from: l */
    public final CueInfoBuilder[] f18108l;

    /* renamed from: m */
    public CueInfoBuilder f18109m;
    @Nullable

    /* renamed from: n */
    public List<Cue> f18110n;
    @Nullable

    /* renamed from: o */
    public List<Cue> f18111o;
    @Nullable

    /* renamed from: p */
    public DtvCcPacket f18112p;

    /* renamed from: q */
    public int f18113q;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class Cea708CueInfo {

        /* renamed from: a */
        public static final Comparator<Cea708CueInfo> f18114a = C0957a.f6879a;

        /* renamed from: b */
        public final Cue f18115b;

        /* renamed from: c */
        public final int f18116c;

        public Cea708CueInfo(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, boolean z, int i4, int i5) {
            Cue.Builder d = new Cue.Builder().m26970a(charSequence).m26965b(alignment).m26974a(f, i).m26973a(i2).m26968b(f2).m26966b(i3).m26960d(f3);
            if (z) {
                d.m26959d(i4);
            }
            this.f18115b = d.m26976a();
            this.f18116c = i5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class CueInfoBuilder {

        /* renamed from: h */
        public static final int[] f18124h;

        /* renamed from: k */
        public static final int[] f18127k;

        /* renamed from: A */
        public int f18128A;

        /* renamed from: B */
        public int f18129B;

        /* renamed from: C */
        public int f18130C;

        /* renamed from: D */
        public int f18131D;

        /* renamed from: E */
        public int f18132E;

        /* renamed from: F */
        public int f18133F;

        /* renamed from: G */
        public int f18134G;

        /* renamed from: l */
        public final List<SpannableString> f18135l = new ArrayList();

        /* renamed from: m */
        public final SpannableStringBuilder f18136m = new SpannableStringBuilder();

        /* renamed from: n */
        public boolean f18137n;

        /* renamed from: o */
        public boolean f18138o;

        /* renamed from: p */
        public int f18139p;

        /* renamed from: q */
        public boolean f18140q;

        /* renamed from: r */
        public int f18141r;

        /* renamed from: s */
        public int f18142s;

        /* renamed from: t */
        public int f18143t;

        /* renamed from: u */
        public int f18144u;

        /* renamed from: v */
        public boolean f18145v;

        /* renamed from: w */
        public int f18146w;

        /* renamed from: x */
        public int f18147x;

        /* renamed from: y */
        public int f18148y;

        /* renamed from: z */
        public int f18149z;

        /* renamed from: a */
        public static final int f18117a = m26870a(2, 2, 2, 0);

        /* renamed from: b */
        public static final int f18118b = m26870a(0, 0, 0, 0);

        /* renamed from: c */
        public static final int f18119c = m26870a(0, 0, 0, 3);

        /* renamed from: d */
        public static final int[] f18120d = {0, 0, 0, 0, 0, 2, 0};

        /* renamed from: e */
        public static final int[] f18121e = {0, 0, 0, 0, 0, 0, 2};

        /* renamed from: f */
        public static final int[] f18122f = {3, 3, 3, 3, 3, 3, 1};

        /* renamed from: g */
        public static final boolean[] f18123g = {false, false, false, true, true, true, false};

        /* renamed from: i */
        public static final int[] f18125i = {0, 1, 2, 3, 4, 3, 4};

        /* renamed from: j */
        public static final int[] f18126j = {0, 0, 0, 0, 0, 3, 3};

        static {
            int i = f18118b;
            int i2 = f18119c;
            f18124h = new int[]{i, i2, i, i, i2, i, i};
            f18127k = new int[]{i, i, i, i, i, i2, i2};
        }

        public CueInfoBuilder() {
            m26858h();
        }

        /* renamed from: a */
        public void m26867a(boolean z) {
            this.f18138o = z;
        }

        /* renamed from: b */
        public void m26864b(int i, int i2, int i3) {
            int i4;
            int i5;
            if (!(this.f18130C == -1 || (i5 = this.f18131D) == i)) {
                this.f18136m.setSpan(new ForegroundColorSpan(i5), this.f18130C, this.f18136m.length(), 33);
            }
            if (i != f18117a) {
                this.f18130C = this.f18136m.length();
                this.f18131D = i;
            }
            if (!(this.f18132E == -1 || (i4 = this.f18133F) == i2)) {
                this.f18136m.setSpan(new BackgroundColorSpan(i4), this.f18132E, this.f18136m.length(), 33);
            }
            if (i2 != f18118b) {
                this.f18132E = this.f18136m.length();
                this.f18133F = i2;
            }
        }

        /* renamed from: c */
        public SpannableString m26863c() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f18136m);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f18128A != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f18128A, length, 33);
                }
                if (this.f18129B != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f18129B, length, 33);
                }
                if (this.f18130C != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f18131D), this.f18130C, length, 33);
                }
                if (this.f18132E != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f18133F), this.f18132E, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* renamed from: d */
        public void m26862d() {
            this.f18135l.clear();
            this.f18136m.clear();
            this.f18128A = -1;
            this.f18129B = -1;
            this.f18130C = -1;
            this.f18132E = -1;
            this.f18134G = 0;
        }

        /* renamed from: e */
        public boolean m26861e() {
            return this.f18137n;
        }

        /* renamed from: f */
        public boolean m26860f() {
            return !m26861e() || (this.f18135l.isEmpty() && this.f18136m.length() == 0);
        }

        /* renamed from: g */
        public boolean m26859g() {
            return this.f18138o;
        }

        /* renamed from: h */
        public void m26858h() {
            m26862d();
            this.f18137n = false;
            this.f18138o = false;
            this.f18139p = 4;
            this.f18140q = false;
            this.f18141r = 0;
            this.f18142s = 0;
            this.f18143t = 0;
            this.f18144u = 15;
            this.f18145v = true;
            this.f18146w = 0;
            this.f18147x = 0;
            this.f18148y = 0;
            int i = f18118b;
            this.f18149z = i;
            this.f18131D = f18117a;
            this.f18133F = i;
        }

        /* renamed from: a */
        public void m26866a(boolean z, boolean z2, boolean z3, int i, boolean z4, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.f18137n = true;
            this.f18138o = z;
            this.f18145v = z2;
            this.f18139p = i;
            this.f18140q = z4;
            this.f18141r = i2;
            this.f18142s = i3;
            this.f18143t = i6;
            int i9 = i4 + 1;
            if (this.f18144u != i9) {
                this.f18144u = i9;
                while (true) {
                    if ((!z2 || this.f18135l.size() < this.f18144u) && this.f18135l.size() < 15) {
                        break;
                    }
                    this.f18135l.remove(0);
                }
            }
            if (!(i7 == 0 || this.f18147x == i7)) {
                this.f18147x = i7;
                int i10 = i7 - 1;
                m26868a(f18124h[i10], f18119c, f18123g[i10], 0, f18121e[i10], f18122f[i10], f18120d[i10]);
            }
            if (i8 != 0 && this.f18148y != i8) {
                this.f18148y = i8;
                int i11 = i8 - 1;
                m26869a(0, 1, 1, false, false, f18126j[i11], f18125i[i11]);
                m26864b(f18117a, f18127k[i11], f18118b);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x009f  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00a1  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00ad  */
        @androidx.annotation.Nullable
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.google.android.exoplayer2.text.cea.Cea708Decoder.Cea708CueInfo m26865b() {
            /*
                Method dump skipped, instructions count: 198
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.cea.Cea708Decoder.CueInfoBuilder.m26865b():com.google.android.exoplayer2.text.cea.Cea708Decoder$Cea708CueInfo");
        }

        /* renamed from: a */
        public void m26868a(int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
            this.f18149z = i;
            this.f18146w = i6;
        }

        /* renamed from: a */
        public void m26869a(int i, int i2, int i3, boolean z, boolean z2, int i4, int i5) {
            if (this.f18128A != -1) {
                if (!z) {
                    this.f18136m.setSpan(new StyleSpan(2), this.f18128A, this.f18136m.length(), 33);
                    this.f18128A = -1;
                }
            } else if (z) {
                this.f18128A = this.f18136m.length();
            }
            if (this.f18129B != -1) {
                if (!z2) {
                    this.f18136m.setSpan(new UnderlineSpan(), this.f18129B, this.f18136m.length(), 33);
                    this.f18129B = -1;
                }
            } else if (z2) {
                this.f18129B = this.f18136m.length();
            }
        }

        /* renamed from: a */
        public void m26872a(int i, int i2) {
            if (this.f18134G != i) {
                m26873a('\n');
            }
            this.f18134G = i;
        }

        /* renamed from: a */
        public void m26874a() {
            int length = this.f18136m.length();
            if (length > 0) {
                this.f18136m.delete(length - 1, length);
            }
        }

        /* renamed from: a */
        public void m26873a(char c) {
            if (c == '\n') {
                this.f18135l.add(m26863c());
                this.f18136m.clear();
                if (this.f18128A != -1) {
                    this.f18128A = 0;
                }
                if (this.f18129B != -1) {
                    this.f18129B = 0;
                }
                if (this.f18130C != -1) {
                    this.f18130C = 0;
                }
                if (this.f18132E != -1) {
                    this.f18132E = 0;
                }
                while (true) {
                    if ((this.f18145v && this.f18135l.size() >= this.f18144u) || this.f18135l.size() >= 15) {
                        this.f18135l.remove(0);
                    } else {
                        return;
                    }
                }
            } else {
                this.f18136m.append(c);
            }
        }

        /* renamed from: a */
        public static int m26871a(int i, int i2, int i3) {
            return m26870a(i, i2, i3, 0);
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
        public static int m26870a(int r4, int r5, int r6, int r7) {
            /*
                r0 = 4
                r1 = 0
                com.google.android.exoplayer2.util.Assertions.m25718a(r4, r1, r0)
                com.google.android.exoplayer2.util.Assertions.m25718a(r5, r1, r0)
                com.google.android.exoplayer2.util.Assertions.m25718a(r6, r1, r0)
                com.google.android.exoplayer2.util.Assertions.m25718a(r7, r1, r0)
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
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.cea.Cea708Decoder.CueInfoBuilder.m26870a(int, int, int, int):int");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class DtvCcPacket {

        /* renamed from: a */
        public final int f18150a;

        /* renamed from: b */
        public final int f18151b;

        /* renamed from: c */
        public final byte[] f18152c;

        /* renamed from: d */
        public int f18153d = 0;

        public DtvCcPacket(int i, int i2) {
            this.f18150a = i;
            this.f18151b = i2;
            this.f18152c = new byte[(i2 * 2) - 1];
        }
    }

    public Cea708Decoder(int i, @Nullable List<byte[]> list) {
        boolean z = true;
        this.f18107k = i == -1 ? 1 : i;
        this.f18106j = (list == null || !CodecSpecificDataUtil.m25700a(list)) ? false : z;
        this.f18108l = new CueInfoBuilder[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.f18108l[i2] = new CueInfoBuilder();
        }
        this.f18109m = this.f18108l[0];
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    /* renamed from: a */
    public void mo26855a(SubtitleInputBuffer subtitleInputBuffer) {
        ByteBuffer byteBuffer = subtitleInputBuffer.f14851c;
        Assertions.m25717a(byteBuffer);
        ByteBuffer byteBuffer2 = byteBuffer;
        this.f18103g.m25510a(byteBuffer2.array(), byteBuffer2.limit());
        while (this.f18103g.m25516a() >= 3) {
            int w = this.f18103g.m25481w() & 7;
            int i = w & 3;
            boolean z = false;
            boolean z2 = (w & 4) == 4;
            byte w2 = (byte) this.f18103g.m25481w();
            byte w3 = (byte) this.f18103g.m25481w();
            if (i == 2 || i == 3) {
                if (z2) {
                    if (i == 3) {
                        m26887g();
                        int i2 = (w2 & 192) >> 6;
                        int i3 = this.f18105i;
                        if (!(i3 == -1 || i2 == (i3 + 1) % 4)) {
                            m26877n();
                            int i4 = this.f18105i;
                            StringBuilder sb = new StringBuilder(71);
                            sb.append("Sequence number discontinuity. previous=");
                            sb.append(i4);
                            sb.append(" current=");
                            sb.append(i2);
                            Log.m25592d("Cea708Decoder", sb.toString());
                        }
                        this.f18105i = i2;
                        int i5 = w2 & 63;
                        if (i5 == 0) {
                            i5 = 64;
                        }
                        this.f18112p = new DtvCcPacket(i2, i5);
                        DtvCcPacket dtvCcPacket = this.f18112p;
                        byte[] bArr = dtvCcPacket.f18152c;
                        int i6 = dtvCcPacket.f18153d;
                        dtvCcPacket.f18153d = i6 + 1;
                        bArr[i6] = w3;
                    } else {
                        if (i == 2) {
                            z = true;
                        }
                        Assertions.m25714a(z);
                        DtvCcPacket dtvCcPacket2 = this.f18112p;
                        if (dtvCcPacket2 == null) {
                            Log.m25596b("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = dtvCcPacket2.f18152c;
                            int i7 = dtvCcPacket2.f18153d;
                            dtvCcPacket2.f18153d = i7 + 1;
                            bArr2[i7] = w2;
                            int i8 = dtvCcPacket2.f18153d;
                            dtvCcPacket2.f18153d = i8 + 1;
                            bArr2[i8] = w3;
                        }
                    }
                    DtvCcPacket dtvCcPacket3 = this.f18112p;
                    if (dtvCcPacket3.f18153d == (dtvCcPacket3.f18151b * 2) - 1) {
                        m26887g();
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public final void m26892b(int i) {
        CueInfoBuilder cueInfoBuilder;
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
                if (this.f18113q != i3) {
                    this.f18113q = i3;
                    this.f18109m = this.f18108l[i3];
                    return;
                }
                return;
            case 136:
                while (i2 <= 8) {
                    if (this.f18104h.m25522f()) {
                        this.f18108l[8 - i2].m26862d();
                    }
                    i2++;
                }
                return;
            case 137:
                for (int i4 = 1; i4 <= 8; i4++) {
                    if (this.f18104h.m25522f()) {
                        this.f18108l[8 - i4].m26867a(true);
                    }
                }
                return;
            case 138:
                while (i2 <= 8) {
                    if (this.f18104h.m25522f()) {
                        this.f18108l[8 - i2].m26867a(false);
                    }
                    i2++;
                }
                return;
            case 139:
                for (int i5 = 1; i5 <= 8; i5++) {
                    if (this.f18104h.m25522f()) {
                        this.f18108l[8 - i5].m26867a(!cueInfoBuilder.m26859g());
                    }
                }
                return;
            case TbsListener.ErrorCode.NEEDDOWNLOAD_1 /* 140 */:
                while (i2 <= 8) {
                    if (this.f18104h.m25522f()) {
                        this.f18108l[8 - i2].m26858h();
                    }
                    i2++;
                }
                return;
            case TbsListener.ErrorCode.NEEDDOWNLOAD_2 /* 141 */:
                this.f18104h.m25525d(8);
                return;
            case TbsListener.ErrorCode.NEEDDOWNLOAD_3 /* 142 */:
                return;
            case TbsListener.ErrorCode.NEEDDOWNLOAD_4 /* 143 */:
                m26877n();
                return;
            case 144:
                if (!this.f18109m.m26861e()) {
                    this.f18104h.m25525d(16);
                    return;
                } else {
                    m26883i();
                    return;
                }
            case TbsListener.ErrorCode.NEEDDOWNLOAD_6 /* 145 */:
                if (!this.f18109m.m26861e()) {
                    this.f18104h.m25525d(24);
                    return;
                } else {
                    m26881j();
                    return;
                }
            case TbsListener.ErrorCode.NEEDDOWNLOAD_7 /* 146 */:
                if (!this.f18109m.m26861e()) {
                    this.f18104h.m25525d(16);
                    return;
                } else {
                    m26880k();
                    return;
                }
            case TbsListener.ErrorCode.NEEDDOWNLOAD_8 /* 147 */:
            case TbsListener.ErrorCode.NEEDDOWNLOAD_9 /* 148 */:
            case TbsListener.ErrorCode.NEEDDOWNLOAD_10 /* 149 */:
            case 150:
            default:
                StringBuilder sb = new StringBuilder(31);
                sb.append("Invalid C1 command: ");
                sb.append(i);
                Log.m25592d("Cea708Decoder", sb.toString());
                return;
            case 151:
                if (!this.f18109m.m26861e()) {
                    this.f18104h.m25525d(32);
                    return;
                } else {
                    m26879l();
                    return;
                }
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
                int i6 = i - 152;
                m26889e(i6);
                if (this.f18113q != i6) {
                    this.f18113q = i6;
                    this.f18109m = this.f18108l[i6];
                    return;
                }
                return;
        }
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    /* renamed from: c */
    public Subtitle mo26849c() {
        List<Cue> list = this.f18110n;
        this.f18111o = list;
        Assertions.m25717a(list);
        return new CeaSubtitle(list);
    }

    /* renamed from: d */
    public final void m26890d(int i) {
        if (i <= 135) {
            this.f18104h.m25525d(32);
        } else if (i <= 143) {
            this.f18104h.m25525d(40);
        } else if (i <= 159) {
            this.f18104h.m25525d(2);
            this.f18104h.m25525d(this.f18104h.m25538a(6) * 8);
        }
    }

    /* renamed from: e */
    public final void m26889e(int i) {
        CueInfoBuilder cueInfoBuilder = this.f18108l[i];
        this.f18104h.m25525d(2);
        boolean f = this.f18104h.m25522f();
        boolean f2 = this.f18104h.m25522f();
        boolean f3 = this.f18104h.m25522f();
        int a = this.f18104h.m25538a(3);
        boolean f4 = this.f18104h.m25522f();
        int a2 = this.f18104h.m25538a(7);
        int a3 = this.f18104h.m25538a(8);
        int a4 = this.f18104h.m25538a(4);
        int a5 = this.f18104h.m25538a(4);
        this.f18104h.m25525d(2);
        int a6 = this.f18104h.m25538a(6);
        this.f18104h.m25525d(2);
        cueInfoBuilder.m26866a(f, f2, f3, a, f4, a2, a3, a5, a6, a4, this.f18104h.m25538a(3), this.f18104h.m25538a(3));
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    /* renamed from: f */
    public boolean mo26846f() {
        return this.f18110n != this.f18111o;
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    public void flush() {
        super.flush();
        this.f18110n = null;
        this.f18111o = null;
        this.f18113q = 0;
        this.f18109m = this.f18108l[this.f18113q];
        m26877n();
        this.f18112p = null;
    }

    /* renamed from: g */
    public final void m26887g() {
        if (this.f18112p != null) {
            m26878m();
            this.f18112p = null;
        }
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public String getName() {
        return "Cea708Decoder";
    }

    /* renamed from: h */
    public final void m26884h(int i) {
        if (i == 32) {
            this.f18109m.m26873a(' ');
        } else if (i == 33) {
            this.f18109m.m26873a((char) 160);
        } else if (i == 37) {
            this.f18109m.m26873a((char) 8230);
        } else if (i == 42) {
            this.f18109m.m26873a((char) 352);
        } else if (i == 44) {
            this.f18109m.m26873a((char) 338);
        } else if (i == 63) {
            this.f18109m.m26873a((char) 376);
        } else if (i == 57) {
            this.f18109m.m26873a((char) 8482);
        } else if (i == 58) {
            this.f18109m.m26873a((char) 353);
        } else if (i == 60) {
            this.f18109m.m26873a((char) 339);
        } else if (i != 61) {
            switch (i) {
                case 48:
                    this.f18109m.m26873a((char) 9608);
                    return;
                case 49:
                    this.f18109m.m26873a((char) 8216);
                    return;
                case 50:
                    this.f18109m.m26873a((char) 8217);
                    return;
                case 51:
                    this.f18109m.m26873a((char) 8220);
                    return;
                case 52:
                    this.f18109m.m26873a((char) 8221);
                    return;
                case 53:
                    this.f18109m.m26873a((char) 8226);
                    return;
                default:
                    switch (i) {
                        case 118:
                            this.f18109m.m26873a((char) 8539);
                            return;
                        case 119:
                            this.f18109m.m26873a((char) 8540);
                            return;
                        case 120:
                            this.f18109m.m26873a((char) 8541);
                            return;
                        case 121:
                            this.f18109m.m26873a((char) 8542);
                            return;
                        case 122:
                            this.f18109m.m26873a((char) 9474);
                            return;
                        case 123:
                            this.f18109m.m26873a((char) 9488);
                            return;
                        case 124:
                            this.f18109m.m26873a((char) 9492);
                            return;
                        case 125:
                            this.f18109m.m26873a((char) 9472);
                            return;
                        case 126:
                            this.f18109m.m26873a((char) 9496);
                            return;
                        case 127:
                            this.f18109m.m26873a((char) 9484);
                            return;
                        default:
                            StringBuilder sb = new StringBuilder(33);
                            sb.append("Invalid G2 character: ");
                            sb.append(i);
                            Log.m25592d("Cea708Decoder", sb.toString());
                            return;
                    }
            }
        } else {
            this.f18109m.m26873a((char) 8480);
        }
    }

    /* renamed from: i */
    public final void m26882i(int i) {
        if (i == 160) {
            this.f18109m.m26873a((char) 13252);
            return;
        }
        StringBuilder sb = new StringBuilder(33);
        sb.append("Invalid G3 character: ");
        sb.append(i);
        Log.m25592d("Cea708Decoder", sb.toString());
        this.f18109m.m26873a('_');
    }

    /* renamed from: j */
    public final void m26881j() {
        int a = CueInfoBuilder.m26870a(this.f18104h.m25538a(2), this.f18104h.m25538a(2), this.f18104h.m25538a(2), this.f18104h.m25538a(2));
        int a2 = CueInfoBuilder.m26870a(this.f18104h.m25538a(2), this.f18104h.m25538a(2), this.f18104h.m25538a(2), this.f18104h.m25538a(2));
        this.f18104h.m25525d(2);
        this.f18109m.m26864b(a, a2, CueInfoBuilder.m26871a(this.f18104h.m25538a(2), this.f18104h.m25538a(2), this.f18104h.m25538a(2)));
    }

    /* renamed from: k */
    public final void m26880k() {
        this.f18104h.m25525d(4);
        int a = this.f18104h.m25538a(4);
        this.f18104h.m25525d(2);
        this.f18109m.m26872a(a, this.f18104h.m25538a(6));
    }

    /* renamed from: l */
    public final void m26879l() {
        int a = CueInfoBuilder.m26870a(this.f18104h.m25538a(2), this.f18104h.m25538a(2), this.f18104h.m25538a(2), this.f18104h.m25538a(2));
        int a2 = this.f18104h.m25538a(2);
        int a3 = CueInfoBuilder.m26871a(this.f18104h.m25538a(2), this.f18104h.m25538a(2), this.f18104h.m25538a(2));
        if (this.f18104h.m25522f()) {
            a2 |= 4;
        }
        boolean f = this.f18104h.m25522f();
        int a4 = this.f18104h.m25538a(2);
        int a5 = this.f18104h.m25538a(2);
        int a6 = this.f18104h.m25538a(2);
        this.f18104h.m25525d(8);
        this.f18109m.m26868a(a, a3, f, a2, a4, a5, a6);
    }

    /* renamed from: m */
    public final void m26878m() {
        DtvCcPacket dtvCcPacket = this.f18112p;
        int i = dtvCcPacket.f18153d;
        int i2 = dtvCcPacket.f18151b;
        if (i != (i2 * 2) - 1) {
            int i3 = dtvCcPacket.f18150a;
            StringBuilder sb = new StringBuilder(115);
            sb.append("DtvCcPacket ended prematurely; size is ");
            sb.append((i2 * 2) - 1);
            sb.append(", but current index is ");
            sb.append(i);
            sb.append(" (sequence number ");
            sb.append(i3);
            sb.append(");");
            Log.m25600a("Cea708Decoder", sb.toString());
        }
        ParsableBitArray parsableBitArray = this.f18104h;
        DtvCcPacket dtvCcPacket2 = this.f18112p;
        parsableBitArray.m25533a(dtvCcPacket2.f18152c, dtvCcPacket2.f18153d);
        int a = this.f18104h.m25538a(3);
        int a2 = this.f18104h.m25538a(5);
        if (a == 7) {
            this.f18104h.m25525d(2);
            a = this.f18104h.m25538a(6);
            if (a < 7) {
                StringBuilder sb2 = new StringBuilder(44);
                sb2.append("Invalid extended service number: ");
                sb2.append(a);
                Log.m25592d("Cea708Decoder", sb2.toString());
            }
        }
        if (a2 == 0) {
            if (a != 0) {
                StringBuilder sb3 = new StringBuilder(59);
                sb3.append("serviceNumber is non-zero (");
                sb3.append(a);
                sb3.append(") when blockSize is 0");
                Log.m25592d("Cea708Decoder", sb3.toString());
            }
        } else if (a == this.f18107k) {
            boolean z = false;
            while (this.f18104h.m25531b() > 0) {
                int a3 = this.f18104h.m25538a(8);
                if (a3 == 16) {
                    int a4 = this.f18104h.m25538a(8);
                    if (a4 <= 31) {
                        m26891c(a4);
                    } else {
                        if (a4 <= 127) {
                            m26884h(a4);
                        } else if (a4 <= 159) {
                            m26890d(a4);
                        } else if (a4 <= 255) {
                            m26882i(a4);
                        } else {
                            StringBuilder sb4 = new StringBuilder(37);
                            sb4.append("Invalid extended command: ");
                            sb4.append(a4);
                            Log.m25592d("Cea708Decoder", sb4.toString());
                        }
                        z = true;
                    }
                } else if (a3 <= 31) {
                    m26893a(a3);
                } else {
                    if (a3 <= 127) {
                        m26888f(a3);
                    } else if (a3 <= 159) {
                        m26892b(a3);
                    } else if (a3 <= 255) {
                        m26886g(a3);
                    } else {
                        StringBuilder sb5 = new StringBuilder(33);
                        sb5.append("Invalid base command: ");
                        sb5.append(a3);
                        Log.m25592d("Cea708Decoder", sb5.toString());
                    }
                    z = true;
                }
            }
            if (z) {
                this.f18110n = m26885h();
            }
        }
    }

    /* renamed from: n */
    public final void m26877n() {
        for (int i = 0; i < 8; i++) {
            this.f18108l[i].m26858h();
        }
    }

    /* renamed from: f */
    public final void m26888f(int i) {
        if (i == 127) {
            this.f18109m.m26873a((char) 9835);
        } else {
            this.f18109m.m26873a((char) (i & 255));
        }
    }

    /* renamed from: c */
    public final void m26891c(int i) {
        if (i > 7) {
            if (i <= 15) {
                this.f18104h.m25525d(8);
            } else if (i <= 23) {
                this.f18104h.m25525d(16);
            } else if (i <= 31) {
                this.f18104h.m25525d(24);
            }
        }
    }

    /* renamed from: g */
    public final void m26886g(int i) {
        this.f18109m.m26873a((char) (i & 255));
    }

    /* renamed from: i */
    public final void m26883i() {
        this.f18109m.m26869a(this.f18104h.m25538a(4), this.f18104h.m25538a(2), this.f18104h.m25538a(2), this.f18104h.m25522f(), this.f18104h.m25522f(), this.f18104h.m25538a(3), this.f18104h.m25538a(3));
    }

    /* renamed from: a */
    public final void m26893a(int i) {
        if (i == 0) {
            return;
        }
        if (i == 3) {
            this.f18110n = m26885h();
        } else if (i != 8) {
            switch (i) {
                case 12:
                    m26877n();
                    return;
                case 13:
                    this.f18109m.m26873a('\n');
                    return;
                case 14:
                    return;
                default:
                    if (i >= 17 && i <= 23) {
                        StringBuilder sb = new StringBuilder(55);
                        sb.append("Currently unsupported COMMAND_EXT1 Command: ");
                        sb.append(i);
                        Log.m25592d("Cea708Decoder", sb.toString());
                        this.f18104h.m25525d(8);
                        return;
                    } else if (i < 24 || i > 31) {
                        StringBuilder sb2 = new StringBuilder(31);
                        sb2.append("Invalid C0 command: ");
                        sb2.append(i);
                        Log.m25592d("Cea708Decoder", sb2.toString());
                        return;
                    } else {
                        StringBuilder sb3 = new StringBuilder(54);
                        sb3.append("Currently unsupported COMMAND_P16 Command: ");
                        sb3.append(i);
                        Log.m25592d("Cea708Decoder", sb3.toString());
                        this.f18104h.m25525d(16);
                        return;
                    }
            }
        } else {
            this.f18109m.m26874a();
        }
    }

    /* renamed from: h */
    public final List<Cue> m26885h() {
        Cea708CueInfo b;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            if (!this.f18108l[i].m26860f() && this.f18108l[i].m26859g() && (b = this.f18108l[i].m26865b()) != null) {
                arrayList.add(b);
            }
        }
        Collections.sort(arrayList, Cea708CueInfo.f18114a);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList2.add(((Cea708CueInfo) arrayList.get(i2)).f18115b);
        }
        return Collections.unmodifiableList(arrayList2);
    }
}
