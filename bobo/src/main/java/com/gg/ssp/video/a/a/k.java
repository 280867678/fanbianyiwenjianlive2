package com.gg.ssp.video.a.a;

import java.io.File;

/* compiled from: TotalSizeLruDiskUsage */
public class k extends g {
    private final long b;

    public k(long j) {
        if (j > 0) {
            this.b = j;
            return;
        }
        throw new IllegalArgumentException("Max size must be positive number!");
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.video.a.a.g
    public boolean a(File file, long j, int i) {
        return j <= this.b;
    }
}
