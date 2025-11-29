package io.fabric.sdk.android.services.p461a;

import android.content.Context;

/* renamed from: io.fabric.sdk.android.services.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC17575a<T> implements AbstractC17577c<T> {

    /* renamed from: a */
    private final AbstractC17577c<T> f55797a;

    /* renamed from: a */
    protected abstract void mo17990a(Context context, T t);

    /* renamed from: b */
    protected abstract void mo17989b(Context context);

    /* renamed from: c */
    protected abstract T mo17988c(Context context);

    public AbstractC17575a() {
        this(null);
    }

    public AbstractC17575a(AbstractC17577c<T> cVar) {
        this.f55797a = cVar;
    }

    @Override // io.fabric.sdk.android.services.p461a.AbstractC17577c
    /* renamed from: a */
    public final synchronized T mo17986a(Context context, AbstractC17578d<T> dVar) throws Exception {
        T c;
        c = mo17988c(context);
        if (c == null) {
            c = this.f55797a != null ? this.f55797a.mo17986a(context, dVar) : dVar.mo17792b(context);
            m17991b(context, c);
        }
        return c;
    }

    @Override // io.fabric.sdk.android.services.p461a.AbstractC17577c
    /* renamed from: a */
    public final synchronized void mo17987a(Context context) {
        mo17989b(context);
    }

    /* renamed from: b */
    private void m17991b(Context context, T t) {
        if (t != null) {
            mo17990a(context, (Context) t);
            return;
        }
        throw new NullPointerException();
    }
}
