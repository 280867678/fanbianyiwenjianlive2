package tencent.p371l6;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import com.umeng.commonsdk.proguard.TBinaryProtocol;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import tencent.p340k6.Cue;
import tencent.p340k6.Subtitle;
import tencent.p340k6.SubtitleOutputBuffer;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableByteArray;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.l6.c */
/* loaded from: classes.dex */
public final class Cea608Decoder extends CeaDecoder {

    /* renamed from: h */
    public final int f13148h;

    /* renamed from: i */
    public final int f13149i;

    /* renamed from: j */
    public final int f13150j;

    /* renamed from: k */
    public final long f13151k;

    /* renamed from: n */
    public List<Cue> f13154n;

    /* renamed from: o */
    public List<Cue> f13155o;

    /* renamed from: p */
    public int f13156p;

    /* renamed from: q */
    public int f13157q;

    /* renamed from: r */
    public boolean f13158r;

    /* renamed from: s */
    public boolean f13159s;

    /* renamed from: t */
    public byte f13160t;

    /* renamed from: u */
    public byte f13161u;

    /* renamed from: w */
    public boolean f13163w;

    /* renamed from: x */
    public long f13164x;

    /* renamed from: y */
    public static final int[] f13145y = {11, 1, 3, 12, 14, 5, 7, 9};

    /* renamed from: z */
    public static final int[] f13146z = {0, 4, 8, 12, 16, 20, 24, 28};

    /* renamed from: A */
    public static final int[] f13139A = {-1, -16711936, -16776961, -16711681, TBinaryProtocol.f4197a, -256, -65281};

