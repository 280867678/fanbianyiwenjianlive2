package com.google.android.exoplayer2.extractor.ogg;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorUtil;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;

/* loaded from: classes.dex */
public final class DefaultOggSeeker implements OggSeeker {

    /* renamed from: a */
    public final OggPageHeader f15566a;

    /* renamed from: b */
    public final long f15567b;

    /* renamed from: c */
    public final long f15568c;

    /* renamed from: d */
    public final StreamReader f15569d;

    /* renamed from: e */
    public int f15570e;

    /* renamed from: f */
    public long f15571f;

    /* renamed from: g */
    public long f15572g;

    /* renamed from: h */
    public long f15573h;

    /* renamed from: i */
    public long f15574i;

    /* renamed from: j */
    public long f15575j;

    /* renamed from: k */
    public long f15576k;

    /* renamed from: l */
    public long f15577l;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class OggSeekMap implements SeekMap {
        public OggSeekMap() {
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: b */
        public SeekMap.SeekPoints mo27344b(long j) {
            return new SeekMap.SeekPoints(new SeekPoint(j, Util.m25302b((DefaultOggSeeker.this.f15567b + ((DefaultOggSeeker.this.f15569d.m28939b(j) * (DefaultOggSeeker.this.f15568c - DefaultOggSeeker.this.f15567b)) / DefaultOggSeeker.this.f15571f)) - 30000, DefaultOggSeeker.this.f15567b, DefaultOggSeeker.this.f15568c - 1)));
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: b */
        public boolean mo27345b() {
            return true;
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: c */
        public long mo27343c() {
            return DefaultOggSeeker.this.f15569d.m28944a(DefaultOggSeeker.this.f15571f);
        }
    }

    public DefaultOggSeeker(StreamReader streamReader, long j, long j2, long j3, long j4, boolean z) {
        Assertions.m25714a(j >= 0 && j2 > j);
        this.f15569d = streamReader;
        this.f15567b = j;
        this.f15568c = j2;
        if (j3 == j2 - j || z) {
            this.f15571f = j4;
            this.f15570e = 4;
        } else {
            this.f15570e = 0;
        }
        this.f15566a = new OggPageHeader();
    }

    /* renamed from: b */
    public final long m28970b(ExtractorInput extractorInput) throws IOException {
        if (this.f15574i == this.f15575j) {
            return -1L;
        }
        long position = extractorInput.getPosition();
        if (!this.f15566a.m28949a(extractorInput, this.f15575j)) {
            long j = this.f15574i;
            if (j != position) {
                return j;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f15566a.m28948a(extractorInput, false);
        extractorInput.mo29319e();
        long j2 = this.f15573h;
        OggPageHeader oggPageHeader = this.f15566a;
        long j3 = j2 - oggPageHeader.f15595c;
        int i = oggPageHeader.f15600h + oggPageHeader.f15601i;
        if (0 <= j3 && j3 < 72000) {
            return -1L;
        }
        int i2 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
        if (i2 < 0) {
            this.f15575j = position;
            this.f15577l = this.f15566a.f15595c;
        } else {
            this.f15574i = extractorInput.getPosition() + i;
            this.f15576k = this.f15566a.f15595c;
        }
        long j4 = this.f15575j;
        long j5 = this.f15574i;
        if (j4 - j5 < 100000) {
            this.f15575j = j5;
            return j5;
        }
        long j6 = i * (i2 <= 0 ? 2L : 1L);
        long j7 = this.f15575j;
        long j8 = this.f15574i;
        return Util.m25302b((extractorInput.getPosition() - j6) + ((j3 * (j7 - j8)) / (this.f15577l - this.f15576k)), j8, j7 - 1);
    }

    @VisibleForTesting
    /* renamed from: c */
    public long m28968c(ExtractorInput extractorInput) throws IOException {
        this.f15566a.m28951a();
        if (this.f15566a.m28950a(extractorInput)) {
            this.f15566a.m28948a(extractorInput, false);
            OggPageHeader oggPageHeader = this.f15566a;
            extractorInput.mo29320c(oggPageHeader.f15600h + oggPageHeader.f15601i);
            long j = this.f15566a.f15595c;
            while (true) {
                OggPageHeader oggPageHeader2 = this.f15566a;
                if ((oggPageHeader2.f15594b & 4) == 4 || !oggPageHeader2.m28950a(extractorInput) || extractorInput.getPosition() >= this.f15568c || !this.f15566a.m28948a(extractorInput, true)) {
                    break;
                }
                OggPageHeader oggPageHeader3 = this.f15566a;
                if (!ExtractorUtil.m29366a(extractorInput, oggPageHeader3.f15600h + oggPageHeader3.f15601i)) {
                    break;
                }
                j = this.f15566a.f15595c;
            }
            return j;
        }
        throw new EOFException();
    }

    /* renamed from: d */
    public final void m28966d(ExtractorInput extractorInput) throws IOException {
        while (true) {
            this.f15566a.m28950a(extractorInput);
            this.f15566a.m28948a(extractorInput, false);
            OggPageHeader oggPageHeader = this.f15566a;
            if (oggPageHeader.f15595c > this.f15573h) {
                extractorInput.mo29319e();
                return;
            }
            extractorInput.mo29320c(oggPageHeader.f15600h + oggPageHeader.f15601i);
            this.f15574i = extractorInput.getPosition();
            this.f15576k = this.f15566a.f15595c;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
    /* renamed from: a */
    public long mo28934a(ExtractorInput extractorInput) throws IOException {
        int i = this.f15570e;
        if (i == 0) {
            this.f15572g = extractorInput.getPosition();
            this.f15570e = 1;
            long j = this.f15568c - 65307;
            if (j > this.f15572g) {
                return j;
            }
        } else if (i != 1) {
            if (i == 2) {
                long b = m28970b(extractorInput);
                if (b != -1) {
                    return b;
                }
                this.f15570e = 3;
            } else if (i != 3) {
                if (i == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            m28966d(extractorInput);
            this.f15570e = 4;
            return -(this.f15576k + 2);
        }
        this.f15571f = m28968c(extractorInput);
        this.f15570e = 4;
        return this.f15572g;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
    @Nullable
    /* renamed from: a */
    public OggSeekMap mo28936a() {
        if (this.f15571f != 0) {
            return new OggSeekMap();
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.OggSeeker
    /* renamed from: a */
    public void mo28935a(long j) {
        this.f15573h = Util.m25302b(j, 0L, this.f15571f - 1);
        this.f15570e = 2;
        this.f15574i = this.f15567b;
        this.f15575j = this.f15568c;
        this.f15576k = 0L;
        this.f15577l = this.f15571f;
    }
}
