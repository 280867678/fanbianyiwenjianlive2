package org.xutils.common.task;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.concurrent.Executor;
import org.xutils.C21620x;
import org.xutils.common.Callback;
import org.xutils.common.task.AbsTask;
import org.xutils.common.util.LogUtil;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.xutils.common.task.b */
/* loaded from: classes3.dex */
public class C21575b<ResultType> extends AbsTask<ResultType> {

    /* renamed from: e */
    static final HandlerC21578b f66829e = new HandlerC21578b();

    /* renamed from: f */
    static final PriorityExecutor f66830f = new PriorityExecutor(true);

    /* renamed from: g */
    private static final int f66831g = 1000000000;

    /* renamed from: h */
    private static final int f66832h = 1000000001;

    /* renamed from: i */
    private static final int f66833i = 1000000002;

    /* renamed from: j */
    private static final int f66834j = 1000000003;

    /* renamed from: k */
    private static final int f66835k = 1000000004;

    /* renamed from: l */
    private static final int f66836l = 1000000005;

    /* renamed from: m */
    private static final int f66837m = 1000000006;

    /* renamed from: n */
    private static final int f66838n = 1000000007;

    /* renamed from: a */
    private final AbsTask<ResultType> f66839a;

    /* renamed from: b */
    private final Executor f66840b;

    /* renamed from: c */
    private volatile boolean f66841c = false;

    /* renamed from: d */
    private volatile boolean f66842d = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C21575b(AbsTask<ResultType> absTask) {
        super(absTask);
        this.f66839a = absTask;
        this.f66839a.m986a((C21575b) this);
        m986a((C21575b) null);
        Executor executor = absTask.getExecutor();
        this.f66840b = executor == null ? f66830f : executor;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public final ResultType doBackground() throws Throwable {
        onWaiting();
        this.f66840b.execute(new RunnableC21574a(this.f66839a.getPriority(), new Runnable() { // from class: org.xutils.common.task.b.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    try {
                    } catch (Callback.CancelledException e) {
                        C21575b.this.onCancelled(e);
                    } catch (Throwable th) {
                        C21575b.this.onError(th, false);
                    }
                    if (C21575b.this.f66841c || C21575b.this.isCancelled()) {
                        throw new Callback.CancelledException("");
                    }
                    C21575b.this.onStarted();
                    if (!C21575b.this.isCancelled()) {
                        C21575b.this.f66839a.m987a((AbsTask) C21575b.this.f66839a.doBackground());
                        C21575b.this.m987a((C21575b) C21575b.this.f66839a.getResult());
                        if (!C21575b.this.isCancelled()) {
                            C21575b.this.onSuccess(C21575b.this.f66839a.getResult());
                            return;
                        }
                        throw new Callback.CancelledException("");
                    }
                    throw new Callback.CancelledException("");
                } finally {
                    C21575b.this.onFinished();
                }
            }
        }));
        return null;
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onWaiting() {
        mo983a(AbsTask.State.WAITING);
        f66829e.obtainMessage(f66832h, this).sendToTarget();
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onStarted() {
        mo983a(AbsTask.State.STARTED);
        f66829e.obtainMessage(f66833i, this).sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onSuccess(ResultType resulttype) {
        mo983a(AbsTask.State.SUCCESS);
        f66829e.obtainMessage(f66834j, this).sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onError(Throwable th, boolean z) {
        mo983a(AbsTask.State.ERROR);
        f66829e.obtainMessage(f66835k, new C21577a(this, th)).sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onUpdate(int i, Object... objArr) {
        f66829e.obtainMessage(f66836l, i, i, new C21577a(this, objArr)).sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onCancelled(Callback.CancelledException cancelledException) {
        mo983a(AbsTask.State.CANCELLED);
        f66829e.obtainMessage(f66837m, new C21577a(this, cancelledException)).sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.xutils.common.task.AbsTask
    public void onFinished() {
        f66829e.obtainMessage(f66838n, this).sendToTarget();
    }

    @Override // org.xutils.common.task.AbsTask
    /* renamed from: a */
    final void mo983a(AbsTask.State state) {
        super.mo983a(state);
        this.f66839a.mo983a(state);
    }

    @Override // org.xutils.common.task.AbsTask
    public final Priority getPriority() {
        return this.f66839a.getPriority();
    }

    @Override // org.xutils.common.task.AbsTask
    public final Executor getExecutor() {
        return this.f66840b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.xutils.common.task.b$a */
    /* loaded from: classes.dex */
    public static class C21577a {

        /* renamed from: a */
        final C21575b f66844a;

        /* renamed from: b */
        final Object[] f66845b;

        public C21577a(C21575b bVar, Object... objArr) {
            this.f66844a = bVar;
            this.f66845b = objArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.xutils.common.task.b$b */
    /* loaded from: classes3.dex */
    public static final class HandlerC21578b extends Handler {

        /* renamed from: a */
        static final /* synthetic */ boolean f66846a = !C21575b.class.desiredAssertionStatus();

        private HandlerC21578b() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object[] objArr;
            if (message.obj != null) {
                C21575b bVar = null;
                if (message.obj instanceof C21575b) {
                    bVar = (C21575b) message.obj;
                    objArr = null;
                } else if (message.obj instanceof C21577a) {
                    C21577a aVar = (C21577a) message.obj;
                    bVar = aVar.f66844a;
                    objArr = aVar.f66845b;
                } else {
                    objArr = null;
                }
                if (bVar != null) {
                    try {
                        switch (message.what) {
                            case C21575b.f66832h /* 1000000001 */:
                                bVar.f66839a.onWaiting();
                                return;
                            case C21575b.f66833i /* 1000000002 */:
                                bVar.f66839a.onStarted();
                                return;
                            case C21575b.f66834j /* 1000000003 */:
                                bVar.f66839a.onSuccess(bVar.getResult());
                                return;
                            case C21575b.f66835k /* 1000000004 */:
                                if (!f66846a && objArr == null) {
                                    throw new AssertionError();
                                }
                                Throwable th = (Throwable) objArr[0];
                                LogUtil.m975d(th.getMessage(), th);
                                bVar.f66839a.onError(th, false);
                                return;
                            case C21575b.f66836l /* 1000000005 */:
                                bVar.f66839a.onUpdate(message.arg1, objArr);
                                return;
                            case C21575b.f66837m /* 1000000006 */:
                                if (!bVar.f66841c) {
                                    bVar.f66841c = true;
                                    if (!f66846a && objArr == null) {
                                        throw new AssertionError();
                                    }
                                    bVar.f66839a.onCancelled((Callback.CancelledException) objArr[0]);
                                    return;
                                }
                                return;
                            case C21575b.f66838n /* 1000000007 */:
                                if (!bVar.f66842d) {
                                    bVar.f66842d = true;
                                    bVar.f66839a.onFinished();
                                    return;
                                }
                                return;
                            default:
                                return;
                        }
                    } catch (Throwable th2) {
                        bVar.mo983a(AbsTask.State.ERROR);
                        if (message.what != C21575b.f66835k) {
                            bVar.f66839a.onError(th2, true);
                        } else if (C21620x.isDebug()) {
                            throw new RuntimeException(th2);
                        }
                    }
                } else {
                    throw new RuntimeException("msg.obj not instanceof TaskProxy");
                }
            } else {
                throw new IllegalArgumentException("msg must not be null");
            }
        }
    }
}
