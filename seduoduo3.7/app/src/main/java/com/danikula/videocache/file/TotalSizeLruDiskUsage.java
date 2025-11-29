package com.danikula.videocache.file;

import java.io.File;

/* loaded from: classes.dex */
public class TotalSizeLruDiskUsage extends LruDiskUsage {

    /* renamed from: b */
    public final long f12613b;

    public TotalSizeLruDiskUsage(long j) {
        if (j > 0) {
            this.f12613b = j;
            return;
        }
        throw new IllegalArgumentException("Max size must be positive number!");
    }

    @Override // com.danikula.videocache.file.LruDiskUsage
    /* renamed from: a */
    public boolean mo31665a(File file, long j, int i) {
        return j <= this.f12613b;
    }
}
