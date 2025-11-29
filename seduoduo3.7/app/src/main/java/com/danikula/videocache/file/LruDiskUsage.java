package com.danikula.videocache.file;

import com.danikula.videocache.HttpProxyCacheDebuger;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public abstract class LruDiskUsage implements DiskUsage {

    /* renamed from: a */
    public final ExecutorService f12610a = Executors.newSingleThreadExecutor();

    /* loaded from: classes.dex */
    private class TouchCallable implements Callable<Void> {

        /* renamed from: a */
        public final File f12611a;

        public TouchCallable(File file) {
            this.f12611a = file;
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            LruDiskUsage.this.m31669b(this.f12611a);
            return null;
        }
    }

    /* renamed from: a */
    public abstract boolean mo31665a(File file, long j, int i);

    /* renamed from: b */
    public final void m31669b(File file) throws IOException {
        Files.m31674e(file);
        m31668b(Files.m31678a(file.getParentFile()));
    }

    @Override // com.danikula.videocache.file.DiskUsage
    /* renamed from: a */
    public void mo31664a(File file) throws IOException {
        this.f12610a.submit(new TouchCallable(file));
    }

    /* renamed from: a */
    public final long m31670a(List<File> list) {
        long j = 0;
        for (File file : list) {
            j += file.length();
        }
        return j;
    }

    /* renamed from: b */
    public final void m31668b(List<File> list) {
        long a = m31670a(list);
        int size = list.size();
        for (File file : list) {
            if (!mo31665a(file, a, size)) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    a -= length;
                    HttpProxyCacheDebuger.m31772b("Cache file " + file + " is deleted because it exceeds cache limit");
                } else {
                    HttpProxyCacheDebuger.m31775a("Error deleting file " + file + " for trimming cache");
                }
            }
        }
    }
}
