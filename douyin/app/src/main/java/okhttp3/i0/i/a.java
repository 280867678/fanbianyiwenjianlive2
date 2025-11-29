package okhttp3.i0.i;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import okio.o;
import okio.w;
import okio.x;

/* compiled from: FileSystem.java */
/* loaded from: classes2.dex */
public interface a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f10396a = new C0390a();

    /* compiled from: FileSystem.java */
    /* renamed from: okhttp3.i0.i.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0390a implements a {
        C0390a() {
        }

        @Override // okhttp3.i0.i.a
        public x a(File file) throws FileNotFoundException {
            return o.c(file);
        }

        @Override // okhttp3.i0.i.a
        public w b(File file) throws FileNotFoundException {
            try {
                return o.b(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return o.b(file);
            }
        }

        @Override // okhttp3.i0.i.a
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

        @Override // okhttp3.i0.i.a
        public boolean d(File file) {
            return file.exists();
        }

        @Override // okhttp3.i0.i.a
        public void e(File file) throws IOException {
            if (!file.delete() && file.exists()) {
                throw new IOException("failed to delete " + file);
            }
        }

        @Override // okhttp3.i0.i.a
        public w f(File file) throws FileNotFoundException {
            try {
                return o.a(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return o.a(file);
            }
        }

        @Override // okhttp3.i0.i.a
        public long g(File file) {
            return file.length();
        }

        @Override // okhttp3.i0.i.a
        public void a(File file, File file2) throws IOException {
            e(file2);
            if (!file.renameTo(file2)) {
                throw new IOException("failed to rename " + file + " to " + file2);
            }
        }
    }

    x a(File file) throws FileNotFoundException;

    void a(File file, File file2) throws IOException;

    w b(File file) throws FileNotFoundException;

    void c(File file) throws IOException;

    boolean d(File file);

    void e(File file) throws IOException;

    w f(File file) throws FileNotFoundException;

    long g(File file);
}
