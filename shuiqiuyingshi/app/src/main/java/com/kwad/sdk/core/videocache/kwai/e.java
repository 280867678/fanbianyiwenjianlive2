package com.kwad.sdk.core.videocache.kwai;

import java.io.File;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* loaded from: classes6.dex */
public abstract class e implements com.kwad.sdk.core.videocache.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    private final ExecutorService f3497a = com.kwad.sdk.core.threads.b.a();

    /* loaded from: classes6.dex */
    class a implements Callable<Void> {

        /* renamed from: b  reason: collision with root package name */
        private final File f3499b;

        public a(File file) {
            this.f3499b = file;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            e.this.b(this.f3499b);
            return null;
        }
    }

    private void a(List<File> list) {
        long b2 = b(list);
        list.size();
        for (File file : list) {
            if (!a(b2)) {
                long length = file.length();
                if (file.delete()) {
                    b2 -= length;
                } else {
                    com.kwad.sdk.core.d.b.e("LruDiskUsage", "Error deleting file " + file + " for trimming cache");
                }
            }
        }
    }

    private static long b(List<File> list) {
        long j = 0;
        for (File file : list) {
            j += file.length();
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(File file) {
        d.c(file);
        a(d.b(file.getParentFile()));
    }

    @Override // com.kwad.sdk.core.videocache.kwai.a
    public final void a(File file) {
        this.f3497a.submit(new a(file));
    }

    protected abstract boolean a(long j);
}
