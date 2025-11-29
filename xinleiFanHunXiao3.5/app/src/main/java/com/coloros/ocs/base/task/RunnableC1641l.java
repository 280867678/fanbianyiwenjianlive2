package com.coloros.ocs.base.task;

/* renamed from: com.coloros.ocs.base.task.l */
/* loaded from: classes7.dex */
final class RunnableC1641l implements Runnable {

    /* renamed from: a */
    private Task f1044a;

    /* renamed from: b */
    private C1632c f1045b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1641l(C1632c cVar, Task task) {
        this.f1045b = cVar;
        this.f1044a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f1044a.isCanceled()) {
            this.f1045b.f1023b.tryCancel();
            return;
        }
        Object obj = null;
        try {
            obj = this.f1045b.f1022a.then(this.f1044a);
        } catch (RuntimeException e) {
            if (e.getCause() instanceof Exception) {
                this.f1045b.f1023b.setException((Exception) e.getCause());
            } else {
                this.f1045b.f1023b.setException(e);
            }
        } catch (Exception e2) {
            this.f1045b.f1023b.setException(e2);
        }
        this.f1045b.f1023b.setResult(obj);
    }
}
