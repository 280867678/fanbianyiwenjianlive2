package e.j.a.a.s0.l;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.alibaba.fastjson.asm.Opcodes;
import com.tencent.smtt.sdk.TbsListener;
import e.j.a.a.s0.h;
import e.j.a.a.w0.e;
import e.j.a.a.w0.o;
import e.j.a.a.w0.u;
import e.j.a.a.w0.v;
import io.agora.rtc.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: Cea708Decoder.java */
/* loaded from: classes.dex */
public final class c extends e {

    /* renamed from: g  reason: collision with root package name */
    public final v f10410g = new v();

    /* renamed from: h  reason: collision with root package name */
    public final u f10411h = new u();

    /* renamed from: i  reason: collision with root package name */
    public final int f10412i;
    public final a[] j;
    public a k;
    public List<e.j.a.a.s0.b> l;
    public List<e.j.a.a.s0.b> m;
    public b n;
    public int o;

    /* compiled from: Cea708Decoder.java */
    /* loaded from: classes.dex */
    public static final class a {
        public static final int[] D;
        public static final int[] G;

        /* renamed from: a  reason: collision with root package name */
        public final List<SpannableString> f10413a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        public final SpannableStringBuilder f10414b = new SpannableStringBuilder();

        /* renamed from: c  reason: collision with root package name */
        public boolean f10415c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f10416d;

        /* renamed from: e  reason: collision with root package name */
        public int f10417e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f10418f;

        /* renamed from: g  reason: collision with root package name */
        public int f10419g;

        /* renamed from: h  reason: collision with root package name */
        public int f10420h;

        /* renamed from: i  reason: collision with root package name */
        public int f10421i;
        public int j;
        public boolean k;
        public int l;
        public int m;
        public int n;
        public int o;
        public int p;
        public int q;
        public int r;
        public int s;
        public int t;
        public int u;
        public int v;
        public static final int w = a(2, 2, 2, 0);
        public static final int x = a(0, 0, 0, 0);
        public static final int y = a(0, 0, 0, 3);
        public static final int[] z = {0, 0, 0, 0, 0, 2, 0};
        public static final int[] A = {0, 0, 0, 0, 0, 0, 2};
        public static final int[] B = {3, 3, 3, 3, 3, 3, 1};
        public static final boolean[] C = {false, false, false, true, true, true, false};
        public static final int[] E = {0, 1, 2, 3, 4, 3, 4};
        public static final int[] F = {0, 0, 0, 0, 0, 3, 3};

        static {
            int i2 = x;
            int i3 = y;
            D = new int[]{i2, i3, i2, i2, i3, i2, i2};
            G = new int[]{i2, i2, i2, i2, i2, i3, i3};
        }

        public a() {
            h();
        }

