package org.eclipse.jetty.servlet;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.servlet.RequestDispatcher;
import javax.servlet.Servlet;
import javax.servlet.ServletException;
import javax.servlet.UnavailableException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.http.PathMap;
import org.eclipse.jetty.server.AbstractC20675b;
import org.eclipse.jetty.server.AbstractC20789k;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.server.handler.C20751d;
import org.eclipse.jetty.server.handler.C20769l;
import org.eclipse.jetty.util.C20977w;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* loaded from: classes.dex */
public class Invoker extends HttpServlet {

    /* renamed from: a */
    private static final AbstractC20904e f64842a = C20902d.m3444a(Invoker.class);
    private C20751d _contextHandler;
    private Map.Entry _invokerEntry;
    private boolean _nonContextServlets;
    private Map _parameters;
    private C20837e _servletHandler;
    private boolean _verbose;

    @Override // javax.servlet.GenericServlet
    public void init() {
        this._contextHandler = ((C20751d.C20757f) getServletContext()).m4416s();
        AbstractC20789k J = this._contextHandler.m4366J();
        while (J != null && !(J instanceof C20837e) && (J instanceof C20769l)) {
            J = ((C20769l) J).m4366J();
        }
        this._servletHandler = (C20837e) J;
        Enumeration<String> initParameterNames = getInitParameterNames();
        while (initParameterNames.hasMoreElements()) {
            String nextElement = initParameterNames.nextElement();
            String initParameter = getInitParameter(nextElement);
            String lowerCase = initParameter.toLowerCase(Locale.ENGLISH);
            boolean z = true;
            if ("nonContextServlets".equals(nextElement)) {
                this._nonContextServlets = initParameter.length() > 0 && lowerCase.startsWith("t");
            }
            if ("verbose".equals(nextElement)) {
                if (initParameter.length() <= 0 || !lowerCase.startsWith("t")) {
                    z = false;
                }
                this._verbose = z;
            } else {
                if (this._parameters == null) {
                    this._parameters = new HashMap();
                }
                this._parameters.put(nextElement, initParameter);
            }
        }
    }

    @Override // javax.servlet.http.HttpServlet
    protected void service(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        String str;
        boolean z;
        String str2;
        C20840f fVar;
        C20840f fVar2;
        String str3 = (String) httpServletRequest.mo3907a(RequestDispatcher.f59334i);
        int i = 1;
        if (str3 == null) {
            str = httpServletRequest.mo3908O();
            z = false;
        } else {
            str = str3;
            z = true;
        }
        String str4 = (String) httpServletRequest.mo3907a(RequestDispatcher.f59333h);
        if (str4 == null) {
            str4 = httpServletRequest.mo3909F();
        }
        String str5 = str4;
        if (str5 == null || str5.length() <= 1) {
            httpServletResponse.mo3954c(404);
            return;
        }
        if (str5.charAt(0) != '/') {
            i = 0;
        }
        int indexOf = str5.indexOf(47, i);
        String substring = indexOf < 0 ? str5.substring(i) : str5.substring(i, indexOf);
        C20840f a = m3910a(this._servletHandler.m3724g(), substring);
        if (a != null) {
            if (f64842a.mo3403b()) {
                AbstractC20904e eVar = f64842a;
                eVar.mo3394c("Adding servlet mapping for named servlet:" + substring + C16737c.f52579I + C20977w.m2928a(str, substring) + "/*", new Object[0]);
            }
            C20844g gVar = new C20844g();
            gVar.m3655b(substring);
            gVar.m3659a(C20977w.m2928a(str, substring) + "/*");
            C20837e eVar2 = this._servletHandler;
            eVar2.m3739a((C20844g[]) LazyList.addToArray(eVar2.m3725f(), gVar, C20844g.class));
            str2 = substring;
            fVar = a;
        } else {
            if (substring.endsWith(".class")) {
                substring = substring.substring(0, substring.length() - 6);
            }
            if (substring == null || substring.length() == 0) {
                httpServletResponse.mo3954c(404);
                return;
            }
            synchronized (this._servletHandler) {
                this._invokerEntry = this._servletHandler.m3763a(str);
                String a2 = C20977w.m2928a(str, substring);
                PathMap.C20526a a3 = this._servletHandler.m3763a(a2);
                if (a3 == null || a3.equals(this._invokerEntry)) {
                    if (f64842a.mo3403b()) {
                        AbstractC20904e eVar3 = f64842a;
                        eVar3.mo3394c("Making new servlet=" + substring + " with path=" + a2 + "/*", new Object[0]);
                    }
                    C20837e eVar4 = this._servletHandler;
                    C20840f a4 = eVar4.m3762a(substring, a2 + "/*");
                    if (this._parameters != null) {
                        a4.m3928a(this._parameters);
                    }
                    try {
                        a4.start();
                        if (!this._nonContextServlets) {
                            Servlet v = a4.m3683v();
                            if (this._contextHandler.m4465i() != v.getClass().getClassLoader()) {
                                try {
                                    a4.stop();
                                } catch (Exception e) {
                                    f64842a.mo3390d(e);
                                }
                                AbstractC20904e eVar5 = f64842a;
                                eVar5.mo3414a("Dynamic servlet " + v + " not loaded from context " + httpServletRequest.mo3987H(), new Object[0]);
                                throw new UnavailableException("Not in context");
                            }
                        }
                        if (this._verbose && f64842a.mo3403b()) {
                            AbstractC20904e eVar6 = f64842a;
                            eVar6.mo3394c("Dynamic load '" + substring + "' at " + a2, new Object[0]);
                        }
                        fVar2 = a4;
                    } catch (Exception e2) {
                        f64842a.mo3393c(e2);
                        throw new UnavailableException(e2.toString());
                    }
                } else {
                    fVar2 = (C20840f) a3.getValue();
                }
            }
            str2 = substring;
            fVar = fVar2;
        }
        if (fVar != null) {
            fVar.m3700a(httpServletRequest instanceof C20801s ? (C20801s) httpServletRequest : AbstractC20675b.m5059a().m5038n(), new C20818a(httpServletRequest, z, str2, str, str5), httpServletResponse);
            return;
        }
        AbstractC20904e eVar7 = f64842a;
        eVar7.mo3400b("Can't find holder for servlet: " + str2, new Object[0]);
        httpServletResponse.mo3954c(404);
    }

