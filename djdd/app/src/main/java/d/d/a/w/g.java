package d.d.a.w;

import java.io.File;

/* compiled from: TotalCountLruDiskUsage.java */
/* loaded from: classes.dex */
public class g extends e {

    /* renamed from: c  reason: collision with root package name */
    private final int f7752c;

    public g(int i2) {
        if (i2 > 0) {
            this.f7752c = i2;
            return;
        }
        throw new IllegalArgumentException("Max count must be positive number!");
    }

    @Override // d.d.a.w.e
    protected boolean a(File file, long j2, int i2) {
        return i2 <= this.f7752c;
    }
}
