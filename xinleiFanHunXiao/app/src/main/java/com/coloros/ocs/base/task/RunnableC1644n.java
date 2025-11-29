package com.coloros.ocs.base.task;

/* renamed from: com.coloros.ocs.base.task.n */
/* loaded from: classes6.dex */
final class RunnableC1644n implements Runnable {

    /* renamed from: a */
    private C1643m f1049a;

    /* renamed from: b */
    private Task f1050b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1644n(C1643m mVar, Task task) {
        this.f1049a = mVar;
        this.f1050b = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Task then = this.f1049a.f1046a.then(this.f1050b.getResult());
            if (then == null) {
                this.f1049a.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            then.addOnSuccessListener(TaskExecutors.CURRENT_THREAD, this.f1049a);
            then.addOnFailureListener(TaskExecutors.CURRENT_THREAD, this.f1049a);
            then.addOnCanceledListener(TaskExecutors.CURRENT_THREAD, this.f1049a);
        } catch (RuntimeException e) {
            if (e.getCause() instanceof Exception) {
                this.f1049a.onFailure((Exception) e.getCause());
            } else {
                this.f1049a.onFailure(e);
            }
        } catch (Exception e2) {
            this.f1049a.onFailure(e2);
        }
    }
}