    /* renamed from: org.eclipse.jetty.servlet.Invoker$a */
    /* loaded from: classes.dex */
    class C20818a extends HttpServletRequestWrapper {

        /* renamed from: e */
        String f64843e;

        /* renamed from: f */
        String f64844f;

        /* renamed from: g */
        boolean f64845g;

        C20818a(HttpServletRequest httpServletRequest, boolean z, String str, String str2, String str3) {
            super(httpServletRequest);
            this.f64845g = z;
            this.f64843e = C20977w.m2928a(str2, str);
            this.f64844f = str3.substring(str.length() + 1);
            if (this.f64844f.length() == 0) {
                this.f64844f = null;
            }
        }

        @Override // javax.servlet.http.HttpServletRequestWrapper, javax.servlet.http.HttpServletRequest
        /* renamed from: O */
        public String mo3908O() {
            if (this.f64845g) {
                return super.mo3908O();
            }
            return this.f64843e;
        }

        @Override // javax.servlet.http.HttpServletRequestWrapper, javax.servlet.http.HttpServletRequest
        /* renamed from: F */
        public String mo3909F() {
            if (this.f64845g) {
                return super.mo3909F();
            }
            return this.f64844f;
        }

        @Override // javax.servlet.ServletRequestWrapper, javax.servlet.ServletRequest
        /* renamed from: a */
        public Object mo3907a(String str) {
            if (this.f64845g) {
                if (str.equals(RequestDispatcher.f59331f)) {
                    return C20977w.m2928a(C20977w.m2928a(mo3987H(), this.f64843e), this.f64844f);
                }
                if (str.equals(RequestDispatcher.f59333h)) {
                    return this.f64844f;
                }
                if (str.equals(RequestDispatcher.f59334i)) {
                    return this.f64843e;
                }
            }
            return super.mo3907a(str);
        }
    }

    /* renamed from: a */
    private C20840f m3910a(C20840f[] fVarArr, String str) {
        C20840f fVar = null;
        if (fVarArr == null) {
            return null;
        }
        for (int i = 0; fVar == null && i < fVarArr.length; i++) {
            if (fVarArr[i].m3925b().equals(str)) {
                fVar = fVarArr[i];
            }
        }
        return fVar;
    }
}
