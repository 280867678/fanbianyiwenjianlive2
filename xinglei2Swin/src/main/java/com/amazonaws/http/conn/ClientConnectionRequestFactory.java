package com.amazonaws.http.conn;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.AwsSdkMetrics;
import com.amazonaws.metrics.ServiceLatencyProvider;
import com.amazonaws.util.AWSServiceMetrics;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import org.apache.http.conn.ClientConnectionRequest;

class ClientConnectionRequestFactory {
    private static final Class<?>[] INTERFACES = new Class[]{ClientConnectionRequest.class, Wrapped.class};
    private static final Log log = LogFactory.getLog(ClientConnectionRequestFactory.class);

    private static class Handler implements InvocationHandler {
        private final ClientConnectionRequest orig;

        Handler(ClientConnectionRequest clientConnectionRequest) {
            this.orig = clientConnectionRequest;
        }

        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                if ("getConnection".equals(method.getName()) == null) {
                    return method.invoke(this.orig, objArr);
                }
                obj = new ServiceLatencyProvider(AWSServiceMetrics.HttpClientGetConnectionTime);
                method = method.invoke(this.orig, objArr);
                AwsSdkMetrics.getServiceMetricCollector().collectLatency(obj.endTiming());
                return method;
            } catch (Object obj2) {
                ClientConnectionRequestFactory.log.debug("", obj2);
                throw obj2.getCause();
            } catch (Throwable th) {
                AwsSdkMetrics.getServiceMetricCollector().collectLatency(obj2.endTiming());
            }
        }
    }

    ClientConnectionRequestFactory() {
    }

    static ClientConnectionRequest wrap(ClientConnectionRequest clientConnectionRequest) {
        if (!(clientConnectionRequest instanceof Wrapped)) {
            return (ClientConnectionRequest) Proxy.newProxyInstance(ClientConnectionRequestFactory.class.getClassLoader(), INTERFACES, new Handler(clientConnectionRequest));
        }
        throw new IllegalArgumentException();
    }
}
