package com.zzhoujay.richtext.p111ig;

import java.util.concurrent.Future;

/* renamed from: com.zzhoujay.richtext.ig.FutureCancelableWrapper */
class FutureCancelableWrapper implements Cancelable {
    private Future future;

    FutureCancelableWrapper(Future future2) {
        this.future = future2;
    }

    @Override // com.zzhoujay.richtext.p111ig.Cancelable
    public void cancel() {
        Future future2 = this.future;
        if (future2 != null && !future2.isDone() && !this.future.isCancelled()) {
            this.future.cancel(true);
            this.future = null;
        }
    }
}
