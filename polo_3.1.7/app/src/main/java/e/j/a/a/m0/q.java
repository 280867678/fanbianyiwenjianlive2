package e.j.a.a.m0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import e.j.a.a.w0.v;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: TrackOutput.java */
/* loaded from: classes.dex */
public interface q {

    /* compiled from: TrackOutput.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f9247a;

        /* renamed from: b  reason: collision with root package name */
        public final byte[] f9248b;

        /* renamed from: c  reason: collision with root package name */
        public final int f9249c;

        /* renamed from: d  reason: collision with root package name */
        public final int f9250d;

        public a(int i2, byte[] bArr, int i3, int i4) {
            this.f9247a = i2;
            this.f9248b = bArr;
            this.f9249c = i3;
            this.f9250d = i4;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f9247a == aVar.f9247a && this.f9249c == aVar.f9249c && this.f9250d == aVar.f9250d && Arrays.equals(this.f9248b, aVar.f9248b);
        }

        public int hashCode() {
            return (((((this.f9247a * 31) + Arrays.hashCode(this.f9248b)) * 31) + this.f9249c) * 31) + this.f9250d;
        }
    }

    int a(h hVar, int i2, boolean z) throws IOException, InterruptedException;

    void a(long j, int i2, int i3, int i4, @Nullable a aVar);

    void a(Format format);

    void a(v vVar, int i2);
}
