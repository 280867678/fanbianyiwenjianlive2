package org.eclipse.jetty.util.p576e;

import java.io.File;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URL;
import org.eclipse.jetty.util.C20950k;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.util.e.d */
/* loaded from: classes.dex */
public class C20923d extends C20928h {

    /* renamed from: i */
    private static final AbstractC20904e f65139i = C20902d.m3444a(C20923d.class);

    /* renamed from: a */
    protected JarURLConnection f65140a;

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: e */
    public File mo3323e() throws IOException {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20923d(URL url) {
        super(url, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20923d(URL url, boolean z) {
        super(url, null, z);
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    public synchronized void aq_() {
        this.f65140a = null;
        super.aq_();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p576e.C20928h
    /* renamed from: m */
    public synchronized boolean mo3317m() {
        super.mo3317m();
        try {
            if (this.f65140a != this.f65149f) {
                mo3359n();
            }
        } catch (IOException e) {
            f65139i.mo3390d(e);
            this.f65140a = null;
        }
        return this.f65140a != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: n */
    public void mo3359n() throws IOException {
        this.f65140a = (JarURLConnection) this.f65149f;
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: a */
    public boolean mo3330a() {
        if (this.f65148e.endsWith("!/")) {
            return mo3317m();
        }
        return super.mo3330a();
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: f */
    public InputStream mo3322f() throws IOException {
        mo3317m();
        if (!this.f65148e.endsWith("!/")) {
            return new FilterInputStream(super.mo3322f()) { // from class: org.eclipse.jetty.util.e.d.1
                @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    this.in = C20950k.m3086b();
                }
            };
        }
        return new URL(this.f65148e.substring(4, this.f65148e.length() - 2)).openStream();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00da, code lost:
        if (r8.equals("") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e3, code lost:
        if (r8.startsWith(r0) == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e5, code lost:
        r9 = r6;
        r6 = false;
     */
    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo3335a(java.io.File r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 469
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.p576e.C20923d.mo3335a(java.io.File):void");
    }

    /* renamed from: d */
    public static AbstractC20925e m3360d(AbstractC20925e eVar) throws IOException {
        if (eVar instanceof C20923d) {
            return eVar;
        }
        return AbstractC20925e.m3345c("jar:" + eVar + "!/");
    }
}
