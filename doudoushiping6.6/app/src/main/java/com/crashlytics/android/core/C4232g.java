package com.crashlytics.android.core;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;

/* renamed from: com.crashlytics.android.core.g */
/* loaded from: classes2.dex */
class C4232g extends FileOutputStream {

    /* renamed from: a */
    public static final String f12371a = ".cls";

    /* renamed from: b */
    public static final String f12372b = ".cls_temp";

    /* renamed from: c */
    public static final FilenameFilter f12373c = new FilenameFilter() { // from class: com.crashlytics.android.core.g.1
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.endsWith(C4232g.f12372b);
        }
    };

    /* renamed from: d */
    private final String f12374d;

    /* renamed from: e */
    private File f12375e;

    /* renamed from: f */
    private File f12376f;

    /* renamed from: g */
    private boolean f12377g;

    public C4232g(String str, String str2) throws FileNotFoundException {
        this(new File(str), str2);
    }

    public C4232g(File file, String str) throws FileNotFoundException {
        super(new File(file, str + f12372b));
        this.f12377g = false;
        this.f12374d = file + File.separator + str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f12374d);
        sb.append(f12372b);
        this.f12375e = new File(sb.toString());
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (!this.f12377g) {
            this.f12377g = true;
            super.flush();
            super.close();
            File file = new File(this.f12374d + f12371a);
            if (this.f12375e.renameTo(file)) {
                this.f12375e = null;
                this.f12376f = file;
                return;
            }
            String str = "";
            if (file.exists()) {
                str = " (target already exists)";
            } else if (!this.f12375e.exists()) {
                str = " (source does not exist)";
            }
            throw new IOException("Could not rename temp file: " + this.f12375e + " -> " + file + str);
        }
    }

    /* renamed from: a */
    public void m56459a() throws IOException {
        if (!this.f12377g) {
            this.f12377g = true;
            super.flush();
            super.close();
        }
    }

    /* renamed from: b */
    public File m56458b() {
        return this.f12376f;
    }

    /* renamed from: c */
    public File m56457c() {
        return this.f12375e;
    }
}
