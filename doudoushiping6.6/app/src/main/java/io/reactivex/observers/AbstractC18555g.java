package io.reactivex.observers;

import io.reactivex.AbstractC17785d;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.C17833b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.util.C18525f;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.reactivex.observers.g */
/* loaded from: classes.dex */
public abstract class AbstractC18555g implements AbstractC17785d, AbstractC17789b {

    /* renamed from: a */
    private final AtomicReference<AbstractC17789b> f59033a = new AtomicReference<>();

    /* renamed from: b */
    private final C17833b f59034b = new C17833b();

    /* renamed from: a */
    protected void m15951a() {
    }

    /* renamed from: a */
    public final void m15950a(@AbstractC17758e AbstractC17789b bVar) {
        C17871a.m16931a(bVar, "resource is null");
        this.f59034b.mo16997a(bVar);
    }

    @Override // io.reactivex.AbstractC17785d
    public final void onSubscribe(@AbstractC17758e AbstractC17789b bVar) {
        if (C18525f.m16565a(this.f59033a, bVar, getClass())) {
            m15951a();
        }
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public final void dispose() {
        if (DisposableHelper.dispose(this.f59033a)) {
            this.f59034b.dispose();
        }
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public final boolean isDisposed() {
        return DisposableHelper.isDisposed(this.f59033a.get());
    }
}
