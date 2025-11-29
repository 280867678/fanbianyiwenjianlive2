package org.apache.http.protocol;

@Deprecated
/* loaded from: classes3.dex */
public class SyncBasicHttpContext extends BasicHttpContext {
    @Override // org.apache.http.protocol.BasicHttpContext, org.apache.http.protocol.HttpContext
    /* renamed from: a */
    public synchronized void mo488a(String str, Object obj) {
        super.mo488a(str, obj);
    }

    @Override // org.apache.http.protocol.BasicHttpContext, org.apache.http.protocol.HttpContext
    public synchronized Object getAttribute(String str) {
        return super.getAttribute(str);
    }

    @Override // org.apache.http.protocol.BasicHttpContext
    /* renamed from: a */
    public synchronized void mo489a() {
        super.mo489a();
    }
}
