package org.eclipse.jetty.server;

import java.util.EventListener;
import java.util.Set;
import javax.servlet.SessionCookieConfig;
import javax.servlet.SessionTrackingMode;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.eclipse.jetty.http.C20537g;
import org.eclipse.jetty.server.p566d.C20716i;
import org.eclipse.jetty.util.p573b.AbstractC20896h;

/* renamed from: org.eclipse.jetty.server.aa */
/* loaded from: classes.dex */
public interface AbstractC20666aa extends AbstractC20896h {

    /* renamed from: a */
    public static final String f64207a = "org.eclipse.jetty.servlet.SessionCookie";

    /* renamed from: b */
    public static final String f64208b = "JSESSIONID";

    /* renamed from: c */
    public static final String f64209c = "org.eclipse.jetty.servlet.SessionIdPathParameterName";

    /* renamed from: d */
    public static final String f64210d = "jsessionid";

    /* renamed from: e */
    public static final String f64211e = "org.eclipse.jetty.servlet.CheckingRemoteSessionIdEncoding";

    /* renamed from: f */
    public static final String f64212f = "org.eclipse.jetty.servlet.SessionDomain";

    /* renamed from: g */
    public static final String f64213g = null;

    /* renamed from: h */
    public static final String f64214h = "org.eclipse.jetty.servlet.SessionPath";

    /* renamed from: i */
    public static final String f64215i = "org.eclipse.jetty.servlet.MaxAge";

    /* renamed from: a */
    HttpSession mo4884a(String str);

    /* renamed from: a */
    HttpSession mo4881a(HttpServletRequest httpServletRequest);

    /* renamed from: a */
    C20537g mo4878a(HttpSession httpSession, String str, boolean z);

    /* renamed from: a */
    C20537g mo4877a(HttpSession httpSession, boolean z);

    /* renamed from: a */
    void mo4806a(int i);

    /* renamed from: a */
    void mo4883a(EventListener eventListener);

    /* renamed from: a */
    void mo4882a(Set<SessionTrackingMode> set);

    /* renamed from: a */
    void mo4874a(C20716i iVar);

    /* renamed from: a */
    void mo4873a(AbstractC20814z zVar);

    /* renamed from: a */
    void mo4872a(boolean z);

    /* renamed from: a */
    boolean mo4885a();

    /* renamed from: a */
    boolean mo4879a(HttpSession httpSession);

    /* renamed from: b */
    int mo4871b();

    /* renamed from: b */
    String mo4867b(HttpSession httpSession);

    /* renamed from: b */
    void mo4869b(String str);

    /* renamed from: b */
    void mo4868b(EventListener eventListener);

    /* renamed from: c */
    String mo4861c(HttpSession httpSession);

    /* renamed from: c */
    void mo4863c();

    /* renamed from: d */
    AbstractC20814z mo4859d();

    /* renamed from: d */
    void mo4858d(HttpSession httpSession);

    @Deprecated
    /* renamed from: e */
    AbstractC20814z mo4856e();

    /* renamed from: f */
    String mo4854f();

    /* renamed from: g */
    String mo4853g();

    /* renamed from: h */
    boolean mo4852h();

    /* renamed from: i */
    boolean mo4851i();

    /* renamed from: j */
    Set<SessionTrackingMode> mo4850j();

    /* renamed from: k */
    Set<SessionTrackingMode> mo4849k();

    /* renamed from: l */
    SessionCookieConfig mo4848l();

    /* renamed from: m */
    boolean mo4847m();
}
