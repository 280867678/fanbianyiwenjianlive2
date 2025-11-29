package com.google.android.exoplayer2.extractor;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* loaded from: classes.dex */
public interface TrackOutput {

    /* loaded from: classes.dex */
    public static final class CryptoData {

        /* renamed from: a */
        public final int f15096a;

        /* renamed from: b */
        public final byte[] f15097b;

        /* renamed from: c */
        public final int f15098c;

        /* renamed from: d */
        public final int f15099d;

        public CryptoData(int i, byte[] bArr, int i2, int i3) {
            this.f15096a = i;
            this.f15097b = bArr;
            this.f15098c = i2;
            this.f15099d = i3;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || CryptoData.class != obj.getClass()) {
                return false;
            }
            CryptoData cryptoData = (CryptoData) obj;
            return this.f15096a == cryptoData.f15096a && this.f15098c == cryptoData.f15098c && this.f15099d == cryptoData.f15099d && Arrays.equals(this.f15097b, cryptoData.f15097b);
        }

        public int hashCode() {
            return (((((this.f15096a * 31) + Arrays.hashCode(this.f15097b)) * 31) + this.f15098c) * 31) + this.f15099d;
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface SampleDataPart {
    }

    /* renamed from: a */
    int mo27490a(DataReader dataReader, int i, boolean z) throws IOException;

    /* renamed from: a */
    int mo27489a(DataReader dataReader, int i, boolean z, int i2) throws IOException;

    /* renamed from: a */
    void mo27486a(long j, int i, int i2, int i3, @Nullable CryptoData cryptoData);

    /* renamed from: a */
    void mo27492a(Format format);

    /* renamed from: a */
    void mo27488a(ParsableByteArray parsableByteArray, int i);

    /* renamed from: a */
    void mo27487a(ParsableByteArray parsableByteArray, int i, int i2);
}
