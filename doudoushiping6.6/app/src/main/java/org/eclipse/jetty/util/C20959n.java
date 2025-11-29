package org.eclipse.jetty.util;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import javax.servlet.MultipartConfigElement;
import javax.servlet.ServletException;
import javax.servlet.http.Part;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.util.n */
/* loaded from: classes.dex */
public class C20959n {

    /* renamed from: b */
    protected InputStream f65304b;

    /* renamed from: c */
    protected MultipartConfigElement f65305c;

    /* renamed from: d */
    protected String f65306d;

    /* renamed from: e */
    protected MultiMap<String> f65307e;

    /* renamed from: f */
    protected File f65308f;

    /* renamed from: g */
    protected File f65309g;

    /* renamed from: h */
    protected boolean f65310h;

    /* renamed from: i */
    private static final AbstractC20904e f65303i = C20902d.m3444a(C20959n.class);

    /* renamed from: a */
    public static final MultipartConfigElement f65302a = new MultipartConfigElement(System.getProperty("java.io.tmpdir"));

    /* renamed from: org.eclipse.jetty.util.n$b */
    /* loaded from: classes.dex */
    public class C20962b implements Part {

        /* renamed from: a */
        protected String f65316a;

        /* renamed from: b */
        protected String f65317b;

        /* renamed from: c */
        protected File f65318c;

        /* renamed from: d */
        protected OutputStream f65319d;

        /* renamed from: e */
        protected C20937h f65320e;

        /* renamed from: f */
        protected String f65321f;

        /* renamed from: g */
        protected MultiMap<String> f65322g;

        /* renamed from: h */
        protected long f65323h = 0;

        /* renamed from: i */
        protected boolean f65324i = true;

        public C20962b(String str, String str2) throws IOException {
            this.f65316a = str;
            this.f65317b = str2;
        }

        /* renamed from: d */
        protected void m3040d(String str) {
            this.f65321f = str;
        }

        /* renamed from: g */
        protected void m3037g() throws IOException {
            String str = this.f65317b;
            if (str == null || str.trim().length() <= 0) {
                C20937h hVar = new C20937h();
                this.f65320e = hVar;
                this.f65319d = hVar;
                return;
            }
            m3035i();
        }

        /* renamed from: h */
        protected void m3036h() throws IOException {
            this.f65319d.close();
        }

        /* renamed from: a */
        protected void m3049a(int i) throws IOException {
            if (C20959n.this.f65305c.m14981b() <= 0 || this.f65323h + 1 <= C20959n.this.f65305c.m14981b()) {
                if (C20959n.this.f65305c.m14979d() > 0 && this.f65323h + 1 > C20959n.this.f65305c.m14979d() && this.f65318c == null) {
                    m3035i();
                }
                this.f65319d.write(i);
                this.f65323h++;
                return;
            }
            throw new IllegalStateException("Multipart Mime part " + this.f65316a + " exceeds max filesize");
        }

        /* renamed from: a */
        protected void m3046a(byte[] bArr, int i, int i2) throws IOException {
            if (C20959n.this.f65305c.m14981b() <= 0 || this.f65323h + i2 <= C20959n.this.f65305c.m14981b()) {
                if (C20959n.this.f65305c.m14979d() > 0 && this.f65323h + i2 > C20959n.this.f65305c.m14979d() && this.f65318c == null) {
                    m3035i();
                }
                this.f65319d.write(bArr, i, i2);
                this.f65323h += i2;
                return;
            }
            throw new IllegalStateException("Multipart Mime part " + this.f65316a + " exceeds max filesize");
        }

        /* renamed from: i */
        protected void m3035i() throws IOException {
            OutputStream outputStream;
            this.f65318c = File.createTempFile("MultiPart", "", C20959n.this.f65308f);
            if (C20959n.this.f65310h) {
                this.f65318c.deleteOnExit();
            }
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(this.f65318c));
            if (this.f65323h > 0 && (outputStream = this.f65319d) != null) {
                outputStream.flush();
                this.f65320e.writeTo(bufferedOutputStream);
                this.f65319d.close();
                this.f65320e = null;
            }
            this.f65319d = bufferedOutputStream;
        }

