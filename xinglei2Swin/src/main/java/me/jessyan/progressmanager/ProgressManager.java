package me.jessyan.progressmanager;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import me.jessyan.progressmanager.body.ProgressRequestBody;
import me.jessyan.progressmanager.body.ProgressResponseBody;
import okhttp3.Interceptor;
import okhttp3.Interceptor.Chain;
import okhttp3.OkHttpClient.Builder;
import okhttp3.Request;
import okhttp3.Response;

public final class ProgressManager {
    private static final int DEFAULT_REFRESH_TIME = 150;
    private static final boolean DEPENDENCY_OKHTTP;
    private static final String IDENTIFICATION_HEADER = "JessYan";
    private static final String IDENTIFICATION_NUMBER = "?JessYan=";
    private static final String LOCATION_HEADER = "Location";
    private static final String OKHTTP_PACKAGE_NAME = "okhttp3.OkHttpClient";
    private static volatile ProgressManager mProgressManager;
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final Interceptor mInterceptor = new Interceptor() {
        public Response intercept(Chain chain) throws IOException {
            ProgressManager progressManager = ProgressManager.this;
            return progressManager.wrapResponseBody(chain.proceed(progressManager.wrapRequestBody(chain.request())));
        }
    };
    private int mRefreshTime = DEFAULT_REFRESH_TIME;
    private final Map<String, List<ProgressListener>> mRequestListeners = new WeakHashMap();
    private final Map<String, List<ProgressListener>> mResponseListeners = new WeakHashMap();

    static {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "okhttp3.OkHttpClient";	 Catch:{ ClassNotFoundException -> 0x0007 }
        java.lang.Class.forName(r0);	 Catch:{ ClassNotFoundException -> 0x0007 }
        r0 = 1;
        goto L_0x0008;
    L_0x0007:
        r0 = 0;
    L_0x0008:
        DEPENDENCY_OKHTTP = r0;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: me.jessyan.progressmanager.ProgressManager.<clinit>():void");
    }

    private ProgressManager() {
    }

    public static final ProgressManager getInstance() {
        if (mProgressManager == null) {
            if (DEPENDENCY_OKHTTP) {
                synchronized (ProgressManager.class) {
                    if (mProgressManager == null) {
                        mProgressManager = new ProgressManager();
                    }
                }
            } else {
                throw new IllegalStateException("Must be dependency Okhttp");
            }
        }
        return mProgressManager;
    }

    public void setRefreshTime(int i) {
        if (i >= 0) {
            this.mRefreshTime = i;
            return;
        }
        throw new IllegalArgumentException("refreshTime must be >= 0");
    }

    public void addRequestListener(String str, ProgressListener progressListener) {
        List list;
        checkNotNull(str, "url cannot be null");
        checkNotNull(progressListener, "listener cannot be null");
        synchronized (ProgressManager.class) {
            list = (List) this.mRequestListeners.get(str);
            if (list == null) {
                list = new LinkedList();
                this.mRequestListeners.put(str, list);
            }
        }
        list.add(progressListener);
    }

    public void addResponseListener(String str, ProgressListener progressListener) {
        List list;
        checkNotNull(str, "url cannot be null");
        checkNotNull(progressListener, "listener cannot be null");
        synchronized (ProgressManager.class) {
            list = (List) this.mResponseListeners.get(str);
            if (list == null) {
                list = new LinkedList();
                this.mResponseListeners.put(str, list);
            }
        }
        list.add(progressListener);
    }

    public void notifyOnErorr(String str, Exception exception) {
        checkNotNull(str, "url cannot be null");
        forEachListenersOnError(this.mRequestListeners, str, exception);
        forEachListenersOnError(this.mResponseListeners, str, exception);
    }

    public Builder with(Builder builder) {
        checkNotNull(builder, "builder cannot be null");
        return builder.addNetworkInterceptor(this.mInterceptor);
    }

