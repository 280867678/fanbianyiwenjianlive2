package p067e.p170j.p171a.p172a.p205s0.p206l;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.alibaba.fastjson.asm.Opcodes;
import com.tencent.smtt.sdk.TbsListener;
import io.agora.rtc.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.p205s0.Cue;
import p067e.p170j.p171a.p172a.p205s0.Subtitle;
import p067e.p170j.p171a.p172a.p205s0.SubtitleInputBuffer;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.ParsableBitArray;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.s0.l.c */
/* loaded from: classes.dex */
public final class Cea708Decoder extends CeaDecoder {

    /* renamed from: g */
    public final ParsableByteArray f15795g = new ParsableByteArray();

    /* renamed from: h */
    public final ParsableBitArray f15796h = new ParsableBitArray();

    /* renamed from: i */
    public final int f15797i;

    /* renamed from: j */
    public final C4579a[] f15798j;

    /* renamed from: k */
    public C4579a f15799k;

    /* renamed from: l */
    public List<Cue> f15800l;

    /* renamed from: m */
    public List<Cue> f15801m;

    /* renamed from: n */
    public C4580b f15802n;

    /* renamed from: o */
    public int f15803o;

    /* compiled from: Cea708Decoder.java */
    /* renamed from: e.j.a.a.s0.l.c$a */
    /* loaded from: classes.dex */
    public static final class C4579a {

        /* renamed from: D */
        public static final int[] f15807D;

        /* renamed from: G */
        public static final int[] f15810G;

        /* renamed from: a */
        public final List<SpannableString> f15815a = new ArrayList();

        /* renamed from: b */
        public final SpannableStringBuilder f15816b = new SpannableStringBuilder();

        /* renamed from: c */
        public boolean f15817c;

        /* renamed from: d */
        public boolean f15818d;

        /* renamed from: e */
        public int f15819e;

        /* renamed from: f */
        public boolean f15820f;

        /* renamed from: g */
        public int f15821g;

        /* renamed from: h */
        public int f15822h;

        /* renamed from: i */
        public int f15823i;

        /* renamed from: j */
        public int f15824j;

        /* renamed from: k */
        public boolean f15825k;

        /* renamed from: l */
        public int f15826l;

        /* renamed from: m */
        public int f15827m;

        /* renamed from: n */
        public int f15828n;

        /* renamed from: o */
        public int f15829o;

        /* renamed from: p */
        public int f15830p;

        /* renamed from: q */
        public int f15831q;

        /* renamed from: r */
        public int f15832r;

        /* renamed from: s */
        public int f15833s;

        /* renamed from: t */
        public int f15834t;

        /* renamed from: u */
        public int f15835u;

        /* renamed from: v */
        public int f15836v;

        /* renamed from: w */
        public static final int f15811w = m6898a(2, 2, 2, 0);

        /* renamed from: x */
        public static final int f15812x = m6898a(0, 0, 0, 0);

        /* renamed from: y */
        public static final int f15813y = m6898a(0, 0, 0, 3);

        /* renamed from: z */
        public static final int[] f15814z = {0, 0, 0, 0, 0, 2, 0};

        /* renamed from: A */
        public static final int[] f15804A = {0, 0, 0, 0, 0, 0, 2};

        /* renamed from: B */
        public static final int[] f15805B = {3, 3, 3, 3, 3, 3, 1};

        /* renamed from: C */
        public static final boolean[] f15806C = {false, false, false, true, true, true, false};

        /* renamed from: E */
        public static final int[] f15808E = {0, 1, 2, 3, 4, 3, 4};

        /* renamed from: F */
        public static final int[] f15809F = {0, 0, 0, 0, 0, 3, 3};

        static {
            int i = f15812x;
            int i2 = f15813y;
            f15807D = new int[]{i, i2, i, i, i2, i, i};
            f15810G = new int[]{i, i, i, i, i, i2, i2};
        }

        public C4579a() {
            m6886h();
        }

