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
import org.xutils.C21620x;
import org.xutils.common.Callback;
import org.xutils.common.task.AbsTask;
import org.xutils.common.task.Priority;
import org.xutils.common.task.PriorityExecutor;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.ParameterizedTypeUtil;
import org.xutils.http.app.RedirectHandler;
import org.xutils.http.app.RequestInterceptListener;
import org.xutils.http.app.RequestTracker;
import org.xutils.http.request.UriRequest;
import org.xutils.http.request.UriRequestFactory;
import org.xutils.p603ex.HttpException;
import org.xutils.p603ex.HttpRedirectException;

/* loaded from: classes.dex */
public class HttpTask<ResultType> extends AbsTask<ResultType> implements ProgressHandler {

    /* renamed from: q */
    private static final int f66906q = 3;

    /* renamed from: v */
    private static final int f66911v = 1;

    /* renamed from: w */
    private static final int f66912w = 2;

    /* renamed from: x */
    private static final int f66913x = 3;

    /* renamed from: b */
    private RequestParams f66914b;

    /* renamed from: c */
    private UriRequest f66915c;

    /* renamed from: d */
    private HttpTask<ResultType>.C21589a f66916d;

    /* renamed from: e */
    private final Executor f66917e;

    /* renamed from: g */
    private final Callback.CommonCallback<ResultType> f66919g;

    /* renamed from: k */
    private Callback.CacheCallback<ResultType> f66923k;

    /* renamed from: l */
    private Callback.PrepareCallback f66924l;

    /* renamed from: m */
    private Callback.ProgressCallback f66925m;

    /* renamed from: n */
    private RequestInterceptListener f66926n;

    /* renamed from: o */
    private RequestTracker f66927o;

    /* renamed from: p */
    private Type f66928p;

    /* renamed from: y */
    private long f66929y;

    /* renamed from: a */
    static final /* synthetic */ boolean f66905a = !HttpTask.class.desiredAssertionStatus();

    /* renamed from: r */
    private static final AtomicInteger f66907r = new AtomicInteger(0);

    /* renamed from: s */
    private static final HashMap<String, WeakReference<HttpTask<?>>> f66908s = new HashMap<>(1);

    /* renamed from: t */
    private static final PriorityExecutor f66909t = new PriorityExecutor(5, true);

    /* renamed from: u */
    private static final PriorityExecutor f66910u = new PriorityExecutor(5, true);

    /* renamed from: f */
    private volatile boolean f66918f = false;

    /* renamed from: h */
    private Object f66920h = null;

    /* renamed from: i */
    private volatile Boolean f66921i = null;

    /* renamed from: j */
    private final Object f66922j = new Object();

    /* renamed from: z */
    private long f66930z = 300;

    public HttpTask(RequestParams requestParams, Callback.Cancelable cancelable, Callback.CommonCallback<ResultType> commonCallback) {
        super(cancelable);
        if (!f66905a && requestParams == null) {
            throw new AssertionError();
        } else if (f66905a || commonCallback != null) {
            this.f66914b = requestParams;
            this.f66919g = commonCallback;
            if (commonCallback instanceof Callback.CacheCallback) {
                this.f66923k = (Callback.CacheCallback) commonCallback;
            }
            if (commonCallback instanceof Callback.PrepareCallback) {
                this.f66924l = (Callback.PrepareCallback) commonCallback;
            }
            if (commonCallback instanceof Callback.ProgressCallback) {
                this.f66925m = (Callback.ProgressCallback) commonCallback;
            }
            if (commonCallback instanceof RequestInterceptListener) {
                this.f66926n = (RequestInterceptListener) commonCallback;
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
                this.f66927o = new C21595b(requestTracker);
            }
            if (requestParams.getExecutor() != null) {
                this.f66917e = requestParams.getExecutor();
            } else if (this.f66923k != null) {
                this.f66917e = f66910u;
            } else {
                this.f66917e = f66909t;
            }
        } else {
            throw new AssertionError();
        }
    }

