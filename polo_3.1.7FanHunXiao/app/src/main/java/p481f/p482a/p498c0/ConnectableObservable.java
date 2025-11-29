package p481f.p482a.p498c0;

import io.reactivex.internal.operators.observable.ObservablePublishAlt;
import io.reactivex.internal.operators.observable.ObservableRefCount;
import p481f.p482a.Observable;
import p481f.p482a.p483a0.Consumer;
import p481f.p482a.p484b0.p489e.p493d.ObservablePublishClassic;
import p481f.p482a.p500e0.RxJavaPlugins;
import p481f.p482a.p507y.Disposable;

/* renamed from: f.a.c0.a */
/* loaded from: classes2.dex */
public abstract class ConnectableObservable<T> extends Observable<T> {
    /* renamed from: c */
    public abstract void mo116c(Consumer<? super Disposable> eVar);

    /* renamed from: l */
    public final ConnectableObservable<T> m608l() {
        return this instanceof ObservablePublishClassic ? RxJavaPlugins.m599a((ConnectableObservable) new ObservablePublishAlt(((ObservablePublishClassic) this).mo122a())) : this;
    }

    /* renamed from: m */
    public Observable<T> m607m() {
        return RxJavaPlugins.m595a(new ObservableRefCount(m608l()));
    }
}
