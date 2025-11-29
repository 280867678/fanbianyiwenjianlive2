package org.apache.http.impl.client;

import java.util.concurrent.FutureTask;
import org.apache.http.client.methods.HttpUriRequest;

/* loaded from: classes3.dex */
public class HttpRequestFutureTask<V> extends FutureTask<V> {

    /* renamed from: a */
    public final HttpUriRequest f43351a;

    /* renamed from: b */
    public final HttpRequestTaskCallable<V> f43352b;

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public boolean cancel(boolean z) {
        this.f43352b.m1452a();
        if (z) {
            this.f43351a.abort();
        }
        return super.cancel(z);
    }

    public String toString() {
        return this.f43351a.mo702h().getUri();
    }
}
