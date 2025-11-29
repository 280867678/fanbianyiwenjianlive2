package com.danikula.videocache.t;

import java.io.File;

/* compiled from: TotalCountLruDiskUsage.java */
/* loaded from: classes.dex */
public class g extends e {

    /* renamed from: b  reason: collision with root package name */
    private final int f4383b;

    public g(int i) {
        if (i > 0) {
            this.f4383b = i;
            return;
        }
        throw new IllegalArgumentException("Max count must be positive number!");
    }

    @Override // com.danikula.videocache.t.e
    protected boolean a(File file, long j, int i) {
        return i <= this.f4383b;
    }
}
