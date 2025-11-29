package com.google.android.exoplayer2.extractor;

import android.support.p004v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class BinarySearchSeeker {

    /* renamed from: a */
    public final BinarySearchSeekMap f15003a;

    /* renamed from: b */
    public final TimestampSeeker f15004b;
    @Nullable

    /* renamed from: c */
    public SeekOperationParams f15005c;

    /* renamed from: d */
    public final int f15006d;

    /* loaded from: classes.dex */
    public static class BinarySearchSeekMap implements SeekMap {

        /* renamed from: a */
        public final SeekTimestampConverter f15007a;

        /* renamed from: b */
        public final long f15008b;

        /* renamed from: c */
        public final long f15009c;

        /* renamed from: d */
        public final long f15010d;

        /* renamed from: e */
        public final long f15011e;

        /* renamed from: f */
        public final long f15012f;

        /* renamed from: g */
        public final long f15013g;

        public BinarySearchSeekMap(SeekTimestampConverter seekTimestampConverter, long j, long j2, long j3, long j4, long j5, long j6) {
            this.f15007a = seekTimestampConverter;
            this.f15008b = j;
            this.f15009c = j2;
            this.f15010d = j3;
            this.f15011e = j4;
            this.f15012f = j5;
            this.f15013g = j6;
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: b */
        public boolean mo27345b() {
            return true;
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: b */
        public SeekMap.SeekPoints mo27344b(long j) {
            return new SeekMap.SeekPoints(new SeekPoint(j, SeekOperationParams.m29402a(this.f15007a.mo29388a(j), this.f15009c, this.f15010d, this.f15011e, this.f15012f, this.f15013g)));
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: c */
        public long mo27343c() {
            return this.f15008b;
        }

        /* renamed from: c */
        public long m29408c(long j) {
            return this.f15007a.mo29388a(j);
        }
    }

    /* loaded from: classes.dex */
    public static final class DefaultSeekTimestampConverter implements SeekTimestampConverter {
        @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekTimestampConverter
        /* renamed from: a */
        public long mo29388a(long j) {
            return j;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class SeekOperationParams {

        /* renamed from: a */
        public final long f15014a;

        /* renamed from: b */
        public final long f15015b;

        /* renamed from: c */
        public final long f15016c;

        /* renamed from: d */
        public long f15017d;

        /* renamed from: e */
        public long f15018e;

        /* renamed from: f */
        public long f15019f;

        /* renamed from: g */
        public long f15020g;

        /* renamed from: h */
        public long f15021h;

        public SeekOperationParams(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
            this.f15014a = j;
            this.f15015b = j2;
            this.f15017d = j3;
            this.f15018e = j4;
            this.f15019f = j5;
            this.f15020g = j6;
            this.f15016c = j7;
            this.f15021h = m29402a(j2, j3, j4, j5, j6, j7);
        }

        /* renamed from: f */
        public final void m29389f() {
            this.f15021h = m29402a(this.f15015b, this.f15017d, this.f15018e, this.f15019f, this.f15020g, this.f15016c);
        }

        /* renamed from: c */
        public final long m29395c() {
            return this.f15021h;
        }

        /* renamed from: d */
        public final long m29393d() {
            return this.f15014a;
        }

        /* renamed from: e */
        public final long m29391e() {
            return this.f15015b;
        }

        /* renamed from: a */
        public static long m29402a(long j, long j2, long j3, long j4, long j5, long j6) {
            if (j4 + 1 >= j5 || j2 + 1 >= j3) {
                return j4;
            }
            long j7 = ((float) (j - j2)) * (((float) (j5 - j4)) / ((float) (j3 - j2)));
            return Util.m25302b(((j7 + j4) - j6) - (j7 / 20), j4, j5 - 1);
        }

        /* renamed from: b */
        public final long m29399b() {
            return this.f15019f;
        }

        /* renamed from: b */
        public final void m29398b(long j, long j2) {
            this.f15017d = j;
            this.f15019f = j2;
            m29389f();
        }

        /* renamed from: a */
        public final long m29404a() {
            return this.f15020g;
        }

        /* renamed from: a */
        public final void m29403a(long j, long j2) {
            this.f15018e = j;
            this.f15020g = j2;
            m29389f();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public interface SeekTimestampConverter {
        /* renamed from: a */
        long mo29388a(long j);
    }

    /* loaded from: classes.dex */
    public static final class TimestampSearchResult {

        /* renamed from: a */
        public static final TimestampSearchResult f15022a = new TimestampSearchResult(-3, -9223372036854775807L, -1);

        /* renamed from: b */
        public final int f15023b;

        /* renamed from: c */
        public final long f15024c;

        /* renamed from: d */
        public final long f15025d;

        public TimestampSearchResult(int i, long j, long j2) {
            this.f15023b = i;
            this.f15024c = j;
            this.f15025d = j2;
        }

        /* renamed from: a */
        public static TimestampSearchResult m29386a(long j, long j2) {
            return new TimestampSearchResult(-1, j, j2);
        }

        /* renamed from: b */
        public static TimestampSearchResult m29384b(long j, long j2) {
            return new TimestampSearchResult(-2, j, j2);
        }

        /* renamed from: a */
        public static TimestampSearchResult m29387a(long j) {
            return new TimestampSearchResult(0, -9223372036854775807L, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public interface TimestampSeeker {
        /* renamed from: a */
        TimestampSearchResult mo28785a(ExtractorInput extractorInput, long j) throws IOException;

        /* renamed from: a */
        void mo28786a();
    }

    public BinarySearchSeeker(SeekTimestampConverter seekTimestampConverter, TimestampSeeker timestampSeeker, long j, long j2, long j3, long j4, long j5, long j6, int i) {
        this.f15004b = timestampSeeker;
        this.f15006d = i;
        this.f15003a = new BinarySearchSeekMap(seekTimestampConverter, j, j2, j3, j4, j5, j6);
    }

    /* renamed from: a */
    public final SeekMap m29419a() {
        return this.f15003a;
    }

    /* renamed from: b */
    public final void m29412b(long j) {
        SeekOperationParams seekOperationParams = this.f15005c;
        if (seekOperationParams == null || seekOperationParams.m29393d() != j) {
            this.f15005c = m29418a(j);
        }
    }

    /* renamed from: b */
    public void m29411b(boolean z, long j) {
    }

    /* renamed from: a */
    public int m29415a(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        while (true) {
            SeekOperationParams seekOperationParams = this.f15005c;
            Assertions.m25712b(seekOperationParams);
            SeekOperationParams seekOperationParams2 = seekOperationParams;
            long b = seekOperationParams2.m29399b();
            long a = seekOperationParams2.m29404a();
            long c = seekOperationParams2.m29395c();
            if (a - b <= this.f15006d) {
                m29414a(false, b);
                return m29416a(extractorInput, b, positionHolder);
            } else if (!m29417a(extractorInput, c)) {
                return m29416a(extractorInput, c, positionHolder);
            } else {
                extractorInput.mo29319e();
                TimestampSearchResult a2 = this.f15004b.mo28785a(extractorInput, seekOperationParams2.m29391e());
                int i = a2.f15023b;
                if (i == -3) {
                    m29414a(false, c);
                    return m29416a(extractorInput, c, positionHolder);
                } else if (i == -2) {
                    seekOperationParams2.m29398b(a2.f15024c, a2.f15025d);
                } else if (i == -1) {
                    seekOperationParams2.m29403a(a2.f15024c, a2.f15025d);
                } else if (i == 0) {
                    m29417a(extractorInput, a2.f15025d);
                    m29414a(true, a2.f15025d);
                    return m29416a(extractorInput, a2.f15025d, positionHolder);
                } else {
                    throw new IllegalStateException("Invalid case");
                }
            }
        }
    }

    /* renamed from: b */
    public final boolean m29413b() {
        return this.f15005c != null;
    }

    /* renamed from: a */
    public SeekOperationParams m29418a(long j) {
        return new SeekOperationParams(j, this.f15003a.m29408c(j), this.f15003a.f15009c, this.f15003a.f15010d, this.f15003a.f15011e, this.f15003a.f15012f, this.f15003a.f15013g);
    }

    /* renamed from: a */
    public final void m29414a(boolean z, long j) {
        this.f15005c = null;
        this.f15004b.mo28786a();
        m29411b(z, j);
    }

    /* renamed from: a */
    public final boolean m29417a(ExtractorInput extractorInput, long j) throws IOException {
        long position = j - extractorInput.getPosition();
        if (position < 0 || position > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        extractorInput.mo29320c((int) position);
        return true;
    }

    /* renamed from: a */
    public final int m29416a(ExtractorInput extractorInput, long j, PositionHolder positionHolder) {
        if (j == extractorInput.getPosition()) {
            return 0;
        }
        positionHolder.f15088a = j;
        return 1;
    }
}
