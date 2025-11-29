package p451h.p452k0.p460j;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p466i.AbstractC7932a0;
import p466i.AbstractC7936c0;
import p466i.C7964q;
import p466i.C7965r;

/* renamed from: h.k0.j.a */
/* loaded from: classes2.dex */
public interface AbstractC7817a {

    /* renamed from: b */
    public static final C7818a f30811b = new C7818a(null);

    /* renamed from: a */
    public static final AbstractC7817a f30810a = new C7818a.C7819a();

    /* renamed from: h.k0.j.a$a */
    /* loaded from: classes2.dex */
    public static final class C7818a {

        /* renamed from: h.k0.j.a$a$a */
        /* loaded from: classes2.dex */
        private static final class C7819a implements AbstractC7817a {
            @Override // p451h.p452k0.p460j.AbstractC7817a
            /* renamed from: a */
            public AbstractC7936c0 mo1060a(File file) {
                C7603l.m1980e(file, "file");
                return C7964q.m597j(file);
            }

            @Override // p451h.p452k0.p460j.AbstractC7817a
            /* renamed from: b */
            public AbstractC7932a0 mo1059b(File file) {
                AbstractC7932a0 m588g;
                AbstractC7932a0 m588g2;
                C7603l.m1980e(file, "file");
                try {
                    m588g2 = C7965r.m588g(file, false, 1, null);
                    return m588g2;
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    m588g = C7965r.m588g(file, false, 1, null);
                    return m588g;
                }
            }

            @Override // p451h.p452k0.p460j.AbstractC7817a
            /* renamed from: c */
            public void mo1058c(File file) {
                C7603l.m1980e(file, "directory");
                File[] listFiles = file.listFiles();
                if (listFiles == null) {
                    throw new IOException("not a readable directory: " + file);
                }
                for (File file2 : listFiles) {
                    C7603l.m1981d(file2, "file");
                    if (file2.isDirectory()) {
                        mo1058c(file2);
                    }
                    if (!file2.delete()) {
                        throw new IOException("failed to delete " + file2);
                    }
                }
            }

            @Override // p451h.p452k0.p460j.AbstractC7817a
            /* renamed from: d */
            public boolean mo1057d(File file) {
                C7603l.m1980e(file, "file");
                return file.exists();
            }

            @Override // p451h.p452k0.p460j.AbstractC7817a
            /* renamed from: e */
            public void mo1056e(File file, File file2) {
                C7603l.m1980e(file, "from");
                C7603l.m1980e(file2, "to");
                mo1055f(file2);
                if (file.renameTo(file2)) {
                    return;
                }
                throw new IOException("failed to rename " + file + " to " + file2);
            }

            @Override // p451h.p452k0.p460j.AbstractC7817a
            /* renamed from: f */
            public void mo1055f(File file) {
                C7603l.m1980e(file, "file");
                if (file.delete() || !file.exists()) {
                    return;
                }
                throw new IOException("failed to delete " + file);
            }

            @Override // p451h.p452k0.p460j.AbstractC7817a
            /* renamed from: g */
            public AbstractC7932a0 mo1054g(File file) {
                C7603l.m1980e(file, "file");
                try {
                    return C7964q.m606a(file);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return C7964q.m606a(file);
                }
            }

            @Override // p451h.p452k0.p460j.AbstractC7817a
            /* renamed from: h */
            public long mo1053h(File file) {
                C7603l.m1980e(file, "file");
                return file.length();
            }

            public String toString() {
                return "FileSystem.SYSTEM";
            }
        }

        private C7818a() {
        }

        public /* synthetic */ C7818a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: a */
    AbstractC7936c0 mo1060a(File file);

    /* renamed from: b */
    AbstractC7932a0 mo1059b(File file);

    /* renamed from: c */
    void mo1058c(File file);

    /* renamed from: d */
    boolean mo1057d(File file);

    /* renamed from: e */
    void mo1056e(File file, File file2);

    /* renamed from: f */
    void mo1055f(File file);

    /* renamed from: g */
    AbstractC7932a0 mo1054g(File file);

    /* renamed from: h */
    long mo1053h(File file);
}
