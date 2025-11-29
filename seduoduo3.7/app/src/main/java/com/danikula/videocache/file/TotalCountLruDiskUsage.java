package com.danikula.videocache.file;

import java.io.File;

/* loaded from: classes.dex */
public class TotalCountLruDiskUsage extends LruDiskUsage {

    /* renamed from: b */
    public final int f12612b;

    public TotalCountLruDiskUsage(int i) {
        if (i > 0) {
            this.f12612b = i;
            return;
        }
        throw new IllegalArgumentException("Max count must be positive number!");
    }

    @Override // com.danikula.videocache.file.LruDiskUsage
    /* renamed from: a */
    public boolean mo31665a(File file, long j, int i) {
        return i <= this.f12612b;
    }
}