    /* renamed from: B */
    public static final int[] f13140B = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, UMErrorCode.E_UM_BE_SAVE_FAILED, 102, 103, 104, 105, 106, 107, 108, 109, 110, UMErrorCode.E_UM_BE_CREATE_FAILED, UMErrorCode.E_UM_BE_DEFLATE_FAILED, UMErrorCode.E_UM_BE_RAW_OVERSIZE, UMErrorCode.E_UM_BE_FILE_OVERSIZE, 115, 116, 117, 118, 119, 120, 121, IjkMediaMeta.FF_PROFILE_H264_HIGH_422, 231, 247, 209, 241, 9632};

    /* renamed from: C */
    public static final int[] f13141C = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 251};

    /* renamed from: D */
    public static final int[] f13142D = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};

    /* renamed from: E */
    public static final int[] f13143E = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* renamed from: F */
    public static final boolean[] f13144F = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* renamed from: g */
    public final ParsableByteArray f13147g = new ParsableByteArray();

    /* renamed from: l */
    public final ArrayList<C3043a> f13152l = new ArrayList<>();

    /* renamed from: m */
    public C3043a f13153m = new C3043a(0, 4);

    /* renamed from: v */
    public int f13162v = 0;

    /* compiled from: Cea608Decoder.java */
    /* renamed from: tencent.l6.c$a */
    /* loaded from: classes.dex */
    public static final class C3043a {

        /* renamed from: a */
        public final List<C3044a> f13165a = new ArrayList();

        /* renamed from: b */
        public final List<SpannableString> f13166b = new ArrayList();

        /* renamed from: c */
        public final StringBuilder f13167c = new StringBuilder();

        /* renamed from: d */
        public int f13168d;

        /* renamed from: e */
        public int f13169e;

        /* renamed from: f */
        public int f13170f;

        /* renamed from: g */
        public int f13171g;

        /* renamed from: h */
        public int f13172h;

        /* compiled from: Cea608Decoder.java */
        /* renamed from: tencent.l6.c$a$a */
        /* loaded from: classes.dex */
        public static class C3044a {

            /* renamed from: a */
            public final int f13173a;

            /* renamed from: b */
            public final boolean f13174b;

            /* renamed from: c */
            public int f13175c;

            public C3044a(int i, boolean z, int i2) {
                this.f13173a = i;
                this.f13174b = z;
                this.f13175c = i2;
            }
        }

        public C3043a(int i, int i2) {
            m7224f(i);
            this.f13172h = i2;
        }

        /* renamed from: a */
        public void m7229a(char c) {
            if (this.f13167c.length() < 32) {
                this.f13167c.append(c);
            }
        }

        /* renamed from: b */
        public void m7228b() {
            int length = this.f13167c.length();
            if (length > 0) {
                this.f13167c.delete(length - 1, length);
                for (int size = this.f13165a.size() - 1; size >= 0; size--) {
                    C3044a aVar = this.f13165a.get(size);
                    int i = aVar.f13175c;
                    if (i == length) {
                        aVar.f13175c = i - 1;
                    } else {
                        return;
                    }
                }
            }
        }

        /* renamed from: c */
        public Cue m7227c(int i) {
            int i2;
            float f;
            int i3 = this.f13169e + this.f13170f;
            int i4 = 32 - i3;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i5 = 0; i5 < this.f13166b.size(); i5++) {
                SpannableString spannableString = this.f13166b.get(i5);
                int i6 = C6958m0.f26345a;
                if (spannableString.length() > i4) {
                    spannableString = spannableString.subSequence(0, i4);
                }
                spannableStringBuilder.append(spannableString);
                spannableStringBuilder.append('\n');
            }
            SpannableString d = m7226d();
            int i7 = C6958m0.f26345a;
            int length = d.length();
            CharSequence charSequence = d;
            if (length > i4) {
                charSequence = d.subSequence(0, i4);
            }
            spannableStringBuilder.append(charSequence);
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int length2 = i4 - spannableStringBuilder.length();
            int i8 = i3 - length2;
            if (i != Integer.MIN_VALUE) {
                i2 = i;
            } else if (this.f13171g != 2 || (Math.abs(i8) >= 3 && length2 >= 0)) {
                i2 = (this.f13171g != 2 || i8 <= 0) ? 0 : 2;
            } else {
                i2 = 1;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    i3 = 32 - length2;
                }
                f = ((i3 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f = 0.5f;
            }
            float f2 = f;
            int i9 = this.f13168d;
            if (i9 > 7) {
                i9 = (i9 - 15) - 2;
            } else if (this.f13171g == 1) {
                i9 -= this.f13172h - 1;
            }
            return new Cue(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, null, null, i9, 1, Integer.MIN_VALUE, f2, i2, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, null);
        }

        /* renamed from: d */
        public final SpannableString m7226d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f13167c);
            int length = spannableStringBuilder.length();
            int i = -1;
            int i2 = -1;
            int i3 = -1;
            int i4 = -1;
            int i5 = 0;
            int i6 = 0;
            boolean z = false;
            while (i5 < this.f13165a.size()) {
                C3044a aVar = this.f13165a.get(i5);
                boolean z2 = aVar.f13174b;
                int i7 = aVar.f13173a;
                if (i7 != 8) {
                    boolean z3 = i7 == 7;
                    if (i7 != 7) {
                        i4 = Cea608Decoder.f13139A[i7];
                    }
                    z = z3;
                }
                int i8 = aVar.f13175c;
                i5++;
                if (i8 != (i5 < this.f13165a.size() ? this.f13165a.get(i5).f13175c : length)) {
                    if (i != -1 && !z2) {
                        spannableStringBuilder.setSpan(new UnderlineSpan(), i, i8, 33);
                        i = -1;
                    } else if (i == -1 && z2) {
                        i = i8;
                    }
                    if (i2 != -1 && !z) {
                        spannableStringBuilder.setSpan(new StyleSpan(2), i2, i8, 33);
                        i2 = -1;
                    } else if (i2 == -1 && z) {
                        i2 = i8;
                    }
                    if (i4 != i3) {
                        if (i3 != -1) {
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i6, i8, 33);
                        }
                        i6 = i8;
                        i3 = i4;
                    }
                }
            }
            if (!(i == -1 || i == length)) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
            }
            if (!(i2 == -1 || i2 == length)) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i2, length, 33);
            }
            if (!(i6 == length || i3 == -1)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i6, length, 33);
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* renamed from: e */
        public boolean m7225e() {
            return this.f13165a.isEmpty() && this.f13166b.isEmpty() && this.f13167c.length() == 0;
        }

        /* renamed from: f */
        public void m7224f(int i) {
            this.f13171g = i;
            this.f13165a.clear();
            this.f13166b.clear();
            this.f13167c.setLength(0);
            this.f13168d = 15;
            this.f13169e = 0;
            this.f13170f = 0;
        }
    }

    public Cea608Decoder(String str, int i, long j) {
        this.f13151k = j > 0 ? j * 1000 : -9223372036854775807L;
        this.f13148h = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i == 1) {
            this.f13150j = 0;
            this.f13149i = 0;
        } else if (i == 2) {
            this.f13150j = 1;
            this.f13149i = 0;
        } else if (i == 3) {
            this.f13150j = 0;
            this.f13149i = 1;
        } else if (i != 4) {
            Log.w("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f13150j = 0;
            this.f13149i = 0;
        } else {
            this.f13150j = 1;
            this.f13149i = 1;
        }
        m7231l(0);
        m7232k();
        this.f13163w = true;
        this.f13164x = -9223372036854775807L;
    }

    @Override // tencent.p371l6.CeaDecoder
    /* renamed from: e */
    public Subtitle mo7211e() {
        List<Cue> list = this.f13154n;
        this.f13155o = list;
        Objects.requireNonNull(list);
        return new CeaSubtitle(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:206:0x008f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0015 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    @Override // tencent.p371l6.CeaDecoder
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo7210f(tencent.p340k6.SubtitleInputBuffer r14) {
        /*
            Method dump skipped, instructions count: 758
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p371l6.Cea608Decoder.mo7210f(tencent.k6.i):void");
    }

    @Override // tencent.p371l6.CeaDecoder, tencent.p803z4.Decoder
    public void flush() {
        super.flush();
        this.f13154n = null;
        this.f13155o = null;
        m7231l(0);
        m7230m(4);
        m7232k();
        this.f13158r = false;
        this.f13159s = false;
        this.f13160t = (byte) 0;
        this.f13161u = (byte) 0;
        this.f13162v = 0;
        this.f13163w = true;
        this.f13164x = -9223372036854775807L;
    }

    @Override // tencent.p371l6.CeaDecoder
    /* renamed from: g */
    public SubtitleOutputBuffer mo368c() {
        SubtitleOutputBuffer pollFirst;
        SubtitleOutputBuffer g = super.mo368c();
        if (g != null) {
            return g;
        }
        long j = this.f13151k;
        boolean z = false;
        if (j != -9223372036854775807L) {
            long j2 = this.f13164x;
            if (j2 != -9223372036854775807L && this.f13229e - j2 >= j) {
                z = true;
            }
        }
        if (!z || (pollFirst = this.f13226b.pollFirst()) == null) {
            return null;
        }
        List<Cue> emptyList = Collections.emptyList();
        this.f13154n = emptyList;
        this.f13164x = -9223372036854775807L;
        this.f13155o = emptyList;
        Objects.requireNonNull(emptyList);
        pollFirst.m7454p(this.f13229e, new CeaSubtitle(emptyList), RecyclerView.FOREVER_NS);
        return pollFirst;
    }

    @Override // tencent.p371l6.CeaDecoder
    /* renamed from: h */
    public boolean mo7208h() {
        return this.f13154n != this.f13155o;
    }

    /* renamed from: j */
    public final List<Cue> m7233j() {
        int size = this.f13152l.size();
        ArrayList arrayList = new ArrayList(size);
        int i = 2;
        for (int i2 = 0; i2 < size; i2++) {
            Cue c = this.f13152l.get(i2).m7227c(Integer.MIN_VALUE);
            arrayList.add(c);
            if (c != null) {
                i = Math.min(i, c.f12572i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            Cue bVar = (Cue) arrayList.get(i3);
            if (bVar != null) {
                if (bVar.f12572i != i) {
                    bVar = this.f13152l.get(i3).m7227c(i);
                    Objects.requireNonNull(bVar);
                }
                arrayList2.add(bVar);
            }
        }
        return arrayList2;
    }

    /* renamed from: k */
    public final void m7232k() {
        this.f13153m.m7224f(this.f13156p);
        this.f13152l.clear();
        this.f13152l.add(this.f13153m);
    }

    /* renamed from: l */
    public final void m7231l(int i) {
        int i2 = this.f13156p;
        if (i2 != i) {
            this.f13156p = i;
            if (i == 3) {
                for (int i3 = 0; i3 < this.f13152l.size(); i3++) {
                    this.f13152l.get(i3).f13171g = i;
                }
                return;
            }
            m7232k();
            if (i2 == 3 || i == 1 || i == 0) {
                this.f13154n = Collections.emptyList();
            }
        }
    }

    /* renamed from: m */
    public final void m7230m(int i) {
        this.f13157q = i;
        this.f13153m.f13172h = i;
    }

    @Override // tencent.p371l6.CeaDecoder, tencent.p803z4.Decoder
    public void release() {
    }
}
