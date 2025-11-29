package javax.servlet.http;

import java.io.IOException;
import java.security.Principal;
import java.util.Collection;
import java.util.Enumeration;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;

/* loaded from: classes.dex */
public interface HttpServletRequest extends ServletRequest {

    /* renamed from: a */
    public static final String f59356a = "BASIC";

    /* renamed from: b */
    public static final String f59357b = "FORM";

    /* renamed from: c */
    public static final String f59358c = "CLIENT_CERT";

    /* renamed from: d */
    public static final String f59359d = "DIGEST";

    /* renamed from: B */
    String mo3992B();

    /* renamed from: C */
    Cookie[] mo3991C();

    /* renamed from: D */
    Enumeration<String> mo3990D();

    /* renamed from: E */
    String mo3989E();

    /* renamed from: F */
    String mo3909F();

    /* renamed from: G */
    String mo3988G();

    /* renamed from: H */
    String mo3987H();

    /* renamed from: I */
    String mo3986I();

    /* renamed from: J */
    String mo3985J();

    /* renamed from: K */
    Principal mo3984K();

    /* renamed from: L */
    String mo3983L();

    /* renamed from: M */
    String mo3982M();

    /* renamed from: N */
    StringBuffer mo3981N();

    /* renamed from: O */
    String mo3908O();

    /* renamed from: P */
    HttpSession mo3980P();

    /* renamed from: Q */
    boolean mo3979Q();

    /* renamed from: R */
    boolean mo3978R();

    /* renamed from: S */
    boolean mo3977S();

    /* renamed from: T */
    boolean mo3976T();

    /* renamed from: U */
    void mo3975U() throws ServletException;

    /* renamed from: V */
    Collection<Part> mo3974V() throws IOException, ServletException;

    /* renamed from: a */
    HttpSession mo3971a(boolean z);

    /* renamed from: a */
    void mo3973a(String str, String str2) throws ServletException;

    /* renamed from: a */
    boolean mo3972a(HttpServletResponse httpServletResponse) throws IOException, ServletException;

    /* renamed from: h */
    long mo3970h(String str);

    /* renamed from: i */
    String mo3969i(String str);

    /* renamed from: j */
    Enumeration<String> mo3968j(String str);

    /* renamed from: k */
    int mo3967k(String str);

    /* renamed from: l */
    boolean mo3966l(String str);

    /* renamed from: m */
    Part mo3965m(String str) throws IOException, ServletException;
}
