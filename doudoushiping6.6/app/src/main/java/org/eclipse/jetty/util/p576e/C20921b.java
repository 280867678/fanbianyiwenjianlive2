package org.eclipse.jetty.util.p576e;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.security.Permission;
import org.eclipse.jetty.util.C20950k;
import org.eclipse.jetty.util.C20977w;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.util.e.b */
/* loaded from: classes.dex */
public class C20921b extends C20928h {

    /* renamed from: a */
    private static final AbstractC20904e f65125a = C20902d.m3444a(C20921b.class);

    /* renamed from: i */
    private static boolean f65126i = true;

    /* renamed from: j */
    private File f65127j;

    /* renamed from: k */
    private transient URL f65128k = null;

    /* renamed from: l */
    private transient boolean f65129l = false;

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: b */
    public String mo3349b(String str) {
        return str;
    }

    /* renamed from: a */
    public static void m3364a(boolean z) {
        f65126i = z;
    }

    /* renamed from: j */
    public static boolean m3363j() {
        return f65126i;
    }

    public C20921b(URL url) throws IOException, URISyntaxException {
        super(url, null);
        try {
            this.f65127j = new File(new URI(url.toString()));
        } catch (URISyntaxException e) {
            throw e;
        } catch (Exception e2) {
            f65125a.mo3390d(e2);
            try {
                URI uri = new URI("file:" + C20977w.m2929a(url.toString().substring(5)));
                if (uri.getAuthority() == null) {
                    this.f65127j = new File(uri);
                } else {
                    this.f65127j = new File("//" + uri.getAuthority() + C20977w.m2924b(url.getFile()));
                }
            } catch (Exception e3) {
                f65125a.mo3390d(e3);
                mo3317m();
                Permission permission = this.f65149f.getPermission();
                this.f65127j = new File(permission == null ? url.getFile() : permission.getName());
            }
        }
        if (this.f65127j.isDirectory()) {
            if (!this.f65148e.endsWith("/")) {
                this.f65148e += "/";
            }
        } else if (this.f65148e.endsWith("/")) {
            this.f65148e = this.f65148e.substring(0, this.f65148e.length() - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20921b(URL url, URLConnection uRLConnection, File file) {
        super(url, uRLConnection);
        this.f65127j = file;
        if (this.f65127j.isDirectory() && !this.f65148e.endsWith("/")) {
            this.f65148e += "/";
        }
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: a */
    public AbstractC20925e mo3329a(String str) throws IOException, MalformedURLException {
        String str2;
        C20928h hVar;
        String d = C20977w.m2922d(str);
        if ("/".equals(d)) {
            return this;
        }
        if (!mo3326c()) {
            hVar = (C20921b) super.mo3329a(d);
            str2 = hVar.f65148e;
        } else if (d != null) {
            str2 = C20977w.m2928a(this.f65148e, C20977w.m2929a(d.startsWith("/") ? d.substring(1) : d));
            hVar = (C20928h) AbstractC20925e.m3345c(str2);
        } else {
            throw new MalformedURLException();
        }
        String a = C20977w.m2929a(d);
        int length = hVar.toString().length() - a.length();
        int lastIndexOf = hVar.f65148e.lastIndexOf(a, length);
        if (length != lastIndexOf && ((length - 1 != lastIndexOf || d.endsWith("/") || !hVar.mo3326c()) && !(hVar instanceof C20920a))) {
            C20921b bVar = (C20921b) hVar;
            bVar.f65128k = new URL(str2);
            bVar.f65129l = true;
        }
        return hVar;
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: k */
    public URL mo3340k() {
        if (f65126i && !this.f65129l) {
            try {
                String absolutePath = this.f65127j.getAbsolutePath();
                String canonicalPath = this.f65127j.getCanonicalPath();
                if (absolutePath.length() != canonicalPath.length() || !absolutePath.equals(canonicalPath)) {
                    this.f65128k = AbstractC20925e.m3346c(new File(canonicalPath));
                }
                this.f65129l = true;
                if (this.f65128k != null && f65125a.mo3403b()) {
                    AbstractC20904e eVar = f65125a;
                    eVar.mo3394c("ALIAS abs=" + absolutePath, new Object[0]);
                    AbstractC20904e eVar2 = f65125a;
                    eVar2.mo3394c("ALIAS can=" + canonicalPath, new Object[0]);
                }
            } catch (Exception e) {
                f65125a.mo3415a(C20902d.f65082a, e);
                return mo3316p();
            }
        }
        return this.f65128k;
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: a */
    public boolean mo3330a() {
        return this.f65127j.exists();
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: b */
    public long mo3327b() {
        return this.f65127j.lastModified();
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: c */
    public boolean mo3326c() {
        return this.f65127j.isDirectory();
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: d */
    public long mo3324d() {
        return this.f65127j.length();
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: l */
    public String mo3318l() {
        return this.f65127j.getAbsolutePath();
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: e */
    public File mo3323e() {
        return this.f65127j;
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: f */
    public InputStream mo3322f() throws IOException {
        return new FileInputStream(this.f65127j);
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: g */
    public OutputStream mo3321g() throws IOException, SecurityException {
        return new FileOutputStream(this.f65127j);
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: h */
    public boolean mo3320h() throws SecurityException {
        return this.f65127j.delete();
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: a */
    public boolean mo3328a(AbstractC20925e eVar) throws SecurityException {
        if (eVar instanceof C20921b) {
            return this.f65127j.renameTo(((C20921b) eVar).f65127j);
        }
        return false;
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: i */
    public String[] mo3319i() {
        String[] list = this.f65127j.list();
        if (list == null) {
            return null;
        }
        int length = list.length;
        while (true) {
            int i = length - 1;
            if (length <= 0) {
                return list;
            }
            if (new File(this.f65127j, list[i]).isDirectory() && !list[i].endsWith("/")) {
                list[i] = list[i] + "/";
            }
            length = i;
        }
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C20921b)) {
            return false;
        }
        File file = ((C20921b) obj).f65127j;
        File file2 = this.f65127j;
        if (file != file2) {
            return file2 != null && file2.equals(file);
        }
        return true;
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h
    public int hashCode() {
        File file = this.f65127j;
        return file == null ? super.hashCode() : file.hashCode();
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: a */
    public void mo3335a(File file) throws IOException {
        if (mo3326c()) {
            C20950k.m3085b(mo3323e(), file);
        } else if (!file.exists()) {
            C20950k.m3096a(mo3323e(), file);
        } else {
            throw new IllegalArgumentException(file + " exists");
        }
    }
}
