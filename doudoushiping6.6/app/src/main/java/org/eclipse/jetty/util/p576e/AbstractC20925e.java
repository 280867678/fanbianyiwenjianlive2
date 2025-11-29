package org.eclipse.jetty.util.p576e;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.text.DateFormat;
import java.util.Arrays;
import java.util.Date;
import kotlin.text.C19749ac;
import org.eclipse.jetty.util.C20919e;
import org.eclipse.jetty.util.C20950k;
import org.eclipse.jetty.util.C20958m;
import org.eclipse.jetty.util.C20975u;
import org.eclipse.jetty.util.C20977w;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.util.e.e */
/* loaded from: classes.dex */
public abstract class AbstractC20925e implements AbstractC20927g {

    /* renamed from: a */
    private static final AbstractC20904e f65142a = C20902d.m3444a(AbstractC20925e.class);

    /* renamed from: b */
    public static boolean f65143b = true;

    /* renamed from: c */
    volatile Object f65144c;

    /* renamed from: a */
    public abstract AbstractC20925e mo3329a(String str) throws IOException, MalformedURLException;

    /* renamed from: a */
    public abstract boolean mo3330a();

    /* renamed from: a */
    public abstract boolean mo3328a(AbstractC20925e eVar) throws SecurityException;

    public abstract void aq_();

    /* renamed from: b */
    public abstract long mo3327b();

    /* renamed from: c */
    public abstract boolean mo3326c();

    /* renamed from: c */
    public abstract boolean mo3325c(AbstractC20925e eVar) throws MalformedURLException;

    /* renamed from: d */
    public abstract long mo3324d();

    /* renamed from: e */
    public abstract File mo3323e() throws IOException;

    /* renamed from: f */
    public abstract InputStream mo3322f() throws IOException;

    /* renamed from: g */
    public abstract OutputStream mo3321g() throws IOException, SecurityException;

    /* renamed from: h */
    public abstract boolean mo3320h() throws SecurityException;

    /* renamed from: i */
    public abstract String[] mo3319i();

    /* renamed from: k */
    public URL mo3340k() {
        return null;
    }

    /* renamed from: l */
    public abstract String mo3318l();

    /* renamed from: p */
    public abstract URL mo3316p();

    /* renamed from: b */
    public static void m3347b(boolean z) {
        f65143b = z;
    }

    /* renamed from: o */
    public static boolean m3339o() {
        return f65143b;
    }

    /* renamed from: a */
    public static AbstractC20925e m3354a(URI uri) throws IOException {
        return m3353a(uri.toURL());
    }

    /* renamed from: a */
    public static AbstractC20925e m3353a(URL url) throws IOException {
        return m3352a(url, f65143b);
    }

    /* renamed from: a */
    static AbstractC20925e m3352a(URL url, boolean z) {
        if (url == null) {
            return null;
        }
        String externalForm = url.toExternalForm();
        if (externalForm.startsWith("file:")) {
            try {
                return new C20921b(url);
            } catch (Exception e) {
                f65142a.mo3395c(C20902d.f65082a, e);
                return new C20920a(url, e.toString());
            }
        } else if (externalForm.startsWith("jar:file:")) {
            return new C20922c(url, z);
        } else {
            if (externalForm.startsWith("jar:")) {
                return new C20923d(url, z);
            }
            return new C20928h(url, null, z);
        }
    }

    /* renamed from: c */
    public static AbstractC20925e m3345c(String str) throws MalformedURLException, IOException {
        return m3356a(str, f65143b);
    }

    /* renamed from: a */
    public static AbstractC20925e m3356a(String str, boolean z) throws MalformedURLException, IOException {
        try {
            return m3353a(new URL(str));
        } catch (MalformedURLException e) {
            if (str.startsWith("ftp:") || str.startsWith("file:") || str.startsWith("jar:")) {
                AbstractC20904e eVar = f65142a;
                eVar.mo3414a("Bad Resource: " + str, new Object[0]);
                throw e;
            }
            try {
                if (str.startsWith("./")) {
                    str = str.substring(2);
                }
                File canonicalFile = new File(str).getCanonicalFile();
                URL c = m3346c(canonicalFile);
                URLConnection openConnection = c.openConnection();
                openConnection.setUseCaches(z);
                return new C20921b(c, openConnection, canonicalFile);
            } catch (Exception e2) {
                f65142a.mo3395c(C20902d.f65082a, e2);
                throw e;
            }
        }
    }

