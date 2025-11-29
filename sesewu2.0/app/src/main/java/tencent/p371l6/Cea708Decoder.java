package tencent.p371l6;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import tencent.p340k6.Cue;
import tencent.p340k6.Subtitle;
import tencent.p340k6.SubtitleInputBuffer;
import tencent.p583s1.outline;
import tencent.p681v6.C5817h0;
import tencent.p774y6.ParsableBitArray;
import tencent.p774y6.ParsableByteArray;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.l6.d */
/* loaded from: classes.dex */
public final class Cea708Decoder extends CeaDecoder {

    /* renamed from: g */
    public final ParsableByteArray f13176g = new ParsableByteArray();

    /* renamed from: h */
    public final ParsableBitArray f13177h = new ParsableBitArray();

    /* renamed from: i */
    public int f13178i = -1;

    /* renamed from: j */
    public final int f13179j;

    /* renamed from: k */
    public final C3046b[] f13180k;

    /* renamed from: l */
    public C3046b f13181l;

    /* renamed from: m */
    public List<Cue> f13182m;

    /* renamed from: n */
    public List<Cue> f13183n;

    /* renamed from: o */
    public C3047c f13184o;

    /* renamed from: p */
    public int f13185p;

    /* compiled from: Cea708Decoder.java */
    /* renamed from: tencent.l6.d$a */
    /* loaded from: classes.dex */
    public static final class C3045a {

        /* renamed from: a */
        public final Cue f13186a;

        /* renamed from: b */
        public final int f13187b;

        public C3045a(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, boolean z, int i4, int i5) {
            this.f13186a = new Cue(charSequence, alignment, null, null, f, i, i2, f2, i3, Integer.MIN_VALUE, -3.4028235E38f, f3, -3.4028235E38f, z, z ? i4 : -16777216, Integer.MIN_VALUE, 0.0f, null);
            this.f13187b = i5;
        }
    }

    /* compiled from: Cea708Decoder.java */
    /* renamed from: tencent.l6.d$b */
    /* loaded from: classes.dex */
    public static final class C3046b {

        /* renamed from: D */
        public static final int[] f13191D;

        /* renamed from: G */
        public static final int[] f13194G;

        /* renamed from: x */
        public static final int f13196x;

        /* renamed from: y */
        public static final int f13197y;

        /* renamed from: a */
        public final List<SpannableString> f13199a = new ArrayList();

        /* renamed from: b */
        public final SpannableStringBuilder f13200b = new SpannableStringBuilder();

        /* renamed from: c */
        public boolean f13201c;

        /* renamed from: d */
        public boolean f13202d;

        /* renamed from: e */
        public int f13203e;

        /* renamed from: f */
        public boolean f13204f;

        /* renamed from: g */
        public int f13205g;

        /* renamed from: h */
        public int f13206h;

        /* renamed from: i */
        public int f13207i;

        /* renamed from: j */
        public int f13208j;

        /* renamed from: k */
        public boolean f13209k;

        /* renamed from: l */
        public int f13210l;

        /* renamed from: m */
        public int f13211m;

        /* renamed from: n */
        public int f13212n;

        /* renamed from: o */
        public int f13213o;

        /* renamed from: p */
        public int f13214p;

        /* renamed from: q */
        public int f13215q;

        /* renamed from: r */
        public int f13216r;

        /* renamed from: s */
        public int f13217s;

        /* renamed from: t */
        public int f13218t;

        /* renamed from: u */
        public int f13219u;

        /* renamed from: v */
        public int f13220v;

        /* renamed from: w */
        public static final int f13195w = m7217d(2, 2, 2, 0);

        /* renamed from: z */
        public static final int[] f13198z = {0, 0, 0, 0, 0, 2, 0};

        /* renamed from: A */
        public static final int[] f13188A = {0, 0, 0, 0, 0, 0, 2};

        /* renamed from: B */
        public static final int[] f13189B = {3, 3, 3, 3, 3, 3, 1};

        /* renamed from: C */
        public static final boolean[] f13190C = {false, false, false, true, true, true, false};

        /* renamed from: E */
        public static final int[] f13192E = {0, 1, 2, 3, 4, 3, 4};

        /* renamed from: F */
        public static final int[] f13193F = {0, 0, 0, 0, 0, 3, 3};

