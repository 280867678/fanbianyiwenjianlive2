package com.google.android.exoplayer2.extractor.p337ts;

import com.google.android.exoplayer2.extractor.BinarySearchSeeker;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.ts.PsBinarySearchSeeker */
/* loaded from: classes.dex */
public final class PsBinarySearchSeeker extends BinarySearchSeeker {

    /* renamed from: com.google.android.exoplayer2.extractor.ts.PsBinarySearchSeeker$PsScrSeeker */
    /* loaded from: classes.dex */
    private static final class PsScrSeeker implements BinarySearchSeeker.TimestampSeeker {

        /* renamed from: a */
        public final TimestampAdjuster f15909a;

        /* renamed from: b */
        public final ParsableByteArray f15910b;

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker
        /* renamed from: a */
        public BinarySearchSeeker.TimestampSearchResult mo28785a(ExtractorInput extractorInput, long j) throws IOException {
            long position = extractorInput.getPosition();
            int min = (int) Math.min(20000L, extractorInput.getLength() - position);
            this.f15910b.m25503d(min);
            extractorInput.mo29322b(this.f15910b.m25506c(), 0, min);
            return m28808a(this.f15910b, j, position);
        }

        public PsScrSeeker(TimestampAdjuster timestampAdjuster) {
            this.f15909a = timestampAdjuster;
            this.f15910b = new ParsableByteArray();
        }

        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.TimestampSeeker
        /* renamed from: a */
        public void mo28786a() {
            this.f15910b.m25511a(Util.f19582f);
        }

        /* renamed from: a */
        public final BinarySearchSeeker.TimestampSearchResult m28808a(ParsableByteArray parsableByteArray, long j, long j2) {
            int i = -1;
            long j3 = -9223372036854775807L;
            int i2 = -1;
            while (parsableByteArray.m25516a() >= 4) {
                if (PsBinarySearchSeeker.m28810b(parsableByteArray.m25506c(), parsableByteArray.m25504d()) != 442) {
                    parsableByteArray.m25497g(1);
                } else {
                    parsableByteArray.m25497g(4);
                    long c = PsDurationReader.m28795c(parsableByteArray);
                    if (c != -9223372036854775807L) {
                        long b = this.f15909a.m25379b(c);
                        if (b > j) {
                            if (j3 == -9223372036854775807L) {
                                return BinarySearchSeeker.TimestampSearchResult.m29386a(b, j2);
                            }
                            return BinarySearchSeeker.TimestampSearchResult.m29387a(j2 + i2);
                        } else if (100000 + b > j) {
                            return BinarySearchSeeker.TimestampSearchResult.m29387a(j2 + parsableByteArray.m25504d());
                        } else {
                            i2 = parsableByteArray.m25504d();
                            j3 = b;
                        }
                    }
                    m28809a(parsableByteArray);
                    i = parsableByteArray.m25504d();
                }
            }
            if (j3 != -9223372036854775807L) {
                return BinarySearchSeeker.TimestampSearchResult.m29384b(j3, j2 + i);
            }
            return BinarySearchSeeker.TimestampSearchResult.f15022a;
        }

        /* renamed from: a */
        public static void m28809a(ParsableByteArray parsableByteArray) {
            int b;
            int e = parsableByteArray.m25502e();
            if (parsableByteArray.m25516a() < 10) {
                parsableByteArray.m25499f(e);
                return;
            }
            parsableByteArray.m25497g(9);
            int w = parsableByteArray.m25481w() & 7;
            if (parsableByteArray.m25516a() < w) {
                parsableByteArray.m25499f(e);
                return;
            }
            parsableByteArray.m25497g(w);
            if (parsableByteArray.m25516a() < 4) {
                parsableByteArray.m25499f(e);
                return;
            }
            if (PsBinarySearchSeeker.m28810b(parsableByteArray.m25506c(), parsableByteArray.m25504d()) == 443) {
                parsableByteArray.m25497g(4);
                int C = parsableByteArray.m25518C();
                if (parsableByteArray.m25516a() < C) {
                    parsableByteArray.m25499f(e);
                    return;
                }
                parsableByteArray.m25497g(C);
            }
            while (parsableByteArray.m25516a() >= 4 && (b = PsBinarySearchSeeker.m28810b(parsableByteArray.m25506c(), parsableByteArray.m25504d())) != 442 && b != 441 && (b >>> 8) == 1) {
                parsableByteArray.m25497g(4);
                if (parsableByteArray.m25516a() < 2) {
                    parsableByteArray.m25499f(e);
                    return;
                }
                parsableByteArray.m25499f(Math.min(parsableByteArray.m25502e(), parsableByteArray.m25504d() + parsableByteArray.m25518C()));
            }
        }
    }

    public PsBinarySearchSeeker(TimestampAdjuster timestampAdjuster, long j, long j2) {
        super(new BinarySearchSeeker.DefaultSeekTimestampConverter(), new PsScrSeeker(timestampAdjuster), j, 0L, j + 1, 0L, j2, 188L, 1000);
    }

    /* renamed from: b */
    public static int m28810b(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }
}
