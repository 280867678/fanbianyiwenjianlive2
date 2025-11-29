package com.google.android.exoplayer2.text.p194a;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.core.p026d.p027a.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.flyco.tablayout.C2400a;
import com.google.android.exoplayer2.extractor.p188ts.PsExtractor;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.SubtitleInputBuffer;
import com.google.android.exoplayer2.text.SubtitleOutputBuffer;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.niming.weipa.model.RefreshEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlinx.coroutines.scheduling.C7427n;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.google.android.exoplayer2.text.a.a */
/* loaded from: classes.dex */
public final class Cea608Decoder extends CeaDecoder {

    /* renamed from: A */
    private static final byte f19015A = 36;

    /* renamed from: B */
    private static final byte f19016B = 33;

    /* renamed from: a */
    private static final int f19021a = 4;

    /* renamed from: b */
    private static final int f19022b = 2;

    /* renamed from: c */
    private static final int f19023c = 1;

    /* renamed from: d */
    private static final int f19024d = 0;

    /* renamed from: e */
    private static final int f19025e = 1;

    /* renamed from: f */
    private static final int f19026f = 4;

    /* renamed from: g */
    private static final int f19027g = 0;

    /* renamed from: h */
    private static final int f19028h = 1;

    /* renamed from: i */
    private static final int f19029i = 2;

    /* renamed from: j */
    private static final int f19030j = 3;

    /* renamed from: n */
    private static final int f19034n = 7;

    /* renamed from: o */
    private static final int f19035o = 8;

    /* renamed from: p */
    private static final int f19036p = 4;

    /* renamed from: q */
    private static final byte f19037q = -4;

    /* renamed from: r */
    private static final byte f19038r = 32;

    /* renamed from: s */
    private static final byte f19039s = 37;

    /* renamed from: t */
    private static final byte f19040t = 38;

    /* renamed from: u */
    private static final byte f19041u = 39;

    /* renamed from: v */
    private static final byte f19042v = 41;

    /* renamed from: w */
    private static final byte f19043w = 47;

    /* renamed from: x */
    private static final byte f19044x = 44;

    /* renamed from: y */
    private static final byte f19045y = 45;

    /* renamed from: z */
    private static final byte f19046z = 46;

    /* renamed from: H */
    private final int f19048H;

    /* renamed from: I */
    private final int f19049I;

    /* renamed from: L */
    private List<Cue> f19052L;

    /* renamed from: M */
    private List<Cue> f19053M;

    /* renamed from: N */
    private int f19054N;

    /* renamed from: O */
    private int f19055O;

    /* renamed from: P */
    private boolean f19056P;

    /* renamed from: Q */
    private byte f19057Q;

    /* renamed from: R */
    private byte f19058R;

    /* renamed from: k */
    private static final int[] f19031k = {11, 1, 3, 12, 14, 5, 7, 9};

    /* renamed from: l */
    private static final int[] f19032l = {0, 4, 8, 12, 16, 20, 24, 28};

    /* renamed from: m */
    private static final int[] f19033m = {-1, -16711936, -16776961, -16711681, SupportMenu.f4723f, InputDeviceCompat.f5520u, -65281};

