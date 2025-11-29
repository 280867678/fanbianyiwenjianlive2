package com.google.android.exoplayer2.text.p174a;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.core.p023d.p024a.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.flyco.tablayout.C2052a;
import com.google.android.exoplayer2.extractor.p168ts.PsExtractor;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.SubtitleInputBuffer;
import com.google.android.exoplayer2.text.SubtitleOutputBuffer;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlinx.coroutines.scheduling.C6359n;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.google.android.exoplayer2.text.a.a */
/* loaded from: classes.dex */
public final class Cea608Decoder extends CeaDecoder {

    /* renamed from: A */
    private static final byte f16989A = 36;

    /* renamed from: B */
    private static final byte f16990B = 33;

    /* renamed from: a */
    private static final int f16995a = 4;

    /* renamed from: b */
    private static final int f16996b = 2;

    /* renamed from: c */
    private static final int f16997c = 1;

    /* renamed from: d */
    private static final int f16998d = 0;

    /* renamed from: e */
    private static final int f16999e = 1;

    /* renamed from: f */
    private static final int f17000f = 4;

    /* renamed from: g */
    private static final int f17001g = 0;

    /* renamed from: h */
    private static final int f17002h = 1;

    /* renamed from: i */
    private static final int f17003i = 2;

    /* renamed from: j */
    private static final int f17004j = 3;

    /* renamed from: n */
    private static final int f17008n = 7;

    /* renamed from: o */
    private static final int f17009o = 8;

    /* renamed from: p */
    private static final int f17010p = 4;

    /* renamed from: q */
    private static final byte f17011q = -4;

    /* renamed from: r */
    private static final byte f17012r = 32;

    /* renamed from: s */
    private static final byte f17013s = 37;

    /* renamed from: t */
    private static final byte f17014t = 38;

    /* renamed from: u */
    private static final byte f17015u = 39;

    /* renamed from: v */
    private static final byte f17016v = 41;

    /* renamed from: w */
    private static final byte f17017w = 47;

    /* renamed from: x */
    private static final byte f17018x = 44;

    /* renamed from: y */
    private static final byte f17019y = 45;

    /* renamed from: z */
    private static final byte f17020z = 46;

    /* renamed from: H */
    private final int f17022H;

    /* renamed from: I */
    private final int f17023I;

    /* renamed from: L */
    private List<Cue> f17026L;

    /* renamed from: M */
    private List<Cue> f17027M;

    /* renamed from: N */
    private int f17028N;

    /* renamed from: O */
    private int f17029O;

    /* renamed from: P */
    private boolean f17030P;

    /* renamed from: Q */
    private byte f17031Q;

    /* renamed from: R */
    private byte f17032R;

    /* renamed from: k */
    private static final int[] f17005k = {11, 1, 3, 12, 14, 5, 7, 9};

    /* renamed from: l */
    private static final int[] f17006l = {0, 4, 8, 12, 16, 20, 24, 28};

    /* renamed from: m */
    private static final int[] f17007m = {-1, -16711936, -16776961, -16711681, SupportMenu.f3362f, InputDeviceCompat.f4092u, -65281};

