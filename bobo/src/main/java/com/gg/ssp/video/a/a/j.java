package com.gg.ssp.video.a.a;

import java.io.File;

/* compiled from: TotalCountLruDiskUsage */
public class j extends g {
    private final int b;

    public j(int i) {
        if (i > 0) {
            this.b = i;
            return;
        }
        throw new IllegalArgumentException("Max count must be positive number!");
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.video.a.a.g
    public boolean a(File file, long j, int i) {
        return i <= this.b;
    }
}