        /* renamed from: a */
        public void m6895a(boolean z) {
            this.f15818d = z;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x009f  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00a1  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00ad  */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Cea708Cue m6893b() {
            Layout.Alignment alignment;
            float f;
            float f2;
            int i;
            int i2;
            int i3;
            int i4;
            if (m6888f()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            boolean z = false;
            for (int i5 = 0; i5 < this.f15815a.size(); i5++) {
                spannableStringBuilder.append((CharSequence) this.f15815a.get(i5));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m6891c());
            int i6 = this.f15826l;
            if (i6 != 0) {
                if (i6 == 1) {
                    alignment = Layout.Alignment.ALIGN_OPPOSITE;
                } else if (i6 == 2) {
                    alignment = Layout.Alignment.ALIGN_CENTER;
                } else if (i6 != 3) {
                    throw new IllegalArgumentException("Unexpected justification value: " + this.f15826l);
                }
                if (!this.f15820f) {
                    f2 = this.f15822h / 99.0f;
                    f = this.f15821g / 99.0f;
                } else {
                    f2 = this.f15822h / 209.0f;
                    f = this.f15821g / 74.0f;
                }
                float f3 = (f2 * 0.9f) + 0.05f;
                float f4 = (f * 0.9f) + 0.05f;
                i = this.f15823i;
                if (i % 3 != 0) {
                    i2 = 0;
                } else {
                    i2 = i % 3 == 1 ? 1 : 2;
                }
                i3 = this.f15823i;
                if (i3 / 3 != 0) {
                    i4 = 0;
                } else {
                    i4 = i3 / 3 == 1 ? 1 : 2;
                }
                if (this.f15829o != f15812x) {
                    z = true;
                }
                return new Cea708Cue(spannableStringBuilder, alignment, f4, 0, i2, f3, i4, Float.MIN_VALUE, z, this.f15829o, this.f15819e);
            }
            alignment = Layout.Alignment.ALIGN_NORMAL;
            if (!this.f15820f) {
            }
            float f32 = (f2 * 0.9f) + 0.05f;
            float f42 = (f * 0.9f) + 0.05f;
            i = this.f15823i;
            if (i % 3 != 0) {
            }
            i3 = this.f15823i;
            if (i3 / 3 != 0) {
            }
            if (this.f15829o != f15812x) {
            }
            return new Cea708Cue(spannableStringBuilder, alignment, f42, 0, i2, f32, i4, Float.MIN_VALUE, z, this.f15829o, this.f15819e);
        }

        /* renamed from: c */
        public SpannableString m6891c() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f15816b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f15830p != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f15830p, length, 33);
                }
                if (this.f15831q != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f15831q, length, 33);
                }
                if (this.f15832r != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f15833s), this.f15832r, length, 33);
                }
                if (this.f15834t != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f15835u), this.f15834t, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* renamed from: d */
        public void m6890d() {
            this.f15815a.clear();
            this.f15816b.clear();
            this.f15830p = -1;
            this.f15831q = -1;
            this.f15832r = -1;
            this.f15834t = -1;
            this.f15836v = 0;
        }

        /* renamed from: e */
        public boolean m6889e() {
            return this.f15817c;
        }

        /* renamed from: f */
        public boolean m6888f() {
            return !m6889e() || (this.f15815a.isEmpty() && this.f15816b.length() == 0);
        }

        /* renamed from: g */
        public boolean m6887g() {
            return this.f15818d;
        }

        /* renamed from: h */
        public void m6886h() {
            m6890d();
            this.f15817c = false;
            this.f15818d = false;
            this.f15819e = 4;
            this.f15820f = false;
            this.f15821g = 0;
            this.f15822h = 0;
            this.f15823i = 0;
            this.f15824j = 15;
            this.f15825k = true;
            this.f15826l = 0;
            this.f15827m = 0;
            this.f15828n = 0;
            int i = f15812x;
            this.f15829o = i;
            this.f15833s = f15811w;
            this.f15835u = i;
        }

        /* renamed from: a */
        public void m6894a(boolean z, boolean z2, boolean z3, int i, boolean z4, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.f15817c = true;
            this.f15818d = z;
            this.f15825k = z2;
            this.f15819e = i;
            this.f15820f = z4;
            this.f15821g = i2;
            this.f15822h = i3;
            this.f15823i = i6;
            int i9 = i4 + 1;
            if (this.f15824j != i9) {
                this.f15824j = i9;
                while (true) {
                    if ((!z2 || this.f15815a.size() < this.f15824j) && this.f15815a.size() < 15) {
                        break;
                    }
                    this.f15815a.remove(0);
                }
            }
            if (!(i7 == 0 || this.f15827m == i7)) {
                this.f15827m = i7;
                int i10 = i7 - 1;
                m6896a(f15807D[i10], f15813y, f15806C[i10], 0, f15804A[i10], f15805B[i10], f15814z[i10]);
            }
            if (i8 != 0 && this.f15828n != i8) {
                this.f15828n = i8;
                int i11 = i8 - 1;
                m6897a(0, 1, 1, false, false, f15809F[i11], f15808E[i11]);
                m6899a(f15811w, f15810G[i11], f15812x);
            }
        }

        /* renamed from: a */
        public void m6896a(int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
            this.f15829o = i;
            this.f15826l = i6;
        }

        /* renamed from: b */
        public static int m6892b(int i, int i2, int i3) {
            return m6898a(i, i2, i3, 0);
        }

        /* renamed from: a */
        public void m6897a(int i, int i2, int i3, boolean z, boolean z2, int i4, int i5) {
            if (this.f15830p != -1) {
                if (!z) {
                    this.f15816b.setSpan(new StyleSpan(2), this.f15830p, this.f15816b.length(), 33);
                    this.f15830p = -1;
                }
            } else if (z) {
                this.f15830p = this.f15816b.length();
            }
            if (this.f15831q != -1) {
                if (!z2) {
                    this.f15816b.setSpan(new UnderlineSpan(), this.f15831q, this.f15816b.length(), 33);
                    this.f15831q = -1;
                }
            } else if (z2) {
                this.f15831q = this.f15816b.length();
            }
        }

        /* renamed from: a */
        public void m6899a(int i, int i2, int i3) {
            int i4;
            int i5;
            if (!(this.f15832r == -1 || (i5 = this.f15833s) == i)) {
                this.f15816b.setSpan(new ForegroundColorSpan(i5), this.f15832r, this.f15816b.length(), 33);
            }
            if (i != f15811w) {
                this.f15832r = this.f15816b.length();
                this.f15833s = i;
            }
            if (!(this.f15834t == -1 || (i4 = this.f15835u) == i2)) {
                this.f15816b.setSpan(new BackgroundColorSpan(i4), this.f15834t, this.f15816b.length(), 33);
            }
            if (i2 != f15812x) {
                this.f15834t = this.f15816b.length();
                this.f15835u = i2;
            }
        }

        /* renamed from: a */
        public void m6900a(int i, int i2) {
            if (this.f15836v != i) {
                m6901a('\n');
            }
            this.f15836v = i;
        }

        /* renamed from: a */
        public void m6902a() {
            int length = this.f15816b.length();
            if (length > 0) {
                this.f15816b.delete(length - 1, length);
            }
        }

        /* renamed from: a */
        public void m6901a(char c) {
            if (c == '\n') {
                this.f15815a.add(m6891c());
                this.f15816b.clear();
                if (this.f15830p != -1) {
                    this.f15830p = 0;
                }
                if (this.f15831q != -1) {
                    this.f15831q = 0;
                }
                if (this.f15832r != -1) {
                    this.f15832r = 0;
                }
                if (this.f15834t != -1) {
                    this.f15834t = 0;
                }
                while (true) {
                    if ((this.f15825k && this.f15815a.size() >= this.f15824j) || this.f15815a.size() >= 15) {
                        this.f15815a.remove(0);
                    } else {
                        return;
                    }
                }
            } else {
                this.f15816b.append(c);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static int m6898a(int i, int i2, int i3, int i4) {
            int i5;
            int i6 = 0;
            Assertions.m6346a(i, 0, 4);
            Assertions.m6346a(i2, 0, 4);
            Assertions.m6346a(i3, 0, 4);
            Assertions.m6346a(i4, 0, 4);
            if (!(i4 == 0 || i4 == 1)) {
                if (i4 == 2) {
                    i5 = 127;
                } else if (i4 == 3) {
                    i5 = 0;
                }
                int i7 = i <= 1 ? 255 : 0;
                int i8 = i2 <= 1 ? 255 : 0;
                if (i3 > 1) {
                    i6 = 255;
                }
                return Color.argb(i5, i7, i8, i6);
            }
            i5 = 255;
            if (i <= 1) {
            }
            if (i2 <= 1) {
            }
            if (i3 > 1) {
            }
            return Color.argb(i5, i7, i8, i6);
        }
    }

    /* compiled from: Cea708Decoder.java */
    /* renamed from: e.j.a.a.s0.l.c$b */
    /* loaded from: classes.dex */
    public static final class C4580b {

        /* renamed from: a */
        public final int f15837a;

        /* renamed from: b */
        public final int f15838b;

        /* renamed from: c */
        public final byte[] f15839c;

        /* renamed from: d */
        public int f15840d = 0;

        public C4580b(int i, int i2) {
            this.f15837a = i;
            this.f15838b = i2;
            this.f15839c = new byte[(i2 * 2) - 1];
        }
    }

    public Cea708Decoder(int i, List<byte[]> list) {
        this.f15797i = i == -1 ? 1 : i;
        this.f15798j = new C4579a[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.f15798j[i2] = new C4579a();
        }
        this.f15799k = this.f15798j[0];
        m6903l();
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.p206l.CeaDecoder
    /* renamed from: a */
    public void mo6882a(SubtitleInputBuffer hVar) {
        this.f15795g.m6124a(hVar.f13668d.array(), hVar.f13668d.limit());
        while (this.f15795g.m6129a() >= 3) {
            int u = this.f15795g.m6098u() & 7;
            int i = u & 3;
            boolean z = false;
            boolean z2 = (u & 4) == 4;
            byte u2 = (byte) this.f15795g.m6098u();
            byte u3 = (byte) this.f15795g.m6098u();
            if (i == 2 || i == 3) {
                if (z2) {
                    if (i == 3) {
                        m6915e();
                        int i2 = (u2 & 192) >> 6;
                        int i3 = u2 & 63;
                        if (i3 == 0) {
                            i3 = 64;
                        }
                        this.f15802n = new C4580b(i2, i3);
                        C4580b bVar = this.f15802n;
                        byte[] bArr = bVar.f15839c;
                        int i4 = bVar.f15840d;
                        bVar.f15840d = i4 + 1;
                        bArr[i4] = u3;
                    } else {
                        if (i == 2) {
                            z = true;
                        }
                        Assertions.m6343a(z);
                        C4580b bVar2 = this.f15802n;
                        if (bVar2 == null) {
                            C4646o.m6185b("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = bVar2.f15839c;
                            int i5 = bVar2.f15840d;
                            bVar2.f15840d = i5 + 1;
                            bArr2[i5] = u2;
                            int i6 = bVar2.f15840d;
                            bVar2.f15840d = i6 + 1;
                            bArr2[i6] = u3;
                        }
                    }
                    C4580b bVar3 = this.f15802n;
                    if (bVar3.f15840d == (bVar3.f15838b * 2) - 1) {
                        m6915e();
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public final void m6918b(int i) {
        C4579a aVar;
        int i2 = 1;
        switch (i) {
            case 128:
            case Constants.ERR_WATERMARK_READ /* 129 */:
            case Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED /* 130 */:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
                int i3 = i - 128;
                if (this.f15803o != i3) {
                    this.f15803o = i3;
                    this.f15799k = this.f15798j[i3];
                    return;
                }
                return;
            case 136:
                while (i2 <= 8) {
                    if (this.f15796h.m6134f()) {
                        this.f15798j[8 - i2].m6890d();
                    }
                    i2++;
                }
                return;
            case 137:
                for (int i4 = 1; i4 <= 8; i4++) {
                    if (this.f15796h.m6134f()) {
                        this.f15798j[8 - i4].m6895a(true);
                    }
                }
                return;
            case 138:
                while (i2 <= 8) {
                    if (this.f15796h.m6134f()) {
                        this.f15798j[8 - i2].m6895a(false);
                    }
                    i2++;
                }
                return;
            case 139:
                for (int i5 = 1; i5 <= 8; i5++) {
                    if (this.f15796h.m6134f()) {
                        this.f15798j[8 - i5].m6895a(!aVar.m6887g());
                    }
                }
                return;
            case TbsListener.ErrorCode.NEEDDOWNLOAD_1 /* 140 */:
                while (i2 <= 8) {
                    if (this.f15796h.m6134f()) {
                        this.f15798j[8 - i2].m6886h();
                    }
                    i2++;
                }
                return;
            case TbsListener.ErrorCode.NEEDDOWNLOAD_2 /* 141 */:
                this.f15796h.m6138c(8);
                return;
            case TbsListener.ErrorCode.NEEDDOWNLOAD_3 /* 142 */:
                return;
            case TbsListener.ErrorCode.NEEDDOWNLOAD_4 /* 143 */:
                m6903l();
                return;
            case 144:
                if (!this.f15799k.m6889e()) {
                    this.f15796h.m6138c(16);
                    return;
                } else {
                    m6911g();
                    return;
                }
            case TbsListener.ErrorCode.NEEDDOWNLOAD_6 /* 145 */:
                if (!this.f15799k.m6889e()) {
                    this.f15796h.m6138c(24);
                    return;
                } else {
                    m6909h();
                    return;
                }
            case TbsListener.ErrorCode.NEEDDOWNLOAD_7 /* 146 */:
                if (!this.f15799k.m6889e()) {
                    this.f15796h.m6138c(16);
                    return;
                } else {
                    m6907i();
                    return;
                }
            case TbsListener.ErrorCode.NEEDDOWNLOAD_8 /* 147 */:
            case 148:
            case 149:
            case 150:
            default:
                C4646o.m6182d("Cea708Decoder", "Invalid C1 command: " + i);
                return;
            case 151:
                if (!this.f15799k.m6889e()) {
                    this.f15796h.m6138c(32);
                    return;
                } else {
                    m6905j();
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
                int i6 = i - 152;
                m6914e(i6);
                if (this.f15803o != i6) {
                    this.f15803o = i6;
                    this.f15799k = this.f15798j[i6];
                    return;
                }
                return;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.p206l.CeaDecoder
    /* renamed from: c */
    public Subtitle mo6876c() {
        List<Cue> list = this.f15800l;
        this.f15801m = list;
        return new CeaSubtitle(list);
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.p206l.CeaDecoder
    /* renamed from: d */
    public boolean mo6875d() {
        return this.f15800l != this.f15801m;
    }

    /* renamed from: e */
    public final void m6915e() {
        if (this.f15802n != null) {
            m6904k();
            this.f15802n = null;
        }
    }

    /* renamed from: f */
    public final void m6912f(int i) {
        if (i == 127) {
            this.f15799k.m6901a((char) 9835);
        } else {
            this.f15799k.m6901a((char) (i & 255));
        }
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.p206l.CeaDecoder, p067e.p170j.p171a.p172a.p175j0.Decoder
    public void flush() {
        super.flush();
        this.f15800l = null;
        this.f15801m = null;
        this.f15803o = 0;
        this.f15799k = this.f15798j[this.f15803o];
        m6903l();
        this.f15802n = null;
    }

    /* renamed from: g */
    public final void m6910g(int i) {
        this.f15799k.m6901a((char) (i & 255));
    }

    /* renamed from: h */
    public final void m6908h(int i) {
        if (i == 32) {
            this.f15799k.m6901a(' ');
        } else if (i == 33) {
            this.f15799k.m6901a((char) 160);
        } else if (i == 37) {
            this.f15799k.m6901a((char) 8230);
        } else if (i == 42) {
            this.f15799k.m6901a((char) 352);
        } else if (i == 44) {
            this.f15799k.m6901a((char) 338);
        } else if (i == 63) {
            this.f15799k.m6901a((char) 376);
        } else if (i == 57) {
            this.f15799k.m6901a((char) 8482);
        } else if (i == 58) {
            this.f15799k.m6901a((char) 353);
        } else if (i == 60) {
            this.f15799k.m6901a((char) 339);
        } else if (i != 61) {
            switch (i) {
                case 48:
                    this.f15799k.m6901a((char) 9608);
                    return;
                case 49:
                    this.f15799k.m6901a((char) 8216);
                    return;
                case 50:
                    this.f15799k.m6901a((char) 8217);
                    return;
                case 51:
                    this.f15799k.m6901a((char) 8220);
                    return;
                case 52:
                    this.f15799k.m6901a((char) 8221);
                    return;
                case 53:
                    this.f15799k.m6901a((char) 8226);
                    return;
                default:
                    switch (i) {
                        case 118:
                            this.f15799k.m6901a((char) 8539);
                            return;
                        case 119:
                            this.f15799k.m6901a((char) 8540);
                            return;
                        case 120:
                            this.f15799k.m6901a((char) 8541);
                            return;
                        case 121:
                            this.f15799k.m6901a((char) 8542);
                            return;
                        case 122:
                            this.f15799k.m6901a((char) 9474);
                            return;
                        case 123:
                            this.f15799k.m6901a((char) 9488);
                            return;
                        case 124:
                            this.f15799k.m6901a((char) 9492);
                            return;
                        case 125:
                            this.f15799k.m6901a((char) 9472);
                            return;
                        case 126:
                            this.f15799k.m6901a((char) 9496);
                            return;
                        case 127:
                            this.f15799k.m6901a((char) 9484);
                            return;
                        default:
                            C4646o.m6182d("Cea708Decoder", "Invalid G2 character: " + i);
                            return;
                    }
            }
        } else {
            this.f15799k.m6901a((char) 8480);
        }
    }

    /* renamed from: i */
    public final void m6906i(int i) {
        if (i == 160) {
            this.f15799k.m6901a((char) 13252);
            return;
        }
        C4646o.m6182d("Cea708Decoder", "Invalid G3 character: " + i);
        this.f15799k.m6901a('_');
    }

    /* renamed from: j */
    public final void m6905j() {
        int a = C4579a.m6898a(this.f15796h.m6148a(2), this.f15796h.m6148a(2), this.f15796h.m6148a(2), this.f15796h.m6148a(2));
        int a2 = this.f15796h.m6148a(2);
        int b = C4579a.m6892b(this.f15796h.m6148a(2), this.f15796h.m6148a(2), this.f15796h.m6148a(2));
        if (this.f15796h.m6134f()) {
            a2 |= 4;
        }
        boolean f = this.f15796h.m6134f();
        int a3 = this.f15796h.m6148a(2);
        int a4 = this.f15796h.m6148a(2);
        int a5 = this.f15796h.m6148a(2);
        this.f15796h.m6138c(8);
        this.f15799k.m6896a(a, b, f, a2, a3, a4, a5);
    }

    /* renamed from: k */
    public final void m6904k() {
        C4580b bVar = this.f15802n;
        int i = bVar.f15840d;
        if (i != (bVar.f15838b * 2) - 1) {
            C4646o.m6182d("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f15802n.f15838b * 2) - 1) + ", but current index is " + this.f15802n.f15840d + " (sequence number " + this.f15802n.f15837a + "); ignoring packet");
            return;
        }
        this.f15796h.m6144a(bVar.f15839c, i);
        int a = this.f15796h.m6148a(3);
        int a2 = this.f15796h.m6148a(5);
        if (a == 7) {
            this.f15796h.m6138c(2);
            a = this.f15796h.m6148a(6);
            if (a < 7) {
                C4646o.m6182d("Cea708Decoder", "Invalid extended service number: " + a);
            }
        }
        if (a2 == 0) {
            if (a != 0) {
                C4646o.m6182d("Cea708Decoder", "serviceNumber is non-zero (" + a + ") when blockSize is 0");
            }
        } else if (a == this.f15797i) {
            boolean z = false;
            while (this.f15796h.m6142b() > 0) {
                int a3 = this.f15796h.m6148a(8);
                if (a3 == 16) {
                    int a4 = this.f15796h.m6148a(8);
                    if (a4 <= 31) {
                        m6917c(a4);
                    } else {
                        if (a4 <= 127) {
                            m6908h(a4);
                        } else if (a4 <= 159) {
                            m6916d(a4);
                        } else if (a4 <= 255) {
                            m6906i(a4);
                        } else {
                            C4646o.m6182d("Cea708Decoder", "Invalid extended command: " + a4);
                        }
                        z = true;
                    }
                } else if (a3 <= 31) {
                    m6919a(a3);
                } else {
                    if (a3 <= 127) {
                        m6912f(a3);
                    } else if (a3 <= 159) {
                        m6918b(a3);
                    } else if (a3 <= 255) {
                        m6910g(a3);
                    } else {
                        C4646o.m6182d("Cea708Decoder", "Invalid base command: " + a3);
                    }
                    z = true;
                }
            }
            if (z) {
                this.f15800l = m6913f();
            }
        }
    }

    /* renamed from: l */
    public final void m6903l() {
        for (int i = 0; i < 8; i++) {
            this.f15798j[i].m6886h();
        }
    }

    /* renamed from: d */
    public final void m6916d(int i) {
        if (i <= 135) {
            this.f15796h.m6138c(32);
        } else if (i <= 143) {
            this.f15796h.m6138c(40);
        } else if (i <= 159) {
            this.f15796h.m6138c(2);
            this.f15796h.m6138c(this.f15796h.m6148a(6) * 8);
        }
    }

    /* renamed from: g */
    public final void m6911g() {
        this.f15799k.m6897a(this.f15796h.m6148a(4), this.f15796h.m6148a(2), this.f15796h.m6148a(2), this.f15796h.m6134f(), this.f15796h.m6134f(), this.f15796h.m6148a(3), this.f15796h.m6148a(3));
    }

    /* renamed from: c */
    public final void m6917c(int i) {
        if (i > 7) {
            if (i <= 15) {
                this.f15796h.m6138c(8);
            } else if (i <= 23) {
                this.f15796h.m6138c(16);
            } else if (i <= 31) {
                this.f15796h.m6138c(24);
            }
        }
    }

    /* renamed from: f */
    public final List<Cue> m6913f() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            if (!this.f15798j[i].m6888f() && this.f15798j[i].m6887g()) {
                arrayList.add(this.f15798j[i].m6893b());
            }
        }
        Collections.sort(arrayList);
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: e */
    public final void m6914e(int i) {
        C4579a aVar = this.f15798j[i];
        this.f15796h.m6138c(2);
        boolean f = this.f15796h.m6134f();
        boolean f2 = this.f15796h.m6134f();
        boolean f3 = this.f15796h.m6134f();
        int a = this.f15796h.m6148a(3);
        boolean f4 = this.f15796h.m6134f();
        int a2 = this.f15796h.m6148a(7);
        int a3 = this.f15796h.m6148a(8);
        int a4 = this.f15796h.m6148a(4);
        int a5 = this.f15796h.m6148a(4);
        this.f15796h.m6138c(2);
        int a6 = this.f15796h.m6148a(6);
        this.f15796h.m6138c(2);
        aVar.m6894a(f, f2, f3, a, f4, a2, a3, a5, a6, a4, this.f15796h.m6148a(3), this.f15796h.m6148a(3));
    }

    /* renamed from: i */
    public final void m6907i() {
        this.f15796h.m6138c(4);
        int a = this.f15796h.m6148a(4);
        this.f15796h.m6138c(2);
        this.f15799k.m6900a(a, this.f15796h.m6148a(6));
    }

    /* renamed from: a */
    public final void m6919a(int i) {
        if (i == 0) {
            return;
        }
        if (i == 3) {
            this.f15800l = m6913f();
        } else if (i != 8) {
            switch (i) {
                case 12:
                    m6903l();
                    return;
                case 13:
                    this.f15799k.m6901a('\n');
                    return;
                case 14:
                    return;
                default:
                    if (i >= 17 && i <= 23) {
                        C4646o.m6182d("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i);
                        this.f15796h.m6138c(8);
                        return;
                    } else if (i < 24 || i > 31) {
                        C4646o.m6182d("Cea708Decoder", "Invalid C0 command: " + i);
                        return;
                    } else {
                        C4646o.m6182d("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i);
                        this.f15796h.m6138c(16);
                        return;
                    }
            }
        } else {
            this.f15799k.m6902a();
        }
    }

    /* renamed from: h */
    public final void m6909h() {
        int a = C4579a.m6898a(this.f15796h.m6148a(2), this.f15796h.m6148a(2), this.f15796h.m6148a(2), this.f15796h.m6148a(2));
        int a2 = C4579a.m6898a(this.f15796h.m6148a(2), this.f15796h.m6148a(2), this.f15796h.m6148a(2), this.f15796h.m6148a(2));
        this.f15796h.m6138c(2);
        this.f15799k.m6899a(a, a2, C4579a.m6892b(this.f15796h.m6148a(2), this.f15796h.m6148a(2), this.f15796h.m6148a(2)));
    }
}
