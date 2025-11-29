package com.tencent.qcloud.core.task;

import bolts.ExecutorException;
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
import p007c.CancellationToken;
import p007c.CancellationTokenSource;
import p007c.Continuation;
import p007c.Task;
import p007c.TaskCompletionSource;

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
    public CancellationTokenSource mCancellationTokenSource;
    public int mState;
    public Task<T> mTask;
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

    /* renamed from: com.tencent.qcloud.core.task.QCloudTask$a */
    /* loaded from: classes2.dex */
    public class C3460a implements Continuation<T, Task<Void>> {

        /* renamed from: com.tencent.qcloud.core.task.QCloudTask$a$a */
        /* loaded from: classes2.dex */
        public class CallableC3461a implements Callable<Void> {
            public CallableC3461a() {
            }

            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                try {
                    QCloudTask.this.onFailure();
                    return null;
                } catch (Exception e) {
                    throw new Error(e);
                }
            }
        }

        /* renamed from: com.tencent.qcloud.core.task.QCloudTask$a$b */
        /* loaded from: classes2.dex */
        public class CallableC3462b implements Callable<Void> {
            public CallableC3462b() {
            }

            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                try {
                    QCloudTask.this.onSuccess();
                    return null;
                } catch (Exception e) {
                    throw new Error(e);
                }
            }
        }

        public C3460a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p007c.Continuation
        /* renamed from: a */
        public Task<Void> mo12402a(Task<T> gVar) throws Exception {
            if (gVar.m21509e() || gVar.m21513c()) {
                if (QCloudTask.this.observerExecutor != null) {
                    return Task.m21519a(new CallableC3461a(), QCloudTask.this.observerExecutor);
                }
                QCloudTask.this.onFailure();
                return null;
            } else if (QCloudTask.this.observerExecutor != null) {
                return Task.m21519a(new CallableC3462b(), QCloudTask.this.observerExecutor);
            } else {
                QCloudTask.this.onSuccess();
                return null;
            }
        }
    }

    /* renamed from: com.tencent.qcloud.core.task.QCloudTask$b */
    /* loaded from: classes2.dex */
    public class RunnableC3463b implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ long f10355b;

        /* renamed from: c */
        public final /* synthetic */ long f10356c;

        public RunnableC3463b(long j, long j2) {
            this.f10355b = j;
            this.f10356c = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (QCloudProgressListener qCloudProgressListener : new ArrayList(QCloudTask.this.mProgressListeners)) {
                qCloudProgressListener.onProgress(this.f10355b, this.f10356c);
            }
        }
    }

    /* renamed from: com.tencent.qcloud.core.task.QCloudTask$c */
    /* loaded from: classes2.dex */
    public class RunnableC3464c implements Runnable {
        public RunnableC3464c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            for (QCloudTaskStateListener qCloudTaskStateListener : new ArrayList(QCloudTask.this.mStateListeners)) {
                qCloudTaskStateListener.onStateChanged(QCloudTask.this.identifier, QCloudTask.this.mState);
            }
        }
    }

    /* renamed from: com.tencent.qcloud.core.task.QCloudTask$d */
    /* loaded from: classes2.dex */
    public static class RunnableC3465d<TResult> implements Runnable, Comparable<Runnable> {

        /* renamed from: g */
        public static AtomicInteger f10359g = new AtomicInteger(0);

        /* renamed from: b */
        public TaskCompletionSource<TResult> f10360b;

        /* renamed from: c */
        public CancellationToken f10361c;

        /* renamed from: d */
        public Callable<TResult> f10362d;

        /* renamed from: e */
        public int f10363e;

        /* renamed from: f */
        public int f10364f = f10359g.addAndGet(1);

        public RunnableC3465d(TaskCompletionSource<TResult> hVar, CancellationToken cVar, Callable<TResult> callable, int i) {
            this.f10360b = hVar;
            this.f10361c = cVar;
            this.f10362d = callable;
            this.f10363e = i;
        }

        /* renamed from: a */
        public int compareTo(Runnable runnable) {
            if (!(runnable instanceof RunnableC3465d)) {
                return 0;
            }
            RunnableC3465d dVar = (RunnableC3465d) runnable;
            int i = dVar.f10363e - this.f10363e;
            return i != 0 ? i : this.f10364f - dVar.f10364f;
        }

        @Override // java.lang.Runnable
        public void run() {
            CancellationToken cVar = this.f10361c;
            if (cVar == null || !cVar.m21536a()) {
                try {
                    this.f10360b.m21502a((TaskCompletionSource<TResult>) this.f10362d.call());
                } catch (CancellationException unused) {
                    this.f10360b.m21501b();
                } catch (Exception e) {
                    this.f10360b.m21503a(e);
                }
            } else {
                this.f10360b.m21501b();
            }
        }
    }

    public QCloudTask(String str, Object obj) {
        this.identifier = str;
        this.tag = obj;
    }

    public static <TResult> Task<TResult> callTask(Callable<TResult> callable, Executor executor, CancellationToken cVar, int i) {
        TaskCompletionSource hVar = new TaskCompletionSource();
        try {
            executor.execute(new RunnableC3465d(hVar, cVar, callable, i));
        } catch (Exception e) {
            hVar.m21503a((Exception) new ExecutorException(e));
        }
        return hVar.m21504a();
    }

    private void executeListener(Runnable runnable) {
        Executor executor = this.observerExecutor;
        if (executor != null) {
            executor.execute(runnable);
        } else {
            runnable.run();
        }
    }

    private synchronized void setState(int i) {
        this.mState = i;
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
            QCloudLogger.m12412d(TaskManager.TASK_LOG_TAG, "[Task] %s start testExecute", getIdentifier());
            onStateChanged(2);
            T execute = execute();
            QCloudLogger.m12412d(TaskManager.TASK_LOG_TAG, "[Task] %s complete", getIdentifier());
            onStateChanged(3);
            this.taskManager.remove(this);
            return execute;
        } catch (Throwable th) {
            QCloudLogger.m12412d(TaskManager.TASK_LOG_TAG, "[Task] %s complete", getIdentifier());
            onStateChanged(3);
            this.taskManager.remove(this);
            throw th;
        }
    }

    public void cancel() {
        QCloudLogger.m12412d(TaskManager.TASK_LOG_TAG, "[Call] %s cancel", this);
        CancellationTokenSource eVar = this.mCancellationTokenSource;
        if (eVar != null) {
            eVar.m21533a();
        }
    }

    public final Task<T> cast() {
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
        this.mTask = Task.m21520a((Callable) this);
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
        if (this.mTask.m21509e()) {
            return this.mTask.m21526a();
        }
        if (this.mTask.m21513c()) {
            return new QCloudClientException("canceled");
        }
        return null;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public T getResult() {
        return this.mTask.m21517b();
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
        CancellationTokenSource eVar = this.mCancellationTokenSource;
        return eVar != null && eVar.m21528d();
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
            executeListener(new RunnableC3463b(j, j2));
        }
    }

    public void onStateChanged(int i) {
        setState(i);
        if (this.mStateListeners.size() > 0) {
            executeListener(new RunnableC3464c());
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

    public QCloudTask<T> scheduleOn(Executor executor, CancellationTokenSource eVar) {
        return scheduleOn(executor, eVar, 2);
    }

    public void setOnRequestWeightListener(OnRequestWeightListener onRequestWeightListener) {
        this.onRequestWeightListener = onRequestWeightListener;
    }

    public QCloudTask<T> scheduleOn(Executor executor, CancellationTokenSource eVar, int i) {
        this.taskManager.add(this);
        onStateChanged(1);
        this.workerExecutor = executor;
        this.mCancellationTokenSource = eVar;
        if (i <= 0) {
            i = 2;
        }
        CancellationTokenSource eVar2 = this.mCancellationTokenSource;
        this.mTask = callTask(this, executor, eVar2 != null ? eVar2.m21529c() : null, i);
        this.mTask.m21516b(new C3460a());
        return this;
    }
}