    /* renamed from: C */
    private static final int[] f16991C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, ItemTouchHelper.AbstractC0891a.f6705b, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};

    /* renamed from: D */
    private static final int[] f16992D = {174, 176, PsExtractor.f15099e, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, IjkMediaMeta.f34439aQ, 251};

    /* renamed from: E */
    private static final int[] f16993E = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, PsExtractor.f15100f, 194, 199, 200, 202, 203, 235, 206, 207, 239, C2052a.f12994e, 217, 249, 219, 171, 187};

    /* renamed from: F */
    private static final int[] f16994F = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* renamed from: G */
    private final ParsableByteArray f17021G = new ParsableByteArray();

    /* renamed from: J */
    private final ArrayList<C2402a> f17024J = new ArrayList<>();

    /* renamed from: K */
    private C2402a f17025K = new C2402a(0, 4);

    /* renamed from: c */
    private static boolean m21305c(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 32;
    }

    /* renamed from: d */
    private static boolean m21303d(byte b, byte b2) {
        return (b & 240) == 16 && (b2 & 192) == 64;
    }

    /* renamed from: e */
    private static boolean m21301e(byte b, byte b2) {
        return (b & 247) == 23 && b2 >= 33 && b2 <= 35;
    }

    /* renamed from: f */
    private static boolean m21299f(byte b, byte b2) {
        return (b & 247) == 20 && (b2 & 240) == 32;
    }

    /* renamed from: g */
    private static boolean m21298g(byte b) {
        return (b & 240) == 16;
    }

    @Override // com.google.android.exoplayer2.text.p174a.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: a */
    public String mo21243a() {
        return "Cea608Decoder";
    }

    @Override // com.google.android.exoplayer2.text.p174a.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: e */
    public void mo21234e() {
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

    public Cea608Decoder(String str, int i) {
        this.f17022H = MimeTypes.f18418ac.equals(str) ? 2 : 3;
        switch (i) {
            case 3:
            case 4:
                this.f17023I = 2;
                break;
            default:
                this.f17023I = 1;
                break;
        }
        m21310a(0);
        m21295l();
    }

    @Override // com.google.android.exoplayer2.text.p174a.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: d */
    public void mo21235d() {
        super.mo21235d();
        this.f17026L = null;
        this.f17027M = null;
        m21310a(0);
        m21307b(4);
        m21295l();
        this.f17030P = false;
        this.f17031Q = (byte) 0;
        this.f17032R = (byte) 0;
    }

    @Override // com.google.android.exoplayer2.text.p174a.CeaDecoder
    /* renamed from: f */
    protected boolean mo21233f() {
        return this.f17026L != this.f17027M;
    }

    @Override // com.google.android.exoplayer2.text.p174a.CeaDecoder
    /* renamed from: g */
    protected Subtitle mo21232g() {
        List<Cue> list = this.f17026L;
        this.f17027M = list;
        return new CeaSubtitle(list);
    }

    @Override // com.google.android.exoplayer2.text.p174a.CeaDecoder
    /* renamed from: a */
    protected void mo21241a(SubtitleInputBuffer fVar) {
        this.f17021G.m20195a(fVar.f13669e.array(), fVar.f13669e.limit());
        boolean z = false;
        boolean z2 = false;
        while (true) {
            int b = this.f17021G.m20193b();
            int i = this.f17022H;
            if (b < i) {
                break;
            }
            byte h = i == 2 ? (byte) -4 : (byte) this.f17021G.m20182h();
            byte h2 = (byte) (this.f17021G.m20182h() & C6359n.f32699c);
            byte h3 = (byte) (this.f17021G.m20182h() & C6359n.f32699c);
            if ((h & 6) == 4 && (this.f17023I != 1 || (h & 1) == 0)) {
                if (this.f17023I != 2 || (h & 1) == 1) {
                    if (h2 != 0 || h3 != 0) {
                        if ((h2 & 247) == 17 && (h3 & 240) == 48) {
                            this.f17025K.m21293a(m21304d(h3));
                        } else if ((h2 & 246) == 18 && (h3 & 224) == 32) {
                            this.f17025K.m21288b();
                            if ((h2 & 1) == 0) {
                                this.f17025K.m21293a(m21302e(h3));
                            } else {
                                this.f17025K.m21293a(m21300f(h3));
                            }
                        } else if ((h2 & 224) == 0) {
                            z2 = m21311a(h2, h3);
                            z = true;
                        } else {
                            this.f17025K.m21293a(m21306c(h2));
                            if ((h3 & 224) != 0) {
                                this.f17025K.m21293a(m21306c(h3));
                            }
                        }
                        z = true;
                    }
                }
            }
        }
        if (z) {
            if (!z2) {
                this.f17030P = false;
            }
            int i2 = this.f17028N;
            if (i2 == 1 || i2 == 3) {
                this.f17026L = m21296k();
            }
        }
    }

    /* renamed from: a */
    private boolean m21311a(byte b, byte b2) {
        boolean g = m21298g(b);
        if (g) {
            if (this.f17030P && this.f17031Q == b && this.f17032R == b2) {
                this.f17030P = false;
                return true;
            }
            this.f17030P = true;
            this.f17031Q = b;
            this.f17032R = b2;
        }
        if (m21305c(b, b2)) {
            m21312a(b2);
        } else if (m21303d(b, b2)) {
            m21308b(b, b2);
        } else if (m21301e(b, b2)) {
            this.f17025K.m21280e(b2 - 32);
        } else if (m21299f(b, b2)) {
            m21309b(b2);
        }
        return g;
    }

    /* renamed from: a */
    private void m21312a(byte b) {
        this.f17025K.m21293a(' ');
        this.f17025K.m21291a((b >> 1) & 7, (b & 1) == 1);
    }

    /* renamed from: b */
    private void m21308b(byte b, byte b2) {
        int i = f17005k[b & 7];
        boolean z = false;
        if ((b2 & f17012r) != 0) {
            i++;
        }
        if (i != this.f17025K.m21285c()) {
            if (this.f17028N != 1 && !this.f17025K.m21294a()) {
                this.f17025K = new C2402a(this.f17028N, this.f17029O);
                this.f17024J.add(this.f17025K);
            }
            this.f17025K.m21284c(i);
        }
        boolean z2 = (b2 & 16) == 16;
        if ((b2 & 1) == 1) {
            z = true;
        }
        int i2 = (b2 >> 1) & 7;
        this.f17025K.m21291a(z2 ? 8 : i2, z);
        if (z2) {
            this.f17025K.m21282d(f17006l[i2]);
        }
    }

    /* renamed from: b */
    private void m21309b(byte b) {
        if (b == 32) {
            m21310a(2);
        } else if (b != 41) {
            switch (b) {
                case 37:
                    m21310a(1);
                    m21307b(2);
                    return;
                case 38:
                    m21310a(1);
                    m21307b(3);
                    return;
                case 39:
                    m21310a(1);
                    m21307b(4);
                    return;
                default:
                    int i = this.f17028N;
                    if (i != 0) {
                        if (b == 33) {
                            this.f17025K.m21288b();
                            return;
                        } else if (b != 36) {
                            switch (b) {
                                case 44:
                                    this.f17026L = null;
                                    if (i == 1 || i == 3) {
                                        m21295l();
                                        return;
                                    }
                                    return;
                                case 45:
                                    if (i == 1 && !this.f17025K.m21294a()) {
                                        this.f17025K.m21283d();
                                        return;
                                    }
                                    return;
                                case 46:
                                    m21295l();
                                    return;
                                case 47:
                                    this.f17026L = m21296k();
                                    m21295l();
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
            m21310a(3);
        }
    }

    /* renamed from: k */
    private List<Cue> m21296k() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f17024J.size(); i++) {
            Cue f = this.f17024J.get(i).m21279f();
            if (f != null) {
                arrayList.add(f);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private void m21310a(int i) {
        int i2 = this.f17028N;
        if (i2 != i) {
            this.f17028N = i;
            m21295l();
            if (i2 == 3 || i == 1 || i == 0) {
                this.f17026L = null;
            }
        }
    }

    /* renamed from: b */
    private void m21307b(int i) {
        this.f17029O = i;
        this.f17025K.m21287b(i);
    }

    /* renamed from: l */
    private void m21295l() {
        this.f17025K.m21292a(this.f17028N);
        this.f17024J.clear();
        this.f17024J.add(this.f17025K);
    }

    /* renamed from: c */
    private static char m21306c(byte b) {
        return (char) f16991C[(b & ByteCompanionObject.MAX_VALUE) - 32];
    }

    /* renamed from: d */
    private static char m21304d(byte b) {
        return (char) f16992D[b & 15];
    }

    /* renamed from: e */
    private static char m21302e(byte b) {
        return (char) f16993E[b & 31];
    }

    /* renamed from: f */
    private static char m21300f(byte b) {
        return (char) f16994F[b & 31];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Cea608Decoder.java */
    /* renamed from: com.google.android.exoplayer2.text.a.a$a */
    /* loaded from: classes.dex */
    public static class C2402a {

        /* renamed from: a */
        private static final int f17033a = 32;

        /* renamed from: b */
        private static final int f17034b = 15;

        /* renamed from: c */
        private final List<C2403a> f17035c = new ArrayList();

        /* renamed from: d */
        private final List<SpannableString> f17036d = new ArrayList();

        /* renamed from: e */
        private final StringBuilder f17037e = new StringBuilder();

        /* renamed from: f */
        private int f17038f;

        /* renamed from: g */
        private int f17039g;

        /* renamed from: h */
        private int f17040h;

        /* renamed from: i */
        private int f17041i;

        /* renamed from: j */
        private int f17042j;

        public C2402a(int i, int i2) {
            m21292a(i);
            m21287b(i2);
        }

        /* renamed from: a */
        public void m21292a(int i) {
            this.f17041i = i;
            this.f17035c.clear();
            this.f17036d.clear();
            this.f17037e.setLength(0);
            this.f17038f = 15;
            this.f17039g = 0;
            this.f17040h = 0;
        }

        /* renamed from: b */
        public void m21287b(int i) {
            this.f17042j = i;
        }

        /* renamed from: a */
        public boolean m21294a() {
            return this.f17035c.isEmpty() && this.f17036d.isEmpty() && this.f17037e.length() == 0;
        }

        /* renamed from: b */
        public void m21288b() {
            C2403a aVar;
            int length = this.f17037e.length();
            if (length > 0) {
                this.f17037e.delete(length - 1, length);
                for (int size = this.f17035c.size() - 1; size >= 0; size--) {
                    if (this.f17035c.get(size).f17045c == length) {
                        aVar.f17045c--;
                    } else {
                        return;
                    }
                }
            }
        }

        /* renamed from: c */
        public int m21285c() {
            return this.f17038f;
        }

        /* renamed from: c */
        public void m21284c(int i) {
            this.f17038f = i;
        }

        /* renamed from: d */
        public void m21283d() {
            this.f17036d.add(m21281e());
            this.f17037e.setLength(0);
            this.f17035c.clear();
            int min = Math.min(this.f17042j, this.f17038f);
            while (this.f17036d.size() >= min) {
                this.f17036d.remove(0);
            }
        }

        /* renamed from: d */
        public void m21282d(int i) {
            this.f17039g = i;
        }

        /* renamed from: e */
        public void m21280e(int i) {
            this.f17040h = i;
        }

        /* renamed from: a */
        public void m21291a(int i, boolean z) {
            this.f17035c.add(new C2403a(i, z, this.f17037e.length()));
        }

        /* renamed from: a */
        public void m21293a(char c) {
            this.f17037e.append(c);
        }

        /* renamed from: e */
        public SpannableString m21281e() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f17037e);
            int length = spannableStringBuilder.length();
            int i = 0;
            int i2 = -1;
            int i3 = -1;
            int i4 = 0;
            int i5 = -1;
            int i6 = -1;
            boolean z = false;
            while (i < this.f17035c.size()) {
                C2403a aVar = this.f17035c.get(i);
                boolean z2 = aVar.f17044b;
                int i7 = aVar.f17043a;
                if (i7 != 8) {
                    z = i7 == 7;
                    if (i7 != 7) {
                        i6 = Cea608Decoder.f17007m[i7];
                    }
                }
                int i8 = aVar.f17045c;
                i++;
                if (i8 != (i < this.f17035c.size() ? this.f17035c.get(i).f17045c : length)) {
                    if (i2 != -1 && !z2) {
                        m21290a(spannableStringBuilder, i2, i8);
                        i2 = -1;
                    } else if (i2 == -1 && z2) {
                        i2 = i8;
                    }
                    if (i3 != -1 && !z) {
                        m21286b(spannableStringBuilder, i3, i8);
                        i3 = -1;
                    } else if (i3 == -1 && z) {
                        i3 = i8;
                    }
                    if (i6 != i5) {
                        m21289a(spannableStringBuilder, i4, i8, i5);
                        i5 = i6;
                        i4 = i8;
                    }
                }
            }
            if (!(i2 == -1 || i2 == length)) {
                m21290a(spannableStringBuilder, i2, length);
            }
            if (!(i3 == -1 || i3 == length)) {
                m21286b(spannableStringBuilder, i3, length);
            }
            if (i4 != length) {
                m21289a(spannableStringBuilder, i4, length, i5);
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* renamed from: f */
        public Cue m21279f() {
            int i;
            float f;
            int i2;
            int i3;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i4 = 0; i4 < this.f17036d.size(); i4++) {
                spannableStringBuilder.append((CharSequence) this.f17036d.get(i4));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m21281e());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i5 = this.f17039g + this.f17040h;
            int length = (32 - i5) - spannableStringBuilder.length();
            int i6 = i5 - length;
            if (this.f17041i == 2 && (Math.abs(i6) < 3 || length < 0)) {
                f = 0.5f;
                i = 1;
            } else if (this.f17041i != 2 || i6 <= 0) {
                f = ((i5 / 32.0f) * 0.8f) + 0.1f;
                i = 0;
            } else {
                f = (((32 - length) / 32.0f) * 0.8f) + 0.1f;
                i = 2;
            }
            if (this.f17041i == 1 || (i3 = this.f17038f) > 7) {
                i3 = (this.f17038f - 15) - 2;
                i2 = 2;
            } else {
                i2 = 0;
            }
            return new Cue(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, i3, 1, i2, f, i, Float.MIN_VALUE);
        }

        public String toString() {
            return this.f17037e.toString();
        }

        /* renamed from: a */
        private static void m21290a(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }

        /* renamed from: b */
        private static void m21286b(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i, i2, 33);
        }

        /* renamed from: a */
        private static void m21289a(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3) {
            if (i3 != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i, i2, 33);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: Cea608Decoder.java */
        /* renamed from: com.google.android.exoplayer2.text.a.a$a$a */
        /* loaded from: classes.dex */
        public static class C2403a {

            /* renamed from: a */
            public final int f17043a;

            /* renamed from: b */
            public final boolean f17044b;

            /* renamed from: c */
            public int f17045c;

            public C2403a(int i, boolean z, int i2) {
                this.f17043a = i;
                this.f17044b = z;
                this.f17045c = i2;
            }
        }
    }
}
