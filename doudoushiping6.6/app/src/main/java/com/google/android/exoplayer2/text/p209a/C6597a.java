package com.google.android.exoplayer2.text.p209a;

import android.support.p019v4.internal.view.SupportMenu;
import android.support.p019v4.view.InputDeviceCompat;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.AbstractC6632e;
import com.google.android.exoplayer2.text.AbstractC6666i;
import com.google.android.exoplayer2.text.C6610b;
import com.google.android.exoplayer2.text.C6650h;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.C6828n;
import com.google.android.exoplayer2.util.C6836r;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.tinker.android.p396dx.instruction.Opcodes;
import com.umeng.commonsdk.proguard.C16075n;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19592n;

/* renamed from: com.google.android.exoplayer2.text.a.a */
/* loaded from: classes4.dex */
public final class C6597a extends AbstractC6604d {

    /* renamed from: A */
    private static final byte f21107A = 36;

    /* renamed from: B */
    private static final byte f21108B = 33;

    /* renamed from: a */
    private static final int f21113a = 4;

    /* renamed from: b */
    private static final int f21114b = 2;

    /* renamed from: c */
    private static final int f21115c = 1;

    /* renamed from: d */
    private static final int f21116d = 0;

    /* renamed from: e */
    private static final int f21117e = 1;

    /* renamed from: f */
    private static final int f21118f = 4;

    /* renamed from: g */
    private static final int f21119g = 0;

    /* renamed from: h */
    private static final int f21120h = 1;

    /* renamed from: i */
    private static final int f21121i = 2;

    /* renamed from: j */
    private static final int f21122j = 3;

    /* renamed from: n */
    private static final int f21126n = 7;

    /* renamed from: o */
    private static final int f21127o = 8;

    /* renamed from: p */
    private static final int f21128p = 4;

    /* renamed from: q */
    private static final byte f21129q = -4;

    /* renamed from: r */
    private static final byte f21130r = 32;

    /* renamed from: s */
    private static final byte f21131s = 37;

    /* renamed from: t */
    private static final byte f21132t = 38;

    /* renamed from: u */
    private static final byte f21133u = 39;

    /* renamed from: v */
    private static final byte f21134v = 41;

    /* renamed from: w */
    private static final byte f21135w = 47;

    /* renamed from: x */
    private static final byte f21136x = 44;

    /* renamed from: y */
    private static final byte f21137y = 45;

    /* renamed from: z */
    private static final byte f21138z = 46;

    /* renamed from: H */
    private final int f21140H;

    /* renamed from: I */
    private final int f21141I;

    /* renamed from: L */
    private List<C6610b> f21144L;

    /* renamed from: M */
    private List<C6610b> f21145M;

    /* renamed from: N */
    private int f21146N;

    /* renamed from: O */
    private int f21147O;

    /* renamed from: P */
    private boolean f21148P;

    /* renamed from: Q */
    private byte f21149Q;

    /* renamed from: R */
    private byte f21150R;

    /* renamed from: k */
    private static final int[] f21123k = {11, 1, 3, 12, 14, 5, 7, 9};

    /* renamed from: l */
    private static final int[] f21124l = {0, 4, 8, 12, 16, 20, 24, 28};

    /* renamed from: m */
    private static final int[] f21125m = {-1, -16711936, -16776961, -16711681, SupportMenu.CATEGORY_MASK, InputDeviceCompat.SOURCE_ANY, -65281};

