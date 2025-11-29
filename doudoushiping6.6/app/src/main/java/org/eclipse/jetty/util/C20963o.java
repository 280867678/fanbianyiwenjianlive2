package org.eclipse.jetty.util;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: org.eclipse.jetty.util.o */
/* loaded from: classes.dex */
public class C20963o extends FilterOutputStream {

    /* renamed from: e */
    private String f65330e = "jetty" + System.identityHashCode(this) + Long.toString(System.currentTimeMillis(), 36);

    /* renamed from: f */
    private byte[] f65331f = this.f65330e.getBytes(C20975u.f65395d);

    /* renamed from: g */
    private boolean f65332g;

    /* renamed from: c */
    private static final byte[] f65328c = {13, 10};

    /* renamed from: d */
    private static final byte[] f65329d = {45, 45};

    /* renamed from: a */
    public static String f65326a = "multipart/mixed";

    /* renamed from: b */
    public static String f65327b = "multipart/x-mixed-replace";

    public C20963o(OutputStream outputStream) throws IOException {
        super(outputStream);
        this.f65332g = false;
        this.f65332g = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f65332g) {
            this.out.write(f65328c);
        }
        this.out.write(f65329d);
        this.out.write(this.f65331f);
        this.out.write(f65329d);
        this.out.write(f65328c);
        this.f65332g = false;
        super.close();
    }

    /* renamed from: a */
    public String m3030a() {
        return this.f65330e;
    }

    /* renamed from: b */
    public OutputStream m3027b() {
        return this.out;
    }

    /* renamed from: a */
    public void m3029a(String str) throws IOException {
        if (this.f65332g) {
            this.out.write(f65328c);
        }
        this.f65332g = true;
        this.out.write(f65329d);
        this.out.write(this.f65331f);
        this.out.write(f65328c);
        if (str != null) {
            OutputStream outputStream = this.out;
            outputStream.write(("Content-Type: " + str).getBytes(C20975u.f65395d));
        }
        this.out.write(f65328c);
        this.out.write(f65328c);
    }

    /* renamed from: a */
    public void m3028a(String str, String[] strArr) throws IOException {
        if (this.f65332g) {
            this.out.write(f65328c);
        }
        this.f65332g = true;
        this.out.write(f65329d);
        this.out.write(this.f65331f);
        this.out.write(f65328c);
        if (str != null) {
            OutputStream outputStream = this.out;
            outputStream.write(("Content-Type: " + str).getBytes(C20975u.f65395d));
        }
        this.out.write(f65328c);
        for (int i = 0; strArr != null && i < strArr.length; i++) {
            this.out.write(strArr[i].getBytes(C20975u.f65395d));
            this.out.write(f65328c);
        }
        this.out.write(f65328c);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.out.write(bArr, i, i2);
    }
}
