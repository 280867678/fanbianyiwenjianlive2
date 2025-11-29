package d.d.a.w;

import i.c.c;
import i.c.d;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: LruDiskUsage.java */
/* loaded from: classes.dex */
public abstract class e implements d.d.a.w.a {

    /* renamed from: b  reason: collision with root package name */
    private static final c f7747b = d.a("LruDiskUsage");

    /* renamed from: a  reason: collision with root package name */
    private final ExecutorService f7748a = Executors.newSingleThreadExecutor();

    /* compiled from: LruDiskUsage.java */
    /* loaded from: classes.dex */
    private class a implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        private final File f7749a;

        public a(File file) {
            this.f7749a = file;
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            e.this.b(this.f7749a);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(File file) throws IOException {
        d.e(file);
        b(d.a(file.getParentFile()));
    }

    protected abstract boolean a(File file, long j2, int i2);

    @Override // d.d.a.w.a
    public void a(File file) throws IOException {
        this.f7748a.submit(new a(file));
    }

    private long a(List<File> list) {
        long j2 = 0;
        for (File file : list) {
            j2 += file.length();
        }
        return j2;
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
                    f7747b.c("Cache file " + file + " is deleted because it exceeds cache limit");
                } else {
                    f7747b.a("Error deleting file " + file + " for trimming cache");
                }
            }
        }
    }
}
