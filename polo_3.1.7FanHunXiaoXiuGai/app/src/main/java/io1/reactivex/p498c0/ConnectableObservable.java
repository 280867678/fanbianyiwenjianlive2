package io1.reactivex.p498c0;

import io.reactivex.internal.operators.observable.ObservablePublishAlt;
import io.reactivex.internal.operators.observable.ObservableRefCount;
import io1.reactivex.Observable;
import io1.reactivex.functions.Consumer;
import io1.reactivex.p484b0.p489e.p493d.ObservablePublishClassic;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;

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
