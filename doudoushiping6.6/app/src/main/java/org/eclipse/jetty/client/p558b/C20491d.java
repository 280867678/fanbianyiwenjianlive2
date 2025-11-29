package org.eclipse.jetty.client.p558b;

import java.io.IOException;
import org.eclipse.jetty.client.C20504k;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.client.b.d */
/* loaded from: classes.dex */
public class C20491d extends C20504k {

    /* renamed from: a */
    private static final AbstractC20904e f63088a = C20902d.m3444a(C20491d.class);

    /* renamed from: b */
    private boolean f63089b = false;

    /* renamed from: c */
    private boolean f63090c = false;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.client.C20504k
    public void onResponseHeader(AbstractC20592e eVar, AbstractC20592e eVar2) throws IOException {
        if (f63088a.mo3403b()) {
            AbstractC20904e eVar3 = f63088a;
            eVar3.mo3394c("WebdavSupportedExchange:Header:" + eVar.toString() + " / " + eVar2.toString(), new Object[0]);
        }
        if ("DAV".equals(eVar.toString()) && (eVar2.toString().indexOf("1") >= 0 || eVar2.toString().indexOf("2") >= 0)) {
            this.f63089b = true;
        }
        super.onResponseHeader(eVar, eVar2);
    }

    /* renamed from: a */
    public void m5968a() throws InterruptedException {
        synchronized (this) {
            while (!this.f63090c) {
                wait();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.client.C20504k
    public void onResponseComplete() throws IOException {
        this.f63090c = true;
        super.onResponseComplete();
    }

    /* renamed from: b */
    public boolean m5967b() {
        return this.f63089b;
    }
}
