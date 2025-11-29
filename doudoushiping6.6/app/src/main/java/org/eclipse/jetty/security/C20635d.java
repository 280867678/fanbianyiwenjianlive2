package org.eclipse.jetty.security;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.servlet.HttpConstraintElement;
import javax.servlet.HttpMethodConstraintElement;
import javax.servlet.ServletSecurityElement;
import javax.servlet.annotation.ServletSecurity;
import org.eclipse.jetty.http.PathMap;
import org.eclipse.jetty.server.AbstractC20671ac;
import org.eclipse.jetty.server.AbstractC20675b;
import org.eclipse.jetty.server.AbstractC20741h;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.server.C20808v;
import org.eclipse.jetty.util.C20976v;
import org.eclipse.jetty.util.StringMap;
import org.eclipse.jetty.util.security.Constraint;

/* renamed from: org.eclipse.jetty.security.d */
/* loaded from: classes.dex */
public class C20635d extends AbstractC20652r implements AbstractC20633b {

    /* renamed from: c */
    private static final String f64085c = ".omission";

    /* renamed from: d */
    private final List<C20634c> f64086d = new CopyOnWriteArrayList();

    /* renamed from: e */
    private final Set<String> f64087e = new CopyOnWriteArraySet();

    /* renamed from: g */
    private final PathMap f64088g = new PathMap();

    /* renamed from: h */
    private boolean f64089h = true;

    /* renamed from: g */
    public static Constraint m5260g() {
        return new Constraint();
    }

