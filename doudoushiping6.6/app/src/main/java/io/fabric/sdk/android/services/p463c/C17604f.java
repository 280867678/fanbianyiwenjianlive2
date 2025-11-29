package io.fabric.sdk.android.services.p463c;

import android.annotation.SuppressLint;

/* renamed from: io.fabric.sdk.android.services.c.f */
/* loaded from: classes.dex */
public class C17604f<T> implements AbstractC17601c<T> {

    /* renamed from: a */
    private final AbstractC17602d f55843a;

    /* renamed from: b */
    private final AbstractC17605g<T> f55844b;

    /* renamed from: c */
    private final String f55845c;

    public C17604f(AbstractC17602d dVar, AbstractC17605g<T> gVar, String str) {
        this.f55843a = dVar;
        this.f55844b = gVar;
        this.f55845c = str;
    }

    @Override // io.fabric.sdk.android.services.p463c.AbstractC17601c
    @SuppressLint({"CommitPrefEdits"})
    /* renamed from: a */
    public void mo17926a(T t) {
        AbstractC17602d dVar = this.f55843a;
        dVar.mo17929a(dVar.mo17928b().putString(this.f55845c, this.f55844b.m17924a((AbstractC17605g<T>) t)));
    }

    @Override // io.fabric.sdk.android.services.p463c.AbstractC17601c
    /* renamed from: a */
    public T mo17927a() {
        return this.f55844b.m17923a(this.f55843a.mo17930a().getString(this.f55845c, null));
    }

    @Override // io.fabric.sdk.android.services.p463c.AbstractC17601c
    @SuppressLint({"CommitPrefEdits"})
    /* renamed from: b */
    public void mo17925b() {
        this.f55843a.mo17928b().remove(this.f55845c).commit();
    }
}