        public void a(boolean z2) {
            this.f10416d = z2;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x009f  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00a1  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00ad  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public e.j.a.a.s0.l.b b() {
            /*
                Method dump skipped, instructions count: 196
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.s0.l.c.a.b():e.j.a.a.s0.l.b");
        }

        public SpannableString c() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f10414b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.p != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.p, length, 33);
                }
                if (this.q != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.q, length, 33);
                }
                if (this.r != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.s), this.r, length, 33);
                }
                if (this.t != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.u), this.t, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public void d() {
            this.f10413a.clear();
            this.f10414b.clear();
            this.p = -1;
            this.q = -1;
            this.r = -1;
            this.t = -1;
            this.v = 0;
        }

        public boolean e() {
            return this.f10415c;
        }

        public boolean f() {
            return !e() || (this.f10413a.isEmpty() && this.f10414b.length() == 0);
        }

        public boolean g() {
            return this.f10416d;
        }

        public void h() {
            d();
            this.f10415c = false;
            this.f10416d = false;
            this.f10417e = 4;
            this.f10418f = false;
            this.f10419g = 0;
            this.f10420h = 0;
            this.f10421i = 0;
            this.j = 15;
            this.k = true;
            this.l = 0;
            this.m = 0;
            this.n = 0;
            int i2 = x;
            this.o = i2;
            this.s = w;
            this.u = i2;
        }

        public void a(boolean z2, boolean z3, boolean z4, int i2, boolean z5, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            this.f10415c = true;
            this.f10416d = z2;
            this.k = z3;
            this.f10417e = i2;
            this.f10418f = z5;
            this.f10419g = i3;
            this.f10420h = i4;
            this.f10421i = i7;
            int i10 = i5 + 1;
            if (this.j != i10) {
                this.j = i10;
                while (true) {
                    if ((!z3 || this.f10413a.size() < this.j) && this.f10413a.size() < 15) {
                        break;
                    }
                    this.f10413a.remove(0);
                }
            }
            if (!(i8 == 0 || this.m == i8)) {
                this.m = i8;
                int i11 = i8 - 1;
                a(D[i11], y, C[i11], 0, A[i11], B[i11], z[i11]);
            }
            if (i9 != 0 && this.n != i9) {
                this.n = i9;
                int i12 = i9 - 1;
                a(0, 1, 1, false, false, F[i12], E[i12]);
                a(w, G[i12], x);
            }
        }

        public void a(int i2, int i3, boolean z2, int i4, int i5, int i6, int i7) {
            this.o = i2;
            this.l = i7;
        }

        public static int b(int i2, int i3, int i4) {
            return a(i2, i3, i4, 0);
        }

        public void a(int i2, int i3, int i4, boolean z2, boolean z3, int i5, int i6) {
            if (this.p != -1) {
                if (!z2) {
                    this.f10414b.setSpan(new StyleSpan(2), this.p, this.f10414b.length(), 33);
                    this.p = -1;
                }
            } else if (z2) {
                this.p = this.f10414b.length();
            }
            if (this.q != -1) {
                if (!z3) {
                    this.f10414b.setSpan(new UnderlineSpan(), this.q, this.f10414b.length(), 33);
                    this.q = -1;
                }
            } else if (z3) {
                this.q = this.f10414b.length();
            }
        }

        public void a(int i2, int i3, int i4) {
            int i5;
            int i6;
            if (!(this.r == -1 || (i6 = this.s) == i2)) {
                this.f10414b.setSpan(new ForegroundColorSpan(i6), this.r, this.f10414b.length(), 33);
            }
            if (i2 != w) {
                this.r = this.f10414b.length();
                this.s = i2;
            }
            if (!(this.t == -1 || (i5 = this.u) == i3)) {
                this.f10414b.setSpan(new BackgroundColorSpan(i5), this.t, this.f10414b.length(), 33);
            }
            if (i3 != x) {
                this.t = this.f10414b.length();
                this.u = i3;
            }
        }

        public void a(int i2, int i3) {
            if (this.v != i2) {
                a('\n');
            }
            this.v = i2;
        }

        public void a() {
            int length = this.f10414b.length();
            if (length > 0) {
                this.f10414b.delete(length - 1, length);
            }
        }

        public void a(char c2) {
            if (c2 == '\n') {
                this.f10413a.add(c());
                this.f10414b.clear();
                if (this.p != -1) {
                    this.p = 0;
                }
                if (this.q != -1) {
                    this.q = 0;
                }
                if (this.r != -1) {
                    this.r = 0;
                }
                if (this.t != -1) {
                    this.t = 0;
                }
                while (true) {
                    if ((this.k && this.f10413a.size() >= this.j) || this.f10413a.size() >= 15) {
                        this.f10413a.remove(0);
                    } else {
                        return;
                    }
                }
            } else {
                this.f10414b.append(c2);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static int a(int r4, int r5, int r6, int r7) {
            /*
                r0 = 4
                r1 = 0
                e.j.a.a.w0.e.a(r4, r1, r0)
                e.j.a.a.w0.e.a(r5, r1, r0)
                e.j.a.a.w0.e.a(r6, r1, r0)
                e.j.a.a.w0.e.a(r7, r1, r0)
                r0 = 1
                r2 = 255(0xff, float:3.57E-43)
                if (r7 == 0) goto L_0x001b
                if (r7 == r0) goto L_0x001b
                r3 = 2
                if (r7 == r3) goto L_0x0020
                r3 = 3
                if (r7 == r3) goto L_0x001e
            L_0x001b:
                r7 = 255(0xff, float:3.57E-43)
                goto L_0x0022
            L_0x001e:
                r7 = 0
                goto L_0x0022
            L_0x0020:
                r7 = 127(0x7f, float:1.78E-43)
            L_0x0022:
                if (r4 <= r0) goto L_0x0027
                r4 = 255(0xff, float:3.57E-43)
                goto L_0x0028
            L_0x0027:
                r4 = 0
            L_0x0028:
                if (r5 <= r0) goto L_0x002d
                r5 = 255(0xff, float:3.57E-43)
                goto L_0x002e
            L_0x002d:
                r5 = 0
            L_0x002e:
                if (r6 <= r0) goto L_0x0032
                r1 = 255(0xff, float:3.57E-43)
            L_0x0032:
                int r4 = android.graphics.Color.argb(r7, r4, r5, r1)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.s0.l.c.a.a(int, int, int, int):int");
        }
    }

    /* compiled from: Cea708Decoder.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f10422a;

        /* renamed from: b  reason: collision with root package name */
        public final int f10423b;

        /* renamed from: c  reason: collision with root package name */
        public final byte[] f10424c;

        /* renamed from: d  reason: collision with root package name */
        public int f10425d = 0;

        public b(int i2, int i3) {
            this.f10422a = i2;
            this.f10423b = i3;
            this.f10424c = new byte[(i3 * 2) - 1];
        }
    }

    public c(int i2, List<byte[]> list) {
        this.f10412i = i2 == -1 ? 1 : i2;
        this.j = new a[8];
        for (int i3 = 0; i3 < 8; i3++) {
            this.j[i3] = new a();
        }
        this.k = this.j[0];
        l();
    }

    @Override // e.j.a.a.s0.l.e
    public void a(h hVar) {
        this.f10410g.a(hVar.f9096d.array(), hVar.f9096d.limit());
        while (this.f10410g.a() >= 3) {
            int u = this.f10410g.u() & 7;
            int i2 = u & 3;
            boolean z = false;
            boolean z2 = (u & 4) == 4;
            byte u2 = (byte) this.f10410g.u();
            byte u3 = (byte) this.f10410g.u();
            if (i2 == 2 || i2 == 3) {
                if (z2) {
                    if (i2 == 3) {
                        e();
                        int i3 = (u2 & 192) >> 6;
                        int i4 = u2 & 63;
                        if (i4 == 0) {
                            i4 = 64;
                        }
                        this.n = new b(i3, i4);
                        b bVar = this.n;
                        byte[] bArr = bVar.f10424c;
                        int i5 = bVar.f10425d;
                        bVar.f10425d = i5 + 1;
                        bArr[i5] = u3;
                    } else {
                        if (i2 == 2) {
                            z = true;
                        }
                        e.a(z);
                        b bVar2 = this.n;
                        if (bVar2 == null) {
                            o.b("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = bVar2.f10424c;
                            int i6 = bVar2.f10425d;
                            bVar2.f10425d = i6 + 1;
                            bArr2[i6] = u2;
                            int i7 = bVar2.f10425d;
                            bVar2.f10425d = i7 + 1;
                            bArr2[i7] = u3;
                        }
                    }
                    b bVar3 = this.n;
                    if (bVar3.f10425d == (bVar3.f10423b * 2) - 1) {
                        e();
                    }
                }
            }
        }
    }

    public final void b(int i2) {
        a aVar;
        int i3 = 1;
        switch (i2) {
            case 128:
            case Constants.ERR_WATERMARK_READ /* 129 */:
            case Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED /* 130 */:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
                int i4 = i2 - 128;
                if (this.o != i4) {
                    this.o = i4;
                    this.k = this.j[i4];
                    return;
                }
                return;
            case 136:
                while (i3 <= 8) {
                    if (this.f10411h.f()) {
                        this.j[8 - i3].d();
                    }
                    i3++;
                }
                return;
            case 137:
                for (int i5 = 1; i5 <= 8; i5++) {
                    if (this.f10411h.f()) {
                        this.j[8 - i5].a(true);
                    }
                }
                return;
            case 138:
                while (i3 <= 8) {
                    if (this.f10411h.f()) {
                        this.j[8 - i3].a(false);
                    }
                    i3++;
                }
                return;
            case 139:
                for (int i6 = 1; i6 <= 8; i6++) {
                    if (this.f10411h.f()) {
                        this.j[8 - i6].a(!aVar.g());
                    }
                }
                return;
            case TbsListener.ErrorCode.NEEDDOWNLOAD_1 /* 140 */:
                while (i3 <= 8) {
                    if (this.f10411h.f()) {
                        this.j[8 - i3].h();
                    }
                    i3++;
                }
                return;
            case TbsListener.ErrorCode.NEEDDOWNLOAD_2 /* 141 */:
                this.f10411h.c(8);
                return;
            case TbsListener.ErrorCode.NEEDDOWNLOAD_3 /* 142 */:
                return;
            case TbsListener.ErrorCode.NEEDDOWNLOAD_4 /* 143 */:
                l();
                return;
            case 144:
                if (!this.k.e()) {
                    this.f10411h.c(16);
                    return;
                } else {
                    g();
                    return;
                }
            case TbsListener.ErrorCode.NEEDDOWNLOAD_6 /* 145 */:
                if (!this.k.e()) {
                    this.f10411h.c(24);
                    return;
                } else {
                    h();
                    return;
                }
            case TbsListener.ErrorCode.NEEDDOWNLOAD_7 /* 146 */:
                if (!this.k.e()) {
                    this.f10411h.c(16);
                    return;
                } else {
                    i();
                    return;
                }
            case TbsListener.ErrorCode.NEEDDOWNLOAD_8 /* 147 */:
            case 148:
            case 149:
            case 150:
            default:
                o.d("Cea708Decoder", "Invalid C1 command: " + i2);
                return;
            case 151:
                if (!this.k.e()) {
                    this.f10411h.c(32);
                    return;
                } else {
                    j();
                    return;
                }
            case Constants.ERR_PUBLISH_STREAM_NUM_REACH_LIMIT /* 152 */:
            case 153:
            case 154:
            case Constants.ERR_PUBLISH_STREAM_NOT_FOUND /* 155 */:
            case Constants.ERR_PUBLISH_STREAM_FORMAT_NOT_SUPPORTED /* 156 */:
            case 157:
            case Opcodes.IFLE /* 158 */:
            case Opcodes.IF_ICMPEQ /* 159 */:
                int i7 = i2 - 152;
                e(i7);
                if (this.o != i7) {
                    this.o = i7;
                    this.k = this.j[i7];
                    return;
                }
                return;
        }
    }

    @Override // e.j.a.a.s0.l.e
    public e.j.a.a.s0.e c() {
        List<e.j.a.a.s0.b> list = this.l;
        this.m = list;
        return new f(list);
    }

    @Override // e.j.a.a.s0.l.e
    public boolean d() {
        return this.l != this.m;
    }

    public final void e() {
        if (this.n != null) {
            k();
            this.n = null;
        }
    }

    public final void f(int i2) {
        if (i2 == 127) {
            this.k.a((char) 9835);
        } else {
            this.k.a((char) (i2 & 255));
        }
    }

    @Override // e.j.a.a.s0.l.e, e.j.a.a.j0.c
    public void flush() {
        super.flush();
        this.l = null;
        this.m = null;
        this.o = 0;
        this.k = this.j[this.o];
        l();
        this.n = null;
    }

    public final void g(int i2) {
        this.k.a((char) (i2 & 255));
    }

    public final void h(int i2) {
        if (i2 == 32) {
            this.k.a(' ');
        } else if (i2 == 33) {
            this.k.a((char) 160);
        } else if (i2 == 37) {
            this.k.a((char) 8230);
        } else if (i2 == 42) {
            this.k.a((char) 352);
        } else if (i2 == 44) {
            this.k.a((char) 338);
        } else if (i2 == 63) {
            this.k.a((char) 376);
        } else if (i2 == 57) {
            this.k.a((char) 8482);
        } else if (i2 == 58) {
            this.k.a((char) 353);
        } else if (i2 == 60) {
            this.k.a((char) 339);
        } else if (i2 != 61) {
            switch (i2) {
                case 48:
                    this.k.a((char) 9608);
                    return;
                case 49:
                    this.k.a((char) 8216);
                    return;
                case 50:
                    this.k.a((char) 8217);
                    return;
                case 51:
                    this.k.a((char) 8220);
                    return;
                case 52:
                    this.k.a((char) 8221);
                    return;
                case 53:
                    this.k.a((char) 8226);
                    return;
                default:
                    switch (i2) {
                        case 118:
                            this.k.a((char) 8539);
                            return;
                        case 119:
                            this.k.a((char) 8540);
                            return;
                        case 120:
                            this.k.a((char) 8541);
                            return;
                        case 121:
                            this.k.a((char) 8542);
                            return;
                        case 122:
                            this.k.a((char) 9474);
                            return;
                        case 123:
                            this.k.a((char) 9488);
                            return;
                        case 124:
                            this.k.a((char) 9492);
                            return;
                        case 125:
                            this.k.a((char) 9472);
                            return;
                        case 126:
                            this.k.a((char) 9496);
                            return;
                        case 127:
                            this.k.a((char) 9484);
                            return;
                        default:
                            o.d("Cea708Decoder", "Invalid G2 character: " + i2);
                            return;
                    }
            }
        } else {
            this.k.a((char) 8480);
        }
    }

    public final void i(int i2) {
        if (i2 == 160) {
            this.k.a((char) 13252);
            return;
        }
        o.d("Cea708Decoder", "Invalid G3 character: " + i2);
        this.k.a('_');
    }

    public final void j() {
        int a2 = a.a(this.f10411h.a(2), this.f10411h.a(2), this.f10411h.a(2), this.f10411h.a(2));
        int a3 = this.f10411h.a(2);
        int b2 = a.b(this.f10411h.a(2), this.f10411h.a(2), this.f10411h.a(2));
        if (this.f10411h.f()) {
            a3 |= 4;
        }
        boolean f2 = this.f10411h.f();
        int a4 = this.f10411h.a(2);
        int a5 = this.f10411h.a(2);
        int a6 = this.f10411h.a(2);
        this.f10411h.c(8);
        this.k.a(a2, b2, f2, a3, a4, a5, a6);
    }

    public final void k() {
        b bVar = this.n;
        int i2 = bVar.f10425d;
        if (i2 != (bVar.f10423b * 2) - 1) {
            o.d("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.n.f10423b * 2) - 1) + ", but current index is " + this.n.f10425d + " (sequence number " + this.n.f10422a + "); ignoring packet");
            return;
        }
        this.f10411h.a(bVar.f10424c, i2);
        int a2 = this.f10411h.a(3);
        int a3 = this.f10411h.a(5);
        if (a2 == 7) {
            this.f10411h.c(2);
            a2 = this.f10411h.a(6);
            if (a2 < 7) {
                o.d("Cea708Decoder", "Invalid extended service number: " + a2);
            }
        }
        if (a3 == 0) {
            if (a2 != 0) {
                o.d("Cea708Decoder", "serviceNumber is non-zero (" + a2 + ") when blockSize is 0");
            }
        } else if (a2 == this.f10412i) {
            boolean z = false;
            while (this.f10411h.b() > 0) {
                int a4 = this.f10411h.a(8);
                if (a4 == 16) {
                    int a5 = this.f10411h.a(8);
                    if (a5 <= 31) {
                        c(a5);
                    } else {
                        if (a5 <= 127) {
                            h(a5);
                        } else if (a5 <= 159) {
                            d(a5);
                        } else if (a5 <= 255) {
                            i(a5);
                        } else {
                            o.d("Cea708Decoder", "Invalid extended command: " + a5);
                        }
                        z = true;
                    }
                } else if (a4 <= 31) {
                    a(a4);
                } else {
                    if (a4 <= 127) {
                        f(a4);
                    } else if (a4 <= 159) {
                        b(a4);
                    } else if (a4 <= 255) {
                        g(a4);
                    } else {
                        o.d("Cea708Decoder", "Invalid base command: " + a4);
                    }
                    z = true;
                }
            }
            if (z) {
                this.l = f();
            }
        }
    }

    public final void l() {
        for (int i2 = 0; i2 < 8; i2++) {
            this.j[i2].h();
        }
    }

    public final void d(int i2) {
        if (i2 <= 135) {
            this.f10411h.c(32);
        } else if (i2 <= 143) {
            this.f10411h.c(40);
        } else if (i2 <= 159) {
            this.f10411h.c(2);
            this.f10411h.c(this.f10411h.a(6) * 8);
        }
    }

    public final void g() {
        this.k.a(this.f10411h.a(4), this.f10411h.a(2), this.f10411h.a(2), this.f10411h.f(), this.f10411h.f(), this.f10411h.a(3), this.f10411h.a(3));
    }

    public final void c(int i2) {
        if (i2 > 7) {
            if (i2 <= 15) {
                this.f10411h.c(8);
            } else if (i2 <= 23) {
                this.f10411h.c(16);
            } else if (i2 <= 31) {
                this.f10411h.c(24);
            }
        }
    }

    public final List<e.j.a.a.s0.b> f() {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 8; i2++) {
            if (!this.j[i2].f() && this.j[i2].g()) {
                arrayList.add(this.j[i2].b());
            }
        }
        Collections.sort(arrayList);
        return Collections.unmodifiableList(arrayList);
    }

    public final void e(int i2) {
        a aVar = this.j[i2];
        this.f10411h.c(2);
        boolean f2 = this.f10411h.f();
        boolean f3 = this.f10411h.f();
        boolean f4 = this.f10411h.f();
        int a2 = this.f10411h.a(3);
        boolean f5 = this.f10411h.f();
        int a3 = this.f10411h.a(7);
        int a4 = this.f10411h.a(8);
        int a5 = this.f10411h.a(4);
        int a6 = this.f10411h.a(4);
        this.f10411h.c(2);
        int a7 = this.f10411h.a(6);
        this.f10411h.c(2);
        aVar.a(f2, f3, f4, a2, f5, a3, a4, a6, a7, a5, this.f10411h.a(3), this.f10411h.a(3));
    }

    public final void i() {
        this.f10411h.c(4);
        int a2 = this.f10411h.a(4);
        this.f10411h.c(2);
        this.k.a(a2, this.f10411h.a(6));
    }

    public final void a(int i2) {
        if (i2 == 0) {
            return;
        }
        if (i2 == 3) {
            this.l = f();
        } else if (i2 != 8) {
            switch (i2) {
                case 12:
                    l();
                    return;
                case 13:
                    this.k.a('\n');
                    return;
                case 14:
                    return;
                default:
                    if (i2 >= 17 && i2 <= 23) {
                        o.d("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i2);
                        this.f10411h.c(8);
                        return;
                    } else if (i2 < 24 || i2 > 31) {
                        o.d("Cea708Decoder", "Invalid C0 command: " + i2);
                        return;
                    } else {
                        o.d("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i2);
                        this.f10411h.c(16);
                        return;
                    }
            }
        } else {
            this.k.a();
        }
    }

    public final void h() {
        int a2 = a.a(this.f10411h.a(2), this.f10411h.a(2), this.f10411h.a(2), this.f10411h.a(2));
        int a3 = a.a(this.f10411h.a(2), this.f10411h.a(2), this.f10411h.a(2), this.f10411h.a(2));
        this.f10411h.c(2);
        this.k.a(a2, a3, a.b(this.f10411h.a(2), this.f10411h.a(2), this.f10411h.a(2)));
    }
}