        /* renamed from: a */
        protected void m3047a(MultiMap<String> multiMap) {
            this.f65322g = multiMap;
        }

        @Override // javax.servlet.http.Part
        /* renamed from: b */
        public String mo3045b() {
            return this.f65321f;
        }

        @Override // javax.servlet.http.Part
        /* renamed from: b */
        public String mo3044b(String str) {
            if (str == null) {
                return null;
            }
            return (String) this.f65322g.getValue(str.toLowerCase(Locale.ENGLISH), 0);
        }

        @Override // javax.servlet.http.Part
        /* renamed from: f */
        public Collection<String> mo3038f() {
            return this.f65322g.keySet();
        }

        @Override // javax.servlet.http.Part
        /* renamed from: c */
        public Collection<String> mo3042c(String str) {
            return this.f65322g.getValues(str);
        }

        @Override // javax.servlet.http.Part
        /* renamed from: a */
        public InputStream mo3050a() throws IOException {
            File file = this.f65318c;
            if (file != null) {
                return new BufferedInputStream(new FileInputStream(file));
            }
            return new ByteArrayInputStream(this.f65320e.m3187a(), 0, this.f65320e.size());
        }

        /* renamed from: j */
        public byte[] m3034j() {
            C20937h hVar = this.f65320e;
            if (hVar != null) {
                return hVar.toByteArray();
            }
            return null;
        }

        @Override // javax.servlet.http.Part
        /* renamed from: c */
        public String mo3043c() {
            return this.f65316a;
        }

        @Override // javax.servlet.http.Part
        /* renamed from: d */
        public long mo3041d() {
            return this.f65323h;
        }

