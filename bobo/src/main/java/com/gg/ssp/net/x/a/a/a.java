package com.gg.ssp.net.x.a.a;

import com.gg.ssp.net.x.a.c;
import com.gg.ssp.net.x.a.d;
import java.util.concurrent.Executor;

/* compiled from: AbsTask */
public abstract class a<ResultType> implements c {
    private final c cancelHandler;
    private volatile boolean isCancelled;
    private ResultType result;
    private volatile b state;
    private j taskProxy;

    /* access modifiers changed from: protected */
    public void cancelWorks() {
    }

    /* access modifiers changed from: protected */
    public abstract ResultType doBackground();

    public Executor getExecutor() {
        return null;
    }

    public c getPriority() {
        return null;
    }

    /* access modifiers changed from: protected */
    public boolean isCancelFast() {
        return false;
    }

    /* access modifiers changed from: protected */
    public void onCancelled(d dVar) {
    }

    /* access modifiers changed from: protected */
    public abstract void onError(Throwable th, boolean z);

    /* access modifiers changed from: protected */
    public void onFinished() {
    }

    /* access modifiers changed from: protected */
    public void onStarted() {
    }

    /* access modifiers changed from: protected */
    public abstract void onSuccess(ResultType resulttype);

    /* access modifiers changed from: protected */
    public void onUpdate(int i, Object... objArr) {
    }

    /* access modifiers changed from: protected */
    public void onWaiting() {
    }

    public a() {
        this(null);
    }

    public a(c cVar) {
        this.taskProxy = null;
        this.isCancelled = false;
        this.state = b.IDLE;
        this.cancelHandler = cVar;
    }

    /* access modifiers changed from: protected */
    public final void update(int i, Object... objArr) {
        j jVar = this.taskProxy;
        if (jVar != null) {
            jVar.onUpdate(i, objArr);
        }
    }

    @Override // com.gg.ssp.net.x.a.c
    public final void cancel() {
        if (!this.isCancelled) {
            synchronized (this) {
                if (!this.isCancelled) {
                    this.isCancelled = true;
                    cancelWorks();
                    if (this.cancelHandler != null && !this.cancelHandler.isCancelled()) {
                        this.cancelHandler.cancel();
                    }
                    if (this.state == b.WAITING || (this.state == b.STARTED && isCancelFast())) {
                        if (this.taskProxy != null) {
                            this.taskProxy.onCancelled(new d("cancelled by user"));
                            this.taskProxy.onFinished();
                        } else if (this instanceof j) {
                            onCancelled(new d("cancelled by user"));
                            onFinished();
                        }
                    }
                }
            }
        }
    }

    @Override // com.gg.ssp.net.x.a.c
    public final boolean isCancelled() {
        c cVar;
        return this.isCancelled || this.state == b.CANCELLED || ((cVar = this.cancelHandler) != null && cVar.isCancelled());
    }

    public final boolean isFinished() {
        return this.state.a() > b.STARTED.a();
    }

    public final b getState() {
        return this.state;
    }

    public final ResultType getResult() {
        return this.result;
    }

    /* access modifiers changed from: package-private */
    public void setState(b bVar) {
        this.state = bVar;
    }

    /* access modifiers changed from: package-private */
    public final void setTaskProxy(j jVar) {
        this.taskProxy = jVar;
    }

    /* access modifiers changed from: package-private */
    public final void setResult(ResultType resulttype) {
        this.result = resulttype;
    }
}
