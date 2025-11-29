package p063c.p099g.p100a.p101t;

import java.io.File;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p063c.p099g.p100a.C1509f;

/* renamed from: c.g.a.t.e */
/* loaded from: classes.dex */
public abstract class AbstractC1538e implements AbstractC1532a {

    /* renamed from: a */
    private final ExecutorService f6984a = Executors.newSingleThreadExecutor();

    /* renamed from: c.g.a.t.e$a */
    /* loaded from: classes.dex */
    private class CallableC1539a implements Callable<Void> {

        /* renamed from: a */
        private final File f6985a;

        public CallableC1539a(File file) {
            AbstractC1538e.this = r1;
            this.f6985a = file;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            AbstractC1538e.this.m21488e(this.f6985a);
            return null;
        }
    }

    /* renamed from: d */
    private long m21489d(List<File> list) {
        long j = 0;
        for (File file : list) {
            j += file.length();
        }
        return j;
    }

    /* renamed from: e */
    public void m21488e(File file) {
        C1535d.m21494e(file);
        m21487f(C1535d.m21498a(file.getParentFile()));
    }

    /* renamed from: f */
    private void m21487f(List<File> list) {
        long m21489d = m21489d(list);
        int size = list.size();
        for (File file : list) {
            if (!mo21483b(file, m21489d, size)) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    m21489d -= length;
                    C1509f.m21594d("Cache file " + file + " is deleted because it exceeds cache limit");
                } else {
                    C1509f.m21597a("Error deleting file " + file + " for trimming cache");
                }
            }
        }
    }

    @Override // p063c.p099g.p100a.p101t.AbstractC1532a
    /* renamed from: a */
    public void mo21491a(File file) {
        this.f6984a.submit(new CallableC1539a(file));
    }

    /* renamed from: b */
    protected abstract boolean mo21483b(File file, long j, int i);
}
