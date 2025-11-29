package p063c.p099g.p100a.p101t;

import java.io.File;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p063c.p099g.p100a.C1476f;

/* renamed from: c.g.a.t.e */
/* loaded from: classes.dex */
public abstract class AbstractC1505e implements AbstractC1499a {

    /* renamed from: a */
    private final ExecutorService f6973a = Executors.newSingleThreadExecutor();

    /* renamed from: c.g.a.t.e$a */
    /* loaded from: classes.dex */
    private class CallableC1506a implements Callable<Void> {

        /* renamed from: a */
        private final File f6974a;

        public CallableC1506a(File file) {
            AbstractC1505e.this = r1;
            this.f6974a = file;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            AbstractC1505e.this.m7597e(this.f6974a);
            return null;
        }
    }

    /* renamed from: d */
    private long m7596d(List<File> list) {
        long j = 0;
        for (File file : list) {
            j += file.length();
        }
        return j;
    }

    /* renamed from: e */
    public void m7597e(File file) {
        C1502d.m7592e(file);
        m7598f(C1502d.m7588a(file.getParentFile()));
    }

    /* renamed from: f */
    private void m7598f(List<File> list) {
        long m7596d = m7596d(list);
        int size = list.size();
        for (File file : list) {
            if (!mo6854b(file, m7596d, size)) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    m7596d -= length;
                    C1476f.m7487d("Cache file " + file + " is deleted because it exceeds cache limit");
                } else {
                    C1476f.m7484a("Error deleting file " + file + " for trimming cache");
                }
            }
        }
    }

    @Override // p063c.p099g.p100a.p101t.AbstractC1499a
    /* renamed from: a */
    public void mo6850a(File file) {
        this.f6973a.submit(new CallableC1506a(file));
    }

    /* renamed from: b */
    protected abstract boolean mo6854b(File file, long j, int i);
}