        static {
            int d = m7217d(0, 0, 0, 0);
            f13196x = d;
            int d2 = m7217d(0, 0, 0, 3);
            f13197y = d2;
            f13191D = new int[]{d, d2, d, d, d2, d, d};
            f13194G = new int[]{d, d, d, d, d, d2, d2};
        }

        public C3046b() {
            m7215f();
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x002b  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x002e  */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static int m7217d(int r4, int r5, int r6, int r7) {
            /*
                r0 = 0
                r1 = 4
                tencent.p681v6.C5817h0.m2445k(r4, r0, r1)
                tencent.p681v6.C5817h0.m2445k(r5, r0, r1)
                tencent.p681v6.C5817h0.m2445k(r6, r0, r1)
                tencent.p681v6.C5817h0.m2445k(r7, r0, r1)
                r1 = 1
                r2 = 255(0xff, float:3.57E-43)
                if (r7 == 0) goto L21
                if (r7 == r1) goto L21
                r3 = 2
                if (r7 == r3) goto L1e
                r3 = 3
                if (r7 == r3) goto L1c
                goto L21
            L1c:
                r7 = r0
                goto L22
            L1e:
                r7 = 127(0x7f, float:1.78E-43)
                goto L22
            L21:
                r7 = r2
            L22:
                if (r4 <= r1) goto L26
                r4 = r2
                goto L27
            L26:
                r4 = r0
            L27:
                if (r5 <= r1) goto L2b
                r5 = r2
                goto L2c
            L2b:
                r5 = r0
            L2c:
                if (r6 <= r1) goto L2f
                r0 = r2
            L2f:
                int r4 = android.graphics.Color.argb(r7, r4, r5, r0)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p371l6.Cea708Decoder.C3046b.m7217d(int, int, int, int):int");
        }

        /* renamed from: a */
        public void m7220a(char c) {
            if (c == '\n') {
                this.f13199a.add(m7219b());
                this.f13200b.clear();
                if (this.f13214p != -1) {
                    this.f13214p = 0;
                }
                if (this.f13215q != -1) {
                    this.f13215q = 0;
                }
                if (this.f13216r != -1) {
                    this.f13216r = 0;
                }
                if (this.f13218t != -1) {
                    this.f13218t = 0;
                }
                while (true) {
                    if ((this.f13209k && this.f13199a.size() >= this.f13208j) || this.f13199a.size() >= 15) {
                        this.f13199a.remove(0);
                    } else {
                        return;
                    }
                }
            } else {
                this.f13200b.append(c);
            }
        }

        /* renamed from: b */
        public SpannableString m7219b() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f13200b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f13214p != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f13214p, length, 33);
                }
                if (this.f13215q != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f13215q, length, 33);
                }
                if (this.f13216r != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f13217s), this.f13216r, length, 33);
                }
                if (this.f13218t != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f13219u), this.f13218t, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* renamed from: c */
        public void m7218c() {
            this.f13199a.clear();
            this.f13200b.clear();
            this.f13214p = -1;
            this.f13215q = -1;
            this.f13216r = -1;
            this.f13218t = -1;
            this.f13220v = 0;
        }

        /* renamed from: e */
        public boolean m7216e() {
            return !this.f13201c || (this.f13199a.isEmpty() && this.f13200b.length() == 0);
        }

        /* renamed from: f */
        public void m7215f() {
            m7218c();
            this.f13201c = false;
            this.f13202d = false;
            this.f13203e = 4;
            this.f13204f = false;
            this.f13205g = 0;
            this.f13206h = 0;
            this.f13207i = 0;
            this.f13208j = 15;
            this.f13209k = true;
            this.f13210l = 0;
            this.f13211m = 0;
            this.f13212n = 0;
            int i = f13196x;
            this.f13213o = i;
            this.f13217s = f13195w;
            this.f13219u = i;
        }

        /* renamed from: g */
        public void m7214g(boolean z, boolean z2) {
            if (this.f13214p != -1) {
                if (!z) {
                    this.f13200b.setSpan(new StyleSpan(2), this.f13214p, this.f13200b.length(), 33);
                    this.f13214p = -1;
                }
            } else if (z) {
                this.f13214p = this.f13200b.length();
            }
            if (this.f13215q != -1) {
                if (!z2) {
                    this.f13200b.setSpan(new UnderlineSpan(), this.f13215q, this.f13200b.length(), 33);
                    this.f13215q = -1;
                }
            } else if (z2) {
                this.f13215q = this.f13200b.length();
            }
        }

        /* renamed from: h */
        public void m7213h(int i, int i2) {
            if (!(this.f13216r == -1 || this.f13217s == i)) {
                this.f13200b.setSpan(new ForegroundColorSpan(this.f13217s), this.f13216r, this.f13200b.length(), 33);
            }
            if (i != f13195w) {
                this.f13216r = this.f13200b.length();
                this.f13217s = i;
            }
            if (!(this.f13218t == -1 || this.f13219u == i2)) {
                this.f13200b.setSpan(new BackgroundColorSpan(this.f13219u), this.f13218t, this.f13200b.length(), 33);
            }
            if (i2 != f13196x) {
                this.f13218t = this.f13200b.length();
                this.f13219u = i2;
            }
        }
    }

    /* compiled from: Cea708Decoder.java */
    /* renamed from: tencent.l6.d$c */
    /* loaded from: classes.dex */
    public static final class C3047c {

        /* renamed from: a */
        public final int f13221a;

        /* renamed from: b */
        public final int f13222b;

        /* renamed from: c */
        public final byte[] f13223c;

        /* renamed from: d */
        public int f13224d = 0;

        public C3047c(int i, int i2) {
            this.f13221a = i;
            this.f13222b = i2;
            this.f13223c = new byte[(i2 * 2) - 1];
        }
    }

    public Cea708Decoder(int i, List<byte[]> list) {
        this.f13179j = i == -1 ? 1 : i;
        if (!(list == null || (list.size() == 1 && list.get(0).length == 1 && list.get(0)[0] == 1))) {
        }
        this.f13180k = new C3046b[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.f13180k[i2] = new C3046b();
        }
        this.f13181l = this.f13180k[0];
    }

    @Override // tencent.p371l6.CeaDecoder
    /* renamed from: e */
    public Subtitle mo7211e() {
        List<Cue> list = this.f13182m;
        this.f13183n = list;
        Objects.requireNonNull(list);
        return new CeaSubtitle(list);
    }

    @Override // tencent.p371l6.CeaDecoder
    /* renamed from: f */
    public void mo7210f(SubtitleInputBuffer iVar) {
        ByteBuffer byteBuffer = iVar.f26955c;
        Objects.requireNonNull(byteBuffer);
        this.f13176g.m734C(byteBuffer.array(), byteBuffer.limit());
        while (this.f13176g.m730a() >= 3) {
            int t = this.f13176g.m711t() & 7;
            int i = t & 3;
            boolean z = false;
            boolean z2 = (t & 4) == 4;
            byte t2 = (byte) this.f13176g.m711t();
            byte t3 = (byte) this.f13176g.m711t();
            if (i == 2 || i == 3) {
                if (z2) {
                    if (i == 3) {
                        m7223j();
                        int i2 = (t2 & 192) >> 6;
                        int i3 = this.f13178i;
                        if (!(i3 == -1 || i2 == (i3 + 1) % 4)) {
                            m7221l();
                            Log.w("Cea708Decoder", outline.m3607q(71, "Sequence number discontinuity. previous=", this.f13178i, " current=", i2));
                        }
                        this.f13178i = i2;
                        int i4 = t2 & 63;
                        if (i4 == 0) {
                            i4 = 64;
                        }
                        C3047c cVar = new C3047c(i2, i4);
                        this.f13184o = cVar;
                        byte[] bArr = cVar.f13223c;
                        int i5 = cVar.f13224d;
                        cVar.f13224d = i5 + 1;
                        bArr[i5] = t3;
                    } else {
                        if (i == 2) {
                            z = true;
                        }
                        C5817h0.m2460f(z);
                        C3047c cVar2 = this.f13184o;
                        if (cVar2 == null) {
                            Log.e("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = cVar2.f13223c;
                            int i6 = cVar2.f13224d;
                            int i7 = i6 + 1;
                            cVar2.f13224d = i7;
                            bArr2[i6] = t2;
                            cVar2.f13224d = i7 + 1;
                            bArr2[i7] = t3;
                        }
                    }
                    C3047c cVar3 = this.f13184o;
                    if (cVar3.f13224d == (cVar3.f13222b * 2) - 1) {
                        m7223j();
                    }
                }
            }
        }
    }

    @Override // tencent.p371l6.CeaDecoder, tencent.p803z4.Decoder
    public void flush() {
        super.flush();
        this.f13182m = null;
        this.f13183n = null;
        this.f13185p = 0;
        this.f13181l = this.f13180k[0];
        m7221l();
        this.f13184o = null;
    }

    @Override // tencent.p371l6.CeaDecoder
    /* renamed from: h */
    public boolean mo7208h() {
        return this.f13182m != this.f13183n;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: j */
    public final void m7223j() {
        C3046b bVar;
        C3047c cVar = this.f13184o;
        if (cVar != null) {
            int i = cVar.f13224d;
            int i2 = (cVar.f13222b * 2) - 1;
            if (i != i2) {
                int i3 = cVar.f13221a;
                StringBuilder sb = new StringBuilder(115);
                sb.append("DtvCcPacket ended prematurely; size is ");
                sb.append(i2);
                sb.append(", but current index is ");
                sb.append(i);
                sb.append(" (sequence number ");
                sb.append(i3);
                sb.append(");");
                Log.d("Cea708Decoder", sb.toString());
            }
            ParsableBitArray a0Var = this.f13177h;
            C3047c cVar2 = this.f13184o;
            a0Var.m741k(cVar2.f13223c, cVar2.f13224d);
            int i4 = 3;
            int g = this.f13177h.m745g(3);
            int g2 = this.f13177h.m745g(5);
            int i5 = 7;
            int i6 = 6;
            if (g == 7) {
                this.f13177h.m738n(2);
                g = this.f13177h.m745g(6);
                if (g < 7) {
                    outline.m3624h0(44, "Invalid extended service number: ", g, "Cea708Decoder");
                }
            }
            if (g2 == 0) {
                if (g != 0) {
                    StringBuilder sb2 = new StringBuilder(59);
                    sb2.append("serviceNumber is non-zero (");
                    sb2.append(g);
                    sb2.append(") when blockSize is 0");
                    Log.w("Cea708Decoder", sb2.toString());
                }
            } else if (g == this.f13179j) {
                boolean z = false;
                while (this.f13177h.m750b() > 0) {
                    int g3 = this.f13177h.m745g(8);
                    if (g3 == 16) {
                        int g4 = this.f13177h.m745g(8);
                        if (g4 <= 31) {
                            if (g4 > 7) {
                                if (g4 <= 15) {
                                    this.f13177h.m738n(8);
                                } else if (g4 <= 23) {
                                    this.f13177h.m738n(16);
                                } else if (g4 <= 31) {
                                    this.f13177h.m738n(24);
                                }
                            }
                            i5 = 7;
                        } else {
                            if (g4 <= 127) {
                                if (g4 == 32) {
                                    this.f13181l.m7220a(' ');
                                } else if (g4 == 33) {
                                    this.f13181l.m7220a((char) 160);
                                } else if (g4 == 37) {
                                    this.f13181l.m7220a((char) 8230);
                                } else if (g4 == 42) {
                                    this.f13181l.m7220a((char) 352);
                                } else if (g4 == 44) {
                                    this.f13181l.m7220a((char) 338);
                                } else if (g4 == 63) {
                                    this.f13181l.m7220a((char) 376);
                                } else if (g4 == 57) {
                                    this.f13181l.m7220a((char) 8482);
                                } else if (g4 == 58) {
                                    this.f13181l.m7220a((char) 353);
                                } else if (g4 == 60) {
                                    this.f13181l.m7220a((char) 339);
                                } else if (g4 != 61) {
                                    switch (g4) {
                                        case 48:
                                            this.f13181l.m7220a((char) 9608);
                                            break;
                                        case 49:
                                            this.f13181l.m7220a((char) 8216);
                                            break;
                                        case 50:
                                            this.f13181l.m7220a((char) 8217);
                                            break;
                                        case 51:
                                            this.f13181l.m7220a((char) 8220);
                                            break;
                                        case 52:
                                            this.f13181l.m7220a((char) 8221);
                                            break;
                                        case 53:
                                            this.f13181l.m7220a((char) 8226);
                                            break;
                                        default:
                                            switch (g4) {
                                                case 118:
                                                    this.f13181l.m7220a((char) 8539);
                                                    break;
                                                case 119:
                                                    this.f13181l.m7220a((char) 8540);
                                                    break;
                                                case 120:
                                                    this.f13181l.m7220a((char) 8541);
                                                    break;
                                                case 121:
                                                    this.f13181l.m7220a((char) 8542);
                                                    break;
                                                case IjkMediaMeta.FF_PROFILE_H264_HIGH_422 /* 122 */:
                                                    this.f13181l.m7220a((char) 9474);
                                                    break;
                                                case 123:
                                                    this.f13181l.m7220a((char) 9488);
                                                    break;
                                                case 124:
                                                    this.f13181l.m7220a((char) 9492);
                                                    break;
                                                case 125:
                                                    this.f13181l.m7220a((char) 9472);
                                                    break;
                                                case 126:
                                                    this.f13181l.m7220a((char) 9496);
                                                    break;
                                                case 127:
                                                    this.f13181l.m7220a((char) 9484);
                                                    break;
                                                default:
                                                    outline.m3624h0(33, "Invalid G2 character: ", g4, "Cea708Decoder");
                                                    break;
                                            }
                                    }
                                } else {
                                    this.f13181l.m7220a((char) 8480);
                                }
                                z = true;
                            } else if (g4 > 159) {
                                i6 = 6;
                                if (g4 <= 255) {
                                    if (g4 == 160) {
                                        this.f13181l.m7220a((char) 13252);
                                    } else {
                                        outline.m3624h0(33, "Invalid G3 character: ", g4, "Cea708Decoder");
                                        this.f13181l.m7220a('_');
                                    }
                                    z = true;
                                } else {
                                    outline.m3624h0(37, "Invalid extended command: ", g4, "Cea708Decoder");
                                }
                                i5 = 7;
                            } else if (g4 <= 135) {
                                this.f13177h.m738n(32);
                            } else if (g4 <= 143) {
                                this.f13177h.m738n(40);
                            } else if (g4 <= 159) {
                                this.f13177h.m738n(2);
                                this.f13177h.m738n(this.f13177h.m745g(6) * 8);
                                i6 = 6;
                                i5 = 7;
                            }
                            i5 = 7;
                        }
                    } else if (g3 <= 31) {
                        if (g3 != 0) {
                            if (g3 == i4) {
                                this.f13182m = m7222k();
                            } else if (g3 != 8) {
                                switch (g3) {
                                    case 12:
                                        m7221l();
                                        break;
                                    case 13:
                                        this.f13181l.m7220a('\n');
                                        break;
                                    case 14:
                                        break;
                                    default:
                                        if (g3 < 17 || g3 > 23) {
                                            if (g3 < 24 || g3 > 31) {
                                                outline.m3624h0(31, "Invalid C0 command: ", g3, "Cea708Decoder");
                                                break;
                                            } else {
                                                outline.m3624h0(54, "Currently unsupported COMMAND_P16 Command: ", g3, "Cea708Decoder");
                                                this.f13177h.m738n(16);
                                                break;
                                            }
                                        } else {
                                            outline.m3624h0(55, "Currently unsupported COMMAND_EXT1 Command: ", g3, "Cea708Decoder");
                                            this.f13177h.m738n(8);
                                            break;
                                        }
                                }
                            } else {
                                C3046b bVar2 = this.f13181l;
                                int length = bVar2.f13200b.length();
                                if (length > 0) {
                                    bVar2.f13200b.delete(length - 1, length);
                                }
                            }
                        }
                    } else if (g3 <= 127) {
                        if (g3 == 127) {
                            this.f13181l.m7220a((char) 9835);
                        } else {
                            this.f13181l.m7220a((char) (g3 & NeuQuant.maxnetpos));
                        }
                        z = true;
                    } else {
                        if (g3 <= 159) {
                            switch (g3) {
                                case RecyclerView.AbstractC0155d0.FLAG_IGNORE /* 128 */:
                                case 129:
                                case 130:
                                case 131:
                                case 132:
                                case 133:
                                case 134:
                                case 135:
                                    z = true;
                                    int i7 = g3 - 128;
                                    if (this.f13185p != i7) {
                                        this.f13185p = i7;
                                        this.f13181l = this.f13180k[i7];
                                        break;
                                    }
                                    break;
                                case 136:
                                    z = true;
                                    for (int i8 = 1; i8 <= 8; i8++) {
                                        if (this.f13177h.m746f()) {
                                            this.f13180k[8 - i8].m7218c();
                                        }
                                    }
                                    break;
                                case 137:
                                    for (int i9 = 1; i9 <= 8; i9++) {
                                        if (this.f13177h.m746f()) {
                                            this.f13180k[8 - i9].f13202d = true;
                                        }
                                    }
                                    z = true;
                                    break;
                                case 138:
                                    for (int i10 = 1; i10 <= 8; i10++) {
                                        if (this.f13177h.m746f()) {
                                            this.f13180k[8 - i10].f13202d = false;
                                        }
                                    }
                                    z = true;
                                    break;
                                case 139:
                                    for (int i11 = 1; i11 <= 8; i11++) {
                                        if (this.f13177h.m746f()) {
                                            this.f13180k[8 - i11].f13202d = !bVar.f13202d;
                                        }
                                    }
                                    z = true;
                                    break;
                                case 140:
                                    for (int i12 = 1; i12 <= 8; i12++) {
                                        if (this.f13177h.m746f()) {
                                            this.f13180k[8 - i12].m7215f();
                                        }
                                    }
                                    z = true;
                                    break;
                                case 141:
                                    this.f13177h.m738n(8);
                                    z = true;
                                    break;
                                case 142:
                                    z = true;
                                    break;
                                case 143:
                                    m7221l();
                                    z = true;
                                    break;
                                case IjkMediaMeta.FF_PROFILE_H264_HIGH_444 /* 144 */:
                                    if (!this.f13181l.f13201c) {
                                        this.f13177h.m738n(16);
                                        i4 = 3;
                                        z = true;
                                        break;
                                    } else {
                                        this.f13177h.m745g(4);
                                        this.f13177h.m745g(2);
                                        this.f13177h.m745g(2);
                                        boolean f = this.f13177h.m746f();
                                        boolean f2 = this.f13177h.m746f();
                                        this.f13177h.m745g(3);
                                        this.f13177h.m745g(3);
                                        this.f13181l.m7214g(f, f2);
                                        i4 = 3;
                                        z = true;
                                    }
                                case 145:
                                    if (!this.f13181l.f13201c) {
                                        this.f13177h.m738n(24);
                                    } else {
                                        int d = C3046b.m7217d(this.f13177h.m745g(2), this.f13177h.m745g(2), this.f13177h.m745g(2), this.f13177h.m745g(2));
                                        int d2 = C3046b.m7217d(this.f13177h.m745g(2), this.f13177h.m745g(2), this.f13177h.m745g(2), this.f13177h.m745g(2));
                                        this.f13177h.m738n(2);
                                        C3046b.m7217d(this.f13177h.m745g(2), this.f13177h.m745g(2), this.f13177h.m745g(2), 0);
                                        this.f13181l.m7213h(d, d2);
                                    }
                                    i4 = 3;
                                    z = true;
                                    break;
                                case 146:
                                    if (!this.f13181l.f13201c) {
                                        this.f13177h.m738n(16);
                                    } else {
                                        this.f13177h.m738n(4);
                                        int g5 = this.f13177h.m745g(4);
                                        this.f13177h.m738n(2);
                                        this.f13177h.m745g(6);
                                        C3046b bVar3 = this.f13181l;
                                        if (bVar3.f13220v != g5) {
                                            bVar3.m7220a('\n');
                                        }
                                        bVar3.f13220v = g5;
                                    }
                                    i4 = 3;
                                    z = true;
                                    break;
                                case 147:
                                case 148:
                                case 149:
                                case 150:
                                default:
                                    z = true;
                                    Log.w("Cea708Decoder", outline.m3609p(31, "Invalid C1 command: ", g3));
                                    break;
                                case 151:
                                    if (!this.f13181l.f13201c) {
                                        this.f13177h.m738n(32);
                                    } else {
                                        int d3 = C3046b.m7217d(this.f13177h.m745g(2), this.f13177h.m745g(2), this.f13177h.m745g(2), this.f13177h.m745g(2));
                                        this.f13177h.m745g(2);
                                        C3046b.m7217d(this.f13177h.m745g(2), this.f13177h.m745g(2), this.f13177h.m745g(2), 0);
                                        this.f13177h.m746f();
                                        this.f13177h.m746f();
                                        this.f13177h.m745g(2);
                                        this.f13177h.m745g(2);
                                        int g6 = this.f13177h.m745g(2);
                                        this.f13177h.m738n(8);
                                        C3046b bVar4 = this.f13181l;
                                        bVar4.f13213o = d3;
                                        bVar4.f13210l = g6;
                                    }
                                    i4 = 3;
                                    z = true;
                                    break;
                                case 152:
                                case 153:
                                case 154:
                                case 155:
                                case 156:
                                case 157:
                                case 158:
                                case 159:
                                    int i13 = g3 - 152;
                                    C3046b bVar5 = this.f13180k[i13];
                                    this.f13177h.m738n(2);
                                    boolean f3 = this.f13177h.m746f();
                                    boolean f4 = this.f13177h.m746f();
                                    this.f13177h.m746f();
                                    int g7 = this.f13177h.m745g(i4);
                                    boolean f5 = this.f13177h.m746f();
                                    int g8 = this.f13177h.m745g(i5);
                                    int g9 = this.f13177h.m745g(8);
                                    int g10 = this.f13177h.m745g(4);
                                    int g11 = this.f13177h.m745g(4);
                                    this.f13177h.m738n(2);
                                    this.f13177h.m745g(i6);
                                    this.f13177h.m738n(2);
                                    int g12 = this.f13177h.m745g(i4);
                                    int g13 = this.f13177h.m745g(i4);
                                    bVar5.f13201c = true;
                                    bVar5.f13202d = f3;
                                    bVar5.f13209k = f4;
                                    bVar5.f13203e = g7;
                                    bVar5.f13204f = f5;
                                    bVar5.f13205g = g8;
                                    bVar5.f13206h = g9;
                                    bVar5.f13207i = g10;
                                    int i14 = g11 + 1;
                                    if (bVar5.f13208j != i14) {
                                        bVar5.f13208j = i14;
                                        while (true) {
                                            if ((f4 && bVar5.f13199a.size() >= bVar5.f13208j) || bVar5.f13199a.size() >= 15) {
                                                bVar5.f13199a.remove(0);
                                            }
                                        }
                                    }
                                    if (!(g12 == 0 || bVar5.f13211m == g12)) {
                                        bVar5.f13211m = g12;
                                        int i15 = g12 - 1;
                                        int i16 = C3046b.f13191D[i15];
                                        boolean z2 = C3046b.f13190C[i15];
                                        int i17 = C3046b.f13188A[i15];
                                        int i18 = C3046b.f13189B[i15];
                                        int i19 = C3046b.f13198z[i15];
                                        bVar5.f13213o = i16;
                                        bVar5.f13210l = i19;
                                    }
                                    if (!(g13 == 0 || bVar5.f13212n == g13)) {
                                        bVar5.f13212n = g13;
                                        int i20 = g13 - 1;
                                        int i21 = C3046b.f13193F[i20];
                                        int i22 = C3046b.f13192E[i20];
                                        bVar5.m7214g(false, false);
                                        bVar5.m7213h(C3046b.f13195w, C3046b.f13194G[i20]);
                                    }
                                    if (this.f13185p != i13) {
                                        this.f13185p = i13;
                                        this.f13181l = this.f13180k[i13];
                                    }
                                    i4 = 3;
                                    z = true;
                                    break;
                            }
                        } else {
                            z = true;
                            if (g3 <= 255) {
                                this.f13181l.m7220a((char) (g3 & NeuQuant.maxnetpos));
                            } else {
                                outline.m3624h0(33, "Invalid base command: ", g3, "Cea708Decoder");
                            }
                        }
                        i5 = 7;
                    }
                    i6 = 6;
                }
                if (z) {
                    this.f13182m = m7222k();
                }
            }
            this.f13184o = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c1  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<tencent.p340k6.Cue> m7222k() {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p371l6.Cea708Decoder.m7222k():java.util.List");
    }

    /* renamed from: l */
    public final void m7221l() {
        for (int i = 0; i < 8; i++) {
            this.f13180k[i].m7215f();
        }
    }
}