    /* renamed from: b */
    public static AbstractC20925e m3350b(File file) throws MalformedURLException, IOException {
        File canonicalFile = file.getCanonicalFile();
        URL c = m3346c(canonicalFile);
        return new C20921b(c, c.openConnection(), canonicalFile);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.eclipse.jetty.util.p576e.AbstractC20925e m3344d(java.lang.String r6) throws java.io.IOException {
        /*
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.ClassLoader r0 = r0.getContextClassLoader()
            r1 = 1
            java.lang.String r2 = "/"
            r3 = 0
            if (r0 == 0) goto L25
            java.net.URL r4 = r0.getResource(r6)     // Catch: java.lang.IllegalArgumentException -> L25
            if (r4 != 0) goto L23
            boolean r5 = r6.startsWith(r2)     // Catch: java.lang.IllegalArgumentException -> L25
            if (r5 == 0) goto L23
            java.lang.String r4 = r6.substring(r1)     // Catch: java.lang.IllegalArgumentException -> L25
            java.net.URL r0 = r0.getResource(r4)     // Catch: java.lang.IllegalArgumentException -> L25
            goto L26
        L23:
            r0 = r4
            goto L26
        L25:
            r0 = r3
        L26:
            if (r0 != 0) goto L44
            java.lang.Class<org.eclipse.jetty.util.e.e> r4 = org.eclipse.jetty.util.p576e.AbstractC20925e.class
            java.lang.ClassLoader r4 = r4.getClassLoader()
            if (r4 == 0) goto L44
            java.net.URL r0 = r4.getResource(r6)
            if (r0 != 0) goto L44
            boolean r5 = r6.startsWith(r2)
            if (r5 == 0) goto L44
            java.lang.String r0 = r6.substring(r1)
            java.net.URL r0 = r4.getResource(r0)
        L44:
            if (r0 != 0) goto L5a
            java.net.URL r0 = java.lang.ClassLoader.getSystemResource(r6)
            if (r0 != 0) goto L5a
            boolean r2 = r6.startsWith(r2)
            if (r2 == 0) goto L5a
            java.lang.String r6 = r6.substring(r1)
            java.net.URL r0 = java.lang.ClassLoader.getSystemResource(r6)
        L5a:
            if (r0 != 0) goto L5d
            return r3
        L5d:
            org.eclipse.jetty.util.e.e r6 = m3353a(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.p576e.AbstractC20925e.m3344d(java.lang.String):org.eclipse.jetty.util.e.e");
    }

    /* renamed from: e */
    public static AbstractC20925e m3343e(String str) {
        return m3355a(str, true, false);
    }

    /* renamed from: a */
    public static AbstractC20925e m3355a(String str, boolean z, boolean z2) {
        URL resource = AbstractC20925e.class.getResource(str);
        if (resource == null) {
            resource = C20958m.m3063a(AbstractC20925e.class, str, z2);
        }
        if (resource == null) {
            return null;
        }
        return m3352a(resource, z);
    }

    /* renamed from: a */
    public static boolean m3351a(AbstractC20925e eVar, AbstractC20925e eVar2) throws MalformedURLException {
        return eVar.mo3325c(eVar2);
    }

    protected void finalize() {
        aq_();
    }

    /* renamed from: q */
    public URI m3338q() {
        try {
            return mo3316p().toURI();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20927g
    public AbstractC20925e getResource(String str) {
        try {
            return mo3329a(str);
        } catch (Exception e) {
            f65142a.mo3393c(e);
            return null;
        }
    }

    /* renamed from: b */
    public String mo3349b(String str) {
        return C20977w.m2929a(str);
    }

    /* renamed from: r */
    public Object m3337r() {
        return this.f65144c;
    }

    /* renamed from: a */
    public void m3357a(Object obj) {
        this.f65144c = obj;
    }

    /* renamed from: b */
    public String m3348b(String str, boolean z) throws IOException {
        String[] i;
        String d = C20977w.m2922d(str);
        if (d == null || !mo3326c() || (i = mo3319i()) == null) {
            return null;
        }
        Arrays.sort(i);
        String b = C20977w.m2924b(d);
        String str2 = "Directory: " + m3341g(b);
        StringBuilder sb = new StringBuilder(4096);
        sb.append("<HTML><HEAD>");
        sb.append("<LINK HREF=\"");
        sb.append("jetty-dir.css");
        sb.append("\" REL=\"stylesheet\" TYPE=\"text/css\"/><TITLE>");
        sb.append(str2);
        sb.append("</TITLE></HEAD><BODY>\n<H1>");
        sb.append(str2);
        sb.append("</H1>\n<TABLE BORDER=0>\n");
        if (z) {
            sb.append("<TR><TD><A HREF=\"");
            sb.append(C20977w.m2928a(d, "../"));
            sb.append("\">Parent Directory</A></TD><TD></TD><TD></TD></TR>\n");
        }
        String f = m3342f(d);
        DateFormat dateTimeInstance = DateFormat.getDateTimeInstance(2, 2);
        for (int i2 = 0; i2 < i.length; i2++) {
            AbstractC20925e a = mo3329a(i[i2]);
            sb.append("\n<TR><TD><A HREF=\"");
            String a2 = C20977w.m2928a(f, C20977w.m2929a(i[i2]));
            sb.append(a2);
            if (a.mo3326c() && !a2.endsWith("/")) {
                sb.append("/");
            }
            sb.append("\">");
            sb.append(m3341g(i[i2]));
            sb.append("&nbsp;");
            sb.append("</A></TD><TD ALIGN=right>");
            sb.append(a.mo3324d());
            sb.append(" bytes&nbsp;</TD><TD>");
            sb.append(dateTimeInstance.format(new Date(a.mo3327b())));
            sb.append("</TD></TR>");
        }
        sb.append("</TABLE>\n");
        sb.append("</BODY></HTML>\n");
        return sb.toString();
    }

    /* renamed from: f */
    private static String m3342f(String str) {
        StringBuffer stringBuffer;
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt == '\"' || charAt == '\'' || charAt == '<' || charAt == '>') {
                stringBuffer = new StringBuffer(str.length() << 1);
                break;
            }
        }
        stringBuffer = null;
        if (stringBuffer == null) {
            return str;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt2 = str.charAt(i2);
            if (charAt2 == '\"') {
                stringBuffer.append("%22");
            } else if (charAt2 == '\'') {
                stringBuffer.append("%27");
            } else if (charAt2 == '<') {
                stringBuffer.append("%3C");
            } else if (charAt2 != '>') {
                stringBuffer.append(charAt2);
            } else {
                stringBuffer.append("%3E");
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: g */
    private static String m3341g(String str) {
        return C20975u.m2971a(C20975u.m2971a(str, "<", "&lt;"), ">", "&gt;");
    }

    /* renamed from: a */
    public void m3358a(OutputStream outputStream, long j, long j2) throws IOException {
        InputStream f = mo3322f();
        try {
            f.skip(j);
            if (j2 < 0) {
                C20950k.m3083b(f, outputStream);
            } else {
                C20950k.m3093a(f, outputStream, j2);
            }
        } finally {
            f.close();
        }
    }

    /* renamed from: a */
    public void mo3335a(File file) throws IOException {
        if (!file.exists()) {
            m3358a(new FileOutputStream(file), 0L, -1L);
            return;
        }
        throw new IllegalArgumentException(file + " exists");
    }

    /* renamed from: s */
    public String m3336s() {
        try {
            StringBuilder sb = new StringBuilder(32);
            sb.append("W/\"");
            String l = mo3318l();
            int length = l.length();
            long j = 0;
            for (int i = 0; i < length; i++) {
                j = (j * 31) + l.charAt(i);
            }
            C20919e.m3373a(mo3327b() ^ j, sb);
            C20919e.m3373a(mo3324d() ^ j, sb);
            sb.append(C19749ac.f60351a);
            return sb.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: c */
    public static URL m3346c(File file) throws MalformedURLException {
        return file.toURI().toURL();
    }
}
