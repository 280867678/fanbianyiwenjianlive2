package org.nanohttpd.protocols.http.p593c;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.nanohttpd.protocols.http.NanoHTTPD;

/* renamed from: org.nanohttpd.protocols.http.c.a */
/* loaded from: classes.dex */
public class C21425a implements AbstractC21428d {

    /* renamed from: a */
    private final File f66219a;

    /* renamed from: b */
    private final OutputStream f66220b;

    public C21425a(File file) throws IOException {
        this.f66219a = File.createTempFile("NanoHTTPD-", "", file);
        this.f66220b = new FileOutputStream(this.f66219a);
    }

    @Override // org.nanohttpd.protocols.http.p593c.AbstractC21428d
    /* renamed from: a */
    public void mo1573a() throws Exception {
        NanoHTTPD.m1646a(this.f66220b);
        if (!this.f66219a.delete()) {
            throw new Exception("could not delete temporary file: " + this.f66219a.getAbsolutePath());
        }
    }

    @Override // org.nanohttpd.protocols.http.p593c.AbstractC21428d
    /* renamed from: b */
    public String mo1572b() {
        return this.f66219a.getAbsolutePath();
    }

    @Override // org.nanohttpd.protocols.http.p593c.AbstractC21428d
    /* renamed from: c */
    public OutputStream mo1571c() throws Exception {
        return this.f66220b;
    }
}
