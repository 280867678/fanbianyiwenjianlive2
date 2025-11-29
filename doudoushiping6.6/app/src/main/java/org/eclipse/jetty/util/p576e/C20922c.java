package org.eclipse.jetty.util.p576e;

import com.fasterxml.jackson.core.C4781d;
import java.io.File;
import java.io.IOException;
import java.net.JarURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.eclipse.jetty.util.e.c */
/* loaded from: classes.dex */
public class C20922c extends C20923d {

    /* renamed from: i */
    private static final AbstractC20904e f65130i = C20902d.m3444a(C20922c.class);

    /* renamed from: j */
    private JarFile f65131j;

    /* renamed from: k */
    private File f65132k;

    /* renamed from: l */
    private String[] f65133l;

    /* renamed from: m */
    private JarEntry f65134m;

    /* renamed from: n */
    private boolean f65135n;

    /* renamed from: o */
    private String f65136o;

    /* renamed from: p */
    private String f65137p;

    /* renamed from: q */
    private boolean f65138q;

    @Override // org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: b */
    public String mo3349b(String str) {
        return str;
    }

    C20922c(URL url) {
        super(url);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20922c(URL url, boolean z) {
        super(url, z);
    }

    @Override // org.eclipse.jetty.util.p576e.C20923d, org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    public synchronized void aq_() {
        this.f65133l = null;
        this.f65134m = null;
        this.f65132k = null;
        if (!m3315t() && this.f65131j != null) {
            try {
                AbstractC20904e eVar = f65130i;
                eVar.mo3394c("Closing JarFile " + this.f65131j.getName(), new Object[0]);
                this.f65131j.close();
            } catch (IOException e) {
                f65130i.mo3390d(e);
            }
        }
        this.f65131j = null;
        super.aq_();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.jar.JarEntry, java.util.jar.JarFile, java.lang.String[], java.io.File] */
    @Override // org.eclipse.jetty.util.p576e.C20923d, org.eclipse.jetty.util.p576e.C20928h
    /* renamed from: m */
    protected boolean mo3317m() {
        try {
            super.mo3317m();
            return this.f65131j != null;
        } finally {
            if (this.f65140a == null) {
                this.f65134m = null;
                this.f65132k = null;
                this.f65131j = null;
                this.f65133l = null;
            }
        }
    }

    @Override // org.eclipse.jetty.util.p576e.C20923d
    /* renamed from: n */
    protected synchronized void mo3359n() throws IOException {
        super.mo3359n();
        this.f65134m = null;
        this.f65132k = null;
        this.f65131j = null;
        this.f65133l = null;
        int indexOf = this.f65148e.indexOf("!/") + 2;
        this.f65136o = this.f65148e.substring(0, indexOf);
        this.f65137p = this.f65148e.substring(indexOf);
        if (this.f65137p.length() == 0) {
            this.f65137p = null;
        }
        this.f65131j = this.f65140a.getJarFile();
        this.f65132k = new File(this.f65131j.getName());
    }

