package org.eclipse.jetty.util.p576e;

import java.io.File;
import java.io.FilePermission;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.security.Permission;
import org.eclipse.jetty.util.C20977w;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.util.e.h */
/* loaded from: classes.dex */
public class C20928h extends AbstractC20925e {

    /* renamed from: a */
    private static final AbstractC20904e f65146a = C20902d.m3444a(C20928h.class);

    /* renamed from: d */
    protected URL f65147d;

    /* renamed from: e */
    protected String f65148e;

    /* renamed from: f */
    protected URLConnection f65149f;

    /* renamed from: g */
    protected InputStream f65150g;

    /* renamed from: h */
    transient boolean f65151h;

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: c */
    public boolean mo3325c(AbstractC20925e eVar) throws MalformedURLException {
        return false;
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: i */
    public String[] mo3319i() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public C20928h(URL url, URLConnection uRLConnection) {
        this.f65150g = null;
        this.f65151h = AbstractC20925e.f65143b;
        this.f65147d = url;
        this.f65148e = this.f65147d.toString();
        this.f65149f = uRLConnection;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public C20928h(URL url, URLConnection uRLConnection, boolean z) {
        this(url, uRLConnection);
        this.f65151h = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public synchronized boolean mo3317m() {
        if (this.f65149f == null) {
            try {
                this.f65149f = this.f65147d.openConnection();
                this.f65149f.setUseCaches(this.f65151h);
            } catch (IOException e) {
                f65146a.mo3390d(e);
            }
        }
        return this.f65149f != null;
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    public synchronized void aq_() {
        if (this.f65150g != null) {
            try {
                this.f65150g.close();
            } catch (IOException e) {
                f65146a.mo3390d(e);
            }
            this.f65150g = null;
        }
        if (this.f65149f != null) {
            this.f65149f = null;
        }
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: a */
    public boolean mo3330a() {
        try {
            synchronized (this) {
                if (mo3317m() && this.f65150g == null) {
                    this.f65150g = this.f65149f.getInputStream();
                }
            }
        } catch (IOException e) {
            f65146a.mo3390d(e);
        }
        return this.f65150g != null;
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: c */
    public boolean mo3326c() {
        return mo3330a() && this.f65147d.toString().endsWith("/");
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: b */
    public long mo3327b() {
        if (mo3317m()) {
            return this.f65149f.getLastModified();
        }
        return -1L;
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: d */
    public long mo3324d() {
        if (mo3317m()) {
            return this.f65149f.getContentLength();
        }
        return -1L;
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: p */
    public URL mo3316p() {
        return this.f65147d;
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: e */
    public File mo3323e() throws IOException {
        if (mo3317m()) {
            Permission permission = this.f65149f.getPermission();
            if (permission instanceof FilePermission) {
                return new File(permission.getName());
            }
        }
        try {
            return new File(this.f65147d.getFile());
        } catch (Exception e) {
            f65146a.mo3390d(e);
            return null;
        }
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: l */
    public String mo3318l() {
        return this.f65147d.toExternalForm();
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: f */
    public synchronized InputStream mo3322f() throws IOException {
        if (!mo3317m()) {
            throw new IOException("Invalid resource");
        } else if (this.f65150g != null) {
            InputStream inputStream = this.f65150g;
            this.f65150g = null;
            this.f65149f = null;
            return inputStream;
        } else {
            InputStream inputStream2 = this.f65149f.getInputStream();
            this.f65149f = null;
            return inputStream2;
        }
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: g */
    public OutputStream mo3321g() throws IOException, SecurityException {
        throw new IOException("Output not supported");
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: h */
    public boolean mo3320h() throws SecurityException {
        throw new SecurityException("Delete not supported");
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: a */
    public boolean mo3328a(AbstractC20925e eVar) throws SecurityException {
        throw new SecurityException("RenameTo not supported");
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: a */
    public AbstractC20925e mo3329a(String str) throws IOException, MalformedURLException {
        if (str == null) {
            return null;
        }
        return m3345c(C20977w.m2928a(this.f65147d.toExternalForm(), C20977w.m2922d(str)));
    }

    public String toString() {
        return this.f65148e;
    }

    public int hashCode() {
        return this.f65148e.hashCode();
    }

    public boolean equals(Object obj) {
        return (obj instanceof C20928h) && this.f65148e.equals(((C20928h) obj).f65148e);
    }

    /* renamed from: t */
    public boolean m3315t() {
        return this.f65151h;
    }
}
