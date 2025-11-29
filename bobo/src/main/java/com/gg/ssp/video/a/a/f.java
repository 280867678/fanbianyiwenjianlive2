package com.gg.ssp.video.a.a;

import java.io.File;
import java.util.Comparator;

/* access modifiers changed from: package-private */
/* compiled from: Files */
public final class f implements Comparator<File> {
    private int a(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    private f() {
    }

    /* renamed from: a */
    public int compare(File file, File file2) {
        return a(file.lastModified(), file2.lastModified());
    }
}
