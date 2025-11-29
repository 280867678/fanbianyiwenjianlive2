package org.apache.mina.proxy.handlers.http;

import org.apache.mina.proxy.ProxyAuthException;
import org.apache.mina.proxy.handlers.http.basic.HttpBasicAuthLogicHandler;
import org.apache.mina.proxy.handlers.http.basic.HttpNoAuthLogicHandler;
import org.apache.mina.proxy.handlers.http.digest.HttpDigestAuthLogicHandler;
import org.apache.mina.proxy.handlers.http.ntlm.HttpNTLMAuthLogicHandler;
import org.apache.mina.proxy.session.ProxyIoSession;

/* loaded from: classes2.dex */
public enum HttpAuthenticationMethods {
    NO_AUTH(1),
    BASIC(2),
    NTLM(3),
    DIGEST(4);
    

    /* renamed from: id */
    private final int f26408id;

    HttpAuthenticationMethods(int i) {
        this.f26408id = i;
    }

    public int getId() {
        return this.f26408id;
    }

    public AbstractAuthLogicHandler getNewHandler(ProxyIoSession proxyIoSession) throws ProxyAuthException {
        return getNewHandler(this.f26408id, proxyIoSession);
    }

    public static AbstractAuthLogicHandler getNewHandler(int i, ProxyIoSession proxyIoSession) throws ProxyAuthException {
        if (i == BASIC.f26408id) {
            return new HttpBasicAuthLogicHandler(proxyIoSession);
        }
        if (i == DIGEST.f26408id) {
            return new HttpDigestAuthLogicHandler(proxyIoSession);
        }
        if (i == NTLM.f26408id) {
            return new HttpNTLMAuthLogicHandler(proxyIoSession);
        }
        if (i == NO_AUTH.f26408id) {
            return new HttpNoAuthLogicHandler(proxyIoSession);
        }
        return null;
    }
}
