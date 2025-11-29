package f.a.c0;

import f.a.a0.e;
import f.a.b0.e.d.s;
import f.a.m;
import f.a.y.b;
import io.reactivex.internal.operators.observable.ObservablePublishAlt;
import io.reactivex.internal.operators.observable.ObservableRefCount;

/* compiled from: ConnectableObservable.java */
/* loaded from: classes2.dex */
public abstract class a<T> extends m<T> {
    public abstract void c(e<? super b> eVar);

    public final a<T> l() {
        return this instanceof s ? f.a.e0.a.a((a) new ObservablePublishAlt(((s) this).a())) : this;
    }

    public m<T> m() {
        return f.a.e0.a.a(new ObservableRefCount(l()));
    }
}
