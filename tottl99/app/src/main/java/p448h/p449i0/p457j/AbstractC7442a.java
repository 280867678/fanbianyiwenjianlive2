package p448h.p449i0.p457j;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p462i.AbstractC7543b0;
import p462i.AbstractC7583z;
import p462i.C7570p;
import p462i.C7571q;

/* renamed from: h.i0.j.a */
/* loaded from: classes2.dex */
public interface AbstractC7442a {

    /* renamed from: b */
    public static final C7443a f27199b = new C7443a(null);

    /* renamed from: a */
    public static final AbstractC7442a f27198a = new C7443a.C7444a();

    /* renamed from: h.i0.j.a$a */
    /* loaded from: classes2.dex */
    public static final class C7443a {

        /* renamed from: h.i0.j.a$a$a */
        /* loaded from: classes2.dex */
        private static final class C7444a implements AbstractC7442a {
            @Override // p448h.p449i0.p457j.AbstractC7442a
            /* renamed from: a */
            public AbstractC7543b0 mo25719a(File file) {
                C7234l.m30617e(file, "file");
                return C7570p.m32200j(file);
            }

            @Override // p448h.p449i0.p457j.AbstractC7442a
            /* renamed from: b */
            public AbstractC7583z mo25720b(File file) {
                AbstractC7583z m32209g;
                AbstractC7583z m32209g2;
                C7234l.m30617e(file, "file");
                try {
                    m32209g2 = C7571q.m32209g(file, false, 1, null);
                    return m32209g2;
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    m32209g = C7571q.m32209g(file, false, 1, null);
                    return m32209g;
                }
            }

            @Override // p448h.p449i0.p457j.AbstractC7442a
            /* renamed from: c */
            public void mo25721c(File file) {
                C7234l.m30617e(file, "directory");
                File[] listFiles = file.listFiles();
                if (listFiles == null) {
                    throw new IOException("not a readable directory: " + file);
                }
                for (File file2 : listFiles) {
                    C7234l.m30616d(file2, "file");
                    if (file2.isDirectory()) {
                        mo25721c(file2);
                    }
                    if (!file2.delete()) {
                        throw new IOException("failed to delete " + file2);
                    }
                }
            }

            @Override // p448h.p449i0.p457j.AbstractC7442a
            /* renamed from: d */
            public boolean mo25722d(File file) {
                C7234l.m30617e(file, "file");
                return file.exists();
            }

            @Override // p448h.p449i0.p457j.AbstractC7442a
            /* renamed from: e */
            public void mo25723e(File file, File file2) {
                C7234l.m30617e(file, "from");
                C7234l.m30617e(file2, "to");
                mo25724f(file2);
                if (file.renameTo(file2)) {
                    return;
                }
                throw new IOException("failed to rename " + file + " to " + file2);
            }

            @Override // p448h.p449i0.p457j.AbstractC7442a
            /* renamed from: f */
            public void mo25724f(File file) {
                C7234l.m30617e(file, "file");
                if (file.delete() || !file.exists()) {
                    return;
                }
                throw new IOException("failed to delete " + file);
            }

            @Override // p448h.p449i0.p457j.AbstractC7442a
            /* renamed from: g */
            public AbstractC7583z mo25725g(File file) {
                C7234l.m30617e(file, "file");
                try {
                    return C7570p.m32191a(file);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return C7570p.m32191a(file);
                }
            }

            @Override // p448h.p449i0.p457j.AbstractC7442a
            /* renamed from: h */
            public long mo25726h(File file) {
                C7234l.m30617e(file, "file");
                return file.length();
            }

            public String toString() {
                return "FileSystem.SYSTEM";
            }
        }

        private C7443a() {
        }

        public /* synthetic */ C7443a(C7229g c7229g) {
            this();
        }
    }

    /* renamed from: a */
    AbstractC7543b0 mo25719a(File file);

    /* renamed from: b */
    AbstractC7583z mo25720b(File file);

    /* renamed from: c */
    void mo25721c(File file);

    /* renamed from: d */
    boolean mo25722d(File file);

    /* renamed from: e */
    void mo25723e(File file, File file2);

    /* renamed from: f */
    void mo25724f(File file);

    /* renamed from: g */
    AbstractC7583z mo25725g(File file);

    /* renamed from: h */
    long mo25726h(File file);
}
