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
    int mo21380a(ExtractorInput fVar, int i, boolean z) throws IOException, InterruptedException;

    /* renamed from: a */
    void mo21387a(long j, int i, int i2, int i3, C2185a aVar);

    /* renamed from: a */
    void mo21383a(Format format);

    /* renamed from: a */
    void mo21376a(ParsableByteArray qVar, int i);

    /* compiled from: TrackOutput.java */
    /* renamed from: com.google.android.exoplayer2.extractor.o$a */
    /* loaded from: classes.dex */
    public static final class C2185a {

        /* renamed from: a */
        public final int f14753a;

        /* renamed from: b */
        public final byte[] f14754b;

        /* renamed from: c */
        public final int f14755c;

        /* renamed from: d */
        public final int f14756d;

        public C2185a(int i, byte[] bArr, int i2, int i3) {
            this.f14753a = i;
            this.f14754b = bArr;
            this.f14755c = i2;
            this.f14756d = i3;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C2185a aVar = (C2185a) obj;
            return this.f14753a == aVar.f14753a && this.f14755c == aVar.f14755c && this.f14756d == aVar.f14756d && Arrays.equals(this.f14754b, aVar.f14754b);
        }

        public int hashCode() {
            return (((((this.f14753a * 31) + Arrays.hashCode(this.f14754b)) * 31) + this.f14755c) * 31) + this.f14756d;
        }
    }
}
