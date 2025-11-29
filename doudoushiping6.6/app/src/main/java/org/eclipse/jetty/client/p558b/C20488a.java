package org.eclipse.jetty.client.p558b;

import java.io.IOException;
import org.eclipse.jetty.client.C20494e;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.client.b.a */
/* loaded from: classes.dex */
public class C20488a extends C20494e {

    /* renamed from: b */
    private static final AbstractC20904e f63077b = C20902d.m3444a(C20488a.class);

    /* renamed from: a */
    boolean f63078a = false;

    public C20488a() {
        super(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.client.C20494e, org.eclipse.jetty.client.C20504k
    public void onResponseStatus(AbstractC20592e eVar, int i, AbstractC20592e eVar2) throws IOException {
        if (i == 201) {
            f63077b.mo3394c("MkcolExchange:Status: Successfully created resource", new Object[0]);
            this.f63078a = true;
        }
        if (i == 405) {
            f63077b.mo3394c("MkcolExchange:Status: Resource must exist", new Object[0]);
            this.f63078a = true;
        }
        super.onResponseStatus(eVar, i, eVar2);
    }

    /* renamed from: a */
    public boolean m5974a() {
        return this.f63078a;
    }
}
