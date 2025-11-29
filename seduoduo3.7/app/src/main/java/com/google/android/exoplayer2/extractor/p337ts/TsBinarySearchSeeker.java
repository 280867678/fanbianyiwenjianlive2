package com.google.android.exoplayer2.extractor.p337ts;

import com.google.android.exoplayer2.extractor.BinarySearchSeeker;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.ts.TsBinarySearchSeeker */
/* loaded from: classes.dex */
public final class TsBinarySearchSeeker extends BinarySearchSeeker {
    public TsBinarySearchSeeker(TimestampAdjuster timestampAdjuster, long j, long j2, int i, int i2) {
        super(new BinarySearchSeeker.DefaultSeekTimestampConverter(), new TsPcrSeeker(i, timestampAdjuster, i2), j, 0L, j + 1, 0L, j2, 188L, 940);
    }

    /* renamed from: com.google.android.exoplayer2.extractor.ts.TsBinarySearchSeeker$TsPcrSeeker */
    /* loaded from: classes.dex */
    private static final class TsPcrSeeker implements BinarySearchSeeker.TimestampSeeker {

        /* renamed from: a */
        public final TimestampAdjuster f15947a;

        /* renamed from: b */
        public final ParsableByteArray f15948b = new ParsableByteArray();

        /* renamed from: c */
        public final int f15949c;

        /* renamed from: d */
        public final int f15950d;

        public TsPcrSeeker(int i, TimestampAdjuster timestampAdjuster, int i2) {
            this.f15949c = i;
            this.f15947a = timestampAdjuster;
            this.f15950d = i2;
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker
        /* renamed from: a */
        public BinarySearchSeeker.TimestampSearchResult mo28785a(ExtractorInput extractorInput, long j) throws IOException {
            long position = extractorInput.getPosition();
            int min = (int) Math.min(this.f15950d, extractorInput.getLength() - position);
            this.f15948b.m25503d(min);
            extractorInput.mo29322b(this.f15948b.m25506c(), 0, min);
            return m28784a(this.f15948b, j, position);
        }

        /* renamed from: a */
        public final BinarySearchSeeker.TimestampSearchResult m28784a(ParsableByteArray parsableByteArray, long j, long j2) {
            int a;
            int a2;
            int e = parsableByteArray.m25502e();
            long j3 = -1;
            long j4 = -1;
            long j5 = -9223372036854775807L;
            while (parsableByteArray.m25516a() >= 188 && (a2 = (a = TsUtil.m28739a(parsableByteArray.m25506c(), parsableByteArray.m25504d(), e)) + 188) <= e) {
                long a3 = TsUtil.m28741a(parsableByteArray, a, this.f15949c);
                if (a3 != -9223372036854775807L) {
                    long b = this.f15947a.m25379b(a3);
                    if (b > j) {
                        if (j5 == -9223372036854775807L) {
                            return BinarySearchSeeker.TimestampSearchResult.m29386a(b, j2);
                        }
                        return BinarySearchSeeker.TimestampSearchResult.m29387a(j2 + j4);
                    } else if (100000 + b > j) {
                        return BinarySearchSeeker.TimestampSearchResult.m29387a(j2 + a);
                    } else {
                        j4 = a;
                        j5 = b;
                    }
                }
                parsableByteArray.m25499f(a2);
                j3 = a2;
            }
            if (j5 != -9223372036854775807L) {
                return BinarySearchSeeker.TimestampSearchResult.m29384b(j5, j2 + j3);
            }
            return BinarySearchSeeker.TimestampSearchResult.f15022a;
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker
        /* renamed from: a */
        public void mo28786a() {
            this.f15948b.m25511a(Util.f19582f);
        }
    }
}
