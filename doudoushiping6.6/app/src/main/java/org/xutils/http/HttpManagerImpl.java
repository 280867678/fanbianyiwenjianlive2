package org.xutils.http;

import java.lang.reflect.Type;
import org.xutils.C21620x;
import org.xutils.HttpManager;
import org.xutils.common.Callback;

/* loaded from: classes3.dex */
public final class HttpManagerImpl implements HttpManager {

    /* renamed from: a */
    private static final Object f66900a = new Object();

    /* renamed from: b */
    private static volatile HttpManagerImpl f66901b;

    private HttpManagerImpl() {
    }

    public static void registerInstance() {
        if (f66901b == null) {
            synchronized (f66900a) {
                if (f66901b == null) {
                    f66901b = new HttpManagerImpl();
                }
            }
        }
        C21620x.Ext.setHttpManager(f66901b);
    }

    @Override // org.xutils.HttpManager
    public <T> Callback.Cancelable get(RequestParams requestParams, Callback.CommonCallback<T> commonCallback) {
        return request(HttpMethod.GET, requestParams, commonCallback);
    }

    @Override // org.xutils.HttpManager
    public <T> Callback.Cancelable post(RequestParams requestParams, Callback.CommonCallback<T> commonCallback) {
        return request(HttpMethod.POST, requestParams, commonCallback);
    }

    @Override // org.xutils.HttpManager
    public <T> Callback.Cancelable request(HttpMethod httpMethod, RequestParams requestParams, Callback.CommonCallback<T> commonCallback) {
        requestParams.setMethod(httpMethod);
        return C21620x.task().start(new HttpTask(requestParams, commonCallback instanceof Callback.Cancelable ? (Callback.Cancelable) commonCallback : null, commonCallback));
    }

    @Override // org.xutils.HttpManager
    public <T> T getSync(RequestParams requestParams, Class<T> cls) throws Throwable {
        return (T) requestSync(HttpMethod.GET, requestParams, cls);
    }

    @Override // org.xutils.HttpManager
    public <T> T postSync(RequestParams requestParams, Class<T> cls) throws Throwable {
        return (T) requestSync(HttpMethod.POST, requestParams, cls);
    }

    @Override // org.xutils.HttpManager
    public <T> T postSync(RequestParams requestParams, Callback.TypedCallback<T> typedCallback) throws Throwable {
        return (T) requestSync(HttpMethod.POST, requestParams, typedCallback);
    }

    @Override // org.xutils.HttpManager
    public <T> T requestSync(HttpMethod httpMethod, RequestParams requestParams, Class<T> cls) throws Throwable {
        return (T) requestSync(httpMethod, requestParams, new C21586a(cls));
    }

    @Override // org.xutils.HttpManager
    public <T> T requestSync(HttpMethod httpMethod, RequestParams requestParams, Callback.TypedCallback<T> typedCallback) throws Throwable {
        requestParams.setMethod(httpMethod);
        return (T) C21620x.task().startSync(new HttpTask(requestParams, null, typedCallback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.xutils.http.HttpManagerImpl$a */
    /* loaded from: classes.dex */
    public class C21586a<T> implements Callback.TypedCallback<T> {

        /* renamed from: b */
        private final Class<T> f66903b;

        @Override // org.xutils.common.Callback.CommonCallback
        public void onCancelled(Callback.CancelledException cancelledException) {
        }

        @Override // org.xutils.common.Callback.CommonCallback
        public void onError(Throwable th, boolean z) {
        }

        @Override // org.xutils.common.Callback.CommonCallback
        public void onFinished() {
        }

        @Override // org.xutils.common.Callback.CommonCallback
        public void onSuccess(T t) {
        }

        public C21586a(Class<T> cls) {
            this.f66903b = cls;
        }

        @Override // org.xutils.common.Callback.TypedCallback
        public Type getLoadType() {
            return this.f66903b;
        }
    }
}
