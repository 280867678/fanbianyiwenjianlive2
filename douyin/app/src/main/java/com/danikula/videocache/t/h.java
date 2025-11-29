package com.danikula.videocache.t;

import java.io.File;

/* compiled from: TotalSizeLruDiskUsage.java */
/* loaded from: classes.dex */
public class h extends e {

    /* renamed from: b  reason: collision with root package name */
    private final long f4384b;

    public h(long j) {
        if (j > 0) {
            this.f4384b = j;
            return;
        }
        throw new IllegalArgumentException("Max size must be positive number!");
    }

    @Override // com.danikula.videocache.t.e
    protected boolean a(File file, long j, int i) {
        return j <= this.f4384b;
    }
}
