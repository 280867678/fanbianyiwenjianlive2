package org.xutils.http;

import android.text.TextUtils;
import java.io.Closeable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.xutils.C5236x;
import org.xutils.common.Callback;
import org.xutils.common.task.AbsTask;
import org.xutils.common.task.Priority;
import org.xutils.common.task.PriorityExecutor;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.LogUtil;
import org.xutils.common.util.ParameterizedTypeUtil;
import org.xutils.http.app.HttpRetryHandler;
import org.xutils.http.app.RedirectHandler;
import org.xutils.http.app.RequestInterceptListener;
import org.xutils.http.app.RequestTracker;
import org.xutils.http.request.UriRequest;
import org.xutils.http.request.UriRequestFactory;
import org.xutils.p122ex.HttpException;
import org.xutils.p122ex.HttpRedirectException;

public class HttpTask<ResultType> extends AbsTask<ResultType> implements ProgressHandler {
    private static final PriorityExecutor CACHE_EXECUTOR = new PriorityExecutor(5, true);
    private static final HashMap<String, WeakReference<HttpTask<?>>> DOWNLOAD_TASK = new HashMap<>(1);
    private static final PriorityExecutor HTTP_EXECUTOR = new PriorityExecutor(5, true);
    private static final AtomicInteger sCurrFileLoadCount = new AtomicInteger(0);
    private Callback.CacheCallback<ResultType> cacheCallback;
    private final Object cacheLock = new Object();
    private final Callback.CommonCallback<ResultType> callback;
    private final Executor executor;
    private volatile boolean hasException = false;
    private long lastUpdateTime;
    private Type loadType;
    private long loadingUpdateMaxTimeSpan = 300;
    private RequestParams params;
    private Callback.PrepareCallback prepareCallback;
    private Callback.ProgressCallback progressCallback;
    private Object rawResult = null;
    private UriRequest request;
    private RequestInterceptListener requestInterceptListener;
    private HttpTask<ResultType>.RequestWorker requestWorker;
    private RequestTracker tracker;
    private volatile Boolean trustCache = null;

    public HttpTask(RequestParams requestParams, Callback.Cancelable cancelable, Callback.CommonCallback<ResultType> commonCallback) {
        super(cancelable);
        this.params = requestParams;
        this.callback = commonCallback;
        if (commonCallback instanceof Callback.CacheCallback) {
            this.cacheCallback = (Callback.CacheCallback) commonCallback;
        }
        if (commonCallback instanceof Callback.PrepareCallback) {
            this.prepareCallback = (Callback.PrepareCallback) commonCallback;
        }
        if (commonCallback instanceof Callback.ProgressCallback) {
            this.progressCallback = (Callback.ProgressCallback) commonCallback;
        }
        if (commonCallback instanceof RequestInterceptListener) {
            this.requestInterceptListener = (RequestInterceptListener) commonCallback;
        }
        RequestTracker requestTracker = requestParams.getRequestTracker();
        if (requestTracker == null) {
            if (commonCallback instanceof RequestTracker) {
                requestTracker = (RequestTracker) commonCallback;
            } else {
                requestTracker = UriRequestFactory.getDefaultTracker();
            }
        }
        if (requestTracker != null) {
            this.tracker = new RequestTrackerWrapper(requestTracker);
        }
        if (requestParams.getExecutor() != null) {
            this.executor = requestParams.getExecutor();
        } else if (this.cacheCallback != null) {
            this.executor = CACHE_EXECUTOR;
        } else {
            this.executor = HTTP_EXECUTOR;
        }
    }

