package com.gg.ssp.net.x.a.a;

import com.gg.ssp.net.x.a.d;
import java.util.concurrent.Executor;

/* access modifiers changed from: package-private */
/* compiled from: TaskProxy */
public class j<ResultType> extends a<ResultType> {
    static final m a = new m(null);
    static final d b = new d(true);
    private final a<ResultType> c;
    private final Executor d;
    private volatile boolean e = false;
    private volatile boolean f = false;

    j(a<ResultType> aVar) {
        super(aVar);
        this.c = aVar;
        this.c.setTaskProxy(this);
        setTaskProxy(null);
        Executor executor = aVar.getExecutor();
        this.d = executor == null ? b : executor;
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.net.x.a.a.a
    public final ResultType doBackground() {
        onWaiting();
        this.d.execute(new h(this.c.getPriority(), new k(this)));
        return null;
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.net.x.a.a.a
    public void onWaiting() {
        setState(b.WAITING);
        a.obtainMessage(1000000001, this).sendToTarget();
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.net.x.a.a.a
    public void onStarted() {
        setState(b.STARTED);
        a.obtainMessage(1000000002, this).sendToTarget();
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.net.x.a.a.a
    public void onSuccess(ResultType resulttype) {
        setState(b.SUCCESS);
        a.obtainMessage(1000000003, this).sendToTarget();
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.net.x.a.a.a
    public void onError(Throwable th, boolean z) {
        setState(b.ERROR);
        a.obtainMessage(1000000004, new l(this, th)).sendToTarget();
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.net.x.a.a.a
    public void onUpdate(int i, Object... objArr) {
        a.obtainMessage(1000000005, i, i, new l(this, objArr)).sendToTarget();
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.net.x.a.a.a
    public void onCancelled(d dVar) {
        setState(b.CANCELLED);
        a.obtainMessage(1000000006, new l(this, dVar)).sendToTarget();
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.net.x.a.a.a
    public void onFinished() {
        a.obtainMessage(1000000007, this).sendToTarget();
    }

    /* access modifiers changed from: package-private */
    @Override // com.gg.ssp.net.x.a.a.a
    public final void setState(b bVar) {
        super.setState(bVar);
        this.c.setState(bVar);
    }

    @Override // com.gg.ssp.net.x.a.a.a
    public final c getPriority() {
        return this.c.getPriority();
    }

    @Override // com.gg.ssp.net.x.a.a.a
    public final Executor getExecutor() {
        return this.d;
    }
}
