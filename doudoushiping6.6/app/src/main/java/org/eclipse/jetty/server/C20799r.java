package org.eclipse.jetty.server;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.Locale;
import java.util.TimeZone;
import javax.servlet.http.Cookie;
import kotlin.text.C19749ac;
import org.eclipse.jetty.http.C20552k;
import org.eclipse.jetty.http.PathMap;
import org.eclipse.jetty.server.AbstractC20727f;
import org.eclipse.jetty.util.C20949j;
import org.eclipse.jetty.util.C20972t;
import org.eclipse.jetty.util.C20975u;
import org.eclipse.jetty.util.p573b.AbstractC20884a;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.server.r */
/* loaded from: classes.dex */
public class C20799r extends AbstractC20884a implements AbstractC20804t {

    /* renamed from: a */
    private static final AbstractC20904e f64694a = C20902d.m3444a(C20799r.class);

    /* renamed from: b */
    private static ThreadLocal<StringBuilder> f64695b = new ThreadLocal<StringBuilder>() { // from class: org.eclipse.jetty.server.r.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public StringBuilder initialValue() {
            return new StringBuilder(256);
        }
    };

    /* renamed from: c */
    private String f64696c;

    /* renamed from: g */
    private boolean f64700g;

    /* renamed from: h */
    private boolean f64701h;

    /* renamed from: m */
    private String[] f64706m;

    /* renamed from: r */
    private transient OutputStream f64711r;

    /* renamed from: s */
    private transient OutputStream f64712s;

    /* renamed from: t */
    private transient C20949j f64713t;

    /* renamed from: u */
    private transient PathMap f64714u;

    /* renamed from: v */
    private transient Writer f64715v;

    /* renamed from: i */
    private String f64702i = "dd/MMM/yyyy:HH:mm:ss Z";

    /* renamed from: j */
    private String f64703j = null;

    /* renamed from: k */
    private Locale f64704k = Locale.getDefault();

    /* renamed from: l */
    private String f64705l = "GMT";

    /* renamed from: n */
    private boolean f64707n = false;

    /* renamed from: o */
    private boolean f64708o = false;

    /* renamed from: p */
    private boolean f64709p = false;

    /* renamed from: q */
    private boolean f64710q = false;

    /* renamed from: d */
    private boolean f64697d = true;

    /* renamed from: e */
    private boolean f64698e = true;

    /* renamed from: f */
    private int f64699f = 31;

    public C20799r() {
    }

    public C20799r(String str) {
        m4220b(str);
    }

    /* renamed from: b */
    public void m4220b(String str) {
        if (str != null) {
            str = str.trim();
            if (str.length() == 0) {
                str = null;
            }
        }
        this.f64696c = str;
    }

    /* renamed from: b */
    public String m4221b() {
        return this.f64696c;
    }

    /* renamed from: c */
    public String m4218c() {
        OutputStream outputStream = this.f64712s;
        if (outputStream instanceof C20972t) {
            return ((C20972t) outputStream).m2978b();
        }
        return null;
    }

    /* renamed from: c */
    public void m4217c(String str) {
        this.f64702i = str;
    }

    /* renamed from: d */
    public String m4215d() {
        return this.f64702i;
    }

    /* renamed from: a */
    public void m4225a(Locale locale) {
        this.f64704k = locale;
    }

    /* renamed from: e */
    public Locale m4212e() {
        return this.f64704k;
    }

    /* renamed from: d */
    public void m4214d(String str) {
        this.f64705l = str;
    }

    /* renamed from: f */
    public String m4209f() {
        return this.f64705l;
    }

    /* renamed from: a */
    public void m4227a(int i) {
        this.f64699f = i;
    }

    /* renamed from: g */
    public int m4207g() {
        return this.f64699f;
    }

    /* renamed from: a */
    public void m4223a(boolean z) {
        this.f64697d = z;
    }

    /* renamed from: h */
    public boolean m4205h() {
        return this.f64697d;
    }

    /* renamed from: b */
    public void m4219b(boolean z) {
        this.f64698e = z;
    }

    /* renamed from: i */
    public boolean m4204i() {
        return this.f64698e;
    }

    /* renamed from: a */
    public void m4222a(String[] strArr) {
        this.f64706m = strArr;
    }

    /* renamed from: j */
    public String[] m4203j() {
        return this.f64706m;
    }

    /* renamed from: c */
    public void m4216c(boolean z) {
        this.f64708o = z;
    }

    /* renamed from: k */
    public boolean m4202k() {
        return this.f64708o;
    }

    /* renamed from: d */
    public void m4213d(boolean z) {
        this.f64709p = z;
    }

    /* renamed from: l */
    public boolean m4201l() {
        return this.f64709p;
    }

    /* renamed from: e */
    public void m4210e(boolean z) {
        this.f64707n = z;
    }

    /* renamed from: m */
    public boolean m4200m() {
        return this.f64707n;
    }

    /* renamed from: f */
    public void m4208f(boolean z) {
        this.f64701h = z;
    }

    /* renamed from: n */
    public boolean m4199n() {
        return this.f64701h;
    }

    /* renamed from: e */
    public void m4211e(String str) {
        this.f64703j = str;
    }

    /* renamed from: o */
    public String m4198o() {
        return this.f64703j;
    }

    /* renamed from: g */
    public void m4206g(boolean z) {
        this.f64710q = z;
    }

    /* renamed from: p */
    public boolean m4197p() {
        return this.f64710q;
    }

    @Override // org.eclipse.jetty.server.AbstractC20804t
    /* renamed from: a */
    public void mo4095a(C20801s sVar, C20808v vVar) {
        try {
            if ((this.f64714u == null || this.f64714u.getMatch(sVar.mo3982M()) == null) && this.f64712s != null) {
                StringBuilder sb = f64695b.get();
                sb.setLength(0);
                if (this.f64709p) {
                    sb.append(sVar.mo4127j());
                    sb.append(' ');
                }
                String str = null;
                if (this.f64701h) {
                    str = sVar.mo3969i(C20552k.f63469R);
                }
                if (str == null) {
                    str = sVar.mo4124m();
                }
                sb.append(str);
                sb.append(" - ");
                AbstractC20727f Z = sVar.m4188Z();
                if (Z instanceof AbstractC20727f.AbstractC20738f) {
                    sb.append(((AbstractC20727f.AbstractC20738f) Z).getUserIdentity().mo5071b().getName());
                } else {
                    sb.append(" - ");
                }
                sb.append(" [");
                if (this.f64713t != null) {
                    sb.append(this.f64713t.m3104b(sVar.m4156al()));
                } else {
                    sb.append(sVar.m4155am().toString());
                }
                sb.append("] \"");
                sb.append(sVar.mo3989E());
                sb.append(' ');
                sb.append(sVar.m4154an().toString());
                sb.append(' ');
                sb.append(sVar.mo4129h());
                sb.append("\" ");
                if (sVar.m4190X().mo4982l()) {
                    int T_ = vVar.mo3964T_();
                    if (T_ <= 0) {
                        T_ = 404;
                    }
                    sb.append((char) (((T_ / 100) % 10) + 48));
                    sb.append((char) (((T_ / 10) % 10) + 48));
                    sb.append((char) ((T_ % 10) + 48));
                } else {
                    sb.append("Async");
                }
                long u = vVar.m4029u();
                if (u >= 0) {
                    sb.append(' ');
                    if (u > 99999) {
                        sb.append(u);
                    } else {
                        if (u > 9999) {
                            sb.append((char) (((u / 10000) % 10) + 48));
                        }
                        if (u > 999) {
                            sb.append((char) (((u / 1000) % 10) + 48));
                        }
                        if (u > 99) {
                            sb.append((char) (((u / 100) % 10) + 48));
                        }
                        if (u > 9) {
                            sb.append((char) (((u / 10) % 10) + 48));
                        }
                        sb.append((char) ((u % 10) + 48));
                    }
                    sb.append(' ');
                } else {
                    sb.append(" - ");
                }
                if (this.f64697d) {
                    m4224a(sVar, vVar, sb);
                }
                if (this.f64708o) {
                    Cookie[] C = sVar.mo3991C();
                    if (!(C == null || C.length == 0)) {
                        sb.append(" \"");
                        for (int i = 0; i < C.length; i++) {
                            if (i != 0) {
                                sb.append(';');
                            }
                            sb.append(C[i].getName());
                            sb.append('=');
                            sb.append(C[i].getValue());
                        }
                        sb.append(C19749ac.f60351a);
                    }
                    sb.append(" -");
                }
                if (this.f64710q || this.f64707n) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (this.f64710q) {
                        long ar = sVar.m4150ar();
                        sb.append(' ');
                        if (ar == 0) {
                            ar = sVar.m4156al();
                        }
                        sb.append(currentTimeMillis - ar);
                    }
                    if (this.f64707n) {
                        sb.append(' ');
                        sb.append(currentTimeMillis - sVar.m4156al());
                    }
                }
                sb.append(C20975u.f65394c);
                mo4226a(sb.toString());
            }
        } catch (IOException e) {
            f64694a.mo3407a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo4226a(String str) throws IOException {
        synchronized (this) {
            if (this.f64715v != null) {
                this.f64715v.write(str);
                this.f64715v.flush();
            }
        }
    }

    /* renamed from: a */
    protected void m4224a(C20801s sVar, C20808v vVar, StringBuilder sb) throws IOException {
        String i = sVar.mo3969i("Referer");
        if (i == null) {
            sb.append("\"-\" ");
        } else {
            sb.append(C19749ac.f60351a);
            sb.append(i);
            sb.append("\" ");
        }
        String i2 = sVar.mo3969i("User-Agent");
        if (i2 == null) {
            sb.append("\"-\" ");
            return;
        }
        sb.append(C19749ac.f60351a);
        sb.append(i2);
        sb.append(C19749ac.f60351a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public synchronized void doStart() throws Exception {
        if (this.f64702i != null) {
            this.f64713t = new C20949j(this.f64702i, this.f64704k);
            this.f64713t.m3108a(this.f64705l);
        }
        if (this.f64696c != null) {
            this.f64712s = new C20972t(this.f64696c, this.f64698e, this.f64699f, TimeZone.getTimeZone(this.f64705l), this.f64703j, null);
            this.f64700g = true;
            AbstractC20904e eVar = f64694a;
            eVar.mo3400b("Opened " + m4218c(), new Object[0]);
        } else {
            this.f64712s = System.err;
        }
        this.f64711r = this.f64712s;
        if (this.f64706m == null || this.f64706m.length <= 0) {
            this.f64714u = null;
        } else {
            this.f64714u = new PathMap();
            for (int i = 0; i < this.f64706m.length; i++) {
                this.f64714u.put(this.f64706m[i], this.f64706m[i]);
            }
        }
        synchronized (this) {
            this.f64715v = new OutputStreamWriter(this.f64711r);
        }
        super.doStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        synchronized (this) {
            super.doStop();
            try {
                if (this.f64715v != null) {
                    this.f64715v.flush();
                }
            } catch (IOException e) {
                f64694a.mo3390d(e);
            }
            if (this.f64711r != null && this.f64700g) {
                try {
                    this.f64711r.close();
                } catch (IOException e2) {
                    f64694a.mo3390d(e2);
                }
            }
            this.f64711r = null;
            this.f64712s = null;
            this.f64700g = false;
            this.f64713t = null;
            this.f64715v = null;
        }
    }
}
