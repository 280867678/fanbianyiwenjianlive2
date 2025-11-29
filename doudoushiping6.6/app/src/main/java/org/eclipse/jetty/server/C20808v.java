package org.eclipse.jetty.server;

import com.alipay.sdk.p086g.C2773a;
import com.fasterxml.jackson.core.C4781d;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Locale;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.eclipse.jetty.http.C20537g;
import org.eclipse.jetty.http.C20538h;
import org.eclipse.jetty.http.C20548i;
import org.eclipse.jetty.http.C20551j;
import org.eclipse.jetty.http.C20552k;
import org.eclipse.jetty.http.C20558p;
import org.eclipse.jetty.http.C20559q;
import org.eclipse.jetty.http.C20560r;
import org.eclipse.jetty.http.HttpStatus;
import org.eclipse.jetty.p561io.C20594f;
import org.eclipse.jetty.server.handler.C20751d;
import org.eclipse.jetty.server.handler.C20761h;
import org.eclipse.jetty.util.C20934g;
import org.eclipse.jetty.util.C20966r;
import org.eclipse.jetty.util.C20975u;
import org.eclipse.jetty.util.C20977w;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.server.v */
/* loaded from: classes.dex */
public class C20808v implements HttpServletResponse {

    /* renamed from: P */
    public static final int f64796P = 0;

    /* renamed from: Q */
    public static final int f64797Q = 1;

    /* renamed from: R */
    public static final int f64798R = 2;

    /* renamed from: S */
    public static final String f64799S = "org.eclipse.jetty.server.include.";

    /* renamed from: T */
    public static final String f64800T = "__HTTP_ONLY__";

    /* renamed from: U */
    private static final AbstractC20904e f64801U = C20902d.m3444a(C20808v.class);

    /* renamed from: V */
    private final AbstractC20675b f64802V;

    /* renamed from: W */
    private int f64803W = 200;

    /* renamed from: X */
    private String f64804X;

    /* renamed from: Y */
    private Locale f64805Y;

    /* renamed from: Z */
    private String f64806Z;

    /* renamed from: aa */
    private C20594f.C20595a f64807aa;

    /* renamed from: ab */
    private String f64808ab;

    /* renamed from: ac */
    private boolean f64809ac;

    /* renamed from: ad */
    private String f64810ad;

    /* renamed from: ae */
    private volatile int f64811ae;

    /* renamed from: af */
    private PrintWriter f64812af;

    /* renamed from: a */
    public static C20808v m4051a(HttpServletResponse httpServletResponse) {
        if (httpServletResponse instanceof C20808v) {
            return (C20808v) httpServletResponse;
        }
        return AbstractC20675b.m5059a().m5037r();
    }

