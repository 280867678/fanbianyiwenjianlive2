package com.google.android.exoplayer2.extractor.flac;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.FlacFrameReader;
import com.google.android.exoplayer2.extractor.FlacMetadataReader;
import com.google.android.exoplayer2.extractor.FlacSeekTableSeekMap;
import com.google.android.exoplayer2.extractor.FlacStreamMetadata;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p013c.p017b.p018a.p019a.p024e.p026b.C0874a;

/* loaded from: classes.dex */
public final class FlacExtractor implements Extractor {

    /* renamed from: a */
    public static final ExtractorsFactory f15150a = C0874a.f6757a;

    /* renamed from: b */
    public final byte[] f15151b;

    /* renamed from: c */
    public final ParsableByteArray f15152c;

    /* renamed from: d */
    public final boolean f15153d;

    /* renamed from: e */
    public final FlacFrameReader.SampleNumberHolder f15154e;

    /* renamed from: f */
    public ExtractorOutput f15155f;

    /* renamed from: g */
    public TrackOutput f15156g;

    /* renamed from: h */
    public int f15157h;
    @Nullable

    /* renamed from: i */
    public Metadata f15158i;

    /* renamed from: j */
    public FlacStreamMetadata f15159j;

    /* renamed from: k */
    public int f15160k;

    /* renamed from: l */
    public int f15161l;

    /* renamed from: m */
    public FlacBinarySearchSeeker f15162m;

    /* renamed from: n */
    public int f15163n;

    /* renamed from: o */
    public long f15164o;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    public FlacExtractor() {
        this(0);
    }

    /* renamed from: a */
    public static /* synthetic */ Extractor[] m29281a() {
        return new Extractor[]{new FlacExtractor()};
    }

    /* renamed from: b */
    public final void m29277b(ExtractorInput extractorInput) throws IOException {
        this.f15161l = FlacMetadataReader.m29345b(extractorInput);
        ExtractorOutput extractorOutput = this.f15155f;
        Util.m25335a(extractorOutput);
        extractorOutput.mo27182a(m29278b(extractorInput.getPosition(), extractorInput.getLength()));
        this.f15157h = 5;
    }

    /* renamed from: c */
    public final void m29275c(ExtractorInput extractorInput) throws IOException {
        byte[] bArr = this.f15151b;
        extractorInput.mo29322b(bArr, 0, bArr.length);
        extractorInput.mo29319e();
        this.f15157h = 2;
    }

    /* renamed from: d */
    public final void m29274d(ExtractorInput extractorInput) throws IOException {
        this.f15158i = FlacMetadataReader.m29343b(extractorInput, !this.f15153d);
        this.f15157h = 1;
    }

    /* renamed from: e */
    public final void m29273e(ExtractorInput extractorInput) throws IOException {
        FlacMetadataReader.FlacStreamMetadataHolder flacStreamMetadataHolder = new FlacMetadataReader.FlacStreamMetadataHolder(this.f15159j);
        boolean z = false;
        while (!z) {
            z = FlacMetadataReader.m29348a(extractorInput, flacStreamMetadataHolder);
            FlacStreamMetadata flacStreamMetadata = flacStreamMetadataHolder.f15062a;
            Util.m25335a(flacStreamMetadata);
            this.f15159j = flacStreamMetadata;
        }
        Assertions.m25717a(this.f15159j);
        this.f15160k = Math.max(this.f15159j.f15067c, 6);
        TrackOutput trackOutput = this.f15156g;
        Util.m25335a(trackOutput);
        trackOutput.mo27492a(this.f15159j.m29331a(this.f15151b, this.f15158i));
        this.f15157h = 4;
    }

