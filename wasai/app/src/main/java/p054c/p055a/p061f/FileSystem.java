package p054c.p055a.p061f;

import java.io.File;
import java.io.IOException;

/* renamed from: c.a.f.a */
/* loaded from: classes.dex */
public interface FileSystem {

    /* renamed from: a */
    public static final FileSystem f4758a = new FileSystem() { // from class: c.a.f.a.1
        @Override // p054c.p055a.p061f.FileSystem
        /* renamed from: a */
        public void mo21251a(File file) throws IOException {
            if (!file.delete() && file.exists()) {
                throw new IOException("failed to delete " + file);
            }
        }

        @Override // p054c.p055a.p061f.FileSystem
        /* renamed from: b */
        public boolean mo21249b(File file) {
            return file.exists();
        }

        @Override // p054c.p055a.p061f.FileSystem
        /* renamed from: c */
        public long mo21248c(File file) {
            return file.length();
        }

        @Override // p054c.p055a.p061f.FileSystem
        /* renamed from: a */
        public void mo21250a(File file, File file2) throws IOException {
            mo21251a(file2);
            if (!file.renameTo(file2)) {
                throw new IOException("failed to rename " + file + " to " + file2);
            }
        }
    };

    /* renamed from: a */
    void mo21251a(File file) throws IOException;

    /* renamed from: a */
    void mo21250a(File file, File file2) throws IOException;

    /* renamed from: b */
    boolean mo21249b(File file);

    /* renamed from: c */
    long mo21248c(File file);
}
