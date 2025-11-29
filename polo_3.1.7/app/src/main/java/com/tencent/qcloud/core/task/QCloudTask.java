package com.tencent.qcloud.core.task;

import bolts.ExecutorException;
import c.e;
import c.f;
import c.g;
import c.h;
import com.tencent.qcloud.core.common.QCloudClientException;
import com.tencent.qcloud.core.common.QCloudProgressListener;
import com.tencent.qcloud.core.common.QCloudResultListener;
import com.tencent.qcloud.core.common.QCloudServiceException;
import com.tencent.qcloud.core.common.QCloudTaskStateListener;
import com.tencent.qcloud.core.logger.QCloudLogger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public abstract class QCloudTask<T> implements Callable<T> {
    public static final int PRIORITY_HIGH = 3;
    public static final int PRIORITY_LOW = 1;
    public static final int PRIORITY_NORMAL = 2;
    public static final int STATE_COMPLETE = 3;
    public static final int STATE_EXECUTING = 2;
    public static final int STATE_QUEUEING = 1;
    public static final int WEIGHT_HIGH = 2;
    public static final int WEIGHT_LOW = 0;
    public static final int WEIGHT_NORMAL = 1;
    public final String identifier;
    public e mCancellationTokenSource;
    public int mState;
    public g<T> mTask;
    public Executor observerExecutor;
    public OnRequestWeightListener onRequestWeightListener;
    public final Object tag;
    public Executor workerExecutor;
    public int weight = 0;
    public Set<QCloudResultListener<T>> mResultListeners = new HashSet(2);
    public Set<QCloudProgressListener> mProgressListeners = new HashSet(2);
    public Set<QCloudTaskStateListener> mStateListeners = new HashSet(2);
    public TaskManager taskManager = TaskManager.getInstance();

    /* loaded from: classes2.dex */
    public interface OnRequestWeightListener {
        int onWeight();
    }

    /* loaded from: classes2.dex */
    public class a implements f<T, g<Void>> {

        /* renamed from: com.tencent.qcloud.core.task.QCloudTask$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class CallableC0044a implements Callable<Void> {
            public CallableC0044a() {
            }

            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                try {
                    QCloudTask.this.onFailure();
                    return null;
                } catch (Exception e2) {
                    throw new Error(e2);
                }
            }
        }

        /* loaded from: classes2.dex */
        public class b implements Callable<Void> {
            public b() {
            }

            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                try {
                    QCloudTask.this.onSuccess();
                    return null;
                } catch (Exception e2) {
                    throw new Error(e2);
                }
            }
        }

        public a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // c.f
        public g<Void> a(g<T> gVar) throws Exception {
            if (gVar.e() || gVar.c()) {
                if (QCloudTask.this.observerExecutor != null) {
                    return g.a(new CallableC0044a(), QCloudTask.this.observerExecutor);
                }
                QCloudTask.this.onFailure();
                return null;
            } else if (QCloudTask.this.observerExecutor != null) {
                return g.a(new b(), QCloudTask.this.observerExecutor);
            } else {
                QCloudTask.this.onSuccess();
                return null;
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ long f6380b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ long f6381c;

        public b(long j, long j2) {
            this.f6380b = j;
            this.f6381c = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (QCloudProgressListener qCloudProgressListener : new ArrayList(QCloudTask.this.mProgressListeners)) {
                qCloudProgressListener.onProgress(this.f6380b, this.f6381c);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            for (QCloudTaskStateListener qCloudTaskStateListener : new ArrayList(QCloudTask.this.mStateListeners)) {
                qCloudTaskStateListener.onStateChanged(QCloudTask.this.identifier, QCloudTask.this.mState);
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class d<TResult> implements Runnable, Comparable<Runnable> {

        /* renamed from: g  reason: collision with root package name */
        public static AtomicInteger f6384g = new AtomicInteger(0);

        /* renamed from: b  reason: collision with root package name */
        public h<TResult> f6385b;

        /* renamed from: c  reason: collision with root package name */
        public c.c f6386c;

        /* renamed from: d  reason: collision with root package name */
        public Callable<TResult> f6387d;

        /* renamed from: e  reason: collision with root package name */
        public int f6388e;

        /* renamed from: f  reason: collision with root package name */
        public int f6389f = f6384g.addAndGet(1);

        public d(h<TResult> hVar, c.c cVar, Callable<TResult> callable, int i2) {
            this.f6385b = hVar;
            this.f6386c = cVar;
            this.f6387d = callable;
            this.f6388e = i2;
        }

        /* renamed from: a */
        public int compareTo(Runnable runnable) {
            if (!(runnable instanceof d)) {
                return 0;
            }
            d dVar = (d) runnable;
            int i2 = dVar.f6388e - this.f6388e;
            return i2 != 0 ? i2 : this.f6389f - dVar.f6389f;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.c cVar = this.f6386c;
            if (cVar == null || !cVar.a()) {
                try {
                    this.f6385b.a((h<TResult>) this.f6387d.call());
                } catch (CancellationException unused) {
                    this.f6385b.b();
                } catch (Exception e2) {
                    this.f6385b.a(e2);
                }
            } else {
                this.f6385b.b();
            }
        }
    }

    public QCloudTask(String str, Object obj) {
        this.identifier = str;
        this.tag = obj;
    }

    public static <TResult> g<TResult> callTask(Callable<TResult> callable, Executor executor, c.c cVar, int i2) {
        h hVar = new h();
        try {
            executor.execute(new d(hVar, cVar, callable, i2));
        } catch (Exception e2) {
            hVar.a((Exception) new ExecutorException(e2));
        }
        return hVar.a();
    }

    private void executeListener(Runnable runnable) {
        Executor executor = this.observerExecutor;
        if (executor != null) {
            executor.execute(runnable);
        } else {
            runnable.run();
        }
    }

    private synchronized void setState(int i2) {
        this.mState = i2;
    }

    public final QCloudTask<T> addProgressListener(QCloudProgressListener qCloudProgressListener) {
        if (qCloudProgressListener != null) {
            this.mProgressListeners.add(qCloudProgressListener);
        }
        return this;
    }

    public final QCloudTask<T> addProgressListeners(List<QCloudProgressListener> list) {
        if (list != null) {
            this.mProgressListeners.addAll(list);
        }
        return this;
    }

    public final QCloudTask<T> addResultListener(QCloudResultListener<T> qCloudResultListener) {
        if (qCloudResultListener != null) {
            this.mResultListeners.add(qCloudResultListener);
        }
        return this;
    }

    public final QCloudTask<T> addResultListeners(List<QCloudResultListener<T>> list) {
        if (list != null) {
            this.mResultListeners.addAll(list);
        }
        return this;
    }

    public final QCloudTask<T> addStateListener(QCloudTaskStateListener qCloudTaskStateListener) {
        if (qCloudTaskStateListener != null) {
            this.mStateListeners.add(qCloudTaskStateListener);
        }
        return this;
    }

    public final QCloudTask<T> addStateListeners(List<QCloudTaskStateListener> list) {
        if (list != null) {
            this.mStateListeners.addAll(list);
        }
        return this;
    }

    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
        try {
            QCloudLogger.d(TaskManager.TASK_LOG_TAG, "[Task] %s start testExecute", getIdentifier());
            onStateChanged(2);
            T execute = execute();
            QCloudLogger.d(TaskManager.TASK_LOG_TAG, "[Task] %s complete", getIdentifier());
            onStateChanged(3);
            this.taskManager.remove(this);
            return execute;
        } catch (Throwable th) {
            QCloudLogger.d(TaskManager.TASK_LOG_TAG, "[Task] %s complete", getIdentifier());
            onStateChanged(3);
            this.taskManager.remove(this);
            throw th;
        }
    }

    public void cancel() {
        QCloudLogger.d(TaskManager.TASK_LOG_TAG, "[Call] %s cancel", this);
        e eVar = this.mCancellationTokenSource;
        if (eVar != null) {
            eVar.a();
        }
    }

    public final g<T> cast() {
        return this.mTask;
    }

    public abstract T execute() throws QCloudClientException, QCloudServiceException;

    public final T executeNow() throws QCloudClientException, QCloudServiceException {
        executeNowSilently();
        Exception exception = getException();
        if (exception == null) {
            return getResult();
        }
        if (exception instanceof QCloudClientException) {
            throw ((QCloudClientException) exception);
        } else if (exception instanceof QCloudServiceException) {
            throw ((QCloudServiceException) exception);
        } else {
            throw new QCloudClientException(exception);
        }
    }

    public final void executeNowSilently() {
        this.taskManager.add(this);
        onStateChanged(1);
        this.mTask = g.a((Callable) this);
    }

    public final List<QCloudProgressListener> getAllProgressListeners() {
        return new ArrayList(this.mProgressListeners);
    }

    public final List<QCloudResultListener<T>> getAllResultListeners() {
        return new ArrayList(this.mResultListeners);
    }

    public final List<QCloudTaskStateListener> getAllStateListeners() {
        return new ArrayList(this.mStateListeners);
    }

    public Exception getException() {
        if (this.mTask.e()) {
            return this.mTask.a();
        }
        if (this.mTask.c()) {
            return new QCloudClientException("canceled");
        }
        return null;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public T getResult() {
        return this.mTask.b();
    }

    public final synchronized int getState() {
        return this.mState;
    }

    public final Object getTag() {
        return this.tag;
    }

    public int getWeight() {
        OnRequestWeightListener onRequestWeightListener = this.onRequestWeightListener;
        if (onRequestWeightListener != null) {
            return onRequestWeightListener.onWeight();
        }
        return 0;
    }

    public final boolean isCanceled() {
        e eVar = this.mCancellationTokenSource;
        return eVar != null && eVar.d();
    }

    public final boolean isCompleted() {
        return getState() == 3;
    }

    public final boolean isExecuting() {
        return getState() == 2;
    }

    public final QCloudTask<T> observeOn(Executor executor) {
        this.observerExecutor = executor;
        return this;
    }

    public void onFailure() {
        Exception exception = getException();
        if (exception != null && this.mResultListeners.size() > 0) {
            for (QCloudResultListener qCloudResultListener : new ArrayList(this.mResultListeners)) {
                if (exception instanceof QCloudClientException) {
                    qCloudResultListener.onFailure((QCloudClientException) exception, null);
                } else {
                    qCloudResultListener.onFailure(null, (QCloudServiceException) exception);
                }
            }
        }
    }

    public void onProgress(long j, long j2) {
        if (this.mProgressListeners.size() > 0) {
            executeListener(new b(j, j2));
        }
    }

    public void onStateChanged(int i2) {
        setState(i2);
        if (this.mStateListeners.size() > 0) {
            executeListener(new c());
        }
    }

    public void onSuccess() {
        if (this.mResultListeners.size() > 0) {
            for (QCloudResultListener qCloudResultListener : new ArrayList(this.mResultListeners)) {
                qCloudResultListener.onSuccess(getResult());
            }
        }
    }

    public final void removeAllListeners() {
        this.mResultListeners.clear();
        this.mProgressListeners.clear();
    }

    public final QCloudTask<T> removeProgressListener(QCloudProgressListener qCloudProgressListener) {
        if (qCloudProgressListener != null) {
            this.mProgressListeners.remove(qCloudProgressListener);
        }
        return this;
    }

    public final QCloudTask<T> removeResultListener(QCloudResultListener<T> qCloudResultListener) {
        if (qCloudResultListener != null) {
            this.mResultListeners.remove(qCloudResultListener);
        }
        return this;
    }

    public final QCloudTask<T> removeStateListener(QCloudTaskStateListener qCloudTaskStateListener) {
        if (qCloudTaskStateListener != null) {
            this.mStateListeners.remove(qCloudTaskStateListener);
        }
        return this;
    }

    public QCloudTask<T> scheduleOn(Executor executor, e eVar) {
        return scheduleOn(executor, eVar, 2);
    }

    public void setOnRequestWeightListener(OnRequestWeightListener onRequestWeightListener) {
        this.onRequestWeightListener = onRequestWeightListener;
    }

    public QCloudTask<T> scheduleOn(Executor executor, e eVar, int i2) {
        this.taskManager.add(this);
        onStateChanged(1);
        this.workerExecutor = executor;
        this.mCancellationTokenSource = eVar;
        if (i2 <= 0) {
            i2 = 2;
        }
        e eVar2 = this.mCancellationTokenSource;
        this.mTask = callTask(this, executor, eVar2 != null ? eVar2.c() : null, i2);
        this.mTask.b(new a());
        return this;
    }
}
