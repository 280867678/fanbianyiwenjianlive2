package d.d.a.w;

import java.io.File;

/* compiled from: TotalSizeLruDiskUsage.java */
/* loaded from: classes.dex */
public class h extends e {

    /* renamed from: c  reason: collision with root package name */
    private final long f7753c;

    public h(long j2) {
        if (j2 > 0) {
            this.f7753c = j2;
            return;
        }
        throw new IllegalArgumentException("Max size must be positive number!");
    }

    @Override // d.d.a.w.e
    protected boolean a(File file, long j2, int i2) {
        return j2 <= this.f7753c;
    }
}
