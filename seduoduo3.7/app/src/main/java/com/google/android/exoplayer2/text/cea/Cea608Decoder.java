package com.google.android.exoplayer2.text.cea;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.SubtitleOutputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public final class Cea608Decoder extends CeaDecoder {

    /* renamed from: g */
    public static final int[] f18066g = {11, 1, 3, 12, 14, 5, 7, 9};

    /* renamed from: h */
    public static final int[] f18067h = {0, 4, 8, 12, 16, 20, 24, 28};

    /* renamed from: i */
    public static final int[] f18068i = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* renamed from: j */
    public static final int[] f18069j = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, TbsListener.ErrorCode.CREATE_TEMP_CONF_ERROR, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS, 93, TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, TbsListener.ErrorCode.RENAME_FAIL, 247, TbsListener.ErrorCode.DEXOPT_EXCEPTION, TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID, 9632};

    /* renamed from: k */
    public static final int[] f18070k = {TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_6, 189, 191, 8482, TbsListener.ErrorCode.STARTDOWNLOAD_3, TbsListener.ErrorCode.STARTDOWNLOAD_4, 9834, TbsListener.ErrorCode.EXCEED_INCR_UPDATE, 32, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, TbsListener.ErrorCode.DEXOAT_EXCEPTION, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS, TbsListener.ErrorCode.TPATCH_FAIL, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 251};

    /* renamed from: l */
    public static final int[] f18071l = {193, TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM, TbsListener.ErrorCode.EXCEED_COPY_RETRY_NUM, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, TbsListener.ErrorCode.COPY_INSTALL_SUCCESS, 252, 8216, TbsListener.ErrorCode.STARTDOWNLOAD_2, 42, 39, 8212, TbsListener.ErrorCode.STARTDOWNLOAD_10, 8480, 8226, 8220, 8221, 192, 194, 199, 200, TbsListener.ErrorCode.APK_PATH_ERROR, TbsListener.ErrorCode.APK_VERSION_ERROR, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL, TbsListener.ErrorCode.UNZIP_IO_ERROR, TbsListener.ErrorCode.UNZIP_OTHER_ERROR, TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL, TbsListener.ErrorCode.COPY_FAIL, TbsListener.ErrorCode.INCR_UPDATE_FAIL, 249, TbsListener.ErrorCode.RENAME_EXCEPTION, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1, 187};

    /* renamed from: m */
    public static final int[] f18072m = {195, TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, TbsListener.ErrorCode.UNZIP_DIR_ERROR, TbsListener.ErrorCode.APK_INVALID, TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS, TbsListener.ErrorCode.ROM_NOT_ENOUGH, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, TbsListener.ErrorCode.COPY_SRCDIR_ERROR, 245, 123, 125, 92, 94, 95, 124, 126, 196, TbsListener.ErrorCode.INCR_ERROR_DETAIL, TbsListener.ErrorCode.COPY_TMPDIR_ERROR, 246, TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, TbsListener.ErrorCode.STARTDOWNLOAD_6, TbsListener.ErrorCode.STARTDOWNLOAD_5, 9474, 197, TbsListener.ErrorCode.INSTALL_FROM_UNZIP, TbsListener.ErrorCode.INCR_UPDATE_ERROR, 248, 9484, 9488, 9492, 9496};

    /* renamed from: n */
    public static final boolean[] f18073n = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* renamed from: A */
    public boolean f18074A;

    /* renamed from: B */
    public byte f18075B;

    /* renamed from: C */
    public byte f18076C;

    /* renamed from: E */
    public boolean f18078E;

    /* renamed from: F */
    public long f18079F;

    /* renamed from: p */
    public final int f18081p;

    /* renamed from: q */
    public final int f18082q;

    /* renamed from: r */
    public final int f18083r;

    /* renamed from: s */
    public final long f18084s;
    @Nullable

    /* renamed from: v */
    public List<Cue> f18087v;
    @Nullable

    /* renamed from: w */
    public List<Cue> f18088w;

    /* renamed from: x */
    public int f18089x;

    /* renamed from: y */
    public int f18090y;

    /* renamed from: z */
    public boolean f18091z;

    /* renamed from: o */
    public final ParsableByteArray f18080o = new ParsableByteArray();

    /* renamed from: t */
    public final ArrayList<CueBuilder> f18085t = new ArrayList<>();

    /* renamed from: u */
    public CueBuilder f18086u = new CueBuilder(0, 4);

    /* renamed from: D */
    public int f18077D = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class CueBuilder {

        /* renamed from: a */
        public final List<CueStyle> f18092a = new ArrayList();

        /* renamed from: b */
        public final List<SpannableString> f18093b = new ArrayList();

        /* renamed from: c */
        public final StringBuilder f18094c = new StringBuilder();

        /* renamed from: d */
        public int f18095d;

        /* renamed from: e */
        public int f18096e;

        /* renamed from: f */
        public int f18097f;

        /* renamed from: g */
        public int f18098g;

        /* renamed from: h */
        public int f18099h;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public static class CueStyle {

            /* renamed from: a */
            public final int f18100a;

            /* renamed from: b */
            public final boolean f18101b;

            /* renamed from: c */
            public int f18102c;

            public CueStyle(int i, boolean z, int i2) {
                this.f18100a = i;
                this.f18101b = z;
                this.f18102c = i2;
            }
        }

        public CueBuilder(int i, int i2) {
            m26901b(i);
            this.f18099h = i2;
        }

        /* renamed from: d */
        public void m26894d(int i) {
            this.f18099h = i;
        }

        /* renamed from: b */
        public void m26901b(int i) {
            this.f18098g = i;
            this.f18092a.clear();
            this.f18093b.clear();
            this.f18094c.setLength(0);
            this.f18095d = 15;
            this.f18096e = 0;
            this.f18097f = 0;
        }

        /* renamed from: c */
        public boolean m26898c() {
            return this.f18092a.isEmpty() && this.f18093b.isEmpty() && this.f18094c.length() == 0;
        }

        /* renamed from: d */
        public void m26895d() {
            this.f18093b.add(m26902b());
            this.f18094c.setLength(0);
            this.f18092a.clear();
            int min = Math.min(this.f18099h, this.f18095d);
            while (this.f18093b.size() >= min) {
                this.f18093b.remove(0);
            }
        }

        /* renamed from: a */
        public void m26907a(int i, boolean z) {
            this.f18092a.add(new CueStyle(i, z, this.f18094c.length()));
        }

        /* renamed from: a */
        public void m26910a() {
            int length = this.f18094c.length();
            if (length > 0) {
                this.f18094c.delete(length - 1, length);
                for (int size = this.f18092a.size() - 1; size >= 0; size--) {
                    CueStyle cueStyle = this.f18092a.get(size);
                    int i = cueStyle.f18102c;
                    if (i == length) {
                        cueStyle.f18102c = i - 1;
                    } else {
                        return;
                    }
                }
            }
        }

        /* renamed from: c */
        public void m26897c(int i) {
            this.f18098g = i;
        }

        /* renamed from: b */
        public final SpannableString m26902b() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f18094c);
            int length = spannableStringBuilder.length();
            int i = 0;
            int i2 = -1;
            int i3 = -1;
            int i4 = 0;
            int i5 = -1;
            int i6 = -1;
            boolean z = false;
            while (i < this.f18092a.size()) {
                CueStyle cueStyle = this.f18092a.get(i);
                boolean z2 = cueStyle.f18101b;
                int i7 = cueStyle.f18100a;
                if (i7 != 8) {
                    boolean z3 = i7 == 7;
                    if (i7 != 7) {
                        i6 = Cea608Decoder.f18068i[i7];
                    }
                    z = z3;
                }
                int i8 = cueStyle.f18102c;
                i++;
                if (i8 != (i < this.f18092a.size() ? this.f18092a.get(i).f18102c : length)) {
                    if (i2 != -1 && !z2) {
                        m26900b(spannableStringBuilder, i2, i8);
                        i2 = -1;
                    } else if (i2 == -1 && z2) {
                        i2 = i8;
                    }
                    if (i3 != -1 && !z) {
                        m26906a(spannableStringBuilder, i3, i8);
                        i3 = -1;
                    } else if (i3 == -1 && z) {
                        i3 = i8;
                    }
                    if (i6 != i5) {
                        m26905a(spannableStringBuilder, i4, i8, i5);
                        i5 = i6;
                        i4 = i8;
                    }
                }
            }
            if (!(i2 == -1 || i2 == length)) {
                m26900b(spannableStringBuilder, i2, length);
            }
            if (!(i3 == -1 || i3 == length)) {
                m26906a(spannableStringBuilder, i3, length);
            }
            if (i4 != length) {
                m26905a(spannableStringBuilder, i4, length, i5);
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* renamed from: a */
        public void m26909a(char c) {
            if (this.f18094c.length() < 32) {
                this.f18094c.append(c);
            }
        }

        @Nullable
        /* renamed from: a */
        public Cue m26908a(int i) {
            float f;
            int i2 = this.f18096e + this.f18097f;
            int i3 = 32 - i2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i4 = 0; i4 < this.f18093b.size(); i4++) {
                spannableStringBuilder.append(Util.m25336a(this.f18093b.get(i4), i3));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append(Util.m25336a(m26902b(), i3));
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int length = i3 - spannableStringBuilder.length();
            int i5 = i2 - length;
            if (i == Integer.MIN_VALUE) {
                if (this.f18098g != 2 || (Math.abs(i5) >= 3 && length >= 0)) {
                    i = (this.f18098g != 2 || i5 <= 0) ? 0 : 2;
                } else {
                    i = 1;
                }
            }
            if (i != 1) {
                if (i == 2) {
                    i2 = 32 - length;
                }
                f = ((i2 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f = 0.5f;
            }
            int i6 = this.f18095d;
            if (i6 > 7) {
                i6 = (i6 - 15) - 2;
            } else if (this.f18098g == 1) {
                i6 -= this.f18099h - 1;
            }
            return new Cue.Builder().m26970a(spannableStringBuilder).m26965b(Layout.Alignment.ALIGN_NORMAL).m26974a(i6, 1).m26968b(f).m26966b(i).m26976a();
        }

        /* renamed from: b */
        public static void m26900b(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }

        /* renamed from: a */
        public static void m26906a(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i, i2, 33);
        }

        /* renamed from: a */
        public static void m26905a(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3) {
            if (i3 != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i, i2, 33);
            }
        }
    }

    public Cea608Decoder(String str, int i, long j) {
        this.f18084s = j > 0 ? j * 1000 : -9223372036854775807L;
        this.f18081p = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i == 1) {
            this.f18083r = 0;
            this.f18082q = 0;
        } else if (i == 2) {
            this.f18083r = 1;
            this.f18082q = 0;
        } else if (i == 3) {
            this.f18083r = 0;
            this.f18082q = 1;
        } else if (i != 4) {
            Log.m25592d("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f18083r = 0;
            this.f18082q = 0;
        } else {
            this.f18083r = 1;
            this.f18082q = 1;
        }
        m26936a(0);
        m26917i();
        this.f18078E = true;
        this.f18079F = -9223372036854775807L;
    }

    /* renamed from: b */
    public static int m26934b(byte b) {
        return (b >> 3) & 1;
    }

    /* renamed from: c */
    public static boolean m26930c(byte b, byte b2) {
        return (b & 246) == 18 && (b2 & 224) == 32;
    }

    /* renamed from: d */
    public static char m26929d(byte b) {
        return (char) f18072m[b & 31];
    }

    /* renamed from: d */
    public static boolean m26928d(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 32;
    }

    /* renamed from: e */
    public static char m26927e(byte b) {
        return (char) f18070k[b & 15];
    }

    /* renamed from: e */
    public static boolean m26926e(byte b, byte b2) {
        return (b & 246) == 20 && (b2 & 240) == 32;
    }

    /* renamed from: f */
    public static boolean m26924f(byte b, byte b2) {
        return (b & 240) == 16 && (b2 & 192) == 64;
    }

    /* renamed from: g */
    public static boolean m26921g(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 48;
    }

    /* renamed from: h */
    public static boolean m26919h(byte b) {
        return (b & 224) == 0;
    }

    /* renamed from: h */
    public static boolean m26918h(byte b, byte b2) {
        return (b & 247) == 23 && b2 >= 33 && b2 <= 35;
    }

    /* renamed from: i */
    public static boolean m26916i(byte b) {
        return (b & 240) == 16;
    }

    /* renamed from: j */
    public static boolean m26913j(byte b) {
        return (b & 247) == 20;
    }

    /* renamed from: k */
    public static boolean m26912k(byte b) {
        return 1 <= b && b <= 15;
    }

    /* renamed from: b */
    public final void m26933b(byte b, byte b2) {
        int i = f18066g[b & 7];
        boolean z = false;
        if ((b2 & 32) != 0) {
            i++;
        }
        if (i != this.f18086u.f18095d) {
            if (this.f18089x != 1 && !this.f18086u.m26898c()) {
                this.f18086u = new CueBuilder(this.f18089x, this.f18090y);
                this.f18085t.add(this.f18086u);
            }
            this.f18086u.f18095d = i;
        }
        boolean z2 = (b2 & 16) == 16;
        if ((b2 & 1) == 1) {
            z = true;
        }
        int i2 = (b2 >> 1) & 7;
        this.f18086u.m26907a(z2 ? 8 : i2, z);
        if (z2) {
            this.f18086u.f18096e = f18067h[i2];
        }
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    /* renamed from: c */
    public Subtitle mo26849c() {
        List<Cue> list = this.f18087v;
        this.f18088w = list;
        Assertions.m25717a(list);
        return new CeaSubtitle(list);
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    /* renamed from: f */
    public boolean mo26846f() {
        return this.f18087v != this.f18088w;
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    public void flush() {
        super.flush();
        this.f18087v = null;
        this.f18088w = null;
        m26936a(0);
        m26932b(4);
        m26917i();
        this.f18091z = false;
        this.f18074A = false;
        this.f18075B = (byte) 0;
        this.f18076C = (byte) 0;
        this.f18077D = 0;
        this.f18078E = true;
        this.f18079F = -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public String getName() {
        return "Cea608Decoder";
    }

    /* renamed from: h */
    public final List<Cue> m26920h() {
        int size = this.f18085t.size();
        ArrayList arrayList = new ArrayList(size);
        int i = 2;
        for (int i2 = 0; i2 < size; i2++) {
            Cue a = this.f18085t.get(i2).m26908a(Integer.MIN_VALUE);
            arrayList.add(a);
            if (a != null) {
                i = Math.min(i, a.f18019j);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            Cue cue = (Cue) arrayList.get(i3);
            if (cue != null) {
                if (cue.f18019j != i) {
                    Cue a2 = this.f18085t.get(i3).m26908a(i);
                    Assertions.m25717a(a2);
                    cue = a2;
                }
                arrayList2.add(cue);
            }
        }
        return arrayList2;
    }

    /* renamed from: i */
    public final void m26917i() {
        this.f18086u.m26901b(this.f18089x);
        this.f18085t.clear();
        this.f18085t.add(this.f18086u);
    }

    /* renamed from: j */
    public final boolean m26914j() {
        return (this.f18084s == -9223372036854775807L || this.f18079F == -9223372036854775807L || m26847e() - this.f18079F < this.f18084s) ? false : true;
    }

    /* renamed from: l */
    public final boolean m26911l(byte b) {
        if (m26919h(b)) {
            this.f18077D = m26934b(b);
        }
        return this.f18077D == this.f18083r;
    }

    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    public void release() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder, com.google.android.exoplayer2.decoder.Decoder
    @Nullable
    /* renamed from: a */
    public SubtitleOutputBuffer mo26857a() throws SubtitleDecoderException {
        SubtitleOutputBuffer d;
        SubtitleOutputBuffer a = super.mo26857a();
        if (a != null) {
            return a;
        }
        if (!m26914j() || (d = m26848d()) == null) {
            return null;
        }
        this.f18087v = Collections.emptyList();
        this.f18079F = -9223372036854775807L;
        d.m26950a(m26847e(), mo26849c(), Long.MAX_VALUE);
        return d;
    }

    /* renamed from: f */
    public final void m26925f(byte b) {
        this.f18086u.m26909a(' ');
        this.f18086u.m26907a((b >> 1) & 7, (b & 1) == 1);
    }

    /* renamed from: g */
    public final void m26922g(byte b) {
        if (b == 32) {
            m26936a(2);
        } else if (b != 41) {
            switch (b) {
                case 37:
                    m26936a(1);
                    m26932b(2);
                    return;
                case 38:
                    m26936a(1);
                    m26932b(3);
                    return;
                case 39:
                    m26936a(1);
                    m26932b(4);
                    return;
                default:
                    int i = this.f18089x;
                    if (i != 0) {
                        if (b == 33) {
                            this.f18086u.m26910a();
                            return;
                        } else if (b != 36) {
                            switch (b) {
                                case 44:
                                    this.f18087v = Collections.emptyList();
                                    int i2 = this.f18089x;
                                    if (i2 == 1 || i2 == 3) {
                                        m26917i();
                                        return;
                                    }
                                    return;
                                case 45:
                                    if (i == 1 && !this.f18086u.m26898c()) {
                                        this.f18086u.m26895d();
                                        return;
                                    }
                                    return;
                                case 46:
                                    m26917i();
                                    return;
                                case 47:
                                    this.f18087v = m26920h();
                                    m26917i();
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
            m26936a(3);
        }
    }

    /* renamed from: c */
    public static char m26931c(byte b) {
        return (char) f18071l[b & 31];
    }

    /* renamed from: i */
    public final void m26915i(byte b, byte b2) {
        if (m26912k(b)) {
            this.f18078E = false;
        } else if (m26913j(b)) {
            if (!(b2 == 32 || b2 == 47)) {
                switch (b2) {
                    case 37:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (b2) {
                            case 41:
                                break;
                            case 42:
                            case 43:
                                this.f18078E = false;
                                return;
                            default:
                                return;
                        }
                }
            }
            this.f18078E = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x006f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0017 A[SYNTHETIC] */
    @Override // com.google.android.exoplayer2.text.cea.CeaDecoder
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo26855a(com.google.android.exoplayer2.text.SubtitleInputBuffer r10) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.cea.Cea608Decoder.mo26855a(com.google.android.exoplayer2.text.SubtitleInputBuffer):void");
    }

    /* renamed from: b */
    public final void m26932b(int i) {
        this.f18090y = i;
        this.f18086u.m26894d(i);
    }

    /* renamed from: a */
    public final boolean m26935a(boolean z, byte b, byte b2) {
        if (!z || !m26916i(b)) {
            this.f18074A = false;
        } else if (this.f18074A && this.f18075B == b && this.f18076C == b2) {
            this.f18074A = false;
            return true;
        } else {
            this.f18074A = true;
            this.f18075B = b;
            this.f18076C = b2;
        }
        return false;
    }

    /* renamed from: a */
    public final void m26936a(int i) {
        int i2 = this.f18089x;
        if (i2 != i) {
            this.f18089x = i;
            if (i == 3) {
                for (int i3 = 0; i3 < this.f18085t.size(); i3++) {
                    this.f18085t.get(i3).m26897c(i);
                }
                return;
            }
            m26917i();
            if (i2 == 3 || i == 1 || i == 0) {
                this.f18087v = Collections.emptyList();
            }
        }
    }

    /* renamed from: a */
    public static char m26938a(byte b) {
        return (char) f18069j[(b & Byte.MAX_VALUE) - 32];
    }

    /* renamed from: a */
    public static char m26937a(byte b, byte b2) {
        if ((b & 1) == 0) {
            return m26931c(b2);
        }
        return m26929d(b2);
    }
}
