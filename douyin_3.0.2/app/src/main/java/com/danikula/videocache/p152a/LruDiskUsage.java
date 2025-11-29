package com.danikula.videocache.p152a;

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
    private final ExecutorService f12726a = Executors.newSingleThreadExecutor();

    /* renamed from: a */
    protected abstract boolean mo24055a(File file, long j, int i);

    @Override // com.danikula.videocache.p152a.DiskUsage
    /* renamed from: a */
    public void mo24054a(File file) throws IOException {
        this.f12726a.submit(new CallableC2023a(file));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m24060b(File file) throws IOException {
        Files.m24067c(file);
        m24061a(Files.m24068b(file.getParentFile()));
    }

    /* renamed from: a */
    private void m24061a(List<File> list) {
        long b = m24059b(list);
        int size = list.size();
        for (File file : list) {
            if (!mo24055a(file, b, size)) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    b -= length;
                    HttpProxyCacheDebuger.m24027a("Cache file " + file + " is deleted because it exceeds cache limit");
                } else {
                    HttpProxyCacheDebuger.m24020c("Error deleting file " + file + " for trimming cache");
                }
            }
        }
    }

    /* renamed from: b */
    private long m24059b(List<File> list) {
        long j = 0;
        for (File file : list) {
            j += file.length();
        }
        return j;
    }

    /* compiled from: LruDiskUsage.java */
    /* renamed from: com.danikula.videocache.a.e$a */
    /* loaded from: classes.dex */
    private class CallableC2023a implements Callable<Void> {

        /* renamed from: b */
        private final File f12728b;

        public CallableC2023a(File file) {
            this.f12728b = file;
        }

        /* renamed from: a */
        public Void call() throws Exception {
            LruDiskUsage.this.m24060b(this.f12728b);
            return null;
        }
    }
}
