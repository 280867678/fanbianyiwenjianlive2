package g.k0.l;

import h.p;
import h.x;
import h.y;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: FileSystem.java */
/* loaded from: classes.dex */
public interface a {
    public static final a SYSTEM = new C0336a();

    /* compiled from: FileSystem.java */
    /* renamed from: g.k0.l.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0336a implements a {
        C0336a() {
        }

        @Override // g.k0.l.a
        public y a(File file) throws FileNotFoundException {
            return p.c(file);
        }

        @Override // g.k0.l.a
        public x b(File file) throws FileNotFoundException {
            try {
                return p.b(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return p.b(file);
            }
        }

        @Override // g.k0.l.a
        public void c(File file) throws IOException {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    if (file2.isDirectory()) {
                        c(file2);
                    }
                    if (!file2.delete()) {
                        throw new IOException("failed to delete " + file2);
                    }
                }
                return;
            }
            throw new IOException("not a readable directory: " + file);
        }

        @Override // g.k0.l.a
        public boolean d(File file) {
            return file.exists();
        }

        @Override // g.k0.l.a
        public void e(File file) throws IOException {
            if (!file.delete() && file.exists()) {
                throw new IOException("failed to delete " + file);
            }
        }

        @Override // g.k0.l.a
        public x f(File file) throws FileNotFoundException {
            try {
                return p.a(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return p.a(file);
            }
        }

        @Override // g.k0.l.a
        public long g(File file) {
            return file.length();
        }

        @Override // g.k0.l.a
        public void a(File file, File file2) throws IOException {
            e(file2);
            if (!file.renameTo(file2)) {
                throw new IOException("failed to rename " + file + " to " + file2);
            }
        }
    }

    y a(File file) throws FileNotFoundException;

    void a(File file, File file2) throws IOException;

    x b(File file) throws FileNotFoundException;

    void c(File file) throws IOException;

    boolean d(File file);

    void e(File file) throws IOException;

    x f(File file) throws FileNotFoundException;

    long g(File file);
}
