package org.eclipse.jetty.servlet;

import android.support.p014f.C0460a;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.util.Enumeration;
import java.util.List;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.UnavailableException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.http.AbstractC20535f;
import org.eclipse.jetty.http.C20538h;
import org.eclipse.jetty.http.C20551j;
import org.eclipse.jetty.http.C20552k;
import org.eclipse.jetty.http.C20560r;
import org.eclipse.jetty.http.PathMap;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.C20599j;
import org.eclipse.jetty.p561io.C20615u;
import org.eclipse.jetty.server.AbstractC20675b;
import org.eclipse.jetty.server.AbstractC20741h;
import org.eclipse.jetty.server.AbstractC20789k;
import org.eclipse.jetty.server.C20792n;
import org.eclipse.jetty.server.C20794p;
import org.eclipse.jetty.server.C20805u;
import org.eclipse.jetty.server.C20808v;
import org.eclipse.jetty.server.handler.C20751d;
import org.eclipse.jetty.server.p565c.AbstractC20690d;
import org.eclipse.jetty.server.p568e.AbstractC20722c;
import org.eclipse.jetty.util.C20950k;
import org.eclipse.jetty.util.C20963o;
import org.eclipse.jetty.util.C20966r;
import org.eclipse.jetty.util.C20977w;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p576e.AbstractC20925e;
import org.eclipse.jetty.util.p576e.AbstractC20927g;
import org.eclipse.jetty.util.p576e.C20921b;
import org.eclipse.jetty.util.p576e.C20926f;

/* loaded from: classes.dex */
public class DefaultServlet extends HttpServlet implements AbstractC20927g {

    /* renamed from: a */
    private static final AbstractC20904e f64827a = C20902d.m3444a(DefaultServlet.class);
    private static final long serialVersionUID = 4930458713846881193L;
    private C20805u _cache;
    private C20599j _cacheControl;
    private C20751d _contextHandler;
    private C20840f _defaultHolder;
    private C20560r _mimeTypes;
    private String _relativeResourceBase;
    private AbstractC20925e _resourceBase;
    private ServletContext _servletContext;
    private C20837e _servletHandler;
    private AbstractC20925e _stylesheet;
    private String[] _welcomes;
    private boolean _acceptRanges = true;
    private boolean _dirAllowed = true;
    private boolean _welcomeServlets = false;
    private boolean _welcomeExactServlets = false;
    private boolean _redirectWelcome = false;
    private boolean _gzip = true;
    private boolean _pathInfoOnly = false;
    private boolean _etags = false;
    private boolean _useFileMappedBuffer = false;

