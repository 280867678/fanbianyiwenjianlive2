package org.eclipse.jetty.client.p557a;

import co.tinode.tinodesdk.model.AuthScheme;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
import org.eclipse.jetty.client.C20500h;
import org.eclipse.jetty.client.C20503j;
import org.eclipse.jetty.client.C20504k;
import org.eclipse.jetty.http.C20552k;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.util.C20975u;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.client.a.h */
/* loaded from: classes.dex */
public class C20485h extends C20503j {

    /* renamed from: e */
    private static final AbstractC20904e f63067e = C20902d.m3444a(C20485h.class);

    /* renamed from: f */
    private C20500h f63068f;

    /* renamed from: g */
    private C20504k f63069g;

    /* renamed from: h */
    private boolean f63070h;

    /* renamed from: i */
    private boolean f63071i;

    /* renamed from: j */
    private boolean f63072j;

    /* renamed from: k */
    private int f63073k = 0;

    public C20485h(C20500h hVar, C20504k kVar) {
        super(kVar.getEventListener(), true);
        this.f63068f = hVar;
        this.f63069g = kVar;
    }

    /* renamed from: a */
    protected String m5981a(String str) {
        if (str.indexOf(ConstantUtils.PLACEHOLDER_STR_ONE) == -1) {
            return str.toString().trim();
        }
        String str2 = str.toString();
        return str2.substring(0, str2.indexOf(ConstantUtils.PLACEHOLDER_STR_ONE)).trim();
    }

    /* renamed from: b */
    protected Map<String, String> m5980b(String str) {
        HashMap hashMap = new HashMap();
        StringTokenizer stringTokenizer = new StringTokenizer(str.substring(str.indexOf(ConstantUtils.PLACEHOLDER_STR_ONE) + 1, str.length()), C16737c.f52602r);
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            String[] split = nextToken.split("=");
            if (split.length == 2) {
                hashMap.put(split[0].trim(), C20975u.m2962b(split[1].trim()));
            } else {
                AbstractC20904e eVar = f63067e;
                eVar.mo3394c("SecurityListener: missed scraping authentication details - " + nextToken, new Object[0]);
            }
        }
        return hashMap;
    }

    @Override // org.eclipse.jetty.client.C20503j, org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: a */
    public void mo5845a(AbstractC20592e eVar, int i, AbstractC20592e eVar2) throws IOException {
        if (f63067e.mo3403b()) {
            AbstractC20904e eVar3 = f63067e;
            eVar3.mo3394c("SecurityListener:Response Status: " + i, new Object[0]);
        }
        if (i != 401 || this.f63073k >= this.f63068f.m5891a().m5893w()) {
            m5855b(true);
            m5856a(true);
            this.f63072j = false;
        } else {
            m5855b(false);
            this.f63072j = true;
        }
        super.mo5845a(eVar, i, eVar2);
    }

    @Override // org.eclipse.jetty.client.C20503j, org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: a */
    public void mo5844a(AbstractC20592e eVar, AbstractC20592e eVar2) throws IOException {
        if (f63067e.mo3403b()) {
            AbstractC20904e eVar3 = f63067e;
            eVar3.mo3394c("SecurityListener:Header: " + eVar.toString() + " / " + eVar2.toString(), new Object[0]);
        }
        if (!m5851i() && C20552k.f63577bt.m5423d(eVar) == 51) {
            String obj = eVar2.toString();
            String a = m5981a(obj);
            Map<String, String> b = m5980b(obj);
            AbstractC20484g f = this.f63068f.m5891a().m5920f();
            if (f != null) {
                AbstractC20483f a2 = f.mo5979a(b.get("realm"), this.f63068f, "/");
                if (a2 == null) {
                    AbstractC20904e eVar4 = f63067e;
                    eVar4.mo3414a("Unknown Security Realm: " + b.get("realm"), new Object[0]);
                } else if ("digest".equalsIgnoreCase(a)) {
                    this.f63068f.m5888a("/", new C20480c(a2, b));
                } else if (AuthScheme.LOGIN_BASIC.equalsIgnoreCase(a)) {
                    this.f63068f.m5888a("/", new C20479b(a2));
                }
            }
        }
        super.mo5844a(eVar, eVar2);
    }

    @Override // org.eclipse.jetty.client.C20503j, org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: b */
    public void mo5843b() throws IOException {
        this.f63070h = true;
        if (!this.f63072j) {
            if (f63067e.mo3403b()) {
                AbstractC20904e eVar = f63067e;
                eVar.mo3394c("onRequestComplete, delegating to super with Request complete=" + this.f63070h + ", response complete=" + this.f63071i + ConstantUtils.PLACEHOLDER_STR_ONE + this.f63069g, new Object[0]);
            }
            super.mo5843b();
        } else if (!this.f63070h || !this.f63071i) {
            if (f63067e.mo3403b()) {
                AbstractC20904e eVar2 = f63067e;
                eVar2.mo3394c("onRequestComplete, Response not yet complete onRequestComplete, calling super for " + this.f63069g, new Object[0]);
            }
            super.mo5843b();
        } else {
            if (f63067e.mo3403b()) {
                AbstractC20904e eVar3 = f63067e;
                eVar3.mo3394c("onRequestComplete, Both complete: Resending from onResponseComplete " + this.f63069g, new Object[0]);
            }
            this.f63071i = false;
            this.f63070h = false;
            m5856a(true);
            m5855b(true);
            this.f63068f.m5873b(this.f63069g);
        }
    }

    @Override // org.eclipse.jetty.client.C20503j, org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: d */
    public void mo5841d() throws IOException {
        this.f63071i = true;
        if (!this.f63072j) {
            if (f63067e.mo3403b()) {
                AbstractC20904e eVar = f63067e;
                eVar.mo3394c("OnResponseComplete, delegating to super with Request complete=" + this.f63070h + ", response complete=" + this.f63071i + ConstantUtils.PLACEHOLDER_STR_ONE + this.f63069g, new Object[0]);
            }
            super.mo5841d();
        } else if (!this.f63070h || !this.f63071i) {
            if (f63067e.mo3403b()) {
                AbstractC20904e eVar2 = f63067e;
                eVar2.mo3394c("onResponseComplete, Request not yet complete from onResponseComplete,  calling super " + this.f63069g, new Object[0]);
            }
            super.mo5841d();
        } else {
            if (f63067e.mo3403b()) {
                AbstractC20904e eVar3 = f63067e;
                eVar3.mo3394c("onResponseComplete, Both complete: Resending from onResponseComplete" + this.f63069g, new Object[0]);
            }
            this.f63071i = false;
            this.f63070h = false;
            m5855b(true);
            m5856a(true);
            this.f63068f.m5873b(this.f63069g);
        }
    }

    @Override // org.eclipse.jetty.client.C20503j, org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: f */
    public void mo5840f() {
        this.f63073k++;
        m5856a(true);
        m5855b(true);
        this.f63070h = false;
        this.f63071i = false;
        this.f63072j = false;
        super.mo5840f();
    }
}
