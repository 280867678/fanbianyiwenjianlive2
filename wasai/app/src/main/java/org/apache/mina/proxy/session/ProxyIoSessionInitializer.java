package org.apache.mina.proxy.session;

import org.apache.mina.core.future.ConnectFuture;
import org.apache.mina.core.future.IoFuture;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.core.session.IoSessionInitializer;

/* loaded from: classes2.dex */
public class ProxyIoSessionInitializer<T extends ConnectFuture> implements IoSessionInitializer<T> {
    private final ProxyIoSession proxyIoSession;
    private final IoSessionInitializer<T> wrappedSessionInitializer;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.mina.core.session.IoSessionInitializer
    public /* bridge */ /* synthetic */ void initializeSession(IoSession ioSession, IoFuture ioFuture) {
        initializeSession(ioSession, (IoSession) ((ConnectFuture) ioFuture));
    }

    public ProxyIoSessionInitializer(IoSessionInitializer<T> ioSessionInitializer, ProxyIoSession proxyIoSession) {
        this.wrappedSessionInitializer = ioSessionInitializer;
        this.proxyIoSession = proxyIoSession;
    }

    public ProxyIoSession getProxySession() {
        return this.proxyIoSession;
    }

    public void initializeSession(IoSession ioSession, T t) {
        IoSessionInitializer<T> ioSessionInitializer = this.wrappedSessionInitializer;
        if (ioSessionInitializer != null) {
            ioSessionInitializer.initializeSession(ioSession, t);
        }
        ProxyIoSession proxyIoSession = this.proxyIoSession;
        if (proxyIoSession != null) {
            proxyIoSession.setSession(ioSession);
            ioSession.setAttribute(ProxyIoSession.PROXY_SESSION, this.proxyIoSession);
        }
    }
}
