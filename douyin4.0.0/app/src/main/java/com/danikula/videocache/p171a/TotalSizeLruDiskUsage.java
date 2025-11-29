package com.danikula.videocache.p171a;

import java.io.File;

/* renamed from: com.danikula.videocache.a.h */
/* loaded from: classes.dex */
public class TotalSizeLruDiskUsage extends LruDiskUsage {

    /* renamed from: a */
    private final long f14669a;

    public TotalSizeLruDiskUsage(long j) {
        if (j > 0) {
            this.f14669a = j;
            return;
        }
        throw new IllegalArgumentException("Max size must be positive number!");
    }

    @Override // com.danikula.videocache.p171a.LruDiskUsage
    /* renamed from: a */
    protected boolean mo26738a(File file, long j, int i) {
        return j <= this.f14669a;
    }
}
