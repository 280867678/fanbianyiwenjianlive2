package p063c.p099g.p100a.p101t;

import java.io.File;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p063c.p099g.p100a.C1494f;

/* renamed from: c.g.a.t.e */
/* loaded from: classes.dex */
public abstract class AbstractC1523e implements AbstractC1517a {

    /* renamed from: a */
    private final ExecutorService f6979a = Executors.newSingleThreadExecutor();

    /* renamed from: c.g.a.t.e$a */
    /* loaded from: classes.dex */
    private class CallableC1524a implements Callable<Void> {

        /* renamed from: a */
        private final File f6980a;

        public CallableC1524a(File file) {
            AbstractC1523e.this = r1;
            this.f6980a = file;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            AbstractC1523e.this.m20458e(this.f6980a);
            return null;
        }
    }

    /* renamed from: d */
    private long m20459d(List<File> list) {
        long j = 0;
        for (File file : list) {
            j += file.length();
        }
        return j;
    }

    /* renamed from: e */
    public void m20458e(File file) {
        C1520d.m20464e(file);
        m20457f(C1520d.m20468a(file.getParentFile()));
    }

    /* renamed from: f */
    private void m20457f(List<File> list) {
        long m20459d = m20459d(list);
        int size = list.size();
        for (File file : list) {
            if (!mo20453b(file, m20459d, size)) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    m20459d -= length;
                    C1494f.m20564d("Cache file " + file + " is deleted because it exceeds cache limit");
                } else {
                    C1494f.m20567a("Error deleting file " + file + " for trimming cache");
                }
            }
        }
    }

    @Override // p063c.p099g.p100a.p101t.AbstractC1517a
    /* renamed from: a */
    public void mo20461a(File file) {
        this.f6979a.submit(new CallableC1524a(file));
    }

    /* renamed from: b */
    protected abstract boolean mo20453b(File file, long j, int i);
}