    /* renamed from: b */
    private void m927b() {
        Class<?> cls = this.f66919g.getClass();
        Callback.CommonCallback<ResultType> commonCallback = this.f66919g;
        if (commonCallback instanceof Callback.TypedCallback) {
            this.f66928p = ((Callback.TypedCallback) commonCallback).getLoadType();
        } else if (commonCallback instanceof Callback.PrepareCallback) {
            this.f66928p = ParameterizedTypeUtil.getParameterizedType(cls, Callback.PrepareCallback.class, 0);
        } else {
            this.f66928p = ParameterizedTypeUtil.getParameterizedType(cls, Callback.CommonCallback.class, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public UriRequest m925c() throws Throwable {
        this.f66914b.init();
        UriRequest uriRequest = UriRequestFactory.getUriRequest(this.f66914b, this.f66928p);
        uriRequest.setCallingClassLoader(this.f66919g.getClass().getClassLoader());
        uriRequest.setProgressHandler(this);
        this.f66930z = this.f66914b.getLoadingUpdateMaxTimeSpan();
        update(1, uriRequest);
        return uriRequest;
    }

    /* renamed from: d */
    private void m923d() {
        if (File.class == this.f66928p) {
            synchronized (f66908s) {
                String saveFilePath = this.f66914b.getSaveFilePath();
                if (!TextUtils.isEmpty(saveFilePath)) {
                    WeakReference<HttpTask<?>> weakReference = f66908s.get(saveFilePath);
                    if (weakReference != null) {
                        HttpTask<?> httpTask = weakReference.get();
                        if (httpTask != null) {
                            httpTask.cancel();
                            httpTask.m919f();
                        }
                        f66908s.remove(saveFilePath);
                    }
                    f66908s.put(saveFilePath, new WeakReference<>(this));
                }
                if (f66908s.size() > 3) {
                    Iterator<Map.Entry<String, WeakReference<HttpTask<?>>>> it2 = f66908s.entrySet().iterator();
                    while (it2.hasNext()) {
                        WeakReference<HttpTask<?>> value = it2.next().getValue();
                        if (value == null || value.get() == null) {
                            it2.remove();
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e5  */
    /* JADX WARN: Type inference failed for: r1v35, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v48, types: [java.lang.Object] */
    @Override // org.xutils.common.task.AbsTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ResultType doBackground() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 545
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xutils.http.HttpTask.doBackground():java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.xutils.common.task.AbsTask
    public void onUpdate(int i, Object... objArr) {
        Callback.ProgressCallback progressCallback;
        if (i == 1) {
            RequestTracker requestTracker = this.f66927o;
            if (requestTracker != null) {
                requestTracker.onRequestCreated((UriRequest) objArr[0]);
            }
        } else if (i == 2) {
            synchronized (this.f66922j) {
                Object obj = objArr[0];
                if (this.f66927o != null) {
                    this.f66927o.onCache(this.f66915c, obj);
                }
                this.f66921i = Boolean.valueOf(this.f66923k.onCache(obj));
                this.f66922j.notifyAll();
            }
        } else if (i == 3 && (progressCallback = this.f66925m) != null && objArr.length == 3) {
            try {
                progressCallback.onLoading(((Number) objArr[0]).longValue(), ((Number) objArr[1]).longValue(), ((Boolean) objArr[2]).booleanValue());
            } catch (Throwable th) {
                this.f66919g.onError(th, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onWaiting() {
        RequestTracker requestTracker = this.f66927o;
        if (requestTracker != null) {
            requestTracker.onWaiting(this.f66914b);
        }
        Callback.ProgressCallback progressCallback = this.f66925m;
        if (progressCallback != null) {
            progressCallback.onWaiting();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onStarted() {
        RequestTracker requestTracker = this.f66927o;
        if (requestTracker != null) {
            requestTracker.onStart(this.f66914b);
        }
        Callback.ProgressCallback progressCallback = this.f66925m;
        if (progressCallback != null) {
            progressCallback.onStarted();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onSuccess(ResultType resulttype) {
        if (!this.f66918f) {
            RequestTracker requestTracker = this.f66927o;
            if (requestTracker != null) {
                requestTracker.onSuccess(this.f66915c, resulttype);
            }
            this.f66919g.onSuccess(resulttype);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onError(Throwable th, boolean z) {
        RequestTracker requestTracker = this.f66927o;
        if (requestTracker != null) {
            requestTracker.onError(this.f66915c, th, z);
        }
        this.f66919g.onError(th, z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onCancelled(Callback.CancelledException cancelledException) {
        RequestTracker requestTracker = this.f66927o;
        if (requestTracker != null) {
            requestTracker.onCancelled(this.f66915c);
        }
        this.f66919g.onCancelled(cancelledException);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onFinished() {
        RequestTracker requestTracker = this.f66927o;
        if (requestTracker != null) {
            requestTracker.onFinished(this.f66915c);
        }
        C21620x.task().run(new Runnable() { // from class: org.xutils.http.HttpTask.1
            @Override // java.lang.Runnable
            public void run() {
                HttpTask.this.m919f();
            }
        });
        this.f66919g.onFinished();
    }

    /* renamed from: e */
    private void m921e() {
        Object obj = this.f66920h;
        if (obj instanceof Closeable) {
            IOUtil.closeQuietly((Closeable) obj);
        }
        this.f66920h = null;
    }

    @Override // org.xutils.common.task.AbsTask
    protected void cancelWorks() {
        C21620x.task().run(new Runnable() { // from class: org.xutils.http.HttpTask.2
            @Override // java.lang.Runnable
            public void run() {
                HttpTask.this.m919f();
            }
        });
    }

    @Override // org.xutils.common.task.AbsTask
    protected boolean isCancelFast() {
        return this.f66914b.isCancelFast();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m919f() {
        m921e();
        IOUtil.closeQuietly(this.f66915c);
    }

    @Override // org.xutils.common.task.AbsTask
    public Executor getExecutor() {
        return this.f66917e;
    }

    @Override // org.xutils.common.task.AbsTask
    public Priority getPriority() {
        return this.f66914b.getPriority();
    }

    @Override // org.xutils.http.ProgressHandler
    public boolean updateProgress(long j, long j2, boolean z) {
        if (isCancelled() || isFinished()) {
            return false;
        }
        if (!(this.f66925m == null || this.f66915c == null || j <= 0)) {
            if (j < j2) {
                j = j2;
            }
            if (z) {
                this.f66929y = System.currentTimeMillis();
                update(3, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(this.f66915c.isLoading()));
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - this.f66929y >= this.f66930z) {
                    this.f66929y = currentTimeMillis;
                    update(3, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(this.f66915c.isLoading()));
                }
            }
        }
        return !isCancelled() && !isFinished();
    }

    public String toString() {
        return this.f66914b.toString();
    }

    /* renamed from: org.xutils.http.HttpTask$a */
    /* loaded from: classes.dex */
    private final class C21589a {

        /* renamed from: a */
        Object f66933a;

        /* renamed from: b */
        Throwable f66934b;

        private C21589a() {
        }

        /* renamed from: a */
        public void m917a() {
            HttpException httpException;
            int code;
            RedirectHandler redirectHandler;
            RequestParams redirectParams;
            boolean z = false;
            try {
                if (File.class == HttpTask.this.f66928p) {
                    synchronized (HttpTask.f66907r) {
                        while (HttpTask.f66907r.get() >= 3 && !HttpTask.this.isCancelled()) {
                            try {
                                HttpTask.f66907r.wait(10L);
                            } catch (InterruptedException unused) {
                                z = true;
                            } catch (Throwable unused2) {
                            }
                        }
                    }
                    HttpTask.f66907r.incrementAndGet();
                }
                if (z || HttpTask.this.isCancelled()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("cancelled before request");
                    sb.append(z ? "(interrupted)" : "");
                    throw new Callback.CancelledException(sb.toString());
                }
                HttpTask.this.f66915c.setRequestInterceptListener(HttpTask.this.f66926n);
                this.f66933a = HttpTask.this.f66915c.loadResult();
                if (this.f66934b != null) {
                    throw this.f66934b;
                } else if (File.class == HttpTask.this.f66928p) {
                    synchronized (HttpTask.f66907r) {
                        HttpTask.f66907r.decrementAndGet();
                        HttpTask.f66907r.notifyAll();
                    }
                }
            } catch (Throwable th) {
                try {
                    this.f66934b = th;
                    if ((th instanceof HttpException) && !(((code = (httpException = (HttpException) th).getCode()) != 301 && code != 302) || (redirectHandler = HttpTask.this.f66914b.getRedirectHandler()) == null || (redirectParams = redirectHandler.getRedirectParams(HttpTask.this.f66915c)) == null)) {
                        if (redirectParams.getMethod() == null) {
                            redirectParams.setMethod(HttpTask.this.f66914b.getMethod());
                        }
                        HttpTask.this.f66914b = redirectParams;
                        HttpTask.this.f66915c = HttpTask.this.m925c();
                        this.f66934b = new HttpRedirectException(code, httpException.getMessage(), httpException.getResult());
                    }
                    if (File.class == HttpTask.this.f66928p) {
                        synchronized (HttpTask.f66907r) {
                            HttpTask.f66907r.decrementAndGet();
                            HttpTask.f66907r.notifyAll();
                        }
                    }
                } catch (Throwable th2) {
                    if (File.class == HttpTask.this.f66928p) {
                        synchronized (HttpTask.f66907r) {
                            HttpTask.f66907r.decrementAndGet();
                            HttpTask.f66907r.notifyAll();
                        }
                    }
                    throw th2;
                }
            }
        }
    }
}
