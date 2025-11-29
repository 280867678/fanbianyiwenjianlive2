package io.reactivex.internal.util;

import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public interface QueueDrain<T, U> {
    /* renamed from: a */
    int mo4639a(int i);

    /* renamed from: a */
    long mo4638a(long j);

    /* renamed from: a */
    boolean mo4637a(Subscriber<? super U> subscriber, T t);

    /* renamed from: b */
    boolean mo4636b();

    boolean done();

    /* renamed from: e */
    long mo4635e();

    Throwable error();
}
