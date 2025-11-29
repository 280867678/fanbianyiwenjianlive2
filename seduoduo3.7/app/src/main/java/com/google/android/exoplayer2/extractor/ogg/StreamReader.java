package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class StreamReader {

    /* renamed from: b */
    public TrackOutput f15607b;

    /* renamed from: c */
    public ExtractorOutput f15608c;

    /* renamed from: d */
    public OggSeeker f15609d;

    /* renamed from: e */
    public long f15610e;

    /* renamed from: f */
    public long f15611f;

    /* renamed from: g */
    public long f15612g;

    /* renamed from: h */
    public int f15613h;

    /* renamed from: i */
    public int f15614i;

    /* renamed from: k */
    public long f15616k;

    /* renamed from: l */
    public boolean f15617l;

    /* renamed from: m */
    public boolean f15618m;

    /* renamed from: a */
    public final OggPacket f15606a = new OggPacket();

    /* renamed from: j */
    public SetupData f15615j = new SetupData();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SetupData {

        /* renamed from: a */
        public Format f15619a;

        /* renamed from: b */
        public OggSeeker f15620b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class UnseekableOggSeeker implements OggSeeker {
        public UnseekableOggSeeker() {
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
        /* renamed from: a */
        public long mo28934a(ExtractorInput extractorInput) {
            return -1L;
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
        /* renamed from: a */
        public SeekMap mo28936a() {
            return new SeekMap.Unseekable(-9223372036854775807L);
        }

        @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
        /* renamed from: a */
        public void mo28935a(long j) {
        }
    }

    /* renamed from: a */
    public abstract long mo28931a(ParsableByteArray parsableByteArray);

    /* renamed from: a */
    public void m28940a(ExtractorOutput extractorOutput, TrackOutput trackOutput) {
        this.f15608c = extractorOutput;
        this.f15607b = trackOutput;
        mo28928a(true);
    }

    /* renamed from: a */
    public abstract boolean mo28929a(ParsableByteArray parsableByteArray, long j, SetupData setupData) throws IOException;

    /* renamed from: b */
    public final int m28938b(ExtractorInput extractorInput) throws IOException {
        if (!m28942a(extractorInput)) {
            return -1;
        }
        Format format = this.f15615j.f15619a;
        this.f15614i = format.f13946z;
        if (!this.f15618m) {
            this.f15607b.mo27492a(format);
            this.f15618m = true;
        }
        OggSeeker oggSeeker = this.f15615j.f15620b;
        if (oggSeeker != null) {
            this.f15609d = oggSeeker;
        } else if (extractorInput.getLength() == -1) {
            this.f15609d = new UnseekableOggSeeker();
        } else {
            OggPageHeader a = this.f15606a.m28957a();
            this.f15609d = new DefaultOggSeeker(this, this.f15611f, extractorInput.getLength(), a.f15600h + a.f15601i, a.f15595c, (a.f15594b & 4) != 0);
        }
        this.f15613h = 2;
        this.f15606a.m28952d();
        return 0;
    }

    /* renamed from: c */
    public void mo28926c(long j) {
        this.f15612g = j;
    }

    /* renamed from: a */
    public void mo28928a(boolean z) {
        if (z) {
            this.f15615j = new SetupData();
            this.f15611f = 0L;
            this.f15613h = 0;
        } else {
            this.f15613h = 1;
        }
        this.f15610e = -1L;
        this.f15612g = 0L;
    }

    /* renamed from: a */
    public final void m28943a(long j, long j2) {
        this.f15606a.m28953c();
        if (j == 0) {
            mo28928a(!this.f15617l);
        } else if (this.f15613h != 0) {
            this.f15610e = m28939b(j2);
            OggSeeker oggSeeker = this.f15609d;
            Util.m25335a(oggSeeker);
            oggSeeker.mo28935a(this.f15610e);
            this.f15613h = 2;
        }
    }

    /* renamed from: a */
    public final int m28941a(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        m28945a();
        int i = this.f15613h;
        if (i == 0) {
            return m28938b(extractorInput);
        }
        if (i == 1) {
            extractorInput.mo29320c((int) this.f15611f);
            this.f15613h = 2;
            return 0;
        } else if (i == 2) {
            Util.m25335a(this.f15609d);
            return m28937b(extractorInput, positionHolder);
        } else if (i == 3) {
            return -1;
        } else {
            throw new IllegalStateException();
        }
    }

    /* renamed from: b */
    public final int m28937b(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        long a = this.f15609d.mo28934a(extractorInput);
        if (a >= 0) {
            positionHolder.f15088a = a;
            return 1;
        }
        if (a < -1) {
            mo28926c(-(a + 2));
        }
        if (!this.f15617l) {
            SeekMap a2 = this.f15609d.mo28936a();
            Assertions.m25712b(a2);
            this.f15608c.mo27182a(a2);
            this.f15617l = true;
        }
        if (this.f15616k > 0 || this.f15606a.m28955a(extractorInput)) {
            this.f15616k = 0L;
            ParsableByteArray b = this.f15606a.m28954b();
            long a3 = mo28931a(b);
            if (a3 >= 0) {
                long j = this.f15612g;
                if (j + a3 >= this.f15610e) {
                    long a4 = m28944a(j);
                    this.f15607b.mo27488a(b, b.m25502e());
                    this.f15607b.mo27486a(a4, 1, b.m25502e(), 0, null);
                    this.f15610e = -1L;
                }
            }
            this.f15612g += a3;
            return 0;
        }
        this.f15613h = 3;
        return -1;
    }

    /* renamed from: a */
    public final void m28945a() {
        Assertions.m25712b(this.f15607b);
        Util.m25335a(this.f15608c);
    }

    /* renamed from: a */
    public final boolean m28942a(ExtractorInput extractorInput) throws IOException {
        while (this.f15606a.m28955a(extractorInput)) {
            this.f15616k = extractorInput.getPosition() - this.f15611f;
            if (!mo28929a(this.f15606a.m28954b(), this.f15611f, this.f15615j)) {
                return true;
            }
            this.f15611f = extractorInput.getPosition();
        }
        this.f15613h = 3;
        return false;
    }

    /* renamed from: a */
    public long m28944a(long j) {
        return (j * 1000000) / this.f15614i;
    }

    /* renamed from: b */
    public long m28939b(long j) {
        return (this.f15614i * j) / 1000000;
    }
}
