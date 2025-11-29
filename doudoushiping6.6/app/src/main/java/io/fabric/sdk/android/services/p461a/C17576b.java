package io.fabric.sdk.android.services.p461a;

import android.content.Context;

/* renamed from: io.fabric.sdk.android.services.a.b */
/* loaded from: classes.dex */
public class C17576b<T> extends AbstractC17575a<T> {

    /* renamed from: a */
    private T f55798a;

    public C17576b() {
        this(null);
    }

    public C17576b(AbstractC17577c<T> cVar) {
        super(cVar);
    }

    @Override // io.fabric.sdk.android.services.p461a.AbstractC17575a
    /* renamed from: b */
    protected void mo17989b(Context context) {
        this.f55798a = null;
    }

    @Override // io.fabric.sdk.android.services.p461a.AbstractC17575a
    /* renamed from: c */
    protected T mo17988c(Context context) {
        return this.f55798a;
    }

    @Override // io.fabric.sdk.android.services.p461a.AbstractC17575a
    /* renamed from: a */
    protected void mo17990a(Context context, T t) {
        this.f55798a = t;
    }
}
