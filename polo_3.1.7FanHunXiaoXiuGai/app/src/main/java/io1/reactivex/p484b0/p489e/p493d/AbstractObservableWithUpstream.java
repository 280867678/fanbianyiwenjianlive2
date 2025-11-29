package io1.reactivex.p484b0.p489e.p493d;

import io1.reactivex.Observable;
import io1.reactivex.ObservableSource;
import io1.reactivex.p484b0.p487c.HasUpstreamObservableSource;

/* renamed from: f.a.b0.e.d.a */
/* loaded from: classes2.dex */
public abstract class AbstractObservableWithUpstream<T, U> extends Observable<U> implements HasUpstreamObservableSource<T> {

    /* renamed from: b */
    public final ObservableSource<T> f20595b;

    public AbstractObservableWithUpstream(ObservableSource<T> pVar) {
        this.f20595b = pVar;
    }
}
