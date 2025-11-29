package com.kwad.sdk.core.report;

import android.content.Context;
import com.kwad.sdk.core.network.g;
import com.kwad.sdk.core.report.c;
import com.kwad.sdk.utils.ac;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes6.dex */
public final class v<T extends c, R extends com.kwad.sdk.core.network.g> implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    protected final j<T> f3408a;

    /* renamed from: b  reason: collision with root package name */
    protected final Context f3409b;
    protected final b<T, R> c;
    protected final AtomicInteger d;

    public v(Context context, j<T> jVar, b<T, R> bVar, AtomicInteger atomicInteger) {
        this.f3409b = context;
        this.f3408a = jVar;
        this.c = bVar;
        this.d = atomicInteger;
    }

    private void a() {
        List<T> b2 = this.f3408a.b();
        if (!b2.isEmpty()) {
            a(b2);
        }
    }

    private void a(List<T> list) {
        List a2 = com.kwad.sdk.utils.v.a(list, 200);
        int size = a2.size();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        for (int i = 0; i < size; i++) {
            this.c.a((List) a2.get(i), atomicBoolean);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d.get() > 0 || !ac.b(this.f3409b)) {
            return;
        }
        a();
    }
}