    public C20808v(AbstractC20675b bVar) {
        this.f64802V = bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public void m4037m() {
        this.f64803W = 200;
        this.f64804X = null;
        this.f64805Y = null;
        this.f64806Z = null;
        this.f64807aa = null;
        this.f64808ab = null;
        this.f64809ac = false;
        this.f64810ad = null;
        this.f64812af = null;
        this.f64811ae = 0;
    }

    /* renamed from: a */
    public void m4050a(C20537g gVar) {
        this.f64802V.m5040l().m5724a(gVar);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: a */
    public void mo3959a(Cookie cookie) {
        String str;
        boolean z;
        String comment = cookie.getComment();
        if (comment == null || comment.indexOf(f64800T) < 0) {
            str = comment;
            z = false;
        } else {
            String trim = comment.replace(f64800T, "").trim();
            if (trim.length() == 0) {
                trim = null;
            }
            str = trim;
            z = true;
        }
        this.f64802V.m5040l().m5729a(cookie.getName(), cookie.getValue(), cookie.getDomain(), cookie.getPath(), cookie.getMaxAge(), str, cookie.getSecure(), z || cookie.isHttpOnly(), cookie.getVersion());
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: c */
    public boolean mo3953c(String str) {
        return this.f64802V.m5040l().m5716b(str);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: d */
    public String mo3951d(String str) {
        C20558p pVar;
        C20801s n = this.f64802V.m5038n();
        AbstractC20666aa ak = n.m4157ak();
        if (ak == null) {
            return str;
        }
        if (!ak.mo4847m() || !C20977w.m2920f(str)) {
            pVar = null;
        } else {
            pVar = new C20558p(str);
            String e = pVar.mo5614e();
            if (e == null) {
                e = "";
            }
            int d = pVar.mo5615d();
            if (d < 0) {
                d = "https".equalsIgnoreCase(pVar.mo5628a()) ? 443 : 80;
            }
            if (!n.mo4127j().equalsIgnoreCase(pVar.mo5618c()) || n.mo4126k() != d || !e.startsWith(n.mo3987H())) {
                return str;
            }
        }
        String g = ak.mo4853g();
        if (g == null) {
            return str;
        }
        if (str == null) {
            return null;
        }
        if (n.mo3978R()) {
            int indexOf = str.indexOf(g);
            if (indexOf == -1) {
                return str;
            }
            int indexOf2 = str.indexOf("?", indexOf);
            if (indexOf2 < 0) {
                indexOf2 = str.indexOf("#", indexOf);
            }
            if (indexOf2 <= indexOf) {
                return str.substring(0, indexOf);
            }
            return str.substring(0, indexOf) + str.substring(indexOf2);
        }
        HttpSession a = n.mo3971a(false);
        if (a == null || !ak.mo4879a(a)) {
            return str;
        }
        String b = ak.mo4867b(a);
        if (pVar == null) {
            pVar = new C20558p(str);
        }
        int indexOf3 = str.indexOf(g);
        if (indexOf3 != -1) {
            int indexOf4 = str.indexOf("?", indexOf3);
            if (indexOf4 < 0) {
                indexOf4 = str.indexOf("#", indexOf3);
            }
            if (indexOf4 <= indexOf3) {
                return str.substring(0, indexOf3 + g.length()) + b;
            }
            return str.substring(0, indexOf3 + g.length()) + b + str.substring(indexOf4);
        }
        int indexOf5 = str.indexOf(63);
        if (indexOf5 < 0) {
            indexOf5 = str.indexOf(35);
        }
        String str2 = "/";
        if (indexOf5 < 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            if ((!"https".equalsIgnoreCase(pVar.mo5628a()) && !"http".equalsIgnoreCase(pVar.mo5628a())) || pVar.mo5614e() != null) {
                str2 = "";
            }
            sb.append(str2);
            sb.append(g);
            sb.append(b);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str.substring(0, indexOf5));
        if ((!"https".equalsIgnoreCase(pVar.mo5628a()) && !"http".equalsIgnoreCase(pVar.mo5628a())) || pVar.mo5614e() != null) {
            str2 = "";
        }
        sb2.append(str2);
        sb2.append(g);
        sb2.append(b);
        sb2.append(str.substring(indexOf5));
        return sb2.toString();
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: e */
    public String mo3950e(String str) {
        return mo3951d(str);
    }

    @Override // javax.servlet.http.HttpServletResponse
    @Deprecated
    /* renamed from: f */
    public String mo3949f(String str) {
        return mo3951d(str);
    }

    @Override // javax.servlet.http.HttpServletResponse
    @Deprecated
    /* renamed from: g */
    public String mo3948g(String str) {
        return mo3950e(str);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: a */
    public void mo3963a(int i, String str) throws IOException {
        if (!this.f64802V.m5068B()) {
            if (mo4040h()) {
                AbstractC20904e eVar = f64801U;
                eVar.mo3414a("Committed before " + i + ConstantUtils.PLACEHOLDER_STR_ONE + str, new Object[0]);
            }
            mo4041g();
            this.f64808ab = null;
            mo3960a("Expires", (String) null);
            mo3960a("Last-Modified", (String) null);
            mo3960a("Cache-Control", (String) null);
            mo3960a("Content-Type", (String) null);
            mo3960a("Content-Length", (String) null);
            this.f64811ae = 0;
            mo3958b(i, str);
            if (str == null) {
                str = HttpStatus.m5811b(i);
            }
            if (i != 204 && i != 304 && i != 206 && i >= 200) {
                C20801s n = this.f64802V.m5038n();
                C20751d.C20757f ac = n.m4165ac();
                C20761h D = ac != null ? ac.m4416s().m4519D() : null;
                if (D == null) {
                    D = (C20761h) this.f64802V.m5042j().mo4616a().m3480f((Class<Object>) C20761h.class);
                }
                if (D != null) {
                    n.mo4182a(RequestDispatcher.f59341p, new Integer(i));
                    n.mo4182a(RequestDispatcher.f59338m, (Object) str);
                    n.mo4182a(RequestDispatcher.f59339n, (Object) n.mo3982M());
                    n.mo4182a(RequestDispatcher.f59340o, (Object) n.m4159ai());
                    D.mo3899a((String) null, this.f64802V.m5038n(), this.f64802V.m5038n(), this);
                } else {
                    mo3960a("Cache-Control", "must-revalidate,no-cache,no-store");
                    mo4046b(C20560r.f63804h);
                    C20934g gVar = new C20934g(2048);
                    if (str != null) {
                        str = C20975u.m2971a(C20975u.m2971a(C20975u.m2971a(str, C2773a.f5664b, "&amp;"), "<", "&lt;"), ">", "&gt;");
                    }
                    String M = n.mo3982M();
                    if (M != null) {
                        M = C20975u.m2971a(C20975u.m2971a(C20975u.m2971a(M, C2773a.f5664b, "&amp;"), "<", "&lt;"), ">", "&gt;");
                    }
                    gVar.write("<html>\n<head>\n<meta http-equiv=\"Content-Type\" content=\"text/html;charset=ISO-8859-1\"/>\n");
                    gVar.write("<title>Error ");
                    gVar.write(Integer.toString(i));
                    gVar.m3216a(' ');
                    if (str == null) {
                        str = HttpStatus.m5811b(i);
                    }
                    gVar.write(str);
                    gVar.write("</title>\n</head>\n<body>\n<h2>HTTP ERROR: ");
                    gVar.write(Integer.toString(i));
                    gVar.write("</h2>\n<p>Problem accessing ");
                    gVar.write(M);
                    gVar.write(". Reason:\n<pre>    ");
                    gVar.write(str);
                    gVar.write("</pre>");
                    gVar.write("</p>\n<hr /><i><small>Powered by Jetty://</small></i>");
                    for (int i2 = 0; i2 < 20; i2++) {
                        gVar.write("\n                                                ");
                    }
                    gVar.write("\n</body>\n</html>\n");
                    gVar.flush();
                    mo4055a(gVar.m3212b());
                    gVar.m3214a(mo4045c());
                    gVar.m3206g();
                }
            } else if (i != 206) {
                this.f64802V.m5041k().m5698e(C20552k.f63547bP);
                this.f64802V.m5041k().m5698e(C20552k.f63583bz);
                this.f64808ab = null;
                this.f64806Z = null;
                this.f64807aa = null;
            }
            m4030t();
        }
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: c */
    public void mo3954c(int i) throws IOException {
        if (i == 102) {
            m4036n();
        } else {
            mo3963a(i, (String) null);
        }
    }

    /* renamed from: n */
    public void m4036n() throws IOException {
        if (this.f64802V.m5064F() && !mo4040h()) {
            ((C20548i) this.f64802V.m5069A()).m5654f(102);
        }
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: h */
    public void mo3947h(String str) throws IOException {
        if (!this.f64802V.m5068B()) {
            if (str != null) {
                if (!C20977w.m2920f(str)) {
                    StringBuilder ah = this.f64802V.m5038n().m4160ah();
                    if (str.startsWith("/")) {
                        ah.append(str);
                    } else {
                        String M = this.f64802V.m5038n().mo3982M();
                        if (!M.endsWith("/")) {
                            M = C20977w.m2923c(M);
                        }
                        String a = C20977w.m2928a(M, str);
                        if (a != null) {
                            if (!a.startsWith("/")) {
                                ah.append(C4781d.f14060a);
                            }
                            ah.append(a);
                        } else {
                            throw new IllegalStateException("path cannot be above root");
                        }
                    }
                    str = ah.toString();
                    C20558p pVar = new C20558p(str);
                    String f = pVar.mo5613f();
                    String d = C20977w.m2922d(f);
                    if (d == null) {
                        throw new IllegalArgumentException();
                    } else if (!d.equals(f)) {
                        StringBuilder ah2 = this.f64802V.m5038n().m4160ah();
                        ah2.append(C20977w.m2929a(d));
                        String i = pVar.mo5610i();
                        if (i != null) {
                            ah2.append(';');
                            ah2.append(i);
                        }
                        String j = pVar.mo5609j();
                        if (j != null) {
                            ah2.append('?');
                            ah2.append(j);
                        }
                        String l = pVar.mo5607l();
                        if (l != null) {
                            ah2.append('#');
                            ah2.append(l);
                        }
                        str = ah2.toString();
                    }
                }
                mo4041g();
                mo3960a("Location", str);
                mo3952d(302);
                m4030t();
                return;
            }
            throw new IllegalArgumentException();
        }
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: a */
    public void mo3961a(String str, long j) {
        if (!this.f64802V.m5068B()) {
            this.f64802V.m5040l().m5708c(str, j);
        }
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: b */
    public void mo3956b(String str, long j) {
        if (!this.f64802V.m5068B()) {
            this.f64802V.m5040l().m5702d(str, j);
        }
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: a */
    public void mo3960a(String str, String str2) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            mo4046b(str2);
            return;
        }
        if (this.f64802V.m5068B()) {
            if (str.startsWith(f64799S)) {
                str = str.substring(33);
            } else {
                return;
            }
        }
        this.f64802V.m5040l().m5714b(str, str2);
        if (!"Content-Length".equalsIgnoreCase(str)) {
            return;
        }
        if (str2 == null) {
            this.f64802V.f64238h.mo5765a(-1L);
        } else {
            this.f64802V.f64238h.mo5765a(Long.parseLong(str2));
        }
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: l */
    public Collection<String> mo3944l() {
        return this.f64802V.m5040l().m5735a();
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: i */
    public String mo3946i(String str) {
        return this.f64802V.m5040l().m5709c(str);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: j */
    public Collection<String> mo3945j(String str) {
        Collection<String> d = this.f64802V.m5040l().m5703d(str);
        return d == null ? Collections.EMPTY_LIST : d;
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: b */
    public void mo3955b(String str, String str2) {
        if (this.f64802V.m5068B()) {
            if (str.startsWith(f64799S)) {
                str = str.substring(33);
            } else {
                return;
            }
        }
        if ("Content-Type".equalsIgnoreCase(str)) {
            mo4046b(str2);
            return;
        }
        this.f64802V.m5040l().m5707c(str, str2);
        if ("Content-Length".equalsIgnoreCase(str)) {
            this.f64802V.f64238h.mo5765a(Long.parseLong(str2));
        }
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: a */
    public void mo3962a(String str, int i) {
        if (!this.f64802V.m5068B()) {
            long j = i;
            this.f64802V.m5040l().m5731a(str, j);
            if ("Content-Length".equalsIgnoreCase(str)) {
                this.f64802V.f64238h.mo5765a(j);
            }
        }
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: b */
    public void mo3957b(String str, int i) {
        if (!this.f64802V.m5068B()) {
            long j = i;
            this.f64802V.m5040l().m5715b(str, j);
            if ("Content-Length".equalsIgnoreCase(str)) {
                this.f64802V.f64238h.mo5765a(j);
            }
        }
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: d */
    public void mo3952d(int i) {
        mo3958b(i, (String) null);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: b */
    public void mo3958b(int i, String str) {
        if (i <= 0) {
            throw new IllegalArgumentException();
        } else if (!this.f64802V.m5068B()) {
            this.f64803W = i;
            this.f64804X = str;
        }
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: a */
    public String mo4056a() {
        if (this.f64808ab == null) {
            this.f64808ab = C20975u.f65395d;
        }
        return this.f64808ab;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public String m4035o() {
        return this.f64808ab;
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: b */
    public String mo4048b() {
        return this.f64810ad;
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: c */
    public ServletOutputStream mo4045c() throws IOException {
        if (this.f64811ae == 0 || this.f64811ae == 1) {
            ServletOutputStream t = this.f64802V.m5035t();
            this.f64811ae = 1;
            return t;
        }
        throw new IllegalStateException("WRITER");
    }

    /* renamed from: p */
    public boolean m4034p() {
        return this.f64811ae == 2;
    }

    /* renamed from: q */
    public boolean m4033q() {
        return this.f64811ae != 0;
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: d */
    public PrintWriter mo4044d() throws IOException {
        if (this.f64811ae == 0 || this.f64811ae == 2) {
            if (this.f64812af == null) {
                String str = this.f64808ab;
                if (str == null) {
                    C20594f.C20595a aVar = this.f64807aa;
                    if (aVar != null) {
                        str = C20560r.m5601a(aVar);
                    }
                    if (str == null) {
                        str = C20975u.f65395d;
                    }
                    mo4053a(str);
                }
                this.f64812af = this.f64802V.m5057a(str);
            }
            this.f64811ae = 2;
            return this.f64812af;
        }
        throw new IllegalStateException("STREAM");
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: a */
    public void mo4053a(String str) {
        int i;
        int indexOf;
        C20594f.C20595a a;
        if (!this.f64802V.m5068B() && this.f64811ae == 0 && !mo4040h()) {
            this.f64809ac = true;
            if (str != null) {
                this.f64808ab = str;
                String str2 = this.f64810ad;
                if (str2 != null) {
                    int indexOf2 = str2.indexOf(59);
                    if (indexOf2 < 0) {
                        this.f64810ad = null;
                        C20594f.C20595a aVar = this.f64807aa;
                        if (!(aVar == null || (a = aVar.m5421a((Object) this.f64808ab)) == null)) {
                            this.f64810ad = a.toString();
                            this.f64802V.m5040l().m5719a(C20552k.f63547bP, a);
                        }
                        if (this.f64810ad == null) {
                            this.f64810ad = this.f64806Z + ";charset=" + C20966r.m3014a(this.f64808ab, ";= ");
                            this.f64802V.m5040l().m5720a(C20552k.f63547bP, this.f64810ad);
                            return;
                        }
                        return;
                    }
                    int indexOf3 = this.f64810ad.indexOf("charset=", indexOf2);
                    if (indexOf3 < 0) {
                        this.f64810ad += ";charset=" + C20966r.m3014a(this.f64808ab, ";= ");
                    } else {
                        if (this.f64810ad.indexOf(ConstantUtils.PLACEHOLDER_STR_ONE, indexOf3 + 8) < 0) {
                            this.f64810ad = this.f64810ad.substring(0, i) + C20966r.m3014a(this.f64808ab, ";= ");
                        } else {
                            this.f64810ad = this.f64810ad.substring(0, i) + C20966r.m3014a(this.f64808ab, ";= ") + this.f64810ad.substring(indexOf);
                        }
                    }
                    this.f64802V.m5040l().m5720a(C20552k.f63547bP, this.f64810ad);
                }
            } else if (this.f64808ab != null) {
                this.f64808ab = null;
                C20594f.C20595a aVar2 = this.f64807aa;
                if (aVar2 != null) {
                    this.f64810ad = aVar2.toString();
                } else {
                    String str3 = this.f64806Z;
                    if (str3 != null) {
                        this.f64810ad = str3;
                    } else {
                        this.f64810ad = null;
                    }
                }
                if (this.f64810ad == null) {
                    this.f64802V.m5040l().m5698e(C20552k.f63547bP);
                } else {
                    this.f64802V.m5040l().m5720a(C20552k.f63547bP, this.f64810ad);
                }
            }
        }
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: a */
    public void mo4055a(int i) {
        if (!mo4040h() && !this.f64802V.m5068B()) {
            long j = i;
            this.f64802V.f64238h.mo5765a(j);
            if (i > 0) {
                this.f64802V.m5040l().m5731a("Content-Length", j);
                if (!this.f64802V.f64238h.mo5750u()) {
                    return;
                }
                if (this.f64811ae == 2) {
                    this.f64812af.close();
                } else if (this.f64811ae == 1) {
                    try {
                        mo4045c().close();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m4054a(long j) {
        if (!mo4040h() && !this.f64802V.m5068B()) {
            this.f64802V.f64238h.mo5765a(j);
            this.f64802V.m5040l().m5731a("Content-Length", j);
        }
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: b */
    public void mo4046b(String str) {
        if (!mo4040h() && !this.f64802V.m5068B()) {
            if (str == null) {
                if (this.f64805Y == null) {
                    this.f64808ab = null;
                }
                this.f64806Z = null;
                this.f64807aa = null;
                this.f64810ad = null;
                this.f64802V.m5040l().m5698e(C20552k.f63547bP);
                return;
            }
            int indexOf = str.indexOf(59);
            if (indexOf > 0) {
                this.f64806Z = str.substring(0, indexOf).trim();
                this.f64807aa = C20560r.f63811o.m5432a(this.f64806Z);
                int i = indexOf + 1;
                int indexOf2 = str.indexOf("charset=", i);
                if (indexOf2 >= 0) {
                    this.f64809ac = true;
                    int i2 = indexOf2 + 8;
                    int indexOf3 = str.indexOf(32, i2);
                    if (this.f64811ae == 2) {
                        if ((indexOf2 == i && indexOf3 < 0) || (indexOf2 == indexOf + 2 && indexOf3 < 0 && str.charAt(i) == ' ')) {
                            C20594f.C20595a aVar = this.f64807aa;
                            if (aVar != null) {
                                C20594f.C20595a a = aVar.m5421a((Object) this.f64808ab);
                                if (a != null) {
                                    this.f64810ad = a.toString();
                                    this.f64802V.m5040l().m5719a(C20552k.f63547bP, a);
                                    return;
                                }
                                this.f64810ad = this.f64806Z + ";charset=" + this.f64808ab;
                                this.f64802V.m5040l().m5720a(C20552k.f63547bP, this.f64810ad);
                                return;
                            }
                            this.f64810ad = this.f64806Z + ";charset=" + this.f64808ab;
                            this.f64802V.m5040l().m5720a(C20552k.f63547bP, this.f64810ad);
                        } else if (indexOf3 < 0) {
                            this.f64810ad = str.substring(0, indexOf2) + ";charset=" + C20966r.m3014a(this.f64808ab, ";= ");
                            this.f64802V.m5040l().m5720a(C20552k.f63547bP, this.f64810ad);
                        } else {
                            this.f64810ad = str.substring(0, indexOf2) + str.substring(indexOf3) + ";charset=" + C20966r.m3014a(this.f64808ab, ";= ");
                            this.f64802V.m5040l().m5720a(C20552k.f63547bP, this.f64810ad);
                        }
                    } else if ((indexOf2 == i && indexOf3 < 0) || (indexOf2 == indexOf + 2 && indexOf3 < 0 && str.charAt(i) == ' ')) {
                        this.f64807aa = C20560r.f63811o.m5432a(this.f64806Z);
                        this.f64808ab = C20966r.m3007c(str.substring(i2));
                        C20594f.C20595a aVar2 = this.f64807aa;
                        if (aVar2 != null) {
                            C20594f.C20595a a2 = aVar2.m5421a((Object) this.f64808ab);
                            if (a2 != null) {
                                this.f64810ad = a2.toString();
                                this.f64802V.m5040l().m5719a(C20552k.f63547bP, a2);
                                return;
                            }
                            this.f64810ad = str;
                            this.f64802V.m5040l().m5720a(C20552k.f63547bP, this.f64810ad);
                            return;
                        }
                        this.f64810ad = str;
                        this.f64802V.m5040l().m5720a(C20552k.f63547bP, this.f64810ad);
                    } else if (indexOf3 > 0) {
                        this.f64808ab = C20966r.m3007c(str.substring(i2, indexOf3));
                        this.f64810ad = str;
                        this.f64802V.m5040l().m5720a(C20552k.f63547bP, this.f64810ad);
                    } else {
                        this.f64808ab = C20966r.m3007c(str.substring(i2));
                        this.f64810ad = str;
                        this.f64802V.m5040l().m5720a(C20552k.f63547bP, this.f64810ad);
                    }
                } else {
                    this.f64807aa = null;
                    if (this.f64808ab != null) {
                        str = str + ";charset=" + C20966r.m3014a(this.f64808ab, ";= ");
                    }
                    this.f64810ad = str;
                    this.f64802V.m5040l().m5720a(C20552k.f63547bP, this.f64810ad);
                }
            } else {
                this.f64806Z = str;
                this.f64807aa = C20560r.f63811o.m5432a(this.f64806Z);
                String str2 = this.f64808ab;
                if (str2 != null) {
                    C20594f.C20595a aVar3 = this.f64807aa;
                    if (aVar3 != null) {
                        C20594f.C20595a a3 = aVar3.m5421a((Object) str2);
                        if (a3 != null) {
                            this.f64810ad = a3.toString();
                            this.f64802V.m5040l().m5719a(C20552k.f63547bP, a3);
                            return;
                        }
                        this.f64810ad = this.f64806Z + ";charset=" + C20966r.m3014a(this.f64808ab, ";= ");
                        this.f64802V.m5040l().m5720a(C20552k.f63547bP, this.f64810ad);
                        return;
                    }
                    this.f64810ad = str + ";charset=" + C20966r.m3014a(this.f64808ab, ";= ");
                    this.f64802V.m5040l().m5720a(C20552k.f63547bP, this.f64810ad);
                    return;
                }
                C20594f.C20595a aVar4 = this.f64807aa;
                if (aVar4 != null) {
                    this.f64810ad = aVar4.toString();
                    this.f64802V.m5040l().m5719a(C20552k.f63547bP, this.f64807aa);
                    return;
                }
                this.f64810ad = str;
                this.f64802V.m5040l().m5720a(C20552k.f63547bP, this.f64810ad);
            }
        }
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: b */
    public void mo4047b(int i) {
        if (mo4040h() || m4029u() > 0) {
            throw new IllegalStateException("Committed or content written");
        }
        this.f64802V.m5069A().mo5768a(i);
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: e */
    public int mo4043e() {
        return this.f64802V.m5069A().mo5756g();
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: f */
    public void mo4042f() throws IOException {
        this.f64802V.m5031z();
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: i */
    public void mo4039i() {
        mo4041g();
        m4032r();
        this.f64803W = 200;
        this.f64804X = null;
        C20538h l = this.f64802V.m5040l();
        l.m5704d();
        String b = this.f64802V.m5041k().m5713b(C20552k.f63532bA);
        if (b != null) {
            String[] split = b.split(C16737c.f52602r);
            for (int i = 0; split != null && i < split.length; i++) {
                C20594f.C20595a a = C20551j.f63448w.m5432a(split[0].trim());
                if (a != null) {
                    int C = a.m5422C();
                    if (C == 1) {
                        l.m5719a(C20552k.f63532bA, C20551j.f63449x);
                    } else if (C != 5) {
                        if (C == 8) {
                            l.m5720a(C20552k.f63532bA, "TE");
                        }
                    } else if (C20559q.f63753b.equalsIgnoreCase(this.f64802V.m5038n().mo4129h())) {
                        l.m5720a(C20552k.f63532bA, C20551j.f63430e);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m4049a(boolean z) {
        if (!z) {
            mo4039i();
            return;
        }
        C20538h l = this.f64802V.m5040l();
        ArrayList arrayList = new ArrayList(5);
        Enumeration<String> e = l.m5699e(C20552k.f63511ag);
        while (e.hasMoreElements()) {
            arrayList.add(e.nextElement());
        }
        mo4039i();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            l.m5707c(C20552k.f63511ag, (String) it2.next());
        }
    }

    /* renamed from: r */
    public void m4032r() {
        mo4041g();
        this.f64812af = null;
        this.f64811ae = 0;
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: g */
    public void mo4041g() {
        if (!mo4040h()) {
            this.f64802V.m5069A().mo5757f();
            return;
        }
        throw new IllegalStateException("Committed");
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: h */
    public boolean mo4040h() {
        return this.f64802V.m5034u();
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: a */
    public void mo4052a(Locale locale) {
        String a;
        if (locale != null && !mo4040h() && !this.f64802V.m5068B()) {
            this.f64805Y = locale;
            this.f64802V.m5040l().m5720a(C20552k.f63543bL, locale.toString().replace('_', '-'));
            if (!this.f64809ac && this.f64811ae == 0 && this.f64802V.m5038n().m4165ac() != null && (a = this.f64802V.m5038n().m4165ac().m4416s().m4505a(locale)) != null && a.length() > 0) {
                this.f64808ab = a;
                String b = mo4048b();
                if (b != null) {
                    this.f64808ab = a;
                    int indexOf = b.indexOf(59);
                    if (indexOf < 0) {
                        this.f64806Z = b;
                        this.f64810ad = b + ";charset=" + a;
                    } else {
                        this.f64806Z = b.substring(0, indexOf);
                        String str = this.f64806Z + ";charset=" + a;
                        this.f64806Z = str;
                        this.f64810ad = str;
                    }
                    this.f64807aa = C20560r.f63811o.m5432a(this.f64806Z);
                    this.f64802V.m5040l().m5720a(C20552k.f63547bP, this.f64810ad);
                }
            }
        }
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: j */
    public Locale mo4038j() {
        Locale locale = this.f64805Y;
        return locale == null ? Locale.getDefault() : locale;
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: T_ */
    public int mo3964T_() {
        return this.f64803W;
    }

    /* renamed from: s */
    public String m4031s() {
        return this.f64804X;
    }

    /* renamed from: t */
    public void m4030t() throws IOException {
        this.f64802V.m5032y();
    }

    /* renamed from: u */
    public long m4029u() {
        AbstractC20675b bVar = this.f64802V;
        if (bVar == null || bVar.m5069A() == null) {
            return -1L;
        }
        return this.f64802V.m5069A().mo5749x();
    }

    /* renamed from: v */
    public C20538h m4028v() {
        return this.f64802V.m5040l();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("HTTP/1.1 ");
        sb.append(this.f64803W);
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        String str = this.f64804X;
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append(System.getProperty("line.separator"));
        sb.append(this.f64802V.m5040l().toString());
        return sb.toString();
    }

    /* renamed from: org.eclipse.jetty.server.v$a */
    /* loaded from: classes.dex */
    private static class C20809a extends ServletOutputStream {
        @Override // javax.servlet.ServletOutputStream
        /* renamed from: a */
        public void mo4027a(String str) throws IOException {
        }

        @Override // javax.servlet.ServletOutputStream
        /* renamed from: b */
        public void mo4026b(String str) throws IOException {
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
        }

        private C20809a() {
        }
    }
}
