package p067e.p157g.p158a.p159r;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p067e.p157g.p158a.HttpProxyCacheDebuger;

/* renamed from: e.g.a.r.e */
/* loaded from: classes.dex */
public abstract class LruDiskUsage implements DiskUsage {

    /* renamed from: a */
    public final ExecutorService f13331a = Executors.newSingleThreadExecutor();

    /* compiled from: LruDiskUsage.java */
    /* renamed from: e.g.a.r.e$a */
    /* loaded from: classes.dex */
    public class CallableC4347a implements Callable<Void> {

        /* renamed from: b */
        public final File f13332b;

        public CallableC4347a(File file) {
            this.f13332b = file;
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            LruDiskUsage.this.m8860b(this.f13332b);
            return null;
        }
    }

    /* renamed from: a */
    public abstract boolean mo8856a(File file, long j, int i);

    /* renamed from: b */
    public final void m8860b(File file) throws IOException {
        Files.m8866e(file);
        m8859b(Files.m8870a(file.getParentFile()));
    }

    @Override // p067e.p157g.p158a.p159r.DiskUsage
    /* renamed from: a */
    public void mo8862a(File file) throws IOException {
        this.f13331a.submit(new CallableC4347a(file));
    }

    /* renamed from: a */
    public final long m8861a(List<File> list) {
        long j = 0;
        for (File file : list) {
            j += file.length();
        }
        return j;
    }

    /* renamed from: b */
    public final void m8859b(List<File> list) {
        long a = m8861a(list);
        int size = list.size();
        for (File file : list) {
            if (!mo8856a(file, a, size)) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    a -= length;
                    HttpProxyCacheDebuger.m8958b("Cache file " + file + " is deleted because it exceeds cache limit");
                } else {
                    HttpProxyCacheDebuger.m8961a("Error deleting file " + file + " for trimming cache");
                }
            }
        }
    }
}