    @Override // javax.servlet.GenericServlet
    public void init() throws UnavailableException {
        C20840f[] g;
        this._servletContext = getServletContext();
        this._contextHandler = initContextHandler(this._servletContext);
        this._mimeTypes = this._contextHandler.m4521B();
        this._welcomes = this._contextHandler.m4520C();
        if (this._welcomes == null) {
            this._welcomes = new String[]{"index.html", "index.jsp"};
        }
        this._acceptRanges = m3933a("acceptRanges", this._acceptRanges);
        this._dirAllowed = m3933a("dirAllowed", this._dirAllowed);
        this._redirectWelcome = m3933a("redirectWelcome", this._redirectWelcome);
        this._gzip = m3933a("gzip", this._gzip);
        this._pathInfoOnly = m3933a("pathInfoOnly", this._pathInfoOnly);
        if ("exact".equals(getInitParameter("welcomeServlets"))) {
            this._welcomeExactServlets = true;
            this._welcomeServlets = false;
        } else {
            this._welcomeServlets = m3933a("welcomeServlets", this._welcomeServlets);
        }
        if (getInitParameter(C16737c.f52594j) != null) {
            this._contextHandler.m4481d(m3933a(C16737c.f52594j, false));
        }
        boolean A = this._contextHandler.m4522A();
        if (A || C20921b.m3363j()) {
            if (A) {
                this._servletContext.mo4424i("Aliases are enabled! Security constraints may be bypassed!!!");
            }
            this._useFileMappedBuffer = m3933a("useFileMappedBuffer", this._useFileMappedBuffer);
            this._relativeResourceBase = getInitParameter("relativeResourceBase");
            String initParameter = getInitParameter("resourceBase");
            if (initParameter != null) {
                if (this._relativeResourceBase == null) {
                    try {
                        this._resourceBase = this._contextHandler.m4460k(initParameter);
                    } catch (Exception e) {
                        f64827a.mo3415a(C20902d.f65082a, e);
                        throw new UnavailableException(e.toString());
                    }
                } else {
                    throw new UnavailableException("resourceBase & relativeResourceBase");
                }
            }
            String initParameter2 = getInitParameter("stylesheet");
            if (initParameter2 != null) {
                try {
                    this._stylesheet = AbstractC20925e.m3345c(initParameter2);
                    if (!this._stylesheet.mo3330a()) {
                        f64827a.mo3414a("!" + initParameter2, new Object[0]);
                        this._stylesheet = null;
                    }
                } catch (Exception e2) {
                    f64827a.mo3414a(e2.toString(), new Object[0]);
                    f64827a.mo3393c(e2);
                }
            }
            if (this._stylesheet == null) {
                this._stylesheet = AbstractC20925e.m3353a(getClass().getResource("/jetty-dir.css"));
            }
            String initParameter3 = getInitParameter("cacheControl");
            if (initParameter3 != null) {
                this._cacheControl = new C20599j(initParameter3);
            }
            String initParameter4 = getInitParameter("resourceCache");
            int a = m3934a("maxCacheSize", -2);
            int a2 = m3934a("maxCachedFileSize", -2);
            int a3 = m3934a("maxCachedFiles", -2);
            if (initParameter4 != null) {
                if (!(a == -1 && a2 == -2 && a3 == -2)) {
                    f64827a.mo3394c("ignoring resource cache configuration, using resourceCache attribute", new Object[0]);
                }
                if (this._relativeResourceBase == null && this._resourceBase == null) {
                    this._cache = (C20805u) this._servletContext.mo4419l(initParameter4);
                    f64827a.mo3394c("Cache {}={}", initParameter4, this._cache);
                } else {
                    throw new UnavailableException("resourceCache specified with resource bases");
                }
            }
            this._etags = m3933a("etags", this._etags);
            try {
                if (this._cache == null && a3 > 0) {
                    this._cache = new C20805u(null, this, this._mimeTypes, this._useFileMappedBuffer, this._etags);
                    if (a > 0) {
                        this._cache.m4086b(a);
                    }
                    if (a2 >= -1) {
                        this._cache.m4093a(a2);
                    }
                    if (a3 >= -1) {
                        this._cache.m4082c(a3);
                    }
                }
                this._servletHandler = (C20837e) this._contextHandler.mo4257b((Class<AbstractC20789k>) C20837e.class);
                for (C20840f fVar : this._servletHandler.m3724g()) {
                    if (fVar.m3682w() == this) {
                        this._defaultHolder = fVar;
                    }
                }
                if (f64827a.mo3403b()) {
                    f64827a.mo3394c("resource base = " + this._resourceBase, new Object[0]);
                }
            } catch (Exception e3) {
                f64827a.mo3415a(C20902d.f65082a, e3);
                throw new UnavailableException(e3.toString());
            }
        } else {
            throw new IllegalStateException("Alias checking disabled");
        }
    }

    protected C20751d initContextHandler(ServletContext servletContext) {
        if (C20751d.m4513a() != null) {
            return C20751d.m4513a().m4416s();
        }
        if (servletContext instanceof C20751d.C20757f) {
            return ((C20751d.C20757f) servletContext).m4416s();
        }
        throw new IllegalArgumentException("The servletContext " + servletContext + ConstantUtils.PLACEHOLDER_STR_ONE + servletContext.getClass().getName() + " is not " + C20751d.C20757f.class.getName());
    }

