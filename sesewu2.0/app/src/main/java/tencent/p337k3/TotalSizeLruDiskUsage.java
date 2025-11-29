package tencent.p337k3;

import java.io.File;

/* renamed from: tencent.k3.h */
/* loaded from: classes.dex */
public class TotalSizeLruDiskUsage extends LruDiskUsage {

    /* renamed from: b */
    public final long f12381b;

    public TotalSizeLruDiskUsage(long j) {
        if (j > 0) {
            this.f12381b = j;
            return;
        }
        throw new IllegalArgumentException("Max size must be positive number!");
    }

    @Override // tencent.p337k3.LruDiskUsage
    /* renamed from: a */
    public boolean mo7506a(File file, long j, int i) {
        return j <= this.f12381b;
    }
}
