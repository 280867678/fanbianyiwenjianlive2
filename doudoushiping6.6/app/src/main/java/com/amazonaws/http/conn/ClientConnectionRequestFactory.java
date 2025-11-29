package com.amazonaws.http.conn;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.AwsSdkMetrics;
import com.amazonaws.metrics.ServiceLatencyProvider;
import com.amazonaws.util.AWSServiceMetrics;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import org.apache.http.conn.ClientConnectionRequest;

/* loaded from: classes2.dex */
class ClientConnectionRequestFactory {

    /* renamed from: a */
    private static final Log f6339a = LogFactory.m65837a(ClientConnectionRequestFactory.class);

    /* renamed from: b */
    private static final Class<?>[] f6340b = {ClientConnectionRequest.class, Wrapped.class};

    ClientConnectionRequestFactory() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static ClientConnectionRequest m65915a(ClientConnectionRequest clientConnectionRequest) {
        if (!(clientConnectionRequest instanceof Wrapped)) {
            return (ClientConnectionRequest) Proxy.newProxyInstance(ClientConnectionRequestFactory.class.getClassLoader(), f6340b, new Handler(clientConnectionRequest));
        }
        throw new IllegalArgumentException();
    }

    /* loaded from: classes2.dex */
    private static class Handler implements InvocationHandler {

        /* renamed from: a */
        private final ClientConnectionRequest f6341a;

        Handler(ClientConnectionRequest clientConnectionRequest) {
            this.f6341a = clientConnectionRequest;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                if (!"getConnection".equals(method.getName())) {
                    return method.invoke(this.f6341a, objArr);
                }
                ServiceLatencyProvider serviceLatencyProvider = new ServiceLatencyProvider(AWSServiceMetrics.HttpClientGetConnectionTime);
                Object invoke = method.invoke(this.f6341a, objArr);
                AwsSdkMetrics.getServiceMetricCollector().mo65801a(serviceLatencyProvider.m65806b());
                return invoke;
            } catch (InvocationTargetException e) {
                ClientConnectionRequestFactory.f6339a.mo65849b("", e);
                throw e.getCause();
            }
        }
    }
}
