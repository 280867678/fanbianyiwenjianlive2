package org.eclipse.jetty.security;

import com.alipay.sdk.util.C2794j;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: org.eclipse.jetty.security.o */
/* loaded from: classes.dex */
public class C20649o {

    /* renamed from: a */
    private boolean f64131a;

    /* renamed from: b */
    private boolean f64132b;

    /* renamed from: c */
    private boolean f64133c;

    /* renamed from: d */
    private UserDataConstraint f64134d;

    /* renamed from: e */
    private final Set<String> f64135e = new CopyOnWriteArraySet();

    /* renamed from: a */
    public boolean m5219a() {
        return this.f64132b;
    }

    /* renamed from: a */
    public void m5215a(boolean z) {
        this.f64132b = z;
        if (!z) {
            this.f64133c = false;
            this.f64135e.clear();
            this.f64131a = false;
        }
    }

    /* renamed from: b */
    public boolean m5214b() {
        return this.f64133c;
    }

    /* renamed from: b */
    public void m5213b(boolean z) {
        this.f64133c = z;
        if (z) {
            this.f64132b = true;
            this.f64134d = null;
            this.f64131a = false;
            this.f64135e.clear();
        }
    }

    /* renamed from: c */
    public boolean m5212c() {
        return this.f64131a;
    }

    /* renamed from: c */
    public void m5211c(boolean z) {
        this.f64131a = z;
        if (z) {
            this.f64132b = true;
            this.f64135e.clear();
        }
    }

    /* renamed from: d */
    public UserDataConstraint m5210d() {
        return this.f64134d;
    }

    /* renamed from: a */
    public void m5217a(UserDataConstraint userDataConstraint) {
        if (userDataConstraint != null) {
            UserDataConstraint userDataConstraint2 = this.f64134d;
            if (userDataConstraint2 == null) {
                this.f64134d = userDataConstraint;
            } else {
                this.f64134d = userDataConstraint2.combine(userDataConstraint);
            }
        } else {
            throw new NullPointerException("Null UserDataConstraint");
        }
    }

    /* renamed from: e */
    public Set<String> m5209e() {
        return this.f64135e;
    }

    /* renamed from: a */
    public void m5218a(String str) {
        this.f64135e.add(str);
    }

    /* renamed from: a */
    public void m5216a(C20649o oVar) {
        if (oVar.f64133c) {
            m5213b(true);
        } else if (!oVar.f64132b) {
            m5215a(true);
        } else if (oVar.f64131a) {
            m5211c(true);
        } else if (!this.f64131a) {
            for (String str : oVar.f64135e) {
                this.f64135e.add(str);
            }
        }
        m5217a(oVar.f64134d);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{RoleInfo");
        String str = "";
        sb.append(this.f64133c ? ",F" : str);
        if (this.f64132b) {
            str = ",C";
        }
        sb.append(str);
        sb.append(this.f64131a ? ",*" : this.f64135e);
        sb.append(C2794j.f5766d);
        return sb.toString();
    }
}
