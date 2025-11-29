package tencent.p549qt;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.logging.Logger;
import tencent.p704vt.AbstractC5977y;
import tencent.p704vt.Okio;

/* renamed from: tencent.qt.a */
/* loaded from: classes.dex */
public interface FileSystem {

    /* renamed from: a */
    public static final FileSystem f18432a = new C4717a();

    /* compiled from: FileSystem.java */
    /* renamed from: tencent.qt.a$a */
    /* loaded from: classes.dex */
    public class C4717a implements FileSystem {
        /* renamed from: a */
        public void m4471a(File file) {
            if (!file.delete() && file.exists()) {
                throw new IOException("failed to delete " + file);
            }
        }

        /* renamed from: b */
        public void m4470b(File file) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    if (file2.isDirectory()) {
                        m4470b(file2);
                    }
                    if (!file2.delete()) {
                        throw new IOException("failed to delete " + file2);
                    }
                }
                return;
            }
            throw new IOException("not a readable directory: " + file);
        }

        /* renamed from: c */
        public void m4469c(File file, File file2) {
            m4471a(file2);
            if (!file.renameTo(file2)) {
                throw new IOException("failed to rename " + file + " to " + file2);
            }
        }

        /* renamed from: d */
        public AbstractC5977y m4468d(File file) {
            Logger logger = Okio.f22808a;
            if (file != null) {
                return Okio.m2096f(new FileInputStream(file));
            }
            throw new IllegalArgumentException("file == null");
        }
    }
}
