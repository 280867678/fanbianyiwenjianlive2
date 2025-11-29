package com.coloros.ocs.base.task;

/* loaded from: classes6.dex */
final class l implements Runnable {
    private Task a;
    private c b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(c cVar, Task task) {
        this.b = cVar;
        this.a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.isCanceled()) {
            this.b.b.tryCancel();
            return;
        }
        Object obj = null;
        try {
            obj = this.b.a.then(this.a);
        } catch (RuntimeException e) {
            if (e.getCause() instanceof Exception) {
                this.b.b.setException((Exception) e.getCause());
            } else {
                this.b.b.setException(e);
            }
        } catch (Exception e2) {
            this.b.b.setException(e2);
        }
        this.b.b.setResult(obj);
    }
}