        @Override // javax.servlet.http.Part
        /* renamed from: a */
        public void mo3048a(String str) throws IOException {
            Throwable th;
            BufferedOutputStream bufferedOutputStream;
            if (this.f65318c == null) {
                this.f65324i = false;
                this.f65318c = new File(C20959n.this.f65308f, str);
                try {
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(this.f65318c));
                    try {
                        this.f65320e.writeTo(bufferedOutputStream);
                        bufferedOutputStream.flush();
                        bufferedOutputStream.close();
                        this.f65320e = null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedOutputStream != null) {
                            bufferedOutputStream.close();
                        }
                        this.f65320e = null;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedOutputStream = null;
                }
            } else {
                this.f65324i = false;
                File file = new File(C20959n.this.f65308f, str);
                if (this.f65318c.renameTo(file)) {
                    this.f65318c = file;
                }
            }
        }

        @Override // javax.servlet.http.Part
        /* renamed from: e */
        public void mo3039e() throws IOException {
            File file = this.f65318c;
            if (file != null && file.exists()) {
                this.f65318c.delete();
            }
        }

        /* renamed from: k */
        public void m3033k() throws IOException {
            File file;
            if (this.f65324i && (file = this.f65318c) != null && file.exists()) {
                this.f65318c.delete();
            }
        }

        /* renamed from: l */
        public File m3032l() {
            return this.f65318c;
        }

        /* renamed from: m */
        public String m3031m() {
            return this.f65317b;
        }
    }

    public C20959n(InputStream inputStream, String str, MultipartConfigElement multipartConfigElement, File file) {
        this.f65304b = new C20967s(inputStream);
        this.f65306d = str;
        this.f65305c = multipartConfigElement;
        this.f65309g = file;
        if (this.f65309g == null) {
            this.f65309g = new File(System.getProperty("java.io.tmpdir"));
        }
        if (this.f65305c == null) {
            this.f65305c = new MultipartConfigElement(this.f65309g.getAbsolutePath());
        }
    }

    /* renamed from: a */
    public Collection<Part> m3059a() {
        MultiMap<String> multiMap = this.f65307e;
        if (multiMap == null) {
            return Collections.emptyList();
        }
        Collection<Object> values = multiMap.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : values) {
            arrayList.addAll(LazyList.getList(obj, false));
        }
        return arrayList;
    }

    /* renamed from: b */
    public void m3055b() throws MultiException {
        Collection<Part> a = m3059a();
        MultiException multiException = new MultiException();
        Iterator<Part> it2 = a.iterator();
        while (it2.hasNext()) {
            try {
                ((C20962b) it2.next()).m3033k();
            } catch (Exception e) {
                multiException.add(e);
            }
        }
        this.f65307e.clear();
        multiException.ifExceptionThrowMulti();
    }

    /* renamed from: c */
    public Collection<Part> m3053c() throws IOException, ServletException {
        m3052d();
        Collection<Object> values = this.f65307e.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : values) {
            arrayList.addAll(LazyList.getList(obj, false));
        }
        return arrayList;
    }

    /* renamed from: a */
    public Part m3058a(String str) throws IOException, ServletException {
        m3052d();
        return (Part) this.f65307e.getValue(str, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0220, code lost:
        r2.m3049a(10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0223, code lost:
        if (r6 <= 0) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0225, code lost:
        r2.m3046a(r5, 0, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0229, code lost:
        r2.m3049a(r15);
        r4 = -2;
        r6 = -1;
        r7 = false;
        r12 = -2;
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0232, code lost:
        if (r15 != r12) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0234, code lost:
        r3.mark(1);
        r12 = r3.read();
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x023c, code lost:
        if (r12 == 10) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x023e, code lost:
        r3.reset();
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0241, code lost:
        r12 = -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0242, code lost:
        if (r6 <= 0) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0247, code lost:
        if (r6 < (r5.length - 2)) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0252, code lost:
        if (r6 != (r5.length - 1)) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0254, code lost:
        if (r7 == false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0256, code lost:
        r2.m3049a(13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x025b, code lost:
        if (r14 == false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x025d, code lost:
        r2.m3049a(10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0260, code lost:
        r2.m3046a(r5, 0, r6);
        r6 = -1;
        r7 = false;
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0267, code lost:
        if (r6 > 0) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x026a, code lost:
        if (r15 != (-1)) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x026d, code lost:
        if (r7 == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x026f, code lost:
        r2.m3049a(13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0274, code lost:
        if (r14 == false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0276, code lost:
        r2.m3049a(10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x027b, code lost:
        if (r15 != 13) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x027d, code lost:
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x027f, code lost:
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0280, code lost:
        if (r15 == 10) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0282, code lost:
        if (r12 != 10) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0285, code lost:
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0287, code lost:
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0288, code lost:
        if (r12 != 10) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x028a, code lost:
        r12 = -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x028b, code lost:
        r4 = -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x028f, code lost:
        if (r6 != r5.length) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0291, code lost:
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0297, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0298, code lost:
        r2.m3036h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x029b, code lost:
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02a3, code lost:
        throw new java.io.IOException("Missing content-disposition");
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0173, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x011a, code lost:
        if (r13 == null) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x011c, code lost:
        r12 = new org.eclipse.jetty.util.C20966r(r13, r3, r7, r4);
        r7 = null;
        r13 = false;
        r20 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0129, code lost:
        if (r12.hasMoreTokens() == false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x012b, code lost:
        r4 = r12.nextToken().trim();
        r2 = r2;
        r2 = r4.toLowerCase(java.util.Locale.ENGLISH);
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0143, code lost:
        if (r4.startsWith("form-data") == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0145, code lost:
        r13 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014d, code lost:
        if (r2.startsWith("name=") == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x014f, code lost:
        r7 = m3057a(r4, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x015c, code lost:
        if (r2.startsWith("filename=") == false) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x015e, code lost:
        r20 = m3054b(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x016a, code lost:
        r2 = r2;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x016e, code lost:
        if (r13 != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0171, code lost:
        if (r7 != null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0173, code lost:
        r4 = true;
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x017a, code lost:
        r2 = new org.eclipse.jetty.util.C20959n.C20962b(r26, r7, r20);
        r2.m3047a(r6);
        r2.m3040d(r14);
        r26.f65307e.add(r7, r2);
        r2.m3037g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0195, code lost:
        if ("base64".equalsIgnoreCase(r15) == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0197, code lost:
        r3 = new org.eclipse.jetty.util.C20959n.C20961a((org.eclipse.jetty.util.C20967s) r26.f65304b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01a7, code lost:
        if ("quoted-printable".equalsIgnoreCase(r15) == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01a9, code lost:
        r3 = new org.eclipse.jetty.util.C20959n.C209601(r26, r26.f65304b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01b1, code lost:
        r3 = r26.f65304b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01b3, code lost:
        r4 = -2;
        r6 = false;
        r7 = false;
        r12 = -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01b7, code lost:
        r14 = r7;
        r7 = r6;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01bb, code lost:
        if (r12 == r4) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01bd, code lost:
        r15 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01bf, code lost:
        r15 = r3.read();
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01c5, code lost:
        if (r15 == (-1)) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01c7, code lost:
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01d5, code lost:
        if (r26.f65305c.m14980c() <= 0) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01df, code lost:
        if (r10 > r26.f65305c.m14980c()) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01ff, code lost:
        throw new java.lang.IllegalStateException("Request exceeds maxRequestSize (" + r26.f65305c.m14980c() + ")");
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0200, code lost:
        r12 = 13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0202, code lost:
        if (r15 == 13) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0204, code lost:
        if (r15 != 10) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0206, code lost:
        r12 = 13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0209, code lost:
        if (r6 < 0) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x020c, code lost:
        if (r6 >= r5.length) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0210, code lost:
        if (r15 != r5[r6]) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0212, code lost:
        r6 = r6 + 1;
        r4 = -2;
        r12 = -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0217, code lost:
        if (r7 == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0219, code lost:
        r2.m3049a(13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x021e, code lost:
        if (r14 == false) goto L101;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void m3052d() throws java.io.IOException, javax.servlet.ServletException {
        /*
            Method dump skipped, instructions count: 844
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.C20959n.m3052d():void");
    }

    /* renamed from: a */
    public void m3056a(boolean z) {
        this.f65310h = z;
    }

    /* renamed from: e */
    public boolean m3051e() {
        return this.f65310h;
    }

    /* renamed from: a */
    private String m3057a(String str, boolean z) {
        return C20966r.m3010b(str.substring(str.indexOf(61) + 1).trim());
    }

    /* renamed from: b */
    private String m3054b(String str) {
        String trim = str.substring(str.indexOf(61) + 1).trim();
        if (!trim.matches(".??[a-z,A-Z]\\:\\\\[^\\\\].*")) {
            return C20966r.m3013a(trim, true);
        }
        char charAt = trim.charAt(0);
        if (charAt == '\"' || charAt == '\'') {
            trim = trim.substring(1);
        }
        char charAt2 = trim.charAt(trim.length() - 1);
        return (charAt2 == '\"' || charAt2 == '\'') ? trim.substring(0, trim.length() - 1) : trim;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.eclipse.jetty.util.n$a */
    /* loaded from: classes.dex */
    public static class C20961a extends InputStream {

        /* renamed from: a */
        C20967s f65312a;

        /* renamed from: b */
        String f65313b;

        /* renamed from: c */
        byte[] f65314c;

        /* renamed from: d */
        int f65315d;

        public C20961a(C20967s sVar) {
            this.f65312a = sVar;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            byte[] bArr = this.f65314c;
            if (bArr == null || this.f65315d >= bArr.length) {
                this.f65313b = this.f65312a.m3006a();
                String str = this.f65313b;
                if (str == null) {
                    return -1;
                }
                if (str.startsWith("--")) {
                    this.f65314c = (this.f65313b + "\r\n").getBytes();
                } else if (this.f65313b.length() == 0) {
                    this.f65314c = "\r\n".getBytes();
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(((this.f65313b.length() * 4) / 3) + 2);
                    C20919e.m3371a(this.f65313b, byteArrayOutputStream);
                    byteArrayOutputStream.write(13);
                    byteArrayOutputStream.write(10);
                    this.f65314c = byteArrayOutputStream.toByteArray();
                }
                this.f65315d = 0;
            }
            byte[] bArr2 = this.f65314c;
            int i = this.f65315d;
            this.f65315d = i + 1;
            return bArr2[i];
        }
    }
}