    @Override // javax.servlet.GenericServlet, javax.servlet.ServletConfig
    public String getInitParameter(String str) {
        ServletContext servletContext = getServletContext();
        String k = servletContext.mo4420k("org.eclipse.jetty.servlet.Default." + str);
        return k == null ? super.getInitParameter(str) : k;
    }

    /* renamed from: a */
    private boolean m3933a(String str, boolean z) {
        String initParameter = getInitParameter(str);
        return (initParameter == null || initParameter.length() == 0) ? z : initParameter.startsWith("t") || initParameter.startsWith(C0460a.f1912er) || initParameter.startsWith("y") || initParameter.startsWith("Y") || initParameter.startsWith("1");
    }

    /* renamed from: a */
    private int m3934a(String str, int i) {
        String initParameter = getInitParameter(str);
        if (initParameter == null) {
            initParameter = getInitParameter(str);
        }
        return (initParameter == null || initParameter.length() <= 0) ? i : Integer.parseInt(initParameter);
    }

    @Override // org.eclipse.jetty.util.p576e.AbstractC20927g
    public AbstractC20925e getResource(String str) {
        String str2 = this._relativeResourceBase;
        if (str2 != null) {
            str = C20977w.m2928a(str2, str);
        }
        AbstractC20925e eVar = null;
        try {
            if (this._resourceBase != null) {
                eVar = this._resourceBase.mo3329a(str);
            } else {
                eVar = this._contextHandler.m4507a(this._servletContext.mo4433d(str));
            }
            if (f64827a.mo3403b()) {
                AbstractC20904e eVar2 = f64827a;
                eVar2.mo3394c("Resource " + str + "=" + eVar, new Object[0]);
            }
        } catch (IOException e) {
            f64827a.mo3390d(e);
        }
        return ((eVar == null || !eVar.mo3330a()) && str.endsWith("/jetty-dir.css")) ? this._stylesheet : eVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
        if (m3932a(r7) == false) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02dc A[Catch: all -> 0x0305, IllegalArgumentException -> 0x0307, TRY_LEAVE, TryCatch #10 {IllegalArgumentException -> 0x0307, all -> 0x0305, blocks: (B:71:0x0107, B:73:0x010f, B:77:0x0131, B:79:0x013f, B:82:0x0147, B:85:0x014f, B:87:0x0157, B:89:0x015d, B:91:0x016c, B:93:0x0172, B:94:0x0186, B:96:0x019b, B:110:0x01e7, B:112:0x01ed, B:115:0x01f7, B:117:0x01fd, B:119:0x020c, B:121:0x0215, B:123:0x021b, B:124:0x0242, B:125:0x0255, B:127:0x025b, B:129:0x0261, B:130:0x0266, B:131:0x0270, B:141:0x0299, B:142:0x029d, B:155:0x02d6, B:157:0x02dc, B:163:0x02ee, B:164:0x0304, B:143:0x029e, B:145:0x02a8, B:146:0x02ac, B:147:0x02af, B:149:0x02b5, B:151:0x02bb, B:152:0x02c3, B:153:0x02d1), top: B:198:0x0107 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02ee A[Catch: all -> 0x0305, IllegalArgumentException -> 0x0307, TRY_ENTER, TryCatch #10 {IllegalArgumentException -> 0x0307, all -> 0x0305, blocks: (B:71:0x0107, B:73:0x010f, B:77:0x0131, B:79:0x013f, B:82:0x0147, B:85:0x014f, B:87:0x0157, B:89:0x015d, B:91:0x016c, B:93:0x0172, B:94:0x0186, B:96:0x019b, B:110:0x01e7, B:112:0x01ed, B:115:0x01f7, B:117:0x01fd, B:119:0x020c, B:121:0x0215, B:123:0x021b, B:124:0x0242, B:125:0x0255, B:127:0x025b, B:129:0x0261, B:130:0x0266, B:131:0x0270, B:141:0x0299, B:142:0x029d, B:155:0x02d6, B:157:0x02dc, B:163:0x02ee, B:164:0x0304, B:143:0x029e, B:145:0x02a8, B:146:0x02ac, B:147:0x02af, B:149:0x02b5, B:151:0x02bb, B:152:0x02c3, B:153:0x02d1), top: B:198:0x0107 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x031d A[Catch: all -> 0x0332, TRY_LEAVE, TryCatch #9 {all -> 0x0332, blocks: (B:173:0x0310, B:175:0x031d), top: B:189:0x0310 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x010f A[Catch: all -> 0x0305, IllegalArgumentException -> 0x0307, TryCatch #10 {IllegalArgumentException -> 0x0307, all -> 0x0305, blocks: (B:71:0x0107, B:73:0x010f, B:77:0x0131, B:79:0x013f, B:82:0x0147, B:85:0x014f, B:87:0x0157, B:89:0x015d, B:91:0x016c, B:93:0x0172, B:94:0x0186, B:96:0x019b, B:110:0x01e7, B:112:0x01ed, B:115:0x01f7, B:117:0x01fd, B:119:0x020c, B:121:0x0215, B:123:0x021b, B:124:0x0242, B:125:0x0255, B:127:0x025b, B:129:0x0261, B:130:0x0266, B:131:0x0270, B:141:0x0299, B:142:0x029d, B:155:0x02d6, B:157:0x02dc, B:163:0x02ee, B:164:0x0304, B:143:0x029e, B:145:0x02a8, B:146:0x02ac, B:147:0x02af, B:149:0x02b5, B:151:0x02bb, B:152:0x02c3, B:153:0x02d1), top: B:198:0x0107 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014d  */
    @Override // javax.servlet.http.HttpServlet
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void doGet(javax.servlet.http.HttpServletRequest r17, javax.servlet.http.HttpServletResponse r18) throws javax.servlet.ServletException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 835
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.servlet.DefaultServlet.doGet(javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse):void");
    }

    /* renamed from: a */
    private boolean m3932a(Enumeration<String> enumeration) {
        return enumeration != null && enumeration.hasMoreElements();
    }

    @Override // javax.servlet.http.HttpServlet
    protected void doPost(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        doGet(httpServletRequest, httpServletResponse);
    }

    @Override // javax.servlet.http.HttpServlet
    protected void doTrace(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        httpServletResponse.mo3954c(405);
    }

    @Override // javax.servlet.http.HttpServlet
    protected void doOptions(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        httpServletResponse.mo3960a("Allow", "GET,HEAD,POST,OPTIONS");
    }

    /* renamed from: a */
    private String m3935a(String str) throws MalformedURLException, IOException {
        PathMap.C20526a a;
        String str2 = null;
        if (this._welcomes == null) {
            return null;
        }
        int i = 0;
        while (true) {
            String[] strArr = this._welcomes;
            if (i >= strArr.length) {
                return str2;
            }
            String a2 = C20977w.m2928a(str, strArr[i]);
            AbstractC20925e resource = getResource(a2);
            if (resource != null && resource.mo3330a()) {
                return this._welcomes[i];
            }
            if ((this._welcomeServlets || this._welcomeExactServlets) && str2 == null && (a = this._servletHandler.m3763a(a2)) != null && a.getValue() != this._defaultHolder && (this._welcomeServlets || (this._welcomeExactServlets && a.getKey().equals(a2)))) {
                str2 = a2;
            }
            i++;
        }
    }

    protected boolean passConditionalHeaders(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, AbstractC20925e eVar, AbstractC20535f fVar) throws IOException {
        AbstractC20592e b;
        boolean z;
        try {
            if (!httpServletRequest.mo3989E().equals("HEAD")) {
                if (this._etags) {
                    String i = httpServletRequest.mo3969i("If-Match");
                    if (i != null) {
                        if (fVar == null || fVar.mo4066e() == null) {
                            z = false;
                        } else {
                            C20966r rVar = new C20966r(i, ", ", false, true);
                            z = false;
                            while (!z && rVar.hasMoreTokens()) {
                                if (fVar.mo4066e().toString().equals(rVar.nextToken())) {
                                    z = true;
                                }
                            }
                        }
                        if (!z) {
                            C20808v a = C20808v.m4051a(httpServletResponse);
                            a.m4049a(true);
                            a.mo3952d(412);
                            return false;
                        }
                    }
                    String i2 = httpServletRequest.mo3969i("If-None-Match");
                    if (!(i2 == null || fVar == null || fVar.mo4066e() == null)) {
                        if (fVar.mo4066e().toString().equals(httpServletRequest.mo3907a("o.e.j.s.GzipFilter.ETag"))) {
                            C20808v a2 = C20808v.m4051a(httpServletResponse);
                            a2.m4049a(true);
                            a2.mo3952d(304);
                            a2.m4028v().m5720a(C20552k.f63603cp, i2);
                            return false;
                        } else if (fVar.mo4066e().toString().equals(i2)) {
                            C20808v a3 = C20808v.m4051a(httpServletResponse);
                            a3.m4049a(true);
                            a3.mo3952d(304);
                            a3.m4028v().m5719a(C20552k.f63603cp, fVar.mo4066e());
                            return false;
                        } else {
                            C20966r rVar2 = new C20966r(i2, ", ", false, true);
                            while (rVar2.hasMoreTokens()) {
                                if (fVar.mo4066e().toString().equals(rVar2.nextToken())) {
                                    C20808v a4 = C20808v.m4051a(httpServletResponse);
                                    a4.m4049a(true);
                                    a4.mo3952d(304);
                                    a4.m4028v().m5719a(C20552k.f63603cp, fVar.mo4066e());
                                    return false;
                                }
                            }
                            return true;
                        }
                    }
                }
                String i3 = httpServletRequest.mo3969i("If-Modified-Since");
                if (i3 != null) {
                    C20808v a5 = C20808v.m4051a(httpServletResponse);
                    if (fVar == null || (b = fVar.mo4069b()) == null || !i3.equals(b.toString())) {
                        long h = httpServletRequest.mo3970h("If-Modified-Since");
                        if (h != -1 && eVar.mo3327b() / 1000 <= h / 1000) {
                            a5.m4049a(true);
                            a5.mo3952d(304);
                            if (this._etags) {
                                a5.m4028v().m5711b(C20552k.f63603cp, fVar.mo4066e());
                            }
                            a5.mo4042f();
                            return false;
                        }
                    } else {
                        a5.m4049a(true);
                        a5.mo3952d(304);
                        if (this._etags) {
                            a5.m4028v().m5711b(C20552k.f63603cp, fVar.mo4066e());
                        }
                        a5.mo4042f();
                        return false;
                    }
                }
                long h2 = httpServletRequest.mo3970h("If-Unmodified-Since");
                if (h2 != -1 && eVar.mo3327b() / 1000 > h2 / 1000) {
                    httpServletResponse.mo3954c(412);
                    return false;
                }
            }
            return true;
        } catch (IllegalArgumentException e) {
            if (!httpServletResponse.mo4040h()) {
                httpServletResponse.mo3963a(400, e.getMessage());
            }
            throw e;
        }
    }

    protected void sendDirectory(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, AbstractC20925e eVar, String str) throws IOException {
        if (!this._dirAllowed) {
            httpServletResponse.mo3954c(403);
            return;
        }
        String a = C20977w.m2928a(httpServletRequest.mo3982M(), "/");
        AbstractC20925e eVar2 = this._resourceBase;
        if (eVar2 != null) {
            if (eVar2 instanceof C20926f) {
                eVar = eVar2.mo3329a(str);
            }
        } else if (this._contextHandler.m4449y() instanceof C20926f) {
            eVar = this._contextHandler.m4449y().mo3329a(str);
        }
        boolean z = true;
        if (str.length() <= 1) {
            z = false;
        }
        String b = eVar.m3348b(a, z);
        if (b == null) {
            httpServletResponse.mo3963a(403, "No directory");
            return;
        }
        byte[] bytes = b.getBytes("UTF-8");
        httpServletResponse.mo4046b("text/html; charset=UTF-8");
        httpServletResponse.mo4055a(bytes.length);
        httpServletResponse.mo4045c().write(bytes);
    }

    protected void sendData(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, boolean z, AbstractC20925e eVar, AbstractC20535f fVar, Enumeration enumeration) throws IOException {
        boolean z2;
        long j;
        boolean z3;
        OutputStream outputStream;
        if (fVar == null) {
            j = eVar.mo3324d();
            z2 = false;
        } else {
            AbstractC20741h j2 = AbstractC20675b.m5059a().m5042j();
            z2 = (j2 instanceof AbstractC20690d) && ((AbstractC20690d) j2).mo4949ag() && !(j2 instanceof AbstractC20722c);
            j = fVar.mo4064g();
        }
        try {
            outputStream = httpServletResponse.mo4045c();
            z3 = outputStream instanceof C20792n ? ((C20792n) outputStream).m4252c() : AbstractC20675b.m5059a().m5069A().mo5751t();
        } catch (IllegalStateException unused) {
            outputStream = new C20615u(httpServletResponse.mo4044d());
            z3 = true;
        }
        long j3 = -1;
        if (enumeration != null && enumeration.hasMoreElements() && j >= 0) {
            List a = C20794p.m4245a(enumeration, j);
            if (a == null || a.size() == 0) {
                writeHeaders(httpServletResponse, fVar, j);
                httpServletResponse.mo3952d(416);
                httpServletResponse.mo3960a("Content-Range", C20794p.m4240e(j));
                eVar.m3358a(outputStream, 0L, j);
            } else if (a.size() == 1) {
                C20794p pVar = (C20794p) a.get(0);
                long c = pVar.m4242c(j);
                writeHeaders(httpServletResponse, fVar, c);
                httpServletResponse.mo3952d(206);
                httpServletResponse.mo3960a("Content-Range", pVar.m4241d(j));
                eVar.m3358a(outputStream, pVar.m4246a(j), c);
            } else {
                writeHeaders(httpServletResponse, fVar, -1L);
                String obj = fVar.mo4070a() == null ? null : fVar.mo4070a().toString();
                if (obj == null) {
                    AbstractC20904e eVar2 = f64827a;
                    eVar2.mo3414a("Unknown mimetype for " + httpServletRequest.mo3982M(), new Object[0]);
                }
                C20963o oVar = new C20963o(outputStream);
                httpServletResponse.mo3952d(206);
                String str = httpServletRequest.mo3969i(C20552k.f63465N) != null ? "multipart/x-byteranges; boundary=" : "multipart/byteranges; boundary=";
                httpServletResponse.mo4046b(str + oVar.m3030a());
                InputStream f = eVar.mo3322f();
                String[] strArr = new String[a.size()];
                int i = 0;
                int i2 = 0;
                while (i < a.size()) {
                    C20794p pVar2 = (C20794p) a.get(i);
                    strArr[i] = pVar2.m4241d(j);
                    i2 = (int) (i2 + (i > 0 ? 2 : 0) + 2 + oVar.m3030a().length() + 2 + (obj == null ? 0 : 14 + obj.length()) + 2 + 13 + 2 + strArr[i].length() + 2 + 2 + (pVar2.m4243b(j) - pVar2.m4246a(j)) + 1);
                    i++;
                }
                httpServletResponse.mo4055a(i2 + oVar.m3030a().length() + 4 + 2 + 2);
                long j4 = 0;
                for (int i3 = 0; i3 < a.size(); i3++) {
                    C20794p pVar3 = (C20794p) a.get(i3);
                    oVar.m3028a(obj, new String[]{"Content-Range: " + strArr[i3]});
                    long a2 = pVar3.m4246a(j);
                    long c2 = pVar3.m4242c(j);
                    if (f != null) {
                        if (a2 < j4) {
                            f.close();
                            f = eVar.mo3322f();
                            j4 = 0;
                        }
                        if (j4 < a2) {
                            f.skip(a2 - j4);
                            j4 = a2;
                        }
                        C20950k.m3093a(f, oVar, c2);
                        j4 += c2;
                    } else {
                        eVar.m3358a(oVar, a2, c2);
                    }
                }
                if (f != null) {
                    f.close();
                }
                oVar.close();
            }
        } else if (z) {
            eVar.m3358a(outputStream, 0L, j);
        } else if (fVar == null || z3 || !(outputStream instanceof C20792n)) {
            if (!z3) {
                j3 = j;
            }
            writeHeaders(httpServletResponse, fVar, j3);
            AbstractC20592e c3 = fVar == null ? null : fVar.mo4068c();
            if (c3 != null) {
                c3.mo5406a(outputStream);
            } else {
                eVar.m3358a(outputStream, 0L, j);
            }
        } else if (httpServletResponse instanceof C20808v) {
            writeOptionHeaders(((C20808v) httpServletResponse).m4028v());
            ((AbstractC20675b.C20677a) outputStream).m5029a(fVar);
        } else {
            AbstractC20592e d = z2 ? fVar.mo4067d() : fVar.mo4068c();
            if (d != null) {
                writeHeaders(httpServletResponse, fVar, j);
                ((AbstractC20675b.C20677a) outputStream).m5029a((Object) d);
                return;
            }
            writeHeaders(httpServletResponse, fVar, j);
            eVar.m3358a(outputStream, 0L, j);
        }
    }

    protected void writeHeaders(HttpServletResponse httpServletResponse, AbstractC20535f fVar, long j) throws IOException {
        if (fVar.mo4070a() != null && httpServletResponse.mo4048b() == null) {
            httpServletResponse.mo4046b(fVar.mo4070a().toString());
        }
        if (httpServletResponse instanceof C20808v) {
            C20808v vVar = (C20808v) httpServletResponse;
            C20538h v = vVar.m4028v();
            if (fVar.mo4069b() != null) {
                v.m5719a(C20552k.f63549bR, fVar.mo4069b());
            } else if (fVar.mo4065f() != null) {
                long b = fVar.mo4065f().mo3327b();
                if (b != -1) {
                    v.m5705c(C20552k.f63549bR, b);
                }
            }
            if (j != -1) {
                vVar.m4054a(j);
            }
            writeOptionHeaders(v);
            if (this._etags) {
                v.m5719a(C20552k.f63603cp, fVar.mo4066e());
                return;
            }
            return;
        }
        long b2 = fVar.mo4065f().mo3327b();
        if (b2 >= 0) {
            httpServletResponse.mo3961a("Last-Modified", b2);
        }
        if (j != -1) {
            if (j < 2147483647L) {
                httpServletResponse.mo4055a((int) j);
            } else {
                httpServletResponse.mo3960a("Content-Length", Long.toString(j));
            }
        }
        writeOptionHeaders(httpServletResponse);
        if (this._etags) {
            httpServletResponse.mo3960a("ETag", fVar.mo4066e().toString());
        }
    }

    protected void writeOptionHeaders(C20538h hVar) throws IOException {
        if (this._acceptRanges) {
            hVar.m5719a(C20552k.f63601cn, C20551j.f63423F);
        }
        if (this._cacheControl != null) {
            hVar.m5719a(C20552k.f63533bB, this._cacheControl);
        }
    }

    protected void writeOptionHeaders(HttpServletResponse httpServletResponse) throws IOException {
        if (this._acceptRanges) {
            httpServletResponse.mo3960a(C20552k.f63473V, C20551j.f63434i);
        }
        C20599j jVar = this._cacheControl;
        if (jVar != null) {
            httpServletResponse.mo3960a("Cache-Control", jVar.toString());
        }
    }

    @Override // javax.servlet.GenericServlet, javax.servlet.Servlet
    public void destroy() {
        C20805u uVar = this._cache;
        if (uVar != null) {
            uVar.m4074g();
        }
        super.destroy();
    }
}
