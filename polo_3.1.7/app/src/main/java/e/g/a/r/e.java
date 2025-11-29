package e.g.a.r;

import e.g.a.f;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: LruDiskUsage.java */
/* loaded from: classes.dex */
public abstract class e implements e.g.a.r.a {

    /* renamed from: a  reason: collision with root package name */
    public final ExecutorService f8850a = Executors.newSingleThreadExecutor();

    /* compiled from: LruDiskUsage.java */
    /* loaded from: classes.dex */
    public class a implements Callable<Void> {

        /* renamed from: b  reason: collision with root package name */
        public final File f8851b;

        public a(File file) {
            this.f8851b = file;
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            e.this.b(this.f8851b);
            return null;
        }
    }

    public abstract boolean a(File file, long j, int i2);

    public final void b(File file) throws IOException {
        d.e(file);
        b(d.a(file.getParentFile()));
    }

    @Override // e.g.a.r.a
    public void a(File file) throws IOException {
        this.f8850a.submit(new a(file));
    }

    public final long a(List<File> list) {
        long j = 0;
        for (File file : list) {
            j += file.length();
        }
        return j;
    }

    public final void b(List<File> list) {
        long a2 = a(list);
        int size = list.size();
        for (File file : list) {
            if (!a(file, a2, size)) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    a2 -= length;
                    f.b("Cache file " + file + " is deleted because it exceeds cache limit");
                } else {
                    f.a("Error deleting file " + file + " for trimming cache");
                }
            }
        }
    }
}
