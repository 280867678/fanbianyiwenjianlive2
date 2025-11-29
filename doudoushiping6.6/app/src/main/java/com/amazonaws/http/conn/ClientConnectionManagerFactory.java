package com.amazonaws.http.conn;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.ClientConnectionRequest;

/* loaded from: classes2.dex */
public class ClientConnectionManagerFactory {

    /* renamed from: a */
    private static final Log f6337a = LogFactory.m65837a(ClientConnectionManagerFactory.class);

    /* renamed from: a */
    public static ClientConnectionManager m65917a(ClientConnectionManager clientConnectionManager) {
        if (!(clientConnectionManager instanceof Wrapped)) {
            return (ClientConnectionManager) Proxy.newProxyInstance(ClientConnectionManagerFactory.class.getClassLoader(), new Class[]{ClientConnectionManager.class, Wrapped.class}, new Handler(clientConnectionManager));
        }
        throw new IllegalArgumentException();
    }

    /* loaded from: classes2.dex */
    private static class Handler implements InvocationHandler {

        /* renamed from: a */
        private final ClientConnectionManager f6338a;

        Handler(ClientConnectionManager clientConnectionManager) {
            this.f6338a = clientConnectionManager;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                Object invoke = method.invoke(this.f6338a, objArr);
                return invoke instanceof ClientConnectionRequest ? ClientConnectionRequestFactory.m65915a((ClientConnectionRequest) invoke) : invoke;
            } catch (InvocationTargetException e) {
                ClientConnectionManagerFactory.f6337a.mo65849b("", e);
                throw e.getCause();
            }
        }
    }
}