    /* renamed from: C */
    private static final int[] f21109C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS, 93, TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, TbsListener.ErrorCode.RENAME_FAIL, 247, 209, TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID, 9632};

    /* renamed from: D */
    private static final int[] f21110D = {174, 176, 189, Opcodes.REM_LONG_2ADDR, 8482, 162, 163, 9834, 224, 32, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 226, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS, TbsListener.ErrorCode.TPATCH_FAIL, 244, 251};

    /* renamed from: E */
    private static final int[] f21111E = {Opcodes.OR_LONG_2ADDR, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, Opcodes.XOR_LONG_2ADDR, 199, 200, 202, 203, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL, 206, 207, TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL, 212, 217, 249, 219, 171, Opcodes.ADD_LONG_2ADDR};

    /* renamed from: F */
    private static final int[] f21112F = {Opcodes.SHL_LONG_2ADDR, 227, 205, 204, TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS, 210, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 213, 245, 123, 125, 92, 94, 95, 124, 126, Opcodes.SHR_LONG_2ADDR, 228, 214, 246, 223, 165, 164, 9474, Opcodes.USHR_LONG_2ADDR, TbsListener.ErrorCode.INSTALL_FROM_UNZIP, 216, 248, 9484, 9488, 9492, 9496};

    /* renamed from: G */
    private final C6836r f21139G = new C6836r();

    /* renamed from: J */
    private final ArrayList<C6598a> f21142J = new ArrayList<>();

    /* renamed from: K */
    private C6598a f21143K = new C6598a(0, 4);

    /* renamed from: c */
    private static boolean m48738c(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 32;
    }

    /* renamed from: d */
    private static boolean m48736d(byte b, byte b2) {
        return (b & 240) == 16 && (b2 & 192) == 64;
    }

    /* renamed from: e */
    private static boolean m48734e(byte b, byte b2) {
        return (b & 247) == 23 && b2 >= 33 && b2 <= 35;
    }

    /* renamed from: f */
    private static boolean m48732f(byte b, byte b2) {
        return (b & 247) == 20 && (b2 & 240) == 32;
    }

    /* renamed from: g */
    private static boolean m48731g(byte b) {
        return (b & 240) == 16;
    }

    @Override // com.google.android.exoplayer2.text.p209a.AbstractC6604d, com.google.android.exoplayer2.p194c.AbstractC6031c
    /* renamed from: a */
    public String mo48638a() {
        return "Cea608Decoder";
    }

    @Override // com.google.android.exoplayer2.text.p209a.AbstractC6604d, com.google.android.exoplayer2.p194c.AbstractC6031c
    /* renamed from: e */
    public void mo48668e() {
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

    public C6597a(String str, int i) {
        this.f21140H = C6828n.f22563ac.equals(str) ? 2 : 3;
        if (i == 3 || i == 4) {
            this.f21141I = 2;
        } else {
            this.f21141I = 1;
        }
        m48743a(0);
        m48728l();
    }

    @Override // com.google.android.exoplayer2.text.p209a.AbstractC6604d, com.google.android.exoplayer2.p194c.AbstractC6031c
    /* renamed from: d */
    public void mo48669d() {
        super.mo48669d();
        this.f21144L = null;
        this.f21145M = null;
        m48743a(0);
        m48740b(4);
        m48728l();
        this.f21148P = false;
        this.f21149Q = (byte) 0;
        this.f21150R = (byte) 0;
    }

    @Override // com.google.android.exoplayer2.text.p209a.AbstractC6604d
    /* renamed from: f */
    protected boolean mo48667f() {
        return this.f21144L != this.f21145M;
    }

    @Override // com.google.android.exoplayer2.text.p209a.AbstractC6604d
    /* renamed from: g */
    protected AbstractC6632e mo48666g() {
        List<C6610b> list = this.f21144L;
        this.f21145M = list;
        return new C6608e(list);
    }

    @Override // com.google.android.exoplayer2.text.p209a.AbstractC6604d
    /* renamed from: a */
    protected void mo48675a(C6650h hVar) {
        this.f21139G.m47601a(hVar.f17825e.array(), hVar.f17825e.limit());
        boolean z = false;
        boolean z2 = false;
        while (true) {
            int b = this.f21139G.m47599b();
            int i = this.f21140H;
            if (b < i) {
                break;
            }
            byte h = i == 2 ? f21129q : (byte) this.f21139G.m47588h();
            byte h2 = (byte) (this.f21139G.m47588h() & 127);
            byte h3 = (byte) (this.f21139G.m47588h() & 127);
            if ((h & 6) == 4 && (this.f21141I != 1 || (h & 1) == 0)) {
                if (this.f21141I != 2 || (h & 1) == 1) {
                    if (h2 != 0 || h3 != 0) {
                        if ((h2 & 247) == 17 && (h3 & 240) == 48) {
                            this.f21143K.m48726a(m48737d(h3));
                        } else if ((h2 & 246) == 18 && (h3 & 224) == 32) {
                            this.f21143K.m48721b();
                            if ((h2 & 1) == 0) {
                                this.f21143K.m48726a(m48735e(h3));
                            } else {
                                this.f21143K.m48726a(m48733f(h3));
                            }
                        } else if ((h2 & 224) == 0) {
                            z2 = m48744a(h2, h3);
                        } else {
                            this.f21143K.m48726a(m48739c(h2));
                            if ((h3 & 224) != 0) {
                                this.f21143K.m48726a(m48739c(h3));
                            }
                        }
                        z = true;
                    }
                }
            }
        }
        if (z) {
            if (!z2) {
                this.f21148P = false;
            }
            int i2 = this.f21146N;
            if (i2 == 1 || i2 == 3) {
                this.f21144L = m48729k();
            }
        }
    }

    /* renamed from: a */
    private boolean m48744a(byte b, byte b2) {
        boolean g = m48731g(b);
        if (g) {
            if (this.f21148P && this.f21149Q == b && this.f21150R == b2) {
                this.f21148P = false;
                return true;
            }
            this.f21148P = true;
            this.f21149Q = b;
            this.f21150R = b2;
        }
        if (m48738c(b, b2)) {
            m48745a(b2);
        } else if (m48736d(b, b2)) {
            m48741b(b, b2);
        } else if (m48734e(b, b2)) {
            this.f21143K.m48713e(b2 - 32);
        } else if (m48732f(b, b2)) {
            m48742b(b2);
        }
        return g;
    }

    /* renamed from: a */
    private void m48745a(byte b) {
        this.f21143K.m48726a(' ');
        this.f21143K.m48724a((b >> 1) & 7, (b & 1) == 1);
    }

    /* renamed from: b */
    private void m48741b(byte b, byte b2) {
        int i = f21123k[b & 7];
        boolean z = false;
        if ((b2 & 32) != 0) {
            i++;
        }
        if (i != this.f21143K.m48718c()) {
            if (this.f21146N != 1 && !this.f21143K.m48727a()) {
                this.f21143K = new C6598a(this.f21146N, this.f21147O);
                this.f21142J.add(this.f21143K);
            }
            this.f21143K.m48717c(i);
        }
        boolean z2 = (b2 & C16075n.f50007n) == 16;
        if ((b2 & 1) == 1) {
            z = true;
        }
        int i2 = (b2 >> 1) & 7;
        this.f21143K.m48724a(z2 ? 8 : i2, z);
        if (z2) {
            this.f21143K.m48715d(f21124l[i2]);
        }
    }

    /* renamed from: b */
    private void m48742b(byte b) {
        if (b == 32) {
            m48743a(2);
        } else if (b != 41) {
            switch (b) {
                case 37:
                    m48743a(1);
                    m48740b(2);
                    return;
                case 38:
                    m48743a(1);
                    m48740b(3);
                    return;
                case 39:
                    m48743a(1);
                    m48740b(4);
                    return;
                default:
                    int i = this.f21146N;
                    if (i != 0) {
                        if (b == 33) {
                            this.f21143K.m48721b();
                            return;
                        } else if (b != 36) {
                            switch (b) {
                                case 44:
                                    this.f21144L = null;
                                    if (i == 1 || i == 3) {
                                        m48728l();
                                        return;
                                    }
                                    return;
                                case 45:
                                    if (i == 1 && !this.f21143K.m48727a()) {
                                        this.f21143K.m48716d();
                                        return;
                                    }
                                    return;
                                case 46:
                                    m48728l();
                                    return;
                                case 47:
                                    this.f21144L = m48729k();
                                    m48728l();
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
            m48743a(3);
        }
    }

    /* renamed from: k */
    private List<C6610b> m48729k() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f21142J.size(); i++) {
            C6610b f = this.f21142J.get(i).m48712f();
            if (f != null) {
                arrayList.add(f);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private void m48743a(int i) {
        int i2 = this.f21146N;
        if (i2 != i) {
            this.f21146N = i;
            m48728l();
            if (i2 == 3 || i == 1 || i == 0) {
                this.f21144L = null;
            }
        }
    }

    /* renamed from: b */
    private void m48740b(int i) {
        this.f21147O = i;
        this.f21143K.m48720b(i);
    }

    /* renamed from: l */
    private void m48728l() {
        this.f21143K.m48725a(this.f21146N);
        this.f21142J.clear();
        this.f21142J.add(this.f21143K);
    }

    /* renamed from: c */
    private static char m48739c(byte b) {
        return (char) f21109C[(b & C19592n.f60140b) - 32];
    }

    /* renamed from: d */
    private static char m48737d(byte b) {
        return (char) f21110D[b & C16075n.f50006m];
    }

    /* renamed from: e */
    private static char m48735e(byte b) {
        return (char) f21111E[b & 31];
    }

    /* renamed from: f */
    private static char m48733f(byte b) {
        return (char) f21112F[b & 31];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.text.a.a$a */
    /* loaded from: classes4.dex */
    public static class C6598a {

        /* renamed from: a */
        private static final int f21151a = 32;

        /* renamed from: b */
        private static final int f21152b = 15;

        /* renamed from: c */
        private final List<C6599a> f21153c = new ArrayList();

        /* renamed from: d */
        private final List<SpannableString> f21154d = new ArrayList();

        /* renamed from: e */
        private final StringBuilder f21155e = new StringBuilder();

        /* renamed from: f */
        private int f21156f;

        /* renamed from: g */
        private int f21157g;

        /* renamed from: h */
        private int f21158h;

        /* renamed from: i */
        private int f21159i;

        /* renamed from: j */
        private int f21160j;

        public C6598a(int i, int i2) {
            m48725a(i);
            m48720b(i2);
        }

        /* renamed from: a */
        public void m48725a(int i) {
            this.f21159i = i;
            this.f21153c.clear();
            this.f21154d.clear();
            this.f21155e.setLength(0);
            this.f21156f = 15;
            this.f21157g = 0;
            this.f21158h = 0;
        }

        /* renamed from: b */
        public void m48720b(int i) {
            this.f21160j = i;
        }

        /* renamed from: a */
        public boolean m48727a() {
            return this.f21153c.isEmpty() && this.f21154d.isEmpty() && this.f21155e.length() == 0;
        }

        /* renamed from: b */
        public void m48721b() {
            C6599a aVar;
            int length = this.f21155e.length();
            if (length > 0) {
                this.f21155e.delete(length - 1, length);
                for (int size = this.f21153c.size() - 1; size >= 0; size--) {
                    if (this.f21153c.get(size).f21163c == length) {
                        aVar.f21163c--;
                    } else {
                        return;
                    }
                }
            }
        }

        /* renamed from: c */
        public int m48718c() {
            return this.f21156f;
        }

        /* renamed from: c */
        public void m48717c(int i) {
            this.f21156f = i;
        }

        /* renamed from: d */
        public void m48716d() {
            this.f21154d.add(m48714e());
            this.f21155e.setLength(0);
            this.f21153c.clear();
            int min = Math.min(this.f21160j, this.f21156f);
            while (this.f21154d.size() >= min) {
                this.f21154d.remove(0);
            }
        }

        /* renamed from: d */
        public void m48715d(int i) {
            this.f21157g = i;
        }

        /* renamed from: e */
        public void m48713e(int i) {
            this.f21158h = i;
        }

        /* renamed from: a */
        public void m48724a(int i, boolean z) {
            this.f21153c.add(new C6599a(i, z, this.f21155e.length()));
        }

        /* renamed from: a */
        public void m48726a(char c) {
            this.f21155e.append(c);
        }

        /* renamed from: e */
        public SpannableString m48714e() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f21155e);
            int length = spannableStringBuilder.length();
            int i = 0;
            int i2 = -1;
            int i3 = -1;
            int i4 = 0;
            int i5 = -1;
            int i6 = -1;
            boolean z = false;
            while (i < this.f21153c.size()) {
                C6599a aVar = this.f21153c.get(i);
                boolean z2 = aVar.f21162b;
                int i7 = aVar.f21161a;
                if (i7 != 8) {
                    boolean z3 = i7 == 7;
                    if (i7 != 7) {
                        i6 = C6597a.f21125m[i7];
                    }
                    z = z3;
                }
                int i8 = aVar.f21163c;
                i++;
                if (i8 != (i < this.f21153c.size() ? this.f21153c.get(i).f21163c : length)) {
                    if (i2 != -1 && !z2) {
                        m48723a(spannableStringBuilder, i2, i8);
                        i2 = -1;
                    } else if (i2 == -1 && z2) {
                        i2 = i8;
                    }
                    if (i3 != -1 && !z) {
                        m48719b(spannableStringBuilder, i3, i8);
                        i3 = -1;
                    } else if (i3 == -1 && z) {
                        i3 = i8;
                    }
                    if (i6 != i5) {
                        m48722a(spannableStringBuilder, i4, i8, i5);
                        i5 = i6;
                        i4 = i8;
                    }
                }
            }
            if (!(i2 == -1 || i2 == length)) {
                m48723a(spannableStringBuilder, i2, length);
            }
            if (!(i3 == -1 || i3 == length)) {
                m48719b(spannableStringBuilder, i3, length);
            }
            if (i4 != length) {
                m48722a(spannableStringBuilder, i4, length, i5);
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* renamed from: f */
        public C6610b m48712f() {
            int i;
            float f;
            int i2;
            int i3;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i4 = 0; i4 < this.f21154d.size(); i4++) {
                spannableStringBuilder.append((CharSequence) this.f21154d.get(i4));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m48714e());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i5 = this.f21157g + this.f21158h;
            int length = (32 - i5) - spannableStringBuilder.length();
            int i6 = i5 - length;
            if (this.f21159i == 2 && (Math.abs(i6) < 3 || length < 0)) {
                f = 0.5f;
                i = 1;
            } else if (this.f21159i != 2 || i6 <= 0) {
                f = ((i5 / 32.0f) * 0.8f) + 0.1f;
                i = 0;
            } else {
                f = (((32 - length) / 32.0f) * 0.8f) + 0.1f;
                i = 2;
            }
            if (this.f21159i == 1 || (i3 = this.f21156f) > 7) {
                i3 = (this.f21156f - 15) - 2;
                i2 = 2;
            } else {
                i2 = 0;
            }
            return new C6610b(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, i3, 1, i2, f, i, Float.MIN_VALUE);
        }

        public String toString() {
            return this.f21155e.toString();
        }

        /* renamed from: a */
        private static void m48723a(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }

        /* renamed from: b */
        private static void m48719b(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i, i2, 33);
        }

        /* renamed from: a */
        private static void m48722a(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3) {
            if (i3 != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i, i2, 33);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.google.android.exoplayer2.text.a.a$a$a */
        /* loaded from: classes4.dex */
        public static class C6599a {

            /* renamed from: a */
            public final int f21161a;

            /* renamed from: b */
            public final boolean f21162b;

            /* renamed from: c */
            public int f21163c;

            public C6599a(int i, boolean z, int i2) {
                this.f21161a = i;
                this.f21162b = z;
                this.f21163c = i2;
            }
        }
    }
}
