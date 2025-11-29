package okhttp3.internal.p392io;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import okio.Okio;
import okio.Sink;
import okio.Source;

/* renamed from: okhttp3.internal.io.FileSystem */
/* loaded from: classes3.dex */
public interface FileSystem {

    /* renamed from: a */
    public static final FileSystem f42064a = new FileSystem() { // from class: okhttp3.internal.io.FileSystem.1
        @Override // okhttp3.internal.p392io.FileSystem
        /* renamed from: a */
        public void mo2653a(File file, File file2) throws IOException {
            mo2647g(file2);
            if (!file.renameTo(file2)) {
                throw new IOException("failed to rename " + file + " to " + file2);
            }
        }

        @Override // okhttp3.internal.p392io.FileSystem
        /* renamed from: b */
        public boolean mo2652b(File file) {
            return file.exists();
        }

        @Override // okhttp3.internal.p392io.FileSystem
        /* renamed from: c */
        public Sink mo2651c(File file) throws FileNotFoundException {
            try {
                return Okio.m2506a(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return Okio.m2506a(file);
            }
        }

        @Override // okhttp3.internal.p392io.FileSystem
        /* renamed from: d */
        public long mo2650d(File file) {
            return file.length();
        }

        @Override // okhttp3.internal.p392io.FileSystem
        /* renamed from: e */
        public Source mo2649e(File file) throws FileNotFoundException {
            return Okio.m2495c(file);
        }

        @Override // okhttp3.internal.p392io.FileSystem
        /* renamed from: f */
        public Sink mo2648f(File file) throws FileNotFoundException {
            try {
                return Okio.m2497b(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return Okio.m2497b(file);
            }
        }

        @Override // okhttp3.internal.p392io.FileSystem
        /* renamed from: g */
        public void mo2647g(File file) throws IOException {
            if (!file.delete() && file.exists()) {
                throw new IOException("failed to delete " + file);
            }
        }

        @Override // okhttp3.internal.p392io.FileSystem
        /* renamed from: a */
        public void mo2654a(File file) throws IOException {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    if (file2.isDirectory()) {
                        mo2654a(file2);
                    }
                    if (!file2.delete()) {
                        throw new IOException("failed to delete " + file2);
                    }
                }
                return;
            }
            throw new IOException("not a readable directory: " + file);
        }
    };

    /* renamed from: a */
    void mo2654a(File file) throws IOException;

    /* renamed from: a */
    void mo2653a(File file, File file2) throws IOException;

    /* renamed from: b */
    boolean mo2652b(File file);

    /* renamed from: c */
    Sink mo2651c(File file) throws FileNotFoundException;

    /* renamed from: d */
    long mo2650d(File file);

    /* renamed from: e */
    Source mo2649e(File file) throws FileNotFoundException;

    /* renamed from: f */
    Sink mo2648f(File file) throws FileNotFoundException;

    /* renamed from: g */
    void mo2647g(File file) throws IOException;
}
