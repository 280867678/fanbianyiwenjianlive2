package p067e.p170j.p171a.p172a.p205s0.p206l;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.alibaba.fastjson.asm.Opcodes;
import com.bumptech.glide.gifdecoder.GifHeaderParser;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.p205s0.Cue;
import p067e.p170j.p171a.p172a.p205s0.Subtitle;
import p067e.p170j.p171a.p172a.p205s0.SubtitleInputBuffer;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.s0.l.a */
/* loaded from: classes.dex */
public final class Cea608Decoder extends CeaDecoder {

    /* renamed from: s */
    public static final int[] f15764s = {11, 1, 3, 12, 14, 5, 7, 9};

    /* renamed from: t */
    public static final int[] f15765t = {0, 4, 8, 12, 16, 20, 24, 28};

    /* renamed from: u */
    public static final int[] f15766u = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* renamed from: v */
    public static final int[] f15767v = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS, 93, TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, TbsListener.ErrorCode.RENAME_FAIL, 247, TbsListener.ErrorCode.DEXOPT_EXCEPTION, TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID, 9632};

    /* renamed from: w */
    public static final int[] f15768w = {TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, 176, 189, 191, 8482, 162, 163, 9834, TbsListener.ErrorCode.EXCEED_INCR_UPDATE, 32, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, TbsListener.ErrorCode.DEXOAT_EXCEPTION, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS, TbsListener.ErrorCode.TPATCH_FAIL, 244, 251};

    /* renamed from: x */
    public static final int[] f15769x = {Opcodes.INSTANCEOF, TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM, TbsListener.ErrorCode.EXCEED_COPY_RETRY_NUM, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, Opcodes.CHECKCAST, 194, Opcodes.IFNONNULL, 200, TbsListener.ErrorCode.APK_PATH_ERROR, TbsListener.ErrorCode.APK_VERSION_ERROR, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL, TbsListener.ErrorCode.UNZIP_IO_ERROR, TbsListener.ErrorCode.UNZIP_OTHER_ERROR, TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL, TbsListener.ErrorCode.COPY_FAIL, 217, GifHeaderParser.LABEL_GRAPHIC_CONTROL_EXTENSION, TbsListener.ErrorCode.RENAME_EXCEPTION, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1, Opcodes.NEW};

    /* renamed from: y */
    public static final int[] f15770y = {195, TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, TbsListener.ErrorCode.UNZIP_DIR_ERROR, TbsListener.ErrorCode.APK_INVALID, TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS, TbsListener.ErrorCode.ROM_NOT_ENOUGH, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, TbsListener.ErrorCode.COPY_SRCDIR_ERROR, 245, 123, 125, 92, 94, 95, 124, 126, 196, TbsListener.ErrorCode.INCR_ERROR_DETAIL, TbsListener.ErrorCode.COPY_TMPDIR_ERROR, 246, TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, 165, TbsListener.ErrorCode.STARTDOWNLOAD_5, 9474, 197, TbsListener.ErrorCode.INSTALL_FROM_UNZIP, TbsListener.ErrorCode.INCR_UPDATE_ERROR, 248, 9484, 9488, 9492, 9496};

    /* renamed from: h */
    public final int f15772h;

    /* renamed from: i */
    public final int f15773i;

    /* renamed from: l */
    public List<Cue> f15776l;

    /* renamed from: m */
    public List<Cue> f15777m;

    /* renamed from: n */
    public int f15778n;

    /* renamed from: o */
    public int f15779o;

    /* renamed from: p */
    public boolean f15780p;

    /* renamed from: q */
    public byte f15781q;

    /* renamed from: r */
    public byte f15782r;

    /* renamed from: g */
    public final ParsableByteArray f15771g = new ParsableByteArray();

    /* renamed from: j */
    public final ArrayList<C4577a> f15774j = new ArrayList<>();

    /* renamed from: k */
    public C4577a f15775k = new C4577a(0, 4);

    /* compiled from: Cea608Decoder.java */
    /* renamed from: e.j.a.a.s0.l.a$a */
    /* loaded from: classes.dex */
    public static class C4577a {

        /* renamed from: a */
        public final List<C4578a> f15783a = new ArrayList();

        /* renamed from: b */
        public final List<SpannableString> f15784b = new ArrayList();

        /* renamed from: c */
        public final StringBuilder f15785c = new StringBuilder();

        /* renamed from: d */
        public int f15786d;

        /* renamed from: e */
        public int f15787e;

        /* renamed from: f */
        public int f15788f;

        /* renamed from: g */
        public int f15789g;

        /* renamed from: h */
        public int f15790h;

        /* compiled from: Cea608Decoder.java */
        /* renamed from: e.j.a.a.s0.l.a$a$a */
        /* loaded from: classes.dex */
        public static class C4578a {

            /* renamed from: a */
            public final int f15791a;

            /* renamed from: b */
            public final boolean f15792b;

            /* renamed from: c */
            public int f15793c;

            public C4578a(int i, boolean z, int i2) {
                this.f15791a = i;
                this.f15792b = z;
                this.f15793c = i2;
            }
        }

        public C4577a(int i, int i2) {
            m6934a(i);
            m6929b(i2);
        }

        /* renamed from: a */
        public void m6934a(int i) {
            this.f15789g = i;
            this.f15783a.clear();
            this.f15784b.clear();
            this.f15785c.setLength(0);
            this.f15786d = 15;
            this.f15787e = 0;
            this.f15788f = 0;
        }

        /* renamed from: b */
        public void m6929b(int i) {
            this.f15790h = i;
        }

        /* renamed from: c */
        public void m6926c(int i) {
            this.f15787e = i;
        }

        /* renamed from: d */
        public int m6925d() {
            return this.f15786d;
        }

        /* renamed from: e */
        public boolean m6923e() {
            return this.f15783a.isEmpty() && this.f15784b.isEmpty() && this.f15785c.length() == 0;
        }

        /* renamed from: f */
        public void m6921f() {
            this.f15784b.add(m6927c());
            this.f15785c.setLength(0);
            this.f15783a.clear();
            int min = Math.min(this.f15790h, this.f15786d);
            while (this.f15784b.size() >= min) {
                this.f15784b.remove(0);
            }
        }

        public String toString() {
            return this.f15785c.toString();
        }

        /* renamed from: b */
        public Cue m6930b() {
            int i;
            float f;
            int i2;
            int i3;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i4 = 0; i4 < this.f15784b.size(); i4++) {
                spannableStringBuilder.append((CharSequence) this.f15784b.get(i4));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m6927c());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i5 = this.f15787e + this.f15788f;
            int length = (32 - i5) - spannableStringBuilder.length();
            int i6 = i5 - length;
            if (this.f15789g == 2 && (Math.abs(i6) < 3 || length < 0)) {
                f = 0.5f;
                i = 1;
            } else if (this.f15789g != 2 || i6 <= 0) {
                f = ((i5 / 32.0f) * 0.8f) + 0.1f;
                i = 0;
            } else {
                f = (((32 - length) / 32.0f) * 0.8f) + 0.1f;
                i = 2;
            }
            if (this.f15789g == 1 || (i3 = this.f15786d) > 7) {
                i3 = (this.f15786d - 15) - 2;
                i2 = 2;
            } else {
                i2 = 0;
            }
            return new Cue(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, i3, 1, i2, f, i, Float.MIN_VALUE);
        }

        /* renamed from: c */
        public SpannableString m6927c() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f15785c);
            int length = spannableStringBuilder.length();
            int i = 0;
            int i2 = -1;
            int i3 = -1;
            int i4 = 0;
            int i5 = -1;
            int i6 = -1;
            boolean z = false;
            while (i < this.f15783a.size()) {
                C4578a aVar = this.f15783a.get(i);
                boolean z2 = aVar.f15792b;
                int i7 = aVar.f15791a;
                if (i7 != 8) {
                    z = i7 == 7;
                    if (i7 != 7) {
                        i6 = Cea608Decoder.f15766u[i7];
                    }
                }
                int i8 = aVar.f15793c;
                i++;
                if (i8 != (i < this.f15783a.size() ? this.f15783a.get(i).f15793c : length)) {
                    if (i2 != -1 && !z2) {
                        m6928b(spannableStringBuilder, i2, i8);
                        i2 = -1;
                    } else if (i2 == -1 && z2) {
                        i2 = i8;
                    }
                    if (i3 != -1 && !z) {
                        m6932a(spannableStringBuilder, i3, i8);
                        i3 = -1;
                    } else if (i3 == -1 && z) {
                        i3 = i8;
                    }
                    if (i6 != i5) {
                        m6931a(spannableStringBuilder, i4, i8, i5);
                        i5 = i6;
                        i4 = i8;
                    }
                }
            }
            if (!(i2 == -1 || i2 == length)) {
                m6928b(spannableStringBuilder, i2, length);
            }
            if (!(i3 == -1 || i3 == length)) {
                m6932a(spannableStringBuilder, i3, length);
            }
            if (i4 != length) {
                m6931a(spannableStringBuilder, i4, length, i5);
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* renamed from: d */
        public void m6924d(int i) {
            this.f15786d = i;
        }

        /* renamed from: e */
        public void m6922e(int i) {
            this.f15788f = i;
        }

        /* renamed from: a */
        public void m6936a() {
            int length = this.f15785c.length();
            if (length > 0) {
                this.f15785c.delete(length - 1, length);
                for (int size = this.f15783a.size() - 1; size >= 0; size--) {
                    C4578a aVar = this.f15783a.get(size);
                    int i = aVar.f15793c;
                    if (i == length) {
                        aVar.f15793c = i - 1;
                    } else {
                        return;
                    }
                }
            }
        }

        /* renamed from: a */
        public void m6933a(int i, boolean z) {
            this.f15783a.add(new C4578a(i, z, this.f15785c.length()));
        }

        /* renamed from: b */
        public static void m6928b(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }

        /* renamed from: a */
        public void m6935a(char c) {
            this.f15785c.append(c);
        }

        /* renamed from: a */
        public static void m6932a(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i, i2, 33);
        }

        /* renamed from: a */
        public static void m6931a(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3) {
            if (i3 != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i, i2, 33);
            }
        }
    }

    public Cea608Decoder(String str, int i) {
        this.f15772h = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i == 3 || i == 4) {
            this.f15773i = 2;
        } else {
            this.f15773i = 1;
        }
        m6952a(0);
        m6941f();
    }

    /* renamed from: c */
    public static boolean m6947c(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 32;
    }

    /* renamed from: d */
    public static boolean m6945d(byte b, byte b2) {
        return (b & 247) == 20 && (b2 & 240) == 32;
    }

    /* renamed from: e */
    public static boolean m6942e(byte b, byte b2) {
        return (b & 240) == 16 && (b2 & 192) == 64;
    }

    /* renamed from: f */
    public static boolean m6939f(byte b, byte b2) {
        return (b & 247) == 23 && b2 >= 33 && b2 <= 35;
    }

    /* renamed from: g */
    public static boolean m6937g(byte b) {
        return (b & 240) == 16;
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.p206l.CeaDecoder
    /* renamed from: a */
    public void mo6882a(SubtitleInputBuffer hVar) {
        this.f15771g.m6124a(hVar.f13668d.array(), hVar.f13668d.limit());
        boolean z = false;
        boolean z2 = false;
        while (true) {
            int a = this.f15771g.m6129a();
            int i = this.f15772h;
            if (a < i) {
                break;
            }
            byte u = i == 2 ? (byte) -4 : (byte) this.f15771g.m6098u();
            byte u2 = (byte) (this.f15771g.m6098u() & 127);
            byte u3 = (byte) (this.f15771g.m6098u() & 127);
            if ((u & 6) == 4 && (this.f15773i != 1 || (u & 1) == 0)) {
                if (this.f15773i != 2 || (u & 1) == 1) {
                    if (u2 != 0 || u3 != 0) {
                        if ((u2 & 247) == 17 && (u3 & 240) == 48) {
                            this.f15775k.m6935a(m6940f(u3));
                        } else if ((u2 & 246) == 18 && (u3 & 224) == 32) {
                            this.f15775k.m6936a();
                            if ((u2 & 1) == 0) {
                                this.f15775k.m6935a(m6946d(u3));
                            } else {
                                this.f15775k.m6935a(m6943e(u3));
                            }
                        } else if ((u2 & 224) == 0) {
                            z2 = m6953a(u2, u3);
                        } else {
                            this.f15775k.m6935a(m6948c(u2));
                            if ((u3 & 224) != 0) {
                                this.f15775k.m6935a(m6948c(u3));
                            }
                        }
                        z = true;
                    }
                }
            }
        }
        if (z) {
            if (!z2) {
                this.f15780p = false;
            }
            int i2 = this.f15778n;
            if (i2 == 1 || i2 == 3) {
                this.f15776l = m6944e();
            }
        }
    }

    /* renamed from: b */
    public final void m6950b(byte b, byte b2) {
        int i = f15764s[b & 7];
        boolean z = false;
        if ((b2 & 32) != 0) {
            i++;
        }
        if (i != this.f15775k.m6925d()) {
            if (this.f15778n != 1 && !this.f15775k.m6923e()) {
                this.f15775k = new C4577a(this.f15778n, this.f15779o);
                this.f15774j.add(this.f15775k);
            }
            this.f15775k.m6924d(i);
        }
        boolean z2 = (b2 & 16) == 16;
        if ((b2 & 1) == 1) {
            z = true;
        }
        int i2 = (b2 >> 1) & 7;
        this.f15775k.m6933a(z2 ? 8 : i2, z);
        if (z2) {
            this.f15775k.m6926c(f15765t[i2]);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.p206l.CeaDecoder
    /* renamed from: c */
    public Subtitle mo6876c() {
        List<Cue> list = this.f15776l;
        this.f15777m = list;
        return new CeaSubtitle(list);
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.p206l.CeaDecoder
    /* renamed from: d */
    public boolean mo6875d() {
        return this.f15776l != this.f15777m;
    }

    /* renamed from: e */
    public final List<Cue> m6944e() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f15774j.size(); i++) {
            Cue b = this.f15774j.get(i).m6930b();
            if (b != null) {
                arrayList.add(b);
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public final void m6941f() {
        this.f15775k.m6934a(this.f15778n);
        this.f15774j.clear();
        this.f15774j.add(this.f15775k);
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.p206l.CeaDecoder, p067e.p170j.p171a.p172a.p175j0.Decoder
    public void flush() {
        super.flush();
        this.f15776l = null;
        this.f15777m = null;
        m6952a(0);
        m6949b(4);
        m6941f();
        this.f15780p = false;
        this.f15781q = (byte) 0;
        this.f15782r = (byte) 0;
    }

    @Override // p067e.p170j.p171a.p172a.p205s0.p206l.CeaDecoder, p067e.p170j.p171a.p172a.p175j0.Decoder
    public void release() {
    }

    /* renamed from: d */
    public static char m6946d(byte b) {
        return (char) f15769x[b & 31];
    }

    /* renamed from: c */
    public static char m6948c(byte b) {
        return (char) f15767v[(b & Byte.MAX_VALUE) - 32];
    }

    /* renamed from: f */
    public static char m6940f(byte b) {
        return (char) f15768w[b & 15];
    }

    /* renamed from: e */
    public static char m6943e(byte b) {
        return (char) f15770y[b & 31];
    }

    /* renamed from: b */
    public final void m6951b(byte b) {
        if (b == 32) {
            m6952a(2);
        } else if (b != 41) {
            switch (b) {
                case 37:
                    m6952a(1);
                    m6949b(2);
                    return;
                case 38:
                    m6952a(1);
                    m6949b(3);
                    return;
                case 39:
                    m6952a(1);
                    m6949b(4);
                    return;
                default:
                    int i = this.f15778n;
                    if (i != 0) {
                        if (b == 33) {
                            this.f15775k.m6936a();
                            return;
                        } else if (b != 36) {
                            switch (b) {
                                case 44:
                                    this.f15776l = Collections.emptyList();
                                    int i2 = this.f15778n;
                                    if (i2 == 1 || i2 == 3) {
                                        m6941f();
                                        return;
                                    }
                                    return;
                                case 45:
                                    if (i == 1 && !this.f15775k.m6923e()) {
                                        this.f15775k.m6921f();
                                        return;
                                    }
                                    return;
                                case 46:
                                    m6941f();
                                    return;
                                case 47:
                                    this.f15776l = m6944e();
                                    m6941f();
                                    return;
                                default:
                                    return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
            }
        } else {
            m6952a(3);
        }
    }

    /* renamed from: a */
    public final boolean m6953a(byte b, byte b2) {
        boolean g = m6937g(b);
        if (g) {
            if (this.f15780p && this.f15781q == b && this.f15782r == b2) {
                this.f15780p = false;
                return true;
            }
            this.f15780p = true;
            this.f15781q = b;
            this.f15782r = b2;
        }
        if (m6947c(b, b2)) {
            m6954a(b2);
        } else if (m6942e(b, b2)) {
            m6950b(b, b2);
        } else if (m6939f(b, b2)) {
            this.f15775k.m6922e(b2 - 32);
        } else if (m6945d(b, b2)) {
            m6951b(b2);
        }
        return g;
    }

    /* renamed from: b */
    public final void m6949b(int i) {
        this.f15779o = i;
        this.f15775k.m6929b(i);
    }

    /* renamed from: a */
    public final void m6954a(byte b) {
        this.f15775k.m6935a(' ');
        this.f15775k.m6933a((b >> 1) & 7, (b & 1) == 1);
    }

    /* renamed from: a */
    public final void m6952a(int i) {
        int i2 = this.f15778n;
        if (i2 != i) {
            this.f15778n = i;
            m6941f();
            if (i2 == 3 || i == 1 || i == 0) {
                this.f15776l = Collections.emptyList();
            }
        }
    }
}
