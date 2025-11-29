package org.xutils.common.task;

import java.util.concurrent.Executor;
import org.xutils.common.Callback;

/* loaded from: classes3.dex */
public abstract class AbsTask<ResultType> implements Callback.Cancelable {

    /* renamed from: a */
    private C21575b f66791a;

    /* renamed from: b */
    private final Callback.Cancelable f66792b;

    /* renamed from: c */
    private volatile boolean f66793c;

    /* renamed from: d */
    private volatile State f66794d;

    /* renamed from: e */
    private ResultType f66795e;

    protected void cancelWorks() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract ResultType doBackground() throws Throwable;

    public Executor getExecutor() {
        return null;
    }

    public Priority getPriority() {
        return null;
    }

    protected boolean isCancelFast() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onCancelled(Callback.CancelledException cancelledException) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void onError(Throwable th, boolean z);

    /* JADX INFO: Access modifiers changed from: protected */
    public void onFinished() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onStarted() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void onSuccess(ResultType resulttype);

    /* JADX INFO: Access modifiers changed from: protected */
    public void onUpdate(int i, Object... objArr) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onWaiting() {
    }

    public AbsTask() {
        this(null);
    }

    public AbsTask(Callback.Cancelable cancelable) {
        this.f66791a = null;
        this.f66793c = false;
        this.f66794d = State.IDLE;
        this.f66792b = cancelable;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void update(int i, Object... objArr) {
        C21575b bVar = this.f66791a;
        if (bVar != null) {
            bVar.onUpdate(i, objArr);
        }
    }

    @Override // org.xutils.common.Callback.Cancelable
    public final synchronized void cancel() {
        if (!this.f66793c) {
            this.f66793c = true;
            cancelWorks();
            if (this.f66792b != null && !this.f66792b.isCancelled()) {
                this.f66792b.cancel();
            }
            if (this.f66794d == State.WAITING || (this.f66794d == State.STARTED && isCancelFast())) {
                if (this.f66791a != null) {
                    this.f66791a.onCancelled(new Callback.CancelledException("cancelled by user"));
                    this.f66791a.onFinished();
                } else if (this instanceof C21575b) {
                    onCancelled(new Callback.CancelledException("cancelled by user"));
                    onFinished();
                }
            }
        }
    }

    @Override // org.xutils.common.Callback.Cancelable
    public final boolean isCancelled() {
        Callback.Cancelable cancelable;
        return this.f66793c || this.f66794d == State.CANCELLED || ((cancelable = this.f66792b) != null && cancelable.isCancelled());
    }

    public final boolean isFinished() {
        return this.f66794d.value() > State.STARTED.value();
    }

    public final State getState() {
        return this.f66794d;
    }

    public final ResultType getResult() {
        return this.f66795e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo983a(State state) {
        this.f66794d = state;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m986a(C21575b bVar) {
        this.f66791a = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m987a(ResultType resulttype) {
        this.f66795e = resulttype;
    }

    /* loaded from: classes.dex */
    public enum State {
        IDLE(0),
        WAITING(1),
        STARTED(2),
        SUCCESS(3),
        CANCELLED(4),
        ERROR(5);
        
        private final int value;

        State(int i) {
            this.value = i;
        }

        public int value() {
            return this.value;
        }
    }
}
