package com.danikula.videocache.t;

import com.danikula.videocache.h;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: LruDiskUsage.java */
/* loaded from: classes.dex */
public abstract class e implements com.danikula.videocache.t.a {

    /* renamed from: a  reason: collision with root package name */
    private final ExecutorService f4379a = Executors.newSingleThreadExecutor();

    /* compiled from: LruDiskUsage.java */
    /* loaded from: classes.dex */
    private class a implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        private final File f4380a;

        public a(File file) {
            this.f4380a = file;
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            e.this.b(this.f4380a);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(File file) throws IOException {
        d.e(file);
        b(d.a(file.getParentFile()));
    }

    protected abstract boolean a(File file, long j, int i);

    @Override // com.danikula.videocache.t.a
    public void a(File file) throws IOException {
        this.f4379a.submit(new a(file));
    }

    private long a(List<File> list) {
        long j = 0;
        for (File file : list) {
            j += file.length();
        }
        return j;
    }

    private void b(List<File> list) {
        long a2 = a(list);
        int size = list.size();
        for (File file : list) {
            if (!a(file, a2, size)) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    a2 -= length;
                    h.b("Cache file " + file + " is deleted because it exceeds cache limit");
                } else {
                    h.a("Error deleting file " + file + " for trimming cache");
                }
            }
        }
    }
}