    private void resolveLoadType() {
        Class<?> cls = this.callback.getClass();
        Callback.CommonCallback<ResultType> commonCallback = this.callback;
        if (commonCallback instanceof Callback.TypedCallback) {
            this.loadType = ((Callback.TypedCallback) commonCallback).getLoadType();
        } else if (commonCallback instanceof Callback.PrepareCallback) {
            this.loadType = ParameterizedTypeUtil.getParameterizedType(cls, Callback.PrepareCallback.class, 0);
        } else {
            this.loadType = ParameterizedTypeUtil.getParameterizedType(cls, Callback.CommonCallback.class, 0);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private UriRequest createNewRequest() throws Throwable {
        this.params.init();
        UriRequest uriRequest = UriRequestFactory.getUriRequest(this.params, this.loadType);
        uriRequest.setCallingClassLoader(this.callback.getClass().getClassLoader());
        uriRequest.setProgressHandler(this);
        this.loadingUpdateMaxTimeSpan = (long) this.params.getLoadingUpdateMaxTimeSpan();
        update(1, uriRequest);
        return uriRequest;
    }

    private void checkDownloadTask() {
        if (File.class == this.loadType) {
            synchronized (DOWNLOAD_TASK) {
                String saveFilePath = this.params.getSaveFilePath();
                if (!TextUtils.isEmpty(saveFilePath)) {
                    WeakReference<HttpTask<?>> weakReference = DOWNLOAD_TASK.get(saveFilePath);
                    if (weakReference != null) {
                        HttpTask<?> httpTask = weakReference.get();
                        if (httpTask != null) {
                            httpTask.cancel();
                            httpTask.closeRequestSync();
                        }
                        DOWNLOAD_TASK.remove(saveFilePath);
                    }
                    DOWNLOAD_TASK.put(saveFilePath, new WeakReference<>(this));
                }
                if (DOWNLOAD_TASK.size() > 3) {
                    Iterator<Map.Entry<String, WeakReference<HttpTask<?>>>> it = DOWNLOAD_TASK.entrySet().iterator();
                    while (it.hasNext()) {
                        WeakReference<HttpTask<?>> value = it.next().getValue();
                        if (value == null || value.get() == null) {
                            it.remove();
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Multi-variable search result rejected for r1v46, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v51, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Can't wrap try/catch for region: R(6:40|41|144|142|38|37) */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00b7, code lost:
        throw new org.xutils.common.Callback.CancelledException("cancelled before request");
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x00a6 */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00a6 A[LOOP:0: B:37:0x00a6->B:142:0x00a6, LOOP_START, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00dd  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00ff A[SYNTHETIC, Splitter:B:69:0x00ff] */
    @Override // org.xutils.common.task.AbsTask
    public ResultType doBackground() throws Throwable {
        Object obj;
        Callback.CommonCallback<ResultType> commonCallback;
        Callback.CancelledException th;
        ResultType resulttype;
        boolean z;
        int responseCode;
        ResultType resulttype2;
        Object prepare;
        if (!isCancelled()) {
            resolveLoadType();
            this.request = createNewRequest();
            checkDownloadTask();
            HttpRetryHandler httpRetryHandler = this.params.getHttpRetryHandler();
            if (httpRetryHandler == null) {
                httpRetryHandler = new HttpRetryHandler();
            }
            httpRetryHandler.setMaxRetryCount(this.params.getMaxRetryCount());
            if (!isCancelled()) {
                if (this.cacheCallback != null && HttpMethod.permitsCache(this.params.getMethod())) {
                    try {
                        clearRawResult();
                        LogUtil.m3350d("load cache: " + this.request.getRequestUri());
                        this.rawResult = this.request.loadResultFromCache();
                    } catch (Throwable th2) {
                        LogUtil.m3359w("load disk cache error", th2);
                    }
                    if (!isCancelled()) {
                        obj = this.rawResult;
                        if (obj != null) {
                            Callback.PrepareCallback prepareCallback2 = this.prepareCallback;
                            if (prepareCallback2 != null) {
                                try {
                                    obj = prepareCallback2.prepare(obj);
                                    clearRawResult();
                                } catch (Throwable th3) {
                                    clearRawResult();
                                    throw th3;
                                }
                            }
                            if (!isCancelled()) {
                                if (obj != null) {
                                    update(2, obj);
                                    synchronized (this.cacheLock) {
                                        while (this.trustCache == null) {
                                            this.cacheLock.wait();
                                        }
                                    }
                                    if (this.trustCache.booleanValue()) {
                                        return null;
                                    }
                                }
                                if (this.trustCache == null) {
                                    this.trustCache = false;
                                }
                                if (obj == null) {
                                    this.request.clearCacheHeader();
                                }
                                commonCallback = this.callback;
                                if (!(commonCallback instanceof Callback.ProxyCacheCallback) && ((Callback.ProxyCacheCallback) commonCallback).onlyCache()) {
                                    return null;
                                }
                                th = null;
                                resulttype = null;
                                z = true;
                                int i = 0;
                                while (z) {
                                    try {
                                        if (!isCancelled()) {
                                            this.request.close();
                                            try {
                                                clearRawResult();
                                                LogUtil.m3350d("load: " + this.request.getRequestUri());
                                                this.requestWorker = new RequestWorker();
                                                this.requestWorker.request();
                                                if (this.requestWorker.f3063ex == null) {
                                                    this.rawResult = this.requestWorker.result;
                                                    if (this.prepareCallback == null) {
                                                        resulttype2 = this.rawResult;
                                                    } else if (!isCancelled()) {
                                                        try {
                                                            prepare = this.prepareCallback.prepare(this.rawResult);
                                                        } finally {
                                                            clearRawResult();
                                                        }
                                                        try {
                                                        } catch (HttpRedirectException unused) {
                                                            resulttype = prepare;
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            resulttype = prepare;
                                                            responseCode = this.request.getResponseCode();
                                                            if (responseCode != 204) {
                                                            }
                                                            return null;
                                                        }
                                                    } else {
                                                        throw new Callback.CancelledException("cancelled before request");
                                                    }
                                                    resulttype = resulttype2;
                                                    if (this.cacheCallback != null && HttpMethod.permitsCache(this.params.getMethod())) {
                                                        this.request.save2Cache();
                                                    }
                                                    if (!isCancelled()) {
                                                        z = false;
                                                    } else {
                                                        throw new Callback.CancelledException("cancelled after request");
                                                    }
                                                } else {
                                                    throw this.requestWorker.f3063ex;
                                                }
                                            } catch (Throwable th5) {
                                                clearRawResult();
                                                if (isCancelled()) {
                                                    throw new Callback.CancelledException("cancelled during request");
                                                }
                                                throw th5;
                                            }
                                        } else {
                                            throw new Callback.CancelledException("cancelled before request");
                                        }
                                    } catch (HttpRedirectException unused2) {
                                        LogUtil.m3358w("Http Redirect:" + this.params.getUri());
                                        z = true;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        responseCode = this.request.getResponseCode();
                                        if (responseCode != 204 || responseCode == 205 || responseCode == 304) {
                                            return null;
                                        }
                                        if (isCancelled() && !(th instanceof Callback.CancelledException)) {
                                            th = new Callback.CancelledException("canceled by user");
                                        }
                                        i++;
                                        z = httpRetryHandler.canRetry(this.request, th, i);
                                    }
                                }
                                if (th != null || resulttype != null || this.trustCache.booleanValue()) {
                                    return resulttype;
                                }
                                this.hasException = true;
                                throw th;
                            }
                            throw new Callback.CancelledException("cancelled before request");
                        }
                    } else {
                        clearRawResult();
                        throw new Callback.CancelledException("cancelled before request");
                    }
                }
                obj = null;
                if (this.trustCache == null) {
                }
                if (obj == null) {
                }
                commonCallback = this.callback;
                if (!(commonCallback instanceof Callback.ProxyCacheCallback)) {
                }
                th = null;
                resulttype = null;
                z = true;
                int i2 = 0;
                while (z) {
                }
                if (th != null) {
                }
                return resulttype;
            }
            throw new Callback.CancelledException("cancelled before request");
        }
        throw new Callback.CancelledException("cancelled before request");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: org.xutils.common.Callback$CacheCallback<ResultType> */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onUpdate(int i, Object... objArr) {
        Object obj;
        Callback.ProgressCallback progressCallback2;
        if (i == 1) {
            RequestTracker requestTracker = this.tracker;
            if (requestTracker != null) {
                requestTracker.onRequestCreated((UriRequest) objArr[0]);
            }
        } else if (i == 2) {
            synchronized (this.cacheLock) {
                try {
                    Object obj2 = objArr[0];
                    if (this.tracker != null) {
                        this.tracker.onCache(this.request, obj2);
                    }
                    this.trustCache = Boolean.valueOf(this.cacheCallback.onCache(obj2));
                    obj = this.cacheLock;
                } catch (Throwable th) {
                    this.cacheLock.notifyAll();
                    throw th;
                }
                obj.notifyAll();
            }
        } else if (i == 3 && (progressCallback2 = this.progressCallback) != null && objArr.length == 3) {
            try {
                progressCallback2.onLoading(((Number) objArr[0]).longValue(), ((Number) objArr[1]).longValue(), ((Boolean) objArr[2]).booleanValue());
            } catch (Throwable th2) {
                this.callback.onError(th2, true);
            }
        }
    }

    /* access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onWaiting() {
        RequestTracker requestTracker = this.tracker;
        if (requestTracker != null) {
            requestTracker.onWaiting(this.params);
        }
        Callback.ProgressCallback progressCallback2 = this.progressCallback;
        if (progressCallback2 != null) {
            progressCallback2.onWaiting();
        }
    }

    /* access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onStarted() {
        RequestTracker requestTracker = this.tracker;
        if (requestTracker != null) {
            requestTracker.onStart(this.params);
        }
        Callback.ProgressCallback progressCallback2 = this.progressCallback;
        if (progressCallback2 != null) {
            progressCallback2.onStarted();
        }
    }

    /* access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onSuccess(ResultType resulttype) {
        if (!this.hasException) {
            RequestTracker requestTracker = this.tracker;
            if (requestTracker != null) {
                requestTracker.onSuccess(this.request, resulttype);
            }
            this.callback.onSuccess(resulttype);
        }
    }

    /* access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onError(Throwable th, boolean z) {
        RequestTracker requestTracker = this.tracker;
        if (requestTracker != null) {
            requestTracker.onError(this.request, th, z);
        }
        this.callback.onError(th, z);
    }

    /* access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onCancelled(Callback.CancelledException cancelledException) {
        RequestTracker requestTracker = this.tracker;
        if (requestTracker != null) {
            requestTracker.onCancelled(this.request);
        }
        this.callback.onCancelled(cancelledException);
    }

    /* access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onFinished() {
        RequestTracker requestTracker = this.tracker;
        if (requestTracker != null) {
            requestTracker.onFinished(this.request);
        }
        C5236x.task().run(new Runnable() {
            /* class org.xutils.http.HttpTask.RunnableC52211 */

            public void run() {
                HttpTask.this.closeRequestSync();
            }
        });
        this.callback.onFinished();
    }

    private void clearRawResult() {
        Object obj = this.rawResult;
        if (obj instanceof Closeable) {
            IOUtil.closeQuietly((Closeable) obj);
        }
        this.rawResult = null;
    }

    /* access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void cancelWorks() {
        C5236x.task().run(new Runnable() {
            /* class org.xutils.http.HttpTask.RunnableC52222 */

            public void run() {
                HttpTask.this.closeRequestSync();
            }
        });
    }

    /* access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public boolean isCancelFast() {
        return this.params.isCancelFast();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void closeRequestSync() {
        clearRawResult();
        IOUtil.closeQuietly(this.request);
    }

    @Override // org.xutils.common.task.AbsTask
    public Executor getExecutor() {
        return this.executor;
    }

    @Override // org.xutils.common.task.AbsTask
    public Priority getPriority() {
        return this.params.getPriority();
    }

    @Override // org.xutils.http.ProgressHandler
    public boolean updateProgress(long j, long j2, boolean z) {
        if (isCancelled() || isFinished()) {
            return false;
        }
        if (!(this.progressCallback == null || this.request == null || j <= 0)) {
            if (j < j2) {
                j = j2;
            }
            if (z) {
                this.lastUpdateTime = System.currentTimeMillis();
                update(3, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(this.request.isLoading()));
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - this.lastUpdateTime >= this.loadingUpdateMaxTimeSpan) {
                    this.lastUpdateTime = currentTimeMillis;
                    update(3, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(this.request.isLoading()));
                }
            }
        }
        if (isCancelled() || isFinished()) {
            return false;
        }
        return true;
    }

    public String toString() {
        return this.params.toString();
    }

    private final class RequestWorker {

        /* renamed from: ex */
        Throwable f3063ex;
        Object result;

        private RequestWorker() {
        }

        /* JADX WARNING: Can't wrap try/catch for region: R(6:11|12|94|91|6|7) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x002d, code lost:
            r0 = true;
         */
        /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0010 */
        /* JADX WARNING: Removed duplicated region for block: B:6:0x0010 A[LOOP:0: B:6:0x0010->B:91:0x0010, LOOP_START, SYNTHETIC] */
        public void request() {
            HttpException httpException;
            int code;
            RedirectHandler redirectHandler;
            boolean z = false;
            try {
                if (File.class == HttpTask.this.loadType) {
                    synchronized (HttpTask.sCurrFileLoadCount) {
                        while (HttpTask.sCurrFileLoadCount.get() >= 3 && !HttpTask.this.isCancelled()) {
                            HttpTask.sCurrFileLoadCount.wait(10);
                        }
                    }
                    HttpTask.sCurrFileLoadCount.incrementAndGet();
                }
                if (z || HttpTask.this.isCancelled()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("cancelled before request");
                    sb.append(z ? "(interrupted)" : "");
                    throw new Callback.CancelledException(sb.toString());
                }
                try {
                    HttpTask.this.request.setRequestInterceptListener(HttpTask.this.requestInterceptListener);
                    this.result = HttpTask.this.request.loadResult();
                } catch (Throwable th) {
                    this.f3063ex = th;
                }
                if (this.f3063ex != null) {
                    throw this.f3063ex;
                } else if (File.class == HttpTask.this.loadType) {
                    synchronized (HttpTask.sCurrFileLoadCount) {
                        HttpTask.sCurrFileLoadCount.decrementAndGet();
                        HttpTask.sCurrFileLoadCount.notifyAll();
                    }
                    return;
                } else {
                    return;
                }
            } catch (Throwable unused) {
                this.f3063ex = th;
            }
            if (File.class == HttpTask.this.loadType) {
                synchronized (HttpTask.sCurrFileLoadCount) {
                    HttpTask.sCurrFileLoadCount.decrementAndGet();
                    HttpTask.sCurrFileLoadCount.notifyAll();
                }
            }
        }
    }
}