    /* renamed from: C */
    private static final int[] f19017C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, RefreshEvent.GET_USER_INFO_EVENT, 93, 237, 243, ItemTouchHelper.AbstractC1034a.f7994b, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};

    /* renamed from: D */
    private static final int[] f19018D = {174, 176, PsExtractor.f17125e, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, IjkMediaMeta.f37957aQ, 251};

    /* renamed from: E */
    private static final int[] f19019E = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, PsExtractor.f17126f, 194, 199, 200, 202, 203, 235, 206, 207, 239, C2400a.f14932e, 217, 249, 219, 171, 187};

    /* renamed from: F */
    private static final int[] f19020F = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* renamed from: G */
    private final ParsableByteArray f19047G = new ParsableByteArray();

    /* renamed from: J */
    private final ArrayList<C2764a> f19050J = new ArrayList<>();

    /* renamed from: K */
    private C2764a f19051K = new C2764a(0, 4);

    /* renamed from: c */
    private static boolean m23890c(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 32;
    }

    /* renamed from: d */
    private static boolean m23888d(byte b, byte b2) {
        return (b & 240) == 16 && (b2 & 192) == 64;
    }

    /* renamed from: e */
    private static boolean m23886e(byte b, byte b2) {
        return (b & 247) == 23 && b2 >= 33 && b2 <= 35;
    }

    /* renamed from: f */
    private static boolean m23884f(byte b, byte b2) {
        return (b & 247) == 20 && (b2 & 240) == 32;
    }

    /* renamed from: g */
    private static boolean m23883g(byte b) {
        return (b & 240) == 16;
    }

    @Override // com.google.android.exoplayer2.text.p194a.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: a */
    public String mo23828a() {
        return "Cea608Decoder";
    }

    @Override // com.google.android.exoplayer2.text.p194a.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: e */
    public void mo23819e() {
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

    public Cea608Decoder(String str, int i) {
        this.f19048H = MimeTypes.f20444ac.equals(str) ? 2 : 3;
        switch (i) {
            case 3:
            case 4:
                this.f19049I = 2;
                break;
            default:
                this.f19049I = 1;
                break;
        }
        m23895a(0);
        m23880l();
    }

    @Override // com.google.android.exoplayer2.text.p194a.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: d */
    public void mo23820d() {
        super.mo23820d();
        this.f19052L = null;
        this.f19053M = null;
        m23895a(0);
        m23892b(4);
        m23880l();
        this.f19056P = false;
        this.f19057Q = (byte) 0;
        this.f19058R = (byte) 0;
    }

    @Override // com.google.android.exoplayer2.text.p194a.CeaDecoder
    /* renamed from: f */
    protected boolean mo23818f() {
        return this.f19052L != this.f19053M;
    }

    @Override // com.google.android.exoplayer2.text.p194a.CeaDecoder
    /* renamed from: g */
    protected Subtitle mo23817g() {
        List<Cue> list = this.f19052L;
        this.f19053M = list;
        return new CeaSubtitle(list);
    }

    @Override // com.google.android.exoplayer2.text.p194a.CeaDecoder
    /* renamed from: a */
    protected void mo23826a(SubtitleInputBuffer fVar) {
        this.f19047G.m22780a(fVar.f15695e.array(), fVar.f15695e.limit());
        boolean z = false;
        boolean z2 = false;
        while (true) {
            int b = this.f19047G.m22778b();
            int i = this.f19048H;
            if (b < i) {
                break;
            }
            byte h = i == 2 ? (byte) -4 : (byte) this.f19047G.m22767h();
            byte h2 = (byte) (this.f19047G.m22767h() & C7427n.f36217c);
            byte h3 = (byte) (this.f19047G.m22767h() & C7427n.f36217c);
            if ((h & 6) == 4 && (this.f19049I != 1 || (h & 1) == 0)) {
                if (this.f19049I != 2 || (h & 1) == 1) {
                    if (h2 != 0 || h3 != 0) {
                        if ((h2 & 247) == 17 && (h3 & 240) == 48) {
                            this.f19051K.m23878a(m23889d(h3));
                        } else if ((h2 & 246) == 18 && (h3 & 224) == 32) {
                            this.f19051K.m23873b();
                            if ((h2 & 1) == 0) {
                                this.f19051K.m23878a(m23887e(h3));
                            } else {
                                this.f19051K.m23878a(m23885f(h3));
                            }
                        } else if ((h2 & 224) == 0) {
                            z2 = m23896a(h2, h3);
                            z = true;
                        } else {
                            this.f19051K.m23878a(m23891c(h2));
                            if ((h3 & 224) != 0) {
                                this.f19051K.m23878a(m23891c(h3));
                            }
                        }
                        z = true;
                    }
                }
            }
        }
        if (z) {
            if (!z2) {
                this.f19056P = false;
            }
            int i2 = this.f19054N;
            if (i2 == 1 || i2 == 3) {
                this.f19052L = m23881k();
            }
        }
    }

    /* renamed from: a */
    private boolean m23896a(byte b, byte b2) {
        boolean g = m23883g(b);
        if (g) {
            if (this.f19056P && this.f19057Q == b && this.f19058R == b2) {
                this.f19056P = false;
                return true;
            }
            this.f19056P = true;
            this.f19057Q = b;
            this.f19058R = b2;
        }
        if (m23890c(b, b2)) {
            m23897a(b2);
        } else if (m23888d(b, b2)) {
            m23893b(b, b2);
        } else if (m23886e(b, b2)) {
            this.f19051K.m23865e(b2 - 32);
        } else if (m23884f(b, b2)) {
            m23894b(b2);
        }
        return g;
    }

    /* renamed from: a */
    private void m23897a(byte b) {
        this.f19051K.m23878a(' ');
        this.f19051K.m23876a((b >> 1) & 7, (b & 1) == 1);
    }

    /* renamed from: b */
    private void m23893b(byte b, byte b2) {
        int i = f19031k[b & 7];
        boolean z = false;
        if ((b2 & f19038r) != 0) {
            i++;
        }
        if (i != this.f19051K.m23870c()) {
            if (this.f19054N != 1 && !this.f19051K.m23879a()) {
                this.f19051K = new C2764a(this.f19054N, this.f19055O);
                this.f19050J.add(this.f19051K);
            }
            this.f19051K.m23869c(i);
        }
        boolean z2 = (b2 & 16) == 16;
        if ((b2 & 1) == 1) {
            z = true;
        }
        int i2 = (b2 >> 1) & 7;
        this.f19051K.m23876a(z2 ? 8 : i2, z);
        if (z2) {
            this.f19051K.m23867d(f19032l[i2]);
        }
    }

    /* renamed from: b */
    private void m23894b(byte b) {
        if (b == 32) {
            m23895a(2);
        } else if (b != 41) {
            switch (b) {
                case 37:
                    m23895a(1);
                    m23892b(2);
                    return;
                case 38:
                    m23895a(1);
                    m23892b(3);
                    return;
                case 39:
                    m23895a(1);
                    m23892b(4);
                    return;
                default:
                    int i = this.f19054N;
                    if (i != 0) {
                        if (b == 33) {
                            this.f19051K.m23873b();
                            return;
                        } else if (b != 36) {
                            switch (b) {
                                case 44:
                                    this.f19052L = null;
                                    if (i == 1 || i == 3) {
                                        m23880l();
                                        return;
                                    }
                                    return;
                                case 45:
                                    if (i == 1 && !this.f19051K.m23879a()) {
                                        this.f19051K.m23868d();
                                        return;
                                    }
                                    return;
                                case 46:
                                    m23880l();
                                    return;
                                case 47:
                                    this.f19052L = m23881k();
                                    m23880l();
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
            m23895a(3);
        }
    }

    /* renamed from: k */
    private List<Cue> m23881k() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f19050J.size(); i++) {
            Cue f = this.f19050J.get(i).m23864f();
            if (f != null) {
                arrayList.add(f);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private void m23895a(int i) {
        int i2 = this.f19054N;
        if (i2 != i) {
            this.f19054N = i;
            m23880l();
            if (i2 == 3 || i == 1 || i == 0) {
                this.f19052L = null;
            }
        }
    }

    /* renamed from: b */
    private void m23892b(int i) {
        this.f19055O = i;
        this.f19051K.m23872b(i);
    }

    /* renamed from: l */
    private void m23880l() {
        this.f19051K.m23877a(this.f19054N);
        this.f19050J.clear();
        this.f19050J.add(this.f19051K);
    }

    /* renamed from: c */
    private static char m23891c(byte b) {
        return (char) f19017C[(b & ByteCompanionObject.MAX_VALUE) - 32];
    }

    /* renamed from: d */
    private static char m23889d(byte b) {
        return (char) f19018D[b & 15];
    }

    /* renamed from: e */
    private static char m23887e(byte b) {
        return (char) f19019E[b & 31];
    }

    /* renamed from: f */
    private static char m23885f(byte b) {
        return (char) f19020F[b & 31];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Cea608Decoder.java */
    /* renamed from: com.google.android.exoplayer2.text.a.a$a */
    /* loaded from: classes.dex */
    public static class C2764a {

        /* renamed from: a */
        private static final int f19059a = 32;

        /* renamed from: b */
        private static final int f19060b = 15;

        /* renamed from: c */
        private final List<C2765a> f19061c = new ArrayList();

        /* renamed from: d */
        private final List<SpannableString> f19062d = new ArrayList();

        /* renamed from: e */
        private final StringBuilder f19063e = new StringBuilder();

        /* renamed from: f */
        private int f19064f;

        /* renamed from: g */
        private int f19065g;

        /* renamed from: h */
        private int f19066h;

        /* renamed from: i */
        private int f19067i;

        /* renamed from: j */
        private int f19068j;

        public C2764a(int i, int i2) {
            m23877a(i);
            m23872b(i2);
        }

        /* renamed from: a */
        public void m23877a(int i) {
            this.f19067i = i;
            this.f19061c.clear();
            this.f19062d.clear();
            this.f19063e.setLength(0);
            this.f19064f = 15;
            this.f19065g = 0;
            this.f19066h = 0;
        }

        /* renamed from: b */
        public void m23872b(int i) {
            this.f19068j = i;
        }

        /* renamed from: a */
        public boolean m23879a() {
            return this.f19061c.isEmpty() && this.f19062d.isEmpty() && this.f19063e.length() == 0;
        }

        /* renamed from: b */
        public void m23873b() {
            C2765a aVar;
            int length = this.f19063e.length();
            if (length > 0) {
                this.f19063e.delete(length - 1, length);
                for (int size = this.f19061c.size() - 1; size >= 0; size--) {
                    if (this.f19061c.get(size).f19071c == length) {
                        aVar.f19071c--;
                    } else {
                        return;
                    }
                }
            }
        }

        /* renamed from: c */
        public int m23870c() {
            return this.f19064f;
        }

        /* renamed from: c */
        public void m23869c(int i) {
            this.f19064f = i;
        }

        /* renamed from: d */
        public void m23868d() {
            this.f19062d.add(m23866e());
            this.f19063e.setLength(0);
            this.f19061c.clear();
            int min = Math.min(this.f19068j, this.f19064f);
            while (this.f19062d.size() >= min) {
                this.f19062d.remove(0);
            }
        }

        /* renamed from: d */
        public void m23867d(int i) {
            this.f19065g = i;
        }

        /* renamed from: e */
        public void m23865e(int i) {
            this.f19066h = i;
        }

        /* renamed from: a */
        public void m23876a(int i, boolean z) {
            this.f19061c.add(new C2765a(i, z, this.f19063e.length()));
        }

        /* renamed from: a */
        public void m23878a(char c) {
            this.f19063e.append(c);
        }

        /* renamed from: e */
        public SpannableString m23866e() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f19063e);
            int length = spannableStringBuilder.length();
            int i = 0;
            int i2 = -1;
            int i3 = -1;
            int i4 = 0;
            int i5 = -1;
            int i6 = -1;
            boolean z = false;
            while (i < this.f19061c.size()) {
                C2765a aVar = this.f19061c.get(i);
                boolean z2 = aVar.f19070b;
                int i7 = aVar.f19069a;
                if (i7 != 8) {
                    z = i7 == 7;
                    if (i7 != 7) {
                        i6 = Cea608Decoder.f19033m[i7];
                    }
                }
                int i8 = aVar.f19071c;
                i++;
                if (i8 != (i < this.f19061c.size() ? this.f19061c.get(i).f19071c : length)) {
                    if (i2 != -1 && !z2) {
                        m23875a(spannableStringBuilder, i2, i8);
                        i2 = -1;
                    } else if (i2 == -1 && z2) {
                        i2 = i8;
                    }
                    if (i3 != -1 && !z) {
                        m23871b(spannableStringBuilder, i3, i8);
                        i3 = -1;
                    } else if (i3 == -1 && z) {
                        i3 = i8;
                    }
                    if (i6 != i5) {
                        m23874a(spannableStringBuilder, i4, i8, i5);
                        i5 = i6;
                        i4 = i8;
                    }
                }
            }
            if (!(i2 == -1 || i2 == length)) {
                m23875a(spannableStringBuilder, i2, length);
            }
            if (!(i3 == -1 || i3 == length)) {
                m23871b(spannableStringBuilder, i3, length);
            }
            if (i4 != length) {
                m23874a(spannableStringBuilder, i4, length, i5);
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* renamed from: f */
        public Cue m23864f() {
            int i;
            float f;
            int i2;
            int i3;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i4 = 0; i4 < this.f19062d.size(); i4++) {
                spannableStringBuilder.append((CharSequence) this.f19062d.get(i4));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m23866e());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i5 = this.f19065g + this.f19066h;
            int length = (32 - i5) - spannableStringBuilder.length();
            int i6 = i5 - length;
            if (this.f19067i == 2 && (Math.abs(i6) < 3 || length < 0)) {
                f = 0.5f;
                i = 1;
            } else if (this.f19067i != 2 || i6 <= 0) {
                f = ((i5 / 32.0f) * 0.8f) + 0.1f;
                i = 0;
            } else {
                f = (((32 - length) / 32.0f) * 0.8f) + 0.1f;
                i = 2;
            }
            if (this.f19067i == 1 || (i3 = this.f19064f) > 7) {
                i3 = (this.f19064f - 15) - 2;
                i2 = 2;
            } else {
                i2 = 0;
            }
            return new Cue(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, i3, 1, i2, f, i, Float.MIN_VALUE);
        }

        public String toString() {
            return this.f19063e.toString();
        }

        /* renamed from: a */
        private static void m23875a(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }

        /* renamed from: b */
        private static void m23871b(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i, i2, 33);
        }

        /* renamed from: a */
        private static void m23874a(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3) {
            if (i3 != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i, i2, 33);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: Cea608Decoder.java */
        /* renamed from: com.google.android.exoplayer2.text.a.a$a$a */
        /* loaded from: classes.dex */
        public static class C2765a {

            /* renamed from: a */
            public final int f19069a;

            /* renamed from: b */
            public final boolean f19070b;

            /* renamed from: c */
            public int f19071c;

            public C2765a(int i, boolean z, int i2) {
                this.f19069a = i;
                this.f19070b = z;
                this.f19071c = i2;
            }
        }
    }
}
