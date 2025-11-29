package e.g.a.r;

import java.io.File;

/* compiled from: TotalSizeLruDiskUsage.java */
/* loaded from: classes.dex */
public class g extends e {

    /* renamed from: b  reason: collision with root package name */
    public final long f8853b;

    public g(long j) {
        if (j > 0) {
            this.f8853b = j;
            return;
        }
        throw new IllegalArgumentException("Max size must be positive number!");
    }

    @Override // e.g.a.r.e
    public boolean a(File file, long j, int i2) {
        return j <= this.f8853b;
    }
}
