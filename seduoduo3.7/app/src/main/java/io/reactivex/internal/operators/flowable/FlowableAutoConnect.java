package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.disposables.Disposable;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public final class FlowableAutoConnect<T> extends Flowable<T> {

    /* renamed from: b */
    public final ConnectableFlowable<? extends T> f35914b;

    /* renamed from: c */
    public final int f35915c;

    /* renamed from: d */
    public final Consumer<? super Disposable> f35916d;

    /* renamed from: e */
    public final AtomicInteger f35917e;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35914b.mo292a((Subscriber<? super Object>) subscriber);
        if (this.f35917e.incrementAndGet() == this.f35915c) {
            this.f35914b.mo5332a(this.f35916d);
        }
    }
}
