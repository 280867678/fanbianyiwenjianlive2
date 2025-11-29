package org.apache.http.impl.conn.tsccm;

import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.impl.conn.AbstractPoolEntry;
import org.apache.http.impl.conn.AbstractPooledConnAdapter;

@Deprecated
/* loaded from: classes3.dex */
public class BasicPooledConnAdapter extends AbstractPooledConnAdapter {
    public BasicPooledConnAdapter(ThreadSafeClientConnManager threadSafeClientConnManager, AbstractPoolEntry abstractPoolEntry) {
        super(threadSafeClientConnManager, abstractPoolEntry);
        mo1022y();
    }

    @Override // org.apache.http.impl.conn.AbstractPooledConnAdapter, org.apache.http.impl.conn.AbstractClientConnAdapter
    /* renamed from: c */
    public void mo950c() {
        super.mo950c();
    }

    @Override // org.apache.http.impl.conn.AbstractClientConnAdapter
    /* renamed from: d */
    public ClientConnectionManager mo949d() {
        return super.mo949d();
    }

    @Override // org.apache.http.impl.conn.AbstractPooledConnAdapter
    /* renamed from: h */
    public AbstractPoolEntry mo948h() {
        return super.mo948h();
    }
}
