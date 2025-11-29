package io.reactivex.internal.util;

import java.util.concurrent.CountDownLatch;

/* compiled from: BlockingIgnoringReceiver.java */
/* loaded from: classes2.dex */
public final class d extends CountDownLatch implements fs<Throwable>, zr {
    public Throwable a;

    public d() {
        super(1);
    }

    /* renamed from: a */
    public void accept(Throwable th) {
        this.a = th;
        countDown();
    }

    @Override // defpackage.zr
    public void run() {
        countDown();
    }
}
