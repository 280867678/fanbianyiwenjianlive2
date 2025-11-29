package org.apache.http.client.fluent;

import org.apache.http.client.ResponseHandler;
import org.apache.http.concurrent.BasicFuture;

/* loaded from: classes3.dex */
public class Async {

    /* loaded from: classes3.dex */
    static class ExecRunnable<T> implements Runnable {

        /* renamed from: a */
        public final BasicFuture<T> f42673a;

        /* renamed from: b */
        public final Request f42674b;

        /* renamed from: c */
        public final Executor f42675c;

        /* renamed from: d */
        public final ResponseHandler<T> f42676d;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f42673a.m1892a((BasicFuture<T>) this.f42675c.m2013a(this.f42674b).m2009a(this.f42676d));
            } catch (Exception e) {
                this.f42673a.m1893a(e);
            }
        }
    }
}
