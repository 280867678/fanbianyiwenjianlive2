package com.google.android.exoplayer2.extractor;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.extractor.o */
/* loaded from: classes.dex */
public interface TrackOutput {
    /* renamed from: a */
    int mo23965a(ExtractorInput fVar, int i, boolean z) throws IOException, InterruptedException;

    /* renamed from: a */
    void mo23972a(long j, int i, int i2, int i3, C2547a aVar);

    /* renamed from: a */
    void mo23968a(Format format);

    /* renamed from: a */
    void mo23961a(ParsableByteArray qVar, int i);

    /* compiled from: TrackOutput.java */
    /* renamed from: com.google.android.exoplayer2.extractor.o$a */
    /* loaded from: classes.dex */
    public static final class C2547a {

        /* renamed from: a */
        public final int f16779a;

        /* renamed from: b */
        public final byte[] f16780b;

        /* renamed from: c */
        public final int f16781c;

        /* renamed from: d */
        public final int f16782d;

        public C2547a(int i, byte[] bArr, int i2, int i3) {
            this.f16779a = i;
            this.f16780b = bArr;
            this.f16781c = i2;
            this.f16782d = i3;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C2547a aVar = (C2547a) obj;
            return this.f16779a == aVar.f16779a && this.f16781c == aVar.f16781c && this.f16782d == aVar.f16782d && Arrays.equals(this.f16780b, aVar.f16780b);
        }

        public int hashCode() {
            return (((((this.f16779a * 31) + Arrays.hashCode(this.f16780b)) * 31) + this.f16781c) * 31) + this.f16782d;
        }
    }
}