    /* renamed from: a */
    public static Constraint m5265a(Constraint constraint) {
        try {
            return (Constraint) constraint.clone();
        } catch (CloneNotSupportedException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: a */
    public static Constraint m5273a(String str, boolean z, String[] strArr, int i) {
        Constraint g = m5260g();
        if (str != null) {
            g.setName(str);
        }
        g.setAuthenticate(z);
        g.setRoles(strArr);
        g.setDataConstraint(i);
        return g;
    }

    /* renamed from: a */
    public static Constraint m5274a(String str, HttpConstraintElement httpConstraintElement) {
        return m5272a(str, httpConstraintElement.m14984c(), httpConstraintElement.m14986a(), httpConstraintElement.m14985b());
    }

    /* renamed from: a */
    public static Constraint m5272a(String str, String[] strArr, ServletSecurity.EmptyRoleSemantic emptyRoleSemantic, ServletSecurity.TransportGuarantee transportGuarantee) {
        Constraint g = m5260g();
        int i = 0;
        if (strArr != null && strArr.length != 0) {
            g.setAuthenticate(true);
            g.setRoles(strArr);
            g.setName(str + "-RolesAllowed");
        } else if (emptyRoleSemantic.equals(ServletSecurity.EmptyRoleSemantic.DENY)) {
            g.setName(str + "-Deny");
            g.setAuthenticate(true);
        } else {
            g.setName(str + "-Permit");
            g.setAuthenticate(false);
        }
        if (transportGuarantee.equals(ServletSecurity.TransportGuarantee.CONFIDENTIAL)) {
            i = 2;
        }
        g.setDataConstraint(i);
        return g;
    }

    /* renamed from: a */
    public static List<C20634c> m5275a(String str, List<C20634c> list) {
        if (str == null || "".equals(str.trim()) || list == null || list.size() == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (C20634c cVar : list) {
            if (str.equals(cVar.m5281c())) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static List<C20634c> m5262b(String str, List<C20634c> list) {
        if (str == null || "".equals(str.trim()) || list == null || list.size() == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (C20634c cVar : list) {
            if (!str.equals(cVar.m5281c())) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static List<C20634c> m5276a(String str, String str2, ServletSecurityElement servletSecurityElement) {
        ArrayList arrayList = new ArrayList();
        Constraint a = m5274a(str, servletSecurityElement);
        C20634c cVar = new C20634c();
        cVar.m5282b(str2);
        cVar.m5285a(a);
        arrayList.add(cVar);
        ArrayList arrayList2 = new ArrayList();
        Collection<HttpMethodConstraintElement> d = servletSecurityElement.m14948d();
        if (d != null) {
            for (HttpMethodConstraintElement httpMethodConstraintElement : d) {
                Constraint a2 = m5274a(str, httpMethodConstraintElement);
                C20634c cVar2 = new C20634c();
                cVar2.m5285a(a2);
                cVar2.m5282b(str2);
                if (httpMethodConstraintElement.m14983d() != null) {
                    cVar2.m5286a(httpMethodConstraintElement.m14983d());
                    arrayList2.add(httpMethodConstraintElement.m14983d());
                }
                arrayList.add(cVar2);
            }
        }
        if (arrayList2.size() > 0) {
            cVar.m5284a((String[]) arrayList2.toArray(new String[arrayList2.size()]));
        }
        return arrayList;
    }

    /* renamed from: h */
    public boolean m5259h() {
        return this.f64089h;
    }

    /* renamed from: a */
    public void m5264a(boolean z) {
        this.f64089h = z;
    }

    @Override // org.eclipse.jetty.security.AbstractC20633b
    /* renamed from: V_ */
    public List<C20634c> mo5279V_() {
        return this.f64086d;
    }

    @Override // org.eclipse.jetty.security.AbstractC20633b
    /* renamed from: W_ */
    public Set<String> mo5278W_() {
        return this.f64087e;
    }

    /* renamed from: a */
    public void m5271a(List<C20634c> list) {
        mo5270a(list, (Set<String>) null);
    }

    /* renamed from: a */
    public void m5263a(C20634c[] cVarArr) {
        mo5270a(Arrays.asList(cVarArr), (Set<String>) null);
    }

    @Override // org.eclipse.jetty.security.AbstractC20633b
    /* renamed from: a */
    public void mo5270a(List<C20634c> list, Set<String> set) {
        this.f64086d.clear();
        this.f64086d.addAll(list);
        if (set == null) {
            set = new HashSet<>();
            for (C20634c cVar : list) {
                String[] roles = cVar.m5287a().getRoles();
                if (roles != null) {
                    for (String str : roles) {
                        if (!"*".equals(str)) {
                            set.add(str);
                        }
                    }
                }
            }
        }
        m5269a(set);
        if (isStarted()) {
            for (C20634c cVar2 : this.f64086d) {
                m5261b(cVar2);
            }
        }
    }

    /* renamed from: a */
    public void m5269a(Set<String> set) {
        this.f64087e.clear();
        this.f64087e.addAll(set);
    }

    @Override // org.eclipse.jetty.security.AbstractC20633b
    /* renamed from: a */
    public void mo5268a(C20634c cVar) {
        this.f64086d.add(cVar);
        if (!(cVar.m5287a() == null || cVar.m5287a().getRoles() == null)) {
            for (String str : cVar.m5287a().getRoles()) {
                mo5277a(str);
            }
        }
        if (isStarted()) {
            m5261b(cVar);
        }
    }

    @Override // org.eclipse.jetty.security.AbstractC20633b
    /* renamed from: a */
    public void mo5277a(String str) {
        boolean add = this.f64087e.add(str);
        if (isStarted() && add && this.f64089h) {
            for (Map map : this.f64088g.values()) {
                for (C20649o oVar : map.values()) {
                    if (oVar.m5212c()) {
                        oVar.m5218a(str);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.security.AbstractC20652r, org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        this.f64088g.clear();
        List<C20634c> list = this.f64086d;
        if (list != null) {
            for (C20634c cVar : list) {
                m5261b(cVar);
            }
        }
        super.doStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.security.AbstractC20652r, org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        this.f64088g.clear();
        this.f64086d.clear();
        this.f64087e.clear();
        super.doStop();
    }

    /* renamed from: b */
    protected void m5261b(C20634c cVar) {
        Map<String, C20649o> map = (Map) this.f64088g.get(cVar.m5281c());
        if (map == null) {
            map = new StringMap();
            this.f64088g.put(cVar.m5281c(), map);
        }
        C20649o oVar = map.get(null);
        if (oVar != null && oVar.m5214b()) {
            return;
        }
        if (cVar.m5280d() == null || cVar.m5280d().length <= 0) {
            String b = cVar.m5283b();
            C20649o oVar2 = map.get(b);
            if (oVar2 == null) {
                oVar2 = new C20649o();
                map.put(b, oVar2);
                if (oVar != null) {
                    oVar2.m5216a(oVar);
                }
            }
            if (!oVar2.m5214b()) {
                m5266a(oVar2, cVar);
                if (oVar2.m5214b()) {
                    if (b == null) {
                        map.clear();
                        map.put(null, oVar2);
                    }
                } else if (b == null) {
                    for (Map.Entry<String, C20649o> entry : map.entrySet()) {
                        if (entry.getKey() != null) {
                            entry.getValue().m5216a(oVar2);
                        }
                    }
                }
            }
        } else {
            m5267a(cVar, map);
        }
    }

    /* renamed from: a */
    protected void m5267a(C20634c cVar, Map<String, C20649o> map) {
        String[] d;
        for (String str : cVar.m5280d()) {
            C20649o oVar = map.get(str + f64085c);
            if (oVar == null) {
                oVar = new C20649o();
                map.put(str + f64085c, oVar);
            }
            m5266a(oVar, cVar);
        }
    }

    /* renamed from: a */
    protected void m5266a(C20649o oVar, C20634c cVar) {
        String[] roles;
        oVar.m5213b(cVar.m5287a().isForbidden());
        oVar.m5217a(UserDataConstraint.get(cVar.m5287a().getDataConstraint()));
        if (!oVar.m5214b()) {
            oVar.m5215a(cVar.m5287a().getAuthenticate());
            if (!oVar.m5219a()) {
                return;
            }
            if (!cVar.m5287a().isAnyRole()) {
                for (String str : cVar.m5287a().getRoles()) {
                    if (!this.f64089h || this.f64087e.contains(str)) {
                        oVar.m5218a(str);
                    } else {
                        throw new IllegalArgumentException("Attempt to use undeclared role: " + str + ", known roles: " + this.f64087e);
                    }
                }
            } else if (this.f64089h) {
                for (String str2 : this.f64087e) {
                    oVar.m5218a(str2);
                }
            } else {
                oVar.m5211c(true);
            }
        }
    }

    @Override // org.eclipse.jetty.security.AbstractC20652r
    /* renamed from: a */
    protected Object mo5205a(String str, C20801s sVar) {
        Map map = (Map) this.f64088g.match(str);
        if (map == null) {
            return null;
        }
        String E = sVar.mo3989E();
        C20649o oVar = (C20649o) map.get(E);
        if (oVar != null) {
            return oVar;
        }
        ArrayList<C20649o> arrayList = new ArrayList();
        C20649o oVar2 = (C20649o) map.get(null);
        if (oVar2 != null) {
            arrayList.add(oVar2);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null && ((String) entry.getKey()).contains(f64085c)) {
                if (!(E + f64085c).equals(entry.getKey())) {
                    arrayList.add(entry.getValue());
                }
            }
        }
        if (arrayList.size() == 1) {
            return (C20649o) arrayList.get(0);
        }
        C20649o oVar3 = new C20649o();
        oVar3.m5217a(UserDataConstraint.None);
        for (C20649o oVar4 : arrayList) {
            oVar3.m5216a(oVar4);
        }
        return oVar3;
    }

    @Override // org.eclipse.jetty.security.AbstractC20652r
    /* renamed from: a */
    protected boolean mo5204a(String str, C20801s sVar, C20808v vVar, Object obj) throws IOException {
        String str2;
        String str3;
        if (obj == null) {
            return true;
        }
        C20649o oVar = (C20649o) obj;
        if (oVar.m5214b()) {
            return false;
        }
        UserDataConstraint d = oVar.m5210d();
        if (d == null || d == UserDataConstraint.None) {
            return true;
        }
        AbstractC20741h j = AbstractC20675b.m5059a().m5042j();
        if (d == UserDataConstraint.Integral) {
            if (j.mo4611a(sVar)) {
                return true;
            }
            if (j.mo4594o() > 0) {
                String p = j.mo4593p();
                int o = j.mo4594o();
                if (!"https".equalsIgnoreCase(p) || o != 443) {
                    str3 = p + "://" + sVar.mo4127j() + C16737c.f52579I + o + sVar.mo3982M();
                } else {
                    str3 = "https://" + sVar.mo4127j() + sVar.mo3982M();
                }
                if (sVar.mo3986I() != null) {
                    str3 = str3 + "?" + sVar.mo3986I();
                }
                vVar.mo4055a(0);
                vVar.mo3947h(str3);
            } else {
                vVar.mo3963a(403, "!Integral");
            }
            sVar.m4139c(true);
            return false;
        } else if (d != UserDataConstraint.Confidential) {
            throw new IllegalArgumentException("Invalid dataConstraint value: " + d);
        } else if (j.mo4607b(sVar)) {
            return true;
        } else {
            if (j.mo4596l() > 0) {
                String n = j.mo4595n();
                int l = j.mo4596l();
                if (!"https".equalsIgnoreCase(n) || l != 443) {
                    str2 = n + "://" + sVar.mo4127j() + C16737c.f52579I + l + sVar.mo3982M();
                } else {
                    str2 = "https://" + sVar.mo4127j() + sVar.mo3982M();
                }
                if (sVar.mo3986I() != null) {
                    str2 = str2 + "?" + sVar.mo3986I();
                }
                vVar.mo4055a(0);
                vVar.mo3947h(str2);
            } else {
                vVar.mo3963a(403, "!Confidential");
            }
            sVar.m4139c(true);
            return false;
        }
    }

    @Override // org.eclipse.jetty.security.AbstractC20652r
    /* renamed from: a */
    protected boolean mo5196a(C20801s sVar, C20808v vVar, Object obj) {
        if (obj == null) {
            return false;
        }
        return ((C20649o) obj).m5219a();
    }

    @Override // org.eclipse.jetty.security.AbstractC20652r
    /* renamed from: a */
    protected boolean mo5203a(String str, C20801s sVar, C20808v vVar, Object obj, AbstractC20671ac acVar) throws IOException {
        if (obj == null) {
            return true;
        }
        C20649o oVar = (C20649o) obj;
        if (!oVar.m5219a()) {
            return true;
        }
        if (oVar.m5212c() && sVar.mo3992B() != null) {
            return true;
        }
        for (String str2 : oVar.m5209e()) {
            if (acVar.mo5072a(str2, null)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.eclipse.jetty.server.handler.AbstractC20745b, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20893e
    /* renamed from: a */
    public void mo3151a(Appendable appendable, String str) throws IOException {
        mo3495a(appendable);
        m3493a(appendable, str, Collections.singleton(mo5189d()), Collections.singleton(mo5187e()), Collections.singleton(m5185i()), Collections.singleton(this.f64087e), this.f64088g.entrySet(), m3489al(), C20976v.m2934a(mo4256p()));
    }
}
