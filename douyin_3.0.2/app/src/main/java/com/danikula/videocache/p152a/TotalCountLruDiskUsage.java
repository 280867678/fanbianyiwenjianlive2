package com.danikula.videocache.p152a;

import java.io.File;

/* renamed from: com.danikula.videocache.a.g */
/* loaded from: classes.dex */
public class TotalCountLruDiskUsage extends LruDiskUsage {

    /* renamed from: a */
    private final int f12730a;

    public TotalCountLruDiskUsage(int i) {
        if (i > 0) {
            this.f12730a = i;
            return;
        }
        throw new IllegalArgumentException("Max count must be positive number!");
    }

    @Override // com.danikula.videocache.p152a.LruDiskUsage
    /* renamed from: a */
    protected boolean mo24055a(File file, long j, int i) {
        return i <= this.f12730a;
    }
}
