package com.google.android.exoplayer2.extractor.mp3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.Id3Peeker;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.mp3.Seeker;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.tencent.smtt.sdk.TbsListener;
import java.io.EOFException;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p013c.p017b.p018a.p019a.p024e.p029e.C0878a;
import p013c.p017b.p018a.p019a.p024e.p029e.C0879b;

/* loaded from: classes.dex */
public final class Mp3Extractor implements Extractor {

    /* renamed from: a */
    public static final ExtractorsFactory f15358a = C0878a.f6761a;

    /* renamed from: b */
    public static final Id3Decoder.FramePredicate f15359b = C0879b.f6762a;

    /* renamed from: c */
    public final int f15360c;

    /* renamed from: d */
    public final long f15361d;

    /* renamed from: e */
    public final ParsableByteArray f15362e;

    /* renamed from: f */
    public final MpegAudioUtil.Header f15363f;

    /* renamed from: g */
    public final GaplessInfoHolder f15364g;

    /* renamed from: h */
    public final Id3Peeker f15365h;

    /* renamed from: i */
    public final TrackOutput f15366i;

    /* renamed from: j */
    public ExtractorOutput f15367j;

    /* renamed from: k */
    public TrackOutput f15368k;

    /* renamed from: l */
    public TrackOutput f15369l;

    /* renamed from: m */
    public int f15370m;
    @Nullable

    /* renamed from: n */
    public Metadata f15371n;

    /* renamed from: o */
    public long f15372o;

    /* renamed from: p */
    public long f15373p;

    /* renamed from: q */
    public long f15374q;

    /* renamed from: r */
    public int f15375r;

    /* renamed from: s */
    public Seeker f15376s;

    /* renamed from: t */
    public boolean f15377t;

    /* renamed from: u */
    public boolean f15378u;

