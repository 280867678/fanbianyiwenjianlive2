package com.google.firebase.crashlytics.internal.proto;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;

/* loaded from: classes2.dex */
public class ClsFileOutputStream extends FileOutputStream {

    /* renamed from: a */
    public static final FilenameFilter f27332a = new FilenameFilter() { // from class: com.google.firebase.crashlytics.internal.proto.ClsFileOutputStream.1
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.endsWith(".cls_temp");
        }
    };

    /* renamed from: b */
    public final String f27333b;

    /* renamed from: c */
    public File f27334c;

    /* renamed from: d */
    public File f27335d;

    /* renamed from: e */
    public boolean f27336e = false;

    public ClsFileOutputStream(File file, String str) throws FileNotFoundException {
        super(new File(file, str + ".cls_temp"));
        this.f27333b = file + File.separator + str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f27333b);
        sb.append(".cls_temp");
        this.f27334c = new File(sb.toString());
    }

    /* renamed from: a */
    public void m15815a() throws IOException {
        if (!this.f27336e) {
            this.f27336e = true;
            super.flush();
            super.close();
        }
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (!this.f27336e) {
            this.f27336e = true;
            super.flush();
            super.close();
            File file = new File(this.f27333b + ".cls");
            if (this.f27334c.renameTo(file)) {
                this.f27334c = null;
                this.f27335d = file;
                return;
            }
            String str = "";
            if (file.exists()) {
                str = " (target already exists)";
            } else if (!this.f27334c.exists()) {
                str = " (source does not exist)";
            }
            throw new IOException("Could not rename temp file: " + this.f27334c + " -> " + file + str);
        }
    }
}
