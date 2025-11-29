package tencent.p111cs;

import tencent.p578rr.Observable;
import tencent.p578rr.ObservableSource;

/* renamed from: tencent.cs.a */
/* loaded from: classes.dex */
public abstract class AbstractObservableWithUpstream<T, U> extends Observable<U> {

    /* renamed from: a */
    public final ObservableSource<T> f7073a;

    public AbstractObservableWithUpstream(ObservableSource<T> hVar) {
        this.f7073a = hVar;
    }
}
