package com.gg.ssp.video.a.a;

import android.util.Log;
import java.io.File;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: LruDiskUsage */
public abstract class g implements a {
    public static final String a = "g";
    private final ExecutorService b = Executors.newSingleThreadExecutor();

    /* access modifiers changed from: protected */
    public abstract boolean a(File file, long j, int i);

    @Override // com.gg.ssp.video.a.a.a
    public void a(File file) {
        this.b.submit(new h(this, file));
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void b(File file) {
        d.c(file);
        a(d.b(file.getParentFile()));
    }

    private void a(List<File> list) {
        long b2 = b(list);
        int size = list.size();
        for (File file : list) {
            if (!a(file, b2, size)) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    b2 -= length;
                    Log.i(a, "Cache file " + file + " is deleted because it exceeds cache limit");
                } else {
                    Log.i(a, "Error deleting file " + file + " for trimming cache");
                }
            }
        }
    }

    private long b(List<File> list) {
        long j = 0;
        for (File file : list) {
            j += file.length();
        }
        return j;
    }
}
