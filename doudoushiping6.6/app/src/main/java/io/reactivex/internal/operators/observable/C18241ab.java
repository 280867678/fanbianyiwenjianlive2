package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.observers.C17879g;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17773g;

/* renamed from: io.reactivex.internal.operators.observable.ab */
/* loaded from: classes3.dex */
public final class C18241ab<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    private final AbstractC17773g<? super AbstractC17789b> f58061b;

    /* renamed from: c */
    private final AbstractC17767a f58062c;

    public C18241ab(AbstractC18590z<T> zVar, AbstractC17773g<? super AbstractC17789b> gVar, AbstractC17767a aVar) {
        super(zVar);
        this.f58061b = gVar;
        this.f58062c = aVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new C17879g(agVar, this.f58061b, this.f58062c));
    }
}
