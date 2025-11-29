package com.danikula.videocache.p150c;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.slf4j.AbstractC21529c;
import org.slf4j.C21530d;

/* renamed from: com.danikula.videocache.c.f */
/* loaded from: classes2.dex */
public abstract class AbstractC4432f implements AbstractC4405a {

    /* renamed from: a */
    private static final AbstractC21529c f12946a = C21530d.m1120a("LruDiskUsage");

    /* renamed from: b */
    private final ExecutorService f12947b = Executors.newSingleThreadExecutor();

    @Override // com.danikula.videocache.p150c.AbstractC4405a
    /* renamed from: a */
    public void mo55787a(File file) throws IOException {
    }

    /* renamed from: a */
    protected abstract boolean mo55788a(File file, long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m55809b(File file) throws IOException {
        C4429e.m55816c(file);
        m55810a(C4429e.m55817b(file.getParentFile()));
    }

    /* renamed from: a */
    private void m55810a(List<File> list) {
        long b = m55808b(list);
        int size = list.size();
        for (File file : list) {
            if (!mo55788a(file, b, size)) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    b -= length;
                    f12946a.info("Cache file " + file + " is deleted because it exceeds cache limit");
                } else {
                    f12946a.error("Error deleting file " + file + " for trimming cache");
                }
            }
        }
    }

    /* renamed from: b */
    private long m55808b(List<File> list) {
        long j = 0;
        for (File file : list) {
            j += file.length();
        }
        return j;
    }

    /* renamed from: com.danikula.videocache.c.f$a */
    /* loaded from: classes2.dex */
    private class CallableC4433a implements Callable<Void> {

        /* renamed from: b */
        private final File f12949b;

        public CallableC4433a(File file) {
            this.f12949b = file;
        }

        /* renamed from: a */
        public Void call() throws Exception {
            AbstractC4432f.this.m55809b(this.f12949b);
            return null;
        }
    }
}
