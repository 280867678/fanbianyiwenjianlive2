package com.danikula.videocache.p171a;

import com.danikula.videocache.HttpProxyCacheDebuger;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: com.danikula.videocache.a.e */
/* loaded from: classes.dex */
public abstract class LruDiskUsage implements DiskUsage {

    /* renamed from: a */
    private final ExecutorService f14664a = Executors.newSingleThreadExecutor();

    /* renamed from: a */
    protected abstract boolean mo26738a(File file, long j, int i);

    @Override // com.danikula.videocache.p171a.DiskUsage
    /* renamed from: a */
    public void mo26737a(File file) throws IOException {
        this.f14664a.submit(new CallableC2371a(file));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m26743b(File file) throws IOException {
        Files.m26750c(file);
        m26744a(Files.m26751b(file.getParentFile()));
    }

    /* renamed from: a */
    private void m26744a(List<File> list) {
        long b = m26742b(list);
        int size = list.size();
        for (File file : list) {
            if (!mo26738a(file, b, size)) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    b -= length;
                    HttpProxyCacheDebuger.m26710a("Cache file " + file + " is deleted because it exceeds cache limit");
                } else {
                    HttpProxyCacheDebuger.m26703c("Error deleting file " + file + " for trimming cache");
                }
            }
        }
    }

    /* renamed from: b */
    private long m26742b(List<File> list) {
        long j = 0;
        for (File file : list) {
            j += file.length();
        }
        return j;
    }

    /* compiled from: LruDiskUsage.java */
    /* renamed from: com.danikula.videocache.a.e$a */
    /* loaded from: classes.dex */
    private class CallableC2371a implements Callable<Void> {

        /* renamed from: b */
        private final File f14666b;

        public CallableC2371a(File file) {
            this.f14666b = file;
        }

        /* renamed from: a */
        public Void call() throws Exception {
            LruDiskUsage.this.m26743b(this.f14666b);
            return null;
        }
    }
}
