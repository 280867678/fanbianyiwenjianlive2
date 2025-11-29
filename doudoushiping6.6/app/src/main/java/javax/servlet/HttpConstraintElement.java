package javax.servlet;

import javax.servlet.annotation.ServletSecurity;

/* loaded from: classes.dex */
public class HttpConstraintElement {

    /* renamed from: a */
    private ServletSecurity.EmptyRoleSemantic f59318a;

    /* renamed from: b */
    private ServletSecurity.TransportGuarantee f59319b;

    /* renamed from: c */
    private String[] f59320c;

    public HttpConstraintElement() {
        this(ServletSecurity.EmptyRoleSemantic.PERMIT);
    }

    public HttpConstraintElement(ServletSecurity.EmptyRoleSemantic emptyRoleSemantic) {
        this(emptyRoleSemantic, ServletSecurity.TransportGuarantee.NONE, new String[0]);
    }

    public HttpConstraintElement(ServletSecurity.TransportGuarantee transportGuarantee, String... strArr) {
        this(ServletSecurity.EmptyRoleSemantic.PERMIT, transportGuarantee, strArr);
    }

    public HttpConstraintElement(ServletSecurity.EmptyRoleSemantic emptyRoleSemantic, ServletSecurity.TransportGuarantee transportGuarantee, String... strArr) {
        if (emptyRoleSemantic != ServletSecurity.EmptyRoleSemantic.DENY || strArr.length <= 0) {
            this.f59318a = emptyRoleSemantic;
            this.f59319b = transportGuarantee;
            this.f59320c = strArr;
            return;
        }
        throw new IllegalArgumentException("Deny semantic with rolesAllowed");
    }

    /* renamed from: a */
    public ServletSecurity.EmptyRoleSemantic m14986a() {
        return this.f59318a;
    }

    /* renamed from: b */
    public ServletSecurity.TransportGuarantee m14985b() {
        return this.f59319b;
    }

    /* renamed from: c */
    public String[] m14984c() {
        return this.f59320c;
    }
}
