package p446h.p447i0.p455j;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p460i.AbstractC7570b0;
import p460i.AbstractC7610z;
import p460i.C7597p;
import p460i.C7598q;

/* renamed from: h.i0.j.a */
/* loaded from: classes2.dex */
public interface AbstractC7469a {

    /* renamed from: b */
    public static final C7470a f30048b = new C7470a(null);

    /* renamed from: a */
    public static final AbstractC7469a f30047a = new C7470a.C7471a();

    /* renamed from: h.i0.j.a$a */
    /* loaded from: classes2.dex */
    public static final class C7470a {

        /* renamed from: h.i0.j.a$a$a */
        /* loaded from: classes2.dex */
        private static final class C7471a implements AbstractC7469a {
            @Override // p446h.p447i0.p455j.AbstractC7469a
            /* renamed from: a */
            public AbstractC7570b0 mo960a(File file) {
                C7261l.m1863e(file, "file");
                return C7597p.m562j(file);
            }

            @Override // p446h.p447i0.p455j.AbstractC7469a
            /* renamed from: b */
            public AbstractC7610z mo959b(File file) {
                AbstractC7610z m553g;
                AbstractC7610z m553g2;
                C7261l.m1863e(file, "file");
                try {
                    m553g2 = C7598q.m553g(file, false, 1, null);
                    return m553g2;
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    m553g = C7598q.m553g(file, false, 1, null);
                    return m553g;
                }
            }

            @Override // p446h.p447i0.p455j.AbstractC7469a
            /* renamed from: c */
            public void mo958c(File file) {
                C7261l.m1863e(file, "directory");
                File[] listFiles = file.listFiles();
                if (listFiles == null) {
                    throw new IOException("not a readable directory: " + file);
                }
                for (File file2 : listFiles) {
                    C7261l.m1864d(file2, "file");
                    if (file2.isDirectory()) {
                        mo958c(file2);
                    }
                    if (!file2.delete()) {
                        throw new IOException("failed to delete " + file2);
                    }
                }
            }

            @Override // p446h.p447i0.p455j.AbstractC7469a
            /* renamed from: d */
            public boolean mo957d(File file) {
                C7261l.m1863e(file, "file");
                return file.exists();
            }

            @Override // p446h.p447i0.p455j.AbstractC7469a
            /* renamed from: e */
            public void mo956e(File file, File file2) {
                C7261l.m1863e(file, "from");
                C7261l.m1863e(file2, "to");
                mo955f(file2);
                if (file.renameTo(file2)) {
                    return;
                }
                throw new IOException("failed to rename " + file + " to " + file2);
            }

            @Override // p446h.p447i0.p455j.AbstractC7469a
            /* renamed from: f */
            public void mo955f(File file) {
                C7261l.m1863e(file, "file");
                if (file.delete() || !file.exists()) {
                    return;
                }
                throw new IOException("failed to delete " + file);
            }

            @Override // p446h.p447i0.p455j.AbstractC7469a
            /* renamed from: g */
            public AbstractC7610z mo954g(File file) {
                C7261l.m1863e(file, "file");
                try {
                    return C7597p.m571a(file);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return C7597p.m571a(file);
                }
            }

            @Override // p446h.p447i0.p455j.AbstractC7469a
            /* renamed from: h */
            public long mo953h(File file) {
                C7261l.m1863e(file, "file");
                return file.length();
            }

            public String toString() {
                return "FileSystem.SYSTEM";
            }
        }

        private C7470a() {
        }

        public /* synthetic */ C7470a(C7256g c7256g) {
            this();
        }
    }

    /* renamed from: a */
    AbstractC7570b0 mo960a(File file);

    /* renamed from: b */
    AbstractC7610z mo959b(File file);

    /* renamed from: c */
    void mo958c(File file);

    /* renamed from: d */
    boolean mo957d(File file);

    /* renamed from: e */
    void mo956e(File file, File file2);

    /* renamed from: f */
    void mo955f(File file);

    /* renamed from: g */
    AbstractC7610z mo954g(File file);

    /* renamed from: h */
    long mo953h(File file);
}
