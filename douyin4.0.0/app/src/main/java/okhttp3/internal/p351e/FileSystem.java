package okhttp3.internal.p351e;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import okio.AbstractC7607x;
import okio.Okio;
import okio.Sink;

/* renamed from: okhttp3.internal.e.a */
/* loaded from: classes2.dex */
public interface FileSystem {

    /* renamed from: a */
    public static final FileSystem f36887a = new FileSystem() { // from class: okhttp3.internal.e.a.1
        @Override // okhttp3.internal.p351e.FileSystem
        /* renamed from: a */
        public AbstractC7607x mo1489a(File file) throws FileNotFoundException {
            return Okio.m716a(file);
        }

        @Override // okhttp3.internal.p351e.FileSystem
        /* renamed from: b */
        public Sink mo1487b(File file) throws FileNotFoundException {
            try {
                return Okio.m706b(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return Okio.m706b(file);
            }
        }

        @Override // okhttp3.internal.p351e.FileSystem
        /* renamed from: c */
        public Sink mo1486c(File file) throws FileNotFoundException {
            try {
                return Okio.m703c(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return Okio.m703c(file);
            }
        }

        @Override // okhttp3.internal.p351e.FileSystem
        /* renamed from: d */
        public void mo1485d(File file) throws IOException {
            if (!file.delete() && file.exists()) {
                throw new IOException("failed to delete " + file);
            }
        }

        @Override // okhttp3.internal.p351e.FileSystem
        /* renamed from: e */
        public boolean mo1484e(File file) {
            return file.exists();
        }

        @Override // okhttp3.internal.p351e.FileSystem
        /* renamed from: f */
        public long mo1483f(File file) {
            return file.length();
        }

        @Override // okhttp3.internal.p351e.FileSystem
        /* renamed from: a */
        public void mo1488a(File file, File file2) throws IOException {
            mo1485d(file2);
            if (!file.renameTo(file2)) {
                throw new IOException("failed to rename " + file + " to " + file2);
            }
        }

        @Override // okhttp3.internal.p351e.FileSystem
        /* renamed from: g */
        public void mo1482g(File file) throws IOException {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    if (file2.isDirectory()) {
                        mo1482g(file2);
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
    AbstractC7607x mo1489a(File file) throws FileNotFoundException;

    /* renamed from: a */
    void mo1488a(File file, File file2) throws IOException;

    /* renamed from: b */
    Sink mo1487b(File file) throws FileNotFoundException;

    /* renamed from: c */
    Sink mo1486c(File file) throws FileNotFoundException;

    /* renamed from: d */
    void mo1485d(File file) throws IOException;

    /* renamed from: e */
    boolean mo1484e(File file);

    /* renamed from: f */
    long mo1483f(File file);

    /* renamed from: g */
    void mo1482g(File file) throws IOException;
}
