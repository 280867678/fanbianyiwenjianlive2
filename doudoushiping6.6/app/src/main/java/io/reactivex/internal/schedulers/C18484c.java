package io.reactivex.internal.schedulers;

import io.reactivex.AbstractC17743ah;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17790c;
import java.util.concurrent.TimeUnit;

/* renamed from: io.reactivex.internal.schedulers.c */
/* loaded from: classes3.dex */
public final class C18484c extends AbstractC17743ah {

    /* renamed from: b */
    public static final AbstractC17743ah f58839b = new C18484c();

    /* renamed from: c */
    static final AbstractC17743ah.AbstractC17746c f58840c = new C18485a();

    /* renamed from: d */
    static final AbstractC17789b f58841d = C17790c.m17128a();

    static {
        f58841d.dispose();
    }

    private C18484c() {
    }

    @Override // io.reactivex.AbstractC17743ah
    @AbstractC17758e
    /* renamed from: a */
    public AbstractC17789b mo16610a(@AbstractC17758e Runnable runnable) {
        runnable.run();
        return f58841d;
    }

    @Override // io.reactivex.AbstractC17743ah
    @AbstractC17758e
    /* renamed from: a */
    public AbstractC17789b mo16609a(@AbstractC17758e Runnable runnable, long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException("This scheduler doesn't support delayed execution");
    }

    @Override // io.reactivex.AbstractC17743ah
    @AbstractC17758e
    /* renamed from: a */
    public AbstractC17789b mo16614a(@AbstractC17758e Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        throw new UnsupportedOperationException("This scheduler doesn't support periodic execution");
    }

    @Override // io.reactivex.AbstractC17743ah
    @AbstractC17758e
    /* renamed from: b */
    public AbstractC17743ah.AbstractC17746c mo16608b() {
        return f58840c;
    }

    /* renamed from: io.reactivex.internal.schedulers.c$a */
    /* loaded from: classes.dex */
    static final class C18485a extends AbstractC17743ah.AbstractC17746c {
        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return false;
        }

        C18485a() {
        }

        @Override // io.reactivex.AbstractC17743ah.AbstractC17746c
        @AbstractC17758e
        /* renamed from: a */
        public AbstractC17789b mo16605a(@AbstractC17758e Runnable runnable) {
            runnable.run();
            return C18484c.f58841d;
        }

        @Override // io.reactivex.AbstractC17743ah.AbstractC17746c
        @AbstractC17758e
        /* renamed from: a */
        public AbstractC17789b mo16603a(@AbstractC17758e Runnable runnable, long j, @AbstractC17758e TimeUnit timeUnit) {
            throw new UnsupportedOperationException("This scheduler doesn't support delayed execution");
        }

        @Override // io.reactivex.AbstractC17743ah.AbstractC17746c
        @AbstractC17758e
        /* renamed from: a */
        public AbstractC17789b mo16638a(@AbstractC17758e Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            throw new UnsupportedOperationException("This scheduler doesn't support periodic execution");
        }
    }
}
