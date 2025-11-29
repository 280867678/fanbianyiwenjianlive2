package org.apache.http.impl.client.cache;

import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.apache.http.HttpResponse;

/* loaded from: classes3.dex */
public class ResponseProxyHandler implements InvocationHandler {

    /* renamed from: a */
    public static final Method f43588a;

    /* renamed from: b */
    public final HttpResponse f43589b;

    static {
        try {
            f43588a = Closeable.class.getMethod("close", new Class[0]);
        } catch (NoSuchMethodException e) {
            throw new Error(e);
        }
    }

    public ResponseProxyHandler(HttpResponse httpResponse) {
        this.f43589b = httpResponse;
    }

    /* renamed from: a */
    public void mo1140a() throws IOException {
        IOUtils.m1193a(this.f43589b.mo701a());
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        if (method.equals(f43588a)) {
            mo1140a();
            return null;
        }
        try {
            return method.invoke(this.f43589b, objArr);
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause != null) {
                throw cause;
            }
            throw e;
        }
    }
}
