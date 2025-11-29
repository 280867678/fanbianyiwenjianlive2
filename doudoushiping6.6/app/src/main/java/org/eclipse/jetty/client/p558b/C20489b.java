package org.eclipse.jetty.client.p558b;

import java.io.IOException;
import org.eclipse.jetty.client.C20504k;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.client.b.b */
/* loaded from: classes.dex */
public class C20489b extends C20504k {

    /* renamed from: b */
    private static final AbstractC20904e f63079b = C20902d.m3444a(C20489b.class);

    /* renamed from: a */
    boolean f63080a = false;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.client.C20504k
    public void onResponseStatus(AbstractC20592e eVar, int i, AbstractC20592e eVar2) throws IOException {
        if (i == 200) {
            f63079b.mo3394c("PropfindExchange:Status: Exists", new Object[0]);
            this.f63080a = true;
        } else {
            f63079b.mo3394c("PropfindExchange:Status: Not Exists", new Object[0]);
        }
        super.onResponseStatus(eVar, i, eVar2);
    }

    /* renamed from: a */
    public boolean m5973a() {
        return this.f63080a;
    }
}
