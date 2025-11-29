package com.crashlytics.android.core;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;

/* compiled from: ClsFileOutputStream.java */
/* loaded from: classes.dex */
class f extends FileOutputStream {
    public static final FilenameFilter d = new a();
    private final String a;
    private File b;
    private boolean c = false;

    /* compiled from: ClsFileOutputStream.java */
    /* loaded from: classes.dex */
    static class a implements FilenameFilter {
        a() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.endsWith(".cls_temp");
        }
    }

    public f(File file, String str) throws FileNotFoundException {
        super(new File(file, str + ".cls_temp"));
        this.a = file + File.separator + str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append(".cls_temp");
        this.b = new File(sb.toString());
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (!this.c) {
            this.c = true;
            super.flush();
            super.close();
            File file = new File(this.a + ".cls");
            if (this.b.renameTo(file)) {
                this.b = null;
                return;
            }
            String str = "";
            if (file.exists()) {
                str = " (target already exists)";
            } else if (!this.b.exists()) {
                str = " (source does not exist)";
            }
            throw new IOException("Could not rename temp file: " + this.b + " -> " + file + str);
        }
    }

    public void n() throws IOException {
        if (!this.c) {
            this.c = true;
            super.flush();
            super.close();
        }
    }
}