    public Request wrapRequestBody(Request request) {
        if (request == null) {
            return request;
        }
        String httpUrl = request.url().toString();
        request = pruneIdentification(httpUrl, request);
        if (request.body() == null) {
            return request;
        }
        if (this.mRequestListeners.containsKey(httpUrl)) {
            request = request.newBuilder().method(request.method(), new ProgressRequestBody(this.mHandler, request.body(), (List) this.mRequestListeners.get(httpUrl), this.mRefreshTime)).build();
        }
        return request;
    }

    private Request pruneIdentification(String str, Request request) {
        Object obj = IDENTIFICATION_NUMBER;
        if (str.contains(obj)) {
            return request.newBuilder().url(str.substring(0, str.indexOf(obj))).header(IDENTIFICATION_HEADER, str).build();
        }
        return request;
    }

    public Response wrapResponseBody(Response response) {
        if (response == null) {
            return response;
        }
        String httpUrl = response.request().url().toString();
        Request request = response.request();
        String str = IDENTIFICATION_HEADER;
        if (!TextUtils.isEmpty(request.header(str))) {
            httpUrl = response.request().header(str);
        }
        if (response.isRedirect()) {
            resolveRedirect(this.mRequestListeners, response, httpUrl);
            return modifyLocation(response, resolveRedirect(this.mResponseListeners, response, httpUrl));
        } else if (response.body() == null) {
            return response;
        } else {
            if (this.mResponseListeners.containsKey(httpUrl)) {
                response = response.newBuilder().body(new ProgressResponseBody(this.mHandler, response.body(), (List) this.mResponseListeners.get(httpUrl), this.mRefreshTime)).build();
            }
            return response;
        }
    }

    private Response modifyLocation(Response response, String str) {
        return (TextUtils.isEmpty(str) || !str.contains(IDENTIFICATION_NUMBER)) ? response : response.newBuilder().header("Location", str).build();
    }

    public String addDiffResponseListenerOnSameUrl(String str, ProgressListener progressListener) {
        return addDiffResponseListenerOnSameUrl(str, String.valueOf(SystemClock.elapsedRealtime() + ((long) progressListener.hashCode())), progressListener);
    }

    public String addDiffResponseListenerOnSameUrl(String str, String str2, ProgressListener progressListener) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(IDENTIFICATION_NUMBER);
        stringBuilder.append(str2);
        str = stringBuilder.toString();
        addResponseListener(str, progressListener);
        return str;
    }

    public String addDiffRequestListenerOnSameUrl(String str, ProgressListener progressListener) {
        return addDiffRequestListenerOnSameUrl(str, String.valueOf(SystemClock.elapsedRealtime() + ((long) progressListener.hashCode())), progressListener);
    }

    public String addDiffRequestListenerOnSameUrl(String str, String str2, ProgressListener progressListener) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(IDENTIFICATION_NUMBER);
        stringBuilder.append(str2);
        str = stringBuilder.toString();
        addRequestListener(str, progressListener);
        return str;
    }

    private String resolveRedirect(Map<String, List<ProgressListener>> map, Response response, String str) {
        List<ProgressListener> list = (List) map.get(str);
        if (list == null || list.size() <= 0) {
            return null;
        }
        response = response.header("Location");
        if (TextUtils.isEmpty(response)) {
            return response;
        }
        Object obj = IDENTIFICATION_NUMBER;
        if (str.contains(obj) && !response.contains(obj)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(response);
            stringBuilder.append(str.substring(str.indexOf(obj), str.length()));
            response = stringBuilder.toString();
        }
        if (map.containsKey(response) == null) {
            map.put(response, list);
            return response;
        }
        List list2 = (List) map.get(response);
        for (ProgressListener progressListener : list) {
            if (!list2.contains(progressListener)) {
                list2.add(progressListener);
            }
        }
        return response;
    }

    private void forEachListenersOnError(Map<String, List<ProgressListener>> map, String str, Exception exception) {
        if (map.containsKey(str)) {
            List list = (List) map.get(str);
            ProgressListener[] progressListenerArr = (ProgressListener[]) list.toArray(new ProgressListener[list.size()]);
            for (ProgressListener onError : progressListenerArr) {
                onError.onError(-1, exception);
            }
        }
    }

    static <T> T checkNotNull(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }
}
