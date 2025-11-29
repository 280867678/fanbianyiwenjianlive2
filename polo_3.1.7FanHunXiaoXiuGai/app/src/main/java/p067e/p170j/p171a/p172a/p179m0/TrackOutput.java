package p067e.p170j.p171a.p172a.p179m0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import java.io.IOException;
import java.util.Arrays;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.q */
/* loaded from: classes.dex */
public interface TrackOutput {

    /* compiled from: TrackOutput.java */
    /* renamed from: e.j.a.a.m0.q$a */
    /* loaded from: classes.dex */
    public static final class C4411a {

        /* renamed from: a */
        public final int f13881a;

        /* renamed from: b */
        public final byte[] f13882b;

        /* renamed from: c */
        public final int f13883c;

        /* renamed from: d */
        public final int f13884d;

        public C4411a(int i, byte[] bArr, int i2, int i3) {
            this.f13881a = i;
            this.f13882b = bArr;
            this.f13883c = i2;
            this.f13884d = i3;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C4411a.class != obj.getClass()) {
                return false;
            }
            C4411a aVar = (C4411a) obj;
            return this.f13881a == aVar.f13881a && this.f13883c == aVar.f13883c && this.f13884d == aVar.f13884d && Arrays.equals(this.f13882b, aVar.f13882b);
        }

        public int hashCode() {
            return (((((this.f13881a * 31) + Arrays.hashCode(this.f13882b)) * 31) + this.f13883c) * 31) + this.f13884d;
        }
    }

    /* renamed from: a */
    int mo7423a(ExtractorInput hVar, int i, boolean z) throws IOException, InterruptedException;

    /* renamed from: a */
    void mo7426a(long j, int i, int i2, int i3, @Nullable C4411a aVar);

    /* renamed from: a */
    void mo7242a(Format format);

    /* renamed from: a */
    void mo7421a(ParsableByteArray vVar, int i);
}