    /* renamed from: v */
    public long f15379v;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    public Mp3Extractor() {
        this(0);
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m29150a(int i, int i2, int i3, int i4, int i5) {
        return (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) || (i2 == 77 && i3 == 76 && i4 == 76 && (i5 == 84 || i == 2));
    }

    /* renamed from: a */
    public static boolean m29149a(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    /* renamed from: c */
    public static /* synthetic */ Extractor[] m29141c() {
        return new Extractor[]{new Mp3Extractor()};
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo27316a(ExtractorInput extractorInput) throws IOException {
        return m29147a(extractorInput, true);
    }

    /* renamed from: b */
    public void m29143b() {
        this.f15377t = true;
    }

    @Nullable
    /* renamed from: d */
    public final Seeker m29139d(ExtractorInput extractorInput) throws IOException {
        int i;
        ParsableByteArray parsableByteArray = new ParsableByteArray(this.f15363f.f14754c);
        extractorInput.mo29322b(parsableByteArray.m25506c(), 0, this.f15363f.f14754c);
        MpegAudioUtil.Header header = this.f15363f;
        if ((header.f14752a & 1) != 0) {
            if (header.f14756e != 1) {
                i = 36;
            }
            i = 21;
        } else {
            if (header.f14756e == 1) {
                i = 13;
            }
            i = 21;
        }
        int a = m29144a(parsableByteArray, i);
        if (a == 1483304551 || a == 1231971951) {
            XingSeeker a2 = XingSeeker.m29131a(extractorInput.getLength(), extractorInput.getPosition(), this.f15363f, parsableByteArray);
            if (a2 != null && !this.f15364g.m29318a()) {
                extractorInput.mo29319e();
                extractorInput.mo29327a(i + TbsListener.ErrorCode.NEEDDOWNLOAD_2);
                extractorInput.mo29322b(this.f15362e.m25506c(), 0, 3);
                this.f15362e.m25499f(0);
                this.f15364g.m29317a(this.f15362e.m25478z());
            }
            extractorInput.mo29320c(this.f15363f.f14754c);
            return (a2 == null || a2.mo27345b() || a != 1231971951) ? a2 : m29140c(extractorInput);
        } else if (a == 1447187017) {
            VbriSeeker a3 = VbriSeeker.m29135a(extractorInput.getLength(), extractorInput.getPosition(), this.f15363f, parsableByteArray);
            extractorInput.mo29320c(this.f15363f.f14754c);
            return a3;
        } else {
            extractorInput.mo29319e();
            return null;
        }
    }

    /* renamed from: e */
    public final boolean m29138e(ExtractorInput extractorInput) throws IOException {
        Seeker seeker = this.f15376s;
        if (seeker != null) {
            long a = seeker.mo29134a();
            if (a != -1 && extractorInput.mo29237f() > a - 4) {
                return true;
            }
        }
        try {
            return !extractorInput.mo29324a(this.f15362e.m25506c(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    /* renamed from: f */
    public final int m29137f(ExtractorInput extractorInput) throws IOException {
        if (this.f15370m == 0) {
            try {
                m29147a(extractorInput, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f15376s == null) {
            this.f15376s = m29142b(extractorInput);
            this.f15367j.mo27182a(this.f15376s);
            this.f15369l.mo27492a(new Format.Builder().m30504f(this.f15363f.f14753b).m30501h(4096).m30515c(this.f15363f.f14756e).m30491m(this.f15363f.f14755d).m30512d(this.f15364g.f15081b).m30509e(this.f15364g.f15082c).m30525a((this.f15360c & 4) != 0 ? null : this.f15371n).m30531a());
            this.f15374q = extractorInput.getPosition();
        } else if (this.f15374q != 0) {
            long position = extractorInput.getPosition();
            long j = this.f15374q;
            if (position < j) {
                extractorInput.mo29320c((int) (j - position));
            }
        }
        return m29136g(extractorInput);
    }

    /* renamed from: g */
    public final int m29136g(ExtractorInput extractorInput) throws IOException {
        MpegAudioUtil.Header header;
        if (this.f15375r == 0) {
            extractorInput.mo29319e();
            if (m29138e(extractorInput)) {
                return -1;
            }
            this.f15362e.m25499f(0);
            int j = this.f15362e.m25494j();
            if (!m29149a(j, this.f15370m) || MpegAudioUtil.m29678b(j) == -1) {
                extractorInput.mo29320c(1);
                this.f15370m = 0;
                return 0;
            }
            this.f15363f.m29669a(j);
            if (this.f15372o == -9223372036854775807L) {
                this.f15372o = this.f15376s.mo29132a(extractorInput.getPosition());
                if (this.f15361d != -9223372036854775807L) {
                    this.f15372o += this.f15361d - this.f15376s.mo29132a(0L);
                }
            }
            this.f15375r = this.f15363f.f14754c;
            Seeker seeker = this.f15376s;
            if (seeker instanceof IndexSeeker) {
                IndexSeeker indexSeeker = (IndexSeeker) seeker;
                indexSeeker.m29156a(m29148a(this.f15373p + header.f14758g), extractorInput.getPosition() + this.f15363f.f14754c);
                if (this.f15378u && indexSeeker.m29155c(this.f15379v)) {
                    this.f15378u = false;
                    this.f15369l = this.f15368k;
                }
            }
        }
        int a = this.f15369l.mo27490a((DataReader) extractorInput, this.f15375r, true);
        if (a == -1) {
            return -1;
        }
        this.f15375r -= a;
        if (this.f15375r > 0) {
            return 0;
        }
        this.f15369l.mo27486a(m29148a(this.f15373p), 1, this.f15363f.f14754c, 0, null);
        this.f15373p += this.f15363f.f14758g;
        this.f15375r = 0;
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    public Mp3Extractor(int i) {
        this(i, -9223372036854775807L);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27314a(ExtractorOutput extractorOutput) {
        this.f15367j = extractorOutput;
        this.f15368k = this.f15367j.mo27185a(0, 1);
        this.f15369l = this.f15368k;
        this.f15367j.mo27186a();
    }

    /* renamed from: b */
    public final Seeker m29142b(ExtractorInput extractorInput) throws IOException {
        long j;
        long c;
        long a;
        Seeker d = m29139d(extractorInput);
        MlltSeeker a2 = m29145a(this.f15371n, extractorInput.getPosition());
        if (this.f15377t) {
            return new Seeker.UnseekableSeeker();
        }
        d = null;
        if ((this.f15360c & 2) != 0) {
            long j2 = -1;
            if (a2 != null) {
                c = a2.mo27343c();
                a = a2.mo29134a();
            } else if (d != null) {
                c = d.mo27343c();
                a = d.mo29134a();
            } else {
                j = m29146a(this.f15371n);
                d = new IndexSeeker(j, extractorInput.getPosition(), j2);
            }
            j2 = a;
            j = c;
            d = new IndexSeeker(j, extractorInput.getPosition(), j2);
        } else if (a2 != null) {
            d = a2;
        } else if (d == null) {
        }
        return (d == null || (!d.mo27345b() && (this.f15360c & 1) != 0)) ? m29140c(extractorInput) : d;
    }

    /* renamed from: c */
    public final Seeker m29140c(ExtractorInput extractorInput) throws IOException {
        extractorInput.mo29322b(this.f15362e.m25506c(), 0, 4);
        this.f15362e.m25499f(0);
        this.f15363f.m29669a(this.f15362e.m25494j());
        return new ConstantBitrateSeeker(extractorInput.getLength(), extractorInput.getPosition(), this.f15363f);
    }

    public Mp3Extractor(int i, long j) {
        this.f15360c = i;
        this.f15361d = j;
        this.f15362e = new ParsableByteArray(10);
        this.f15363f = new MpegAudioUtil.Header();
        this.f15364g = new GaplessInfoHolder();
        this.f15372o = -9223372036854775807L;
        this.f15365h = new Id3Peeker();
        this.f15366i = new DummyTrackOutput();
        this.f15369l = this.f15366i;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27317a(long j, long j2) {
        this.f15370m = 0;
        this.f15372o = -9223372036854775807L;
        this.f15373p = 0L;
        this.f15375r = 0;
        this.f15379v = j2;
        Seeker seeker = this.f15376s;
        if ((seeker instanceof IndexSeeker) && !((IndexSeeker) seeker).m29155c(j2)) {
            this.f15378u = true;
            this.f15369l = this.f15366i;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo27315a(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        m29151a();
        int f = m29137f(extractorInput);
        if (f == -1 && (this.f15376s instanceof IndexSeeker)) {
            long a = m29148a(this.f15373p);
            if (this.f15376s.mo27343c() != a) {
                ((IndexSeeker) this.f15376s).m29154d(a);
                this.f15367j.mo27182a(this.f15376s);
            }
        }
        return f;
    }

    /* renamed from: a */
    public final long m29148a(long j) {
        return this.f15372o + ((j * 1000000) / this.f15363f.f14755d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a2, code lost:
        if (r13 == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a4, code lost:
        r12.mo29320c(r4 + r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a9, code lost:
        r12.mo29319e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ac, code lost:
        r11.f15370m = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ae, code lost:
        return true;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m29147a(com.google.android.exoplayer2.extractor.ExtractorInput r12, boolean r13) throws java.io.IOException {
        /*
            r11 = this;
            if (r13 == 0) goto L6
            r0 = 32768(0x8000, float:4.5918E-41)
            goto L8
        L6:
            r0 = 131072(0x20000, float:1.83671E-40)
        L8:
            r12.mo29319e()
            long r1 = r12.getPosition()
            r3 = 0
            r5 = 4
            r6 = 1
            r7 = 0
            int r8 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r8 != 0) goto L46
            int r1 = r11.f15360c
            r1 = r1 & r5
            if (r1 != 0) goto L1f
            r1 = 1
            goto L20
        L1f:
            r1 = 0
        L20:
            if (r1 == 0) goto L24
            r1 = 0
            goto L26
        L24:
            com.google.android.exoplayer2.metadata.id3.Id3Decoder$FramePredicate r1 = com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.f15359b
        L26:
            com.google.android.exoplayer2.extractor.Id3Peeker r2 = r11.f15365h
            com.google.android.exoplayer2.metadata.Metadata r1 = r2.m29314a(r12, r1)
            r11.f15371n = r1
            com.google.android.exoplayer2.metadata.Metadata r1 = r11.f15371n
            if (r1 == 0) goto L37
            com.google.android.exoplayer2.extractor.GaplessInfoHolder r2 = r11.f15364g
            r2.m29316a(r1)
        L37:
            long r1 = r12.mo29237f()
            int r2 = (int) r1
            if (r13 != 0) goto L41
            r12.mo29320c(r2)
        L41:
            r4 = r2
            r1 = 0
            r2 = 0
            r3 = 0
            goto L4a
        L46:
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
        L4a:
            boolean r8 = r11.m29138e(r12)
            if (r8 == 0) goto L59
            if (r2 <= 0) goto L53
            goto La2
        L53:
            java.io.EOFException r12 = new java.io.EOFException
            r12.<init>()
            throw r12
        L59:
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r11.f15362e
            r8.m25499f(r7)
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r11.f15362e
            int r8 = r8.m25494j()
            if (r1 == 0) goto L6d
            long r9 = (long) r1
            boolean r9 = m29149a(r8, r9)
            if (r9 == 0) goto L74
        L6d:
            int r9 = com.google.android.exoplayer2.audio.MpegAudioUtil.m29678b(r8)
            r10 = -1
            if (r9 != r10) goto L95
        L74:
            int r1 = r3 + 1
            if (r3 != r0) goto L83
            if (r13 == 0) goto L7b
            return r7
        L7b:
            com.google.android.exoplayer2.ParserException r12 = new com.google.android.exoplayer2.ParserException
            java.lang.String r13 = "Searched too many bytes."
            r12.<init>(r13)
            throw r12
        L83:
            if (r13 == 0) goto L8e
            r12.mo29319e()
            int r2 = r4 + r1
            r12.mo29327a(r2)
            goto L91
        L8e:
            r12.mo29320c(r6)
        L91:
            r3 = r1
            r1 = 0
            r2 = 0
            goto L4a
        L95:
            int r2 = r2 + 1
            if (r2 != r6) goto La0
            com.google.android.exoplayer2.audio.MpegAudioUtil$Header r1 = r11.f15363f
            r1.m29669a(r8)
            r1 = r8
            goto Laf
        La0:
            if (r2 != r5) goto Laf
        La2:
            if (r13 == 0) goto La9
            int r4 = r4 + r3
            r12.mo29320c(r4)
            goto Lac
        La9:
            r12.mo29319e()
        Lac:
            r11.f15370m = r1
            return r6
        Laf:
            int r9 = r9 + (-4)
            r12.mo29327a(r9)
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.m29147a(com.google.android.exoplayer2.extractor.ExtractorInput, boolean):boolean");
    }

    /* renamed from: a */
    public final void m29151a() {
        Assertions.m25712b(this.f15368k);
        Util.m25335a(this.f15367j);
    }

    /* renamed from: a */
    public static int m29144a(ParsableByteArray parsableByteArray, int i) {
        if (parsableByteArray.m25502e() >= i + 4) {
            parsableByteArray.m25499f(i);
            int j = parsableByteArray.m25494j();
            if (j == 1483304551 || j == 1231971951) {
                return j;
            }
        }
        if (parsableByteArray.m25502e() < 40) {
            return 0;
        }
        parsableByteArray.m25499f(36);
        return parsableByteArray.m25494j() == 1447187017 ? 1447187017 : 0;
    }

    @Nullable
    /* renamed from: a */
    public static MlltSeeker m29145a(@Nullable Metadata metadata, long j) {
        if (metadata == null) {
            return null;
        }
        int a = metadata.m28504a();
        for (int i = 0; i < a; i++) {
            Metadata.Entry a2 = metadata.m28503a(i);
            if (a2 instanceof MlltFrame) {
                return MlltSeeker.m29153a(j, (MlltFrame) a2, m29146a(metadata));
            }
        }
        return null;
    }

    /* renamed from: a */
    public static long m29146a(@Nullable Metadata metadata) {
        if (metadata == null) {
            return -9223372036854775807L;
        }
        int a = metadata.m28504a();
        for (int i = 0; i < a; i++) {
            Metadata.Entry a2 = metadata.m28503a(i);
            if (a2 instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) a2;
                if (textInformationFrame.f16272a.equals("TLEN")) {
                    return C2980C.m30775a(Long.parseLong(textInformationFrame.f16284c));
                }
            }
        }
        return -9223372036854775807L;
    }
}
