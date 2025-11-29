package org.apache.http.impl.client;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.util.EntityUtils;

@Deprecated
/* loaded from: classes3.dex */
public class CloseableHttpResponseProxy implements InvocationHandler {

    /* renamed from: a */
    public static final Constructor<?> f43241a;

    /* renamed from: b */
    public final HttpResponse f43242b;

    static {
        try {
            f43241a = Proxy.getProxyClass(CloseableHttpResponseProxy.class.getClassLoader(), CloseableHttpResponse.class).getConstructor(InvocationHandler.class);
        } catch (NoSuchMethodException e) {
            throw new IllegalStateException(e);
        }
    }

    public CloseableHttpResponseProxy(HttpResponse httpResponse) {
        this.f43242b = httpResponse;
    }

    /* renamed from: a */
    public void m1501a() throws IOException {
        EntityUtils.m438a(this.f43242b.mo701a());
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        if (method.getName().equals("close")) {
            m1501a();
            return null;
        }
        try {
            return method.invoke(this.f43242b, objArr);
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause != null) {
                throw cause;
            }
            throw e;
        }
    }

    /* renamed from: a */
    public static CloseableHttpResponse m1500a(HttpResponse httpResponse) {
        try {
            return (CloseableHttpResponse) f43241a.newInstance(new CloseableHttpResponseProxy(httpResponse));
        } catch (IllegalAccessException e) {
            throw new IllegalStateException(e);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        } catch (InvocationTargetException e3) {
            throw new IllegalStateException(e3);
        }
    }
}