    @Override // org.eclipse.jetty.util.p576e.C20923d, org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: a */
    public boolean mo3330a() {
        boolean z = true;
        if (this.f65138q) {
            return true;
        }
        if (this.f65148e.endsWith("!/")) {
            try {
                return m3345c(this.f65148e.substring(4, this.f65148e.length() - 2)).mo3330a();
            } catch (Exception e) {
                f65130i.mo3390d(e);
                return false;
            }
        } else {
            boolean m = mo3317m();
            if (this.f65136o == null || this.f65137p != null) {
                JarFile jarFile = null;
                if (m) {
                    jarFile = this.f65131j;
                } else {
                    try {
                        JarURLConnection jarURLConnection = (JarURLConnection) new URL(this.f65136o).openConnection();
                        jarURLConnection.setUseCaches(m3315t());
                        jarFile = jarURLConnection.getJarFile();
                    } catch (Exception e2) {
                        f65130i.mo3390d(e2);
                    }
                }
                if (jarFile != null && this.f65134m == null && !this.f65135n) {
                    Enumeration<JarEntry> entries = jarFile.entries();
                    while (true) {
                        if (!entries.hasMoreElements()) {
                            break;
                        }
                        JarEntry nextElement = entries.nextElement();
                        String replace = nextElement.getName().replace('\\', C4781d.f14060a);
                        if (!replace.equals(this.f65137p)) {
                            if (!this.f65137p.endsWith("/")) {
                                if (replace.startsWith(this.f65137p) && replace.length() > this.f65137p.length() && replace.charAt(this.f65137p.length()) == '/') {
                                    this.f65135n = true;
                                    break;
                                }
                            } else if (replace.startsWith(this.f65137p)) {
                                this.f65135n = true;
                                break;
                            }
                        } else {
                            this.f65134m = nextElement;
                            this.f65135n = this.f65137p.endsWith("/");
                            break;
                        }
                    }
                    if (this.f65135n && !this.f65148e.endsWith("/")) {
                        this.f65148e += "/";
                        try {
                            this.f65147d = new URL(this.f65148e);
                        } catch (MalformedURLException e3) {
                            f65130i.mo3407a(e3);
                        }
                    }
                }
                if (!this.f65135n && this.f65134m == null) {
                    z = false;
                }
                this.f65138q = z;
                return this.f65138q;
            }
            this.f65135n = m;
            return true;
        }
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: c */
    public boolean mo3326c() {
        return this.f65148e.endsWith("/") || (mo3330a() && this.f65135n);
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: b */
    public long mo3327b() {
        JarEntry jarEntry;
        if (!mo3317m() || this.f65132k == null) {
            return -1L;
        }
        if (!mo3330a() || (jarEntry = this.f65134m) == null) {
            return this.f65132k.lastModified();
        }
        return jarEntry.getTime();
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: i */
    public synchronized String[] mo3319i() {
        List<String> list;
        if (mo3326c() && this.f65133l == null) {
            try {
                list = m3361u();
            } catch (Exception e) {
                AbstractC20904e eVar = f65130i;
                eVar.mo3414a("Retrying list:" + e, new Object[0]);
                f65130i.mo3393c(e);
                aq_();
                list = m3361u();
            }
            if (list != null) {
                this.f65133l = new String[list.size()];
                list.toArray(this.f65133l);
            }
        }
        return this.f65133l;
    }

    /* renamed from: u */
    private List<String> m3361u() {
        mo3317m();
        ArrayList arrayList = new ArrayList(32);
        JarFile jarFile = this.f65131j;
        if (jarFile == null) {
            try {
                JarURLConnection jarURLConnection = (JarURLConnection) new URL(this.f65136o).openConnection();
                jarURLConnection.setUseCaches(m3315t());
                jarFile = jarURLConnection.getJarFile();
            } catch (Exception e) {
                e.printStackTrace();
                f65130i.mo3390d(e);
            }
        }
        Enumeration<JarEntry> entries = jarFile.entries();
        String substring = this.f65148e.substring(this.f65148e.indexOf("!/") + 2);
        while (entries.hasMoreElements()) {
            String replace = entries.nextElement().getName().replace('\\', C4781d.f14060a);
            if (replace.startsWith(substring) && replace.length() != substring.length()) {
                String substring2 = replace.substring(substring.length());
                int indexOf = substring2.indexOf(47);
                if (indexOf >= 0) {
                    if (indexOf != 0 || substring2.length() != 1) {
                        if (indexOf == 0) {
                            substring2 = substring2.substring(indexOf + 1, substring2.length());
                        } else {
                            substring2 = substring2.substring(0, indexOf + 1);
                        }
                        if (arrayList.contains(substring2)) {
                        }
                    }
                }
                arrayList.add(substring2);
            }
        }
        return arrayList;
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: d */
    public long mo3324d() {
        JarEntry jarEntry;
        if (!mo3326c() && (jarEntry = this.f65134m) != null) {
            return jarEntry.getSize();
        }
        return -1L;
    }

    /* renamed from: b */
    public static AbstractC20925e m3362b(AbstractC20925e eVar) {
        return !(eVar instanceof C20922c) ? eVar : new C20922c(((C20922c) eVar).mo3316p(), false);
    }

    @Override // org.eclipse.jetty.util.p576e.C20928h, org.eclipse.jetty.util.p576e.AbstractC20925e
    /* renamed from: c */
    public boolean mo3325c(AbstractC20925e eVar) throws MalformedURLException {
        String str = this.f65148e;
        int indexOf = str.indexOf("!/");
        if (indexOf > 0) {
            str = str.substring(0, indexOf);
        }
        if (str.startsWith("jar:")) {
            str = str.substring(4);
        }
        return new URL(str).sameFile(eVar.mo3316p());
    }
}