    /* renamed from: f */
    public final void m29272f(ExtractorInput extractorInput) throws IOException {
        FlacMetadataReader.m29340d(extractorInput);
        this.f15157h = 3;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    public FlacExtractor(int i) {
        this.f15151b = new byte[42];
        this.f15152c = new ParsableByteArray(new byte[SKWinNTUtils.MEM_RELEASE], 0);
        this.f15153d = (i & 1) == 0 ? false : true;
        this.f15154e = new FlacFrameReader.SampleNumberHolder();
        this.f15157h = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo27316a(ExtractorInput extractorInput) throws IOException {
        FlacMetadataReader.m29347a(extractorInput, false);
        return FlacMetadataReader.m29350a(extractorInput);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27314a(ExtractorOutput extractorOutput) {
        this.f15155f = extractorOutput;
        this.f15156g = extractorOutput.mo27185a(0, 1);
        extractorOutput.mo27186a();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo27315a(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        int i = this.f15157h;
        if (i == 0) {
            m29274d(extractorInput);
            return 0;
        } else if (i == 1) {
            m29275c(extractorInput);
            return 0;
        } else if (i == 2) {
            m29272f(extractorInput);
            return 0;
        } else if (i == 3) {
            m29273e(extractorInput);
            return 0;
        } else if (i == 4) {
            m29277b(extractorInput);
            return 0;
        } else if (i == 5) {
            return m29276b(extractorInput, positionHolder);
        } else {
            throw new IllegalStateException();
        }
    }

    /* renamed from: b */
    public final int m29276b(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        boolean z;
        Assertions.m25717a(this.f15156g);
        Assertions.m25717a(this.f15159j);
        FlacBinarySearchSeeker flacBinarySearchSeeker = this.f15162m;
        if (flacBinarySearchSeeker != null && flacBinarySearchSeeker.m29413b()) {
            return this.f15162m.m29415a(extractorInput, positionHolder);
        }
        if (this.f15164o == -1) {
            this.f15164o = FlacFrameReader.m29359a(extractorInput, this.f15159j);
            return 0;
        }
        int e = this.f15152c.m25502e();
        if (e < 32768) {
            int read = extractorInput.read(this.f15152c.m25506c(), e, SKWinNTUtils.MEM_RELEASE - e);
            z = read == -1;
            if (!z) {
                this.f15152c.m25501e(e + read);
            } else if (this.f15152c.m25516a() == 0) {
                m29279b();
                return -1;
            }
        } else {
            z = false;
        }
        int d = this.f15152c.m25504d();
        int i = this.f15163n;
        int i2 = this.f15160k;
        if (i < i2) {
            ParsableByteArray parsableByteArray = this.f15152c;
            parsableByteArray.m25497g(Math.min(i2 - i, parsableByteArray.m25516a()));
        }
        long a = m29280a(this.f15152c, z);
        int d2 = this.f15152c.m25504d() - d;
        this.f15152c.m25499f(d);
        this.f15156g.mo27488a(this.f15152c, d2);
        this.f15163n += d2;
        if (a != -1) {
            m29279b();
            this.f15163n = 0;
            this.f15164o = a;
        }
        if (this.f15152c.m25516a() < 16) {
            int a2 = this.f15152c.m25516a();
            System.arraycopy(this.f15152c.m25506c(), this.f15152c.m25504d(), this.f15152c.m25506c(), 0, a2);
            this.f15152c.m25499f(0);
            this.f15152c.m25501e(a2);
        }
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27317a(long j, long j2) {
        long j3 = 0;
        if (j == 0) {
            this.f15157h = 0;
        } else {
            FlacBinarySearchSeeker flacBinarySearchSeeker = this.f15162m;
            if (flacBinarySearchSeeker != null) {
                flacBinarySearchSeeker.m29412b(j2);
            }
        }
        if (j2 != 0) {
            j3 = -1;
        }
        this.f15164o = j3;
        this.f15163n = 0;
        this.f15152c.m25503d(0);
    }

    /* renamed from: a */
    public final long m29280a(ParsableByteArray parsableByteArray, boolean z) {
        boolean z2;
        Assertions.m25717a(this.f15159j);
        int d = parsableByteArray.m25504d();
        while (d <= parsableByteArray.m25502e() - 16) {
            parsableByteArray.m25499f(d);
            if (FlacFrameReader.m29355a(parsableByteArray, this.f15159j, this.f15161l, this.f15154e)) {
                parsableByteArray.m25499f(d);
                return this.f15154e.f15061a;
            }
            d++;
        }
        if (z) {
            while (d <= parsableByteArray.m25502e() - this.f15160k) {
                parsableByteArray.m25499f(d);
                boolean z3 = false;
                try {
                    z2 = FlacFrameReader.m29355a(parsableByteArray, this.f15159j, this.f15161l, this.f15154e);
                } catch (IndexOutOfBoundsException unused) {
                    z2 = false;
                }
                if (parsableByteArray.m25504d() <= parsableByteArray.m25502e()) {
                    z3 = z2;
                }
                if (z3) {
                    parsableByteArray.m25499f(d);
                    return this.f15154e.f15061a;
                }
                d++;
            }
            parsableByteArray.m25499f(parsableByteArray.m25502e());
            return -1L;
        }
        parsableByteArray.m25499f(d);
        return -1L;
    }

    /* renamed from: b */
    public final SeekMap m29278b(long j, long j2) {
        Assertions.m25717a(this.f15159j);
        FlacStreamMetadata flacStreamMetadata = this.f15159j;
        if (flacStreamMetadata.f15075k != null) {
            return new FlacSeekTableSeekMap(flacStreamMetadata, j);
        }
        if (j2 == -1 || flacStreamMetadata.f15074j <= 0) {
            return new SeekMap.Unseekable(this.f15159j.m29330b());
        }
        this.f15162m = new FlacBinarySearchSeeker(flacStreamMetadata, this.f15161l, j, j2);
        return this.f15162m.m29419a();
    }

    /* renamed from: b */
    public final void m29279b() {
        FlacStreamMetadata flacStreamMetadata = this.f15159j;
        Util.m25335a(flacStreamMetadata);
        long j = (this.f15164o * 1000000) / flacStreamMetadata.f15069e;
        TrackOutput trackOutput = this.f15156g;
        Util.m25335a(trackOutput);
        trackOutput.mo27486a(j, 1, this.f15163n, 0, null);
    }
}
