package org.eclipse.jetty.util.p576e;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.eclipse.jetty.util.e.a */
/* loaded from: classes.dex */
public class C20920a extends C20928h {

    /* renamed from: a */
    private String f65124a;

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: a */
    public boolean mo3330a() {
        return false;
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: b */
    public long mo3327b() {
        return -1L;
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: c */
    public boolean mo3326c() {
        return false;
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: d */
    public long mo3324d() {
        return -1L;
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: e */
    public File mo3323e() {
        return null;
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: i */
    public String[] mo3319i() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20920a(URL url, String str) {
        super(url, null);
        this.f65124a = null;
        this.f65124a = str;
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: f */
    public InputStream mo3322f() throws IOException {
        throw new FileNotFoundException(this.f65124a);
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: g */
    public OutputStream mo3321g() throws IOException, SecurityException {
        throw new FileNotFoundException(this.f65124a);
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: h */
    public boolean mo3320h() throws SecurityException {
        throw new SecurityException(this.f65124a);
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: a */
    public boolean mo3328a(AbstractC20925e eVar) throws SecurityException {
        throw new SecurityException(this.f65124a);
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: a */
    public void mo3335a(File file) throws IOException {
        throw new SecurityException(this.f65124a);
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h
    public String toString() {
        return super.toString() + "; BadResource=" + this.f65124a;
    }
}
