package org.eclipse.jetty.util;

import java.io.FilterWriter;
import java.io.IOException;
import java.io.Writer;

/* renamed from: org.eclipse.jetty.util.p */
/* loaded from: classes.dex */
public class C20964p extends FilterWriter {

    /* renamed from: a */
    public static String f65333a = C20963o.f65326a;

    /* renamed from: b */
    public static String f65334b = C20963o.f65327b;

    /* renamed from: c */
    private static final String f65335c = "\r\n";

    /* renamed from: d */
    private static final String f65336d = "--";

    /* renamed from: e */
    private String f65337e = "jetty" + System.identityHashCode(this) + Long.toString(System.currentTimeMillis(), 36);

    /* renamed from: f */
    private boolean f65338f;

    public C20964p(Writer writer) throws IOException {
        super(writer);
        this.f65338f = false;
        this.f65338f = false;
    }

    @Override // java.io.FilterWriter, java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f65338f) {
            this.out.write("\r\n");
        }
        this.out.write(f65336d);
        this.out.write(this.f65337e);
        this.out.write(f65336d);
        this.out.write("\r\n");
        this.f65338f = false;
        super.close();
    }

    /* renamed from: a */
    public String m3026a() {
        return this.f65337e;
    }

    /* renamed from: a */
    public void m3025a(String str) throws IOException {
        if (this.f65338f) {
            this.out.write("\r\n");
        }
        this.out.write(f65336d);
        this.out.write(this.f65337e);
        this.out.write("\r\n");
        this.out.write("Content-Type: ");
        this.out.write(str);
        this.out.write("\r\n");
        this.out.write("\r\n");
        this.f65338f = true;
    }

    /* renamed from: b */
    public void m3023b() throws IOException {
        if (this.f65338f) {
            this.out.write("\r\n");
        }
        this.f65338f = false;
    }

    /* renamed from: a */
    public void m3024a(String str, String[] strArr) throws IOException {
        if (this.f65338f) {
            this.out.write("\r\n");
        }
        this.out.write(f65336d);
        this.out.write(this.f65337e);
        this.out.write("\r\n");
        this.out.write("Content-Type: ");
        this.out.write(str);
        this.out.write("\r\n");
        for (int i = 0; strArr != null && i < strArr.length; i++) {
            this.out.write(strArr[i]);
            this.out.write("\r\n");
        }
        this.out.write("\r\n");
        this.f65338f = true;
    }
}
