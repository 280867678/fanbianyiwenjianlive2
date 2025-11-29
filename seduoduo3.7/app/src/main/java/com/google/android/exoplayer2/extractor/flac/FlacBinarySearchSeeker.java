package com.google.android.exoplayer2.extractor.flac;

import com.google.android.exoplayer2.extractor.BinarySearchSeeker;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.FlacFrameReader;
import com.google.android.exoplayer2.extractor.FlacStreamMetadata;
import java.io.IOException;
import java.util.Objects;

/* loaded from: classes.dex */
public final class FlacBinarySearchSeeker extends BinarySearchSeeker {

    /* loaded from: classes.dex */
    private static final class FlacTimestampSeeker implements BinarySearchSeeker.TimestampSeeker {

        /* renamed from: a */
        public final FlacStreamMetadata f15147a;

        /* renamed from: b */
        public final int f15148b;

        /* renamed from: c */
        public final FlacFrameReader.SampleNumberHolder f15149c;

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker
        /* renamed from: a */
        public BinarySearchSeeker.TimestampSearchResult mo28785a(ExtractorInput extractorInput, long j) throws IOException {
            long position = extractorInput.getPosition();
            long a = m29282a(extractorInput);
            long f = extractorInput.mo29237f();
            extractorInput.mo29327a(Math.max(6, this.f15147a.f15067c));
            long a2 = m29282a(extractorInput);
            long f2 = extractorInput.mo29237f();
            if (a <= j && a2 > j) {
                return BinarySearchSeeker.TimestampSearchResult.m29387a(f);
            }
            if (a2 <= j) {
                return BinarySearchSeeker.TimestampSearchResult.m29384b(a2, f2);
            }
            return BinarySearchSeeker.TimestampSearchResult.m29386a(a, position);
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker
        /* renamed from: a */
        public /* synthetic */ void mo28786a() {
            p013c.p017b.p018a.p019a.p024e.BinarySearchSeeker.m35961a(this);
        }

        public FlacTimestampSeeker(FlacStreamMetadata flacStreamMetadata, int i) {
            this.f15147a = flacStreamMetadata;
            this.f15148b = i;
            this.f15149c = new FlacFrameReader.SampleNumberHolder();
        }

        /* renamed from: a */
        public final long m29282a(ExtractorInput extractorInput) throws IOException {
            while (extractorInput.mo29237f() < extractorInput.getLength() - 6 && !FlacFrameReader.m29358a(extractorInput, this.f15147a, this.f15148b, this.f15149c)) {
                extractorInput.mo29327a(1);
            }
            if (extractorInput.mo29237f() < extractorInput.getLength() - 6) {
                return this.f15149c.f15061a;
            }
            extractorInput.mo29327a((int) (extractorInput.getLength() - extractorInput.mo29237f()));
            return this.f15147a.f15074j;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlacBinarySearchSeeker(final FlacStreamMetadata flacStreamMetadata, int i, long j, long j2) {
        super(new BinarySearchSeeker.SeekTimestampConverter() { // from class: c.b.a.a.e.b.b
            @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekTimestampConverter
            /* renamed from: a */
            public final long mo29388a(long j3) {
                return FlacStreamMetadata.this.m29336a(j3);
            }
        }, new FlacTimestampSeeker(flacStreamMetadata, i), flacStreamMetadata.m29330b(), 0L, flacStreamMetadata.f15074j, j, j2, flacStreamMetadata.m29338a(), Math.max(6, flacStreamMetadata.f15067c));
        Objects.requireNonNull(flacStreamMetadata);
    }
}
