package p067e.p157g.p158a.p159r;

import java.io.File;

/* renamed from: e.g.a.r.g */
/* loaded from: classes.dex */
public class TotalSizeLruDiskUsage extends LruDiskUsage {

    /* renamed from: b */
    public final long f13334b;

    public TotalSizeLruDiskUsage(long j) {
        if (j > 0) {
            this.f13334b = j;
            return;
        }
        throw new IllegalArgumentException("Max size must be positive number!");
    }

    @Override // p067e.p157g.p158a.p159r.LruDiskUsage
    /* renamed from: a */
    public boolean mo8856a(File file, long j, int i) {
        return j <= this.f13334b;
    }
}
