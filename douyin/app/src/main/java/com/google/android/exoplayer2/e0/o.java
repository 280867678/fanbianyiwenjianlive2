package com.google.android.exoplayer2.e0;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: TrackOutput.java */
/* loaded from: classes.dex */
public interface o {

    /* compiled from: TrackOutput.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f4647a;

        /* renamed from: b  reason: collision with root package name */
        public final byte[] f4648b;

        /* renamed from: c  reason: collision with root package name */
        public final int f4649c;

        /* renamed from: d  reason: collision with root package name */
        public final int f4650d;

        public a(int i, byte[] bArr, int i2, int i3) {
            this.f4647a = i;
            this.f4648b = bArr;
            this.f4649c = i2;
            this.f4650d = i3;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f4647a == aVar.f4647a && this.f4649c == aVar.f4649c && this.f4650d == aVar.f4650d && Arrays.equals(this.f4648b, aVar.f4648b);
        }

        public int hashCode() {
            return (((((this.f4647a * 31) + Arrays.hashCode(this.f4648b)) * 31) + this.f4649c) * 31) + this.f4650d;
        }
    }

    int a(f fVar, int i, boolean z) throws IOException, InterruptedException;

    void a(long j, int i, int i2, int i3, a aVar);

    void a(Format format);

    void a(q qVar, int i);
}
