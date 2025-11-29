package defpackage;

import java.util.concurrent.Future;

/* compiled from: FutureCancelableWrapper.java */
/* renamed from: mq  reason: default package */
/* loaded from: classes2.dex */
class mq implements jq {
    private Future a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public mq(Future future) {
        this.a = future;
    }

    @Override // defpackage.jq
    public void cancel() {
        Future future = this.a;
        if (future != null && !future.isDone() && !this.a.isCancelled()) {
            this.a.cancel(true);
            this.a = null;
        }
    }
}
