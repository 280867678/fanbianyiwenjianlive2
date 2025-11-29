package io.reactivex.internal.util;

import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17773g;
import java.util.concurrent.CountDownLatch;

/* renamed from: io.reactivex.internal.util.d */
/* loaded from: classes.dex */
public final class C18523d extends CountDownLatch implements AbstractC17767a, AbstractC17773g<Throwable> {

    /* renamed from: a */
    public Throwable f58995a;

    public C18523d() {
        super(1);
    }

    /* renamed from: a */
    public void accept(Throwable th) {
        this.f58995a = th;
        countDown();
    }

    @Override // io.reactivex.p468c.AbstractC17767a
    public void run() {
        countDown();
    }
}
