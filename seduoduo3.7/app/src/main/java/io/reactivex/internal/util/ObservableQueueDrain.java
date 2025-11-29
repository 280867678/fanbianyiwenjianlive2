package io.reactivex.internal.util;

import io.reactivex.Observer;

/* loaded from: classes2.dex */
public interface ObservableQueueDrain<T, U> {
    /* renamed from: a */
    int mo4650a(int i);

    /* renamed from: a */
    void mo4649a(Observer<? super U> observer, T t);

    /* renamed from: b */
    boolean mo4648b();

    boolean done();

    Throwable error();
}
