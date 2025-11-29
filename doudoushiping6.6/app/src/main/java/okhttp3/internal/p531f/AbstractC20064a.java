package okhttp3.internal.p531f;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import okio.AbstractC20203v;
import okio.AbstractC20204w;
import okio.C20188o;

/* renamed from: okhttp3.internal.f.a */
/* loaded from: classes3.dex */
public interface AbstractC20064a {

    /* renamed from: a */
    public static final AbstractC20064a f61836a = new AbstractC20064a() { // from class: okhttp3.internal.f.a.1
        @Override // okhttp3.internal.p531f.AbstractC20064a
        /* renamed from: a */
        public AbstractC20204w mo8177a(File file) throws FileNotFoundException {
            return C20188o.m7410a(file);
        }

        @Override // okhttp3.internal.p531f.AbstractC20064a
        /* renamed from: b */
        public AbstractC20203v mo8175b(File file) throws FileNotFoundException {
            try {
                return C20188o.m7400b(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return C20188o.m7400b(file);
            }
        }

        @Override // okhttp3.internal.p531f.AbstractC20064a
        /* renamed from: c */
        public AbstractC20203v mo8174c(File file) throws FileNotFoundException {
            try {
                return C20188o.m7397c(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return C20188o.m7397c(file);
            }
        }

        @Override // okhttp3.internal.p531f.AbstractC20064a
        /* renamed from: d */
        public void mo8173d(File file) throws IOException {
            if (!file.delete() && file.exists()) {
                throw new IOException("failed to delete " + file);
            }
        }

        @Override // okhttp3.internal.p531f.AbstractC20064a
        /* renamed from: e */
        public boolean mo8172e(File file) {
            return file.exists();
        }

        @Override // okhttp3.internal.p531f.AbstractC20064a
        /* renamed from: f */
        public long mo8171f(File file) {
            return file.length();
        }

        @Override // okhttp3.internal.p531f.AbstractC20064a
        /* renamed from: a */
        public void mo8176a(File file, File file2) throws IOException {
            mo8173d(file2);
            if (!file.renameTo(file2)) {
                throw new IOException("failed to rename " + file + " to " + file2);
            }
        }

        @Override // okhttp3.internal.p531f.AbstractC20064a
        /* renamed from: g */
        public void mo8170g(File file) throws IOException {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    if (file2.isDirectory()) {
                        mo8170g(file2);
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
    AbstractC20204w mo8177a(File file) throws FileNotFoundException;

    /* renamed from: a */
    void mo8176a(File file, File file2) throws IOException;

    /* renamed from: b */
    AbstractC20203v mo8175b(File file) throws FileNotFoundException;

    /* renamed from: c */
    AbstractC20203v mo8174c(File file) throws FileNotFoundException;

    /* renamed from: d */
    void mo8173d(File file) throws IOException;

    /* renamed from: e */
    boolean mo8172e(File file);

    /* renamed from: f */
    long mo8171f(File file);

    /* renamed from: g */
    void mo8170g(File file) throws IOException;
}
