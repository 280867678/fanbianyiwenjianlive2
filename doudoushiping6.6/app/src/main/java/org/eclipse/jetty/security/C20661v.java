package org.eclipse.jetty.security;

import com.alipay.sdk.util.C2794j;
import com.xiaomi.mipush.sdk.C16737c;
import org.eclipse.jetty.server.AbstractC20671ac;
import org.eclipse.jetty.server.AbstractC20727f;

/* renamed from: org.eclipse.jetty.security.v */
/* loaded from: classes.dex */
public class C20661v implements AbstractC20727f.AbstractC20738f {

    /* renamed from: a */
    private final String f64164a;

    /* renamed from: b */
    private final AbstractC20671ac f64165b;

    public C20661v(String str, AbstractC20671ac acVar) {
        this.f64164a = str;
        this.f64165b = acVar;
    }

    @Override // org.eclipse.jetty.server.AbstractC20727f.AbstractC20738f
    public String getAuthMethod() {
        return this.f64164a;
    }

    @Override // org.eclipse.jetty.server.AbstractC20727f.AbstractC20738f
    public AbstractC20671ac getUserIdentity() {
        return this.f64165b;
    }

    @Override // org.eclipse.jetty.server.AbstractC20727f.AbstractC20738f
    public boolean isUserInRole(AbstractC20671ac.AbstractC20673a aVar, String str) {
        return this.f64165b.mo5072a(str, aVar);
    }

    public String toString() {
        return "{User," + getAuthMethod() + C16737c.f52602r + this.f64165b + C2794j.f5766d;
    }

    @Override // org.eclipse.jetty.server.AbstractC20727f.AbstractC20738f
    public void logout() {
        AbstractC20652r o = AbstractC20652r.m5180o();
        if (o != null) {
            o.m5198a((AbstractC20727f.AbstractC20738f) this);
        }
    }
}
