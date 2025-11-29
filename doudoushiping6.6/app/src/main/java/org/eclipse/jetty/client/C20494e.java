package org.eclipse.jetty.client;

import java.io.IOException;
import org.eclipse.jetty.http.C20538h;
import org.eclipse.jetty.p561io.AbstractC20592e;

/* renamed from: org.eclipse.jetty.client.e */
/* loaded from: classes.dex */
public class C20494e extends C20504k {
    private final C20538h _responseFields;
    private volatile int _responseStatus;

    public C20494e(boolean z) {
        this._responseFields = z ? new C20538h() : null;
    }

    public synchronized int getResponseStatus() {
        if (getStatus() >= 5) {
        } else {
            throw new IllegalStateException("Response not received yet");
        }
        return this._responseStatus;
    }

    public synchronized C20538h getResponseFields() {
        if (getStatus() >= 6) {
        } else {
            throw new IllegalStateException("Headers not completely received yet");
        }
        return this._responseFields;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.client.C20504k
    public synchronized void onResponseStatus(AbstractC20592e eVar, int i, AbstractC20592e eVar2) throws IOException {
        this._responseStatus = i;
        super.onResponseStatus(eVar, i, eVar2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.client.C20504k
    public synchronized void onResponseHeader(AbstractC20592e eVar, AbstractC20592e eVar2) throws IOException {
        if (this._responseFields != null) {
            this._responseFields.m5711b(eVar, eVar2.mo5453c());
        }
        super.onResponseHeader(eVar, eVar2);
    }
}
