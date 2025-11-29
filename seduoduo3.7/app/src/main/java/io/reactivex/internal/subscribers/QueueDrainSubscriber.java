package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.QueueDrain;
import io.reactivex.internal.util.QueueDrainHelper;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public abstract class QueueDrainSubscriber<T, U, V> extends QueueDrainSubscriberPad4 implements FlowableSubscriber<T>, QueueDrain<U, V> {

    /* renamed from: c */
    public final Subscriber<? super V> f39767c;

    /* renamed from: d */
    public final SimplePlainQueue<U> f39768d;

    /* renamed from: e */
    public volatile boolean f39769e;

    /* renamed from: f */
    public volatile boolean f39770f;

    /* renamed from: g */
    public Throwable f39771g;

    public QueueDrainSubscriber(Subscriber<? super V> subscriber, SimplePlainQueue<U> simplePlainQueue) {
        this.f39767c = subscriber;
        this.f39768d = simplePlainQueue;
    }

    /* renamed from: a */
    public final void m4729a(U u, boolean z, Disposable disposable) {
        Subscriber<? super V> subscriber = this.f39767c;
        SimplePlainQueue<U> simplePlainQueue = this.f39768d;
        if (m4725g()) {
            long j = this.f39772b.get();
            if (j != 0) {
                if (mo4637a(subscriber, u) && j != Long.MAX_VALUE) {
                    mo4638a(1L);
                }
                if (mo4639a(-1) == 0) {
                    return;
                }
            } else {
                disposable.mo124a();
                subscriber.mo290a((Throwable) new MissingBackpressureException("Could not emit buffer due to lack of requests"));
                return;
            }
        } else {
            simplePlainQueue.offer(u);
            if (!m4726f()) {
                return;
            }
        }
        QueueDrainHelper.m4630a(simplePlainQueue, subscriber, z, disposable, this);
    }

    /* renamed from: a */
    public boolean mo4637a(Subscriber<? super V> subscriber, U u) {
        return false;
    }

    @Override // io.reactivex.internal.util.QueueDrain
    /* renamed from: b */
    public final boolean mo4636b() {
        return this.f39769e;
    }

    @Override // io.reactivex.internal.util.QueueDrain
    public final boolean done() {
        return this.f39770f;
    }

    @Override // io.reactivex.internal.util.QueueDrain
    /* renamed from: e */
    public final long mo4635e() {
        return this.f39772b.get();
    }

    @Override // io.reactivex.internal.util.QueueDrain
    public final Throwable error() {
        return this.f39771g;
    }

    /* renamed from: f */
    public final boolean m4726f() {
        return this.f39773a.getAndIncrement() == 0;
    }

    /* renamed from: g */
    public final boolean m4725g() {
        return this.f39773a.get() == 0 && this.f39773a.compareAndSet(0, 1);
    }

    /* renamed from: b */
    public final void m4727b(U u, boolean z, Disposable disposable) {
        Subscriber<? super V> subscriber = this.f39767c;
        SimplePlainQueue<U> simplePlainQueue = this.f39768d;
        if (m4725g()) {
            long j = this.f39772b.get();
            if (j == 0) {
                this.f39769e = true;
                disposable.mo124a();
                subscriber.mo290a((Throwable) new MissingBackpressureException("Could not emit buffer due to lack of requests"));
                return;
            } else if (simplePlainQueue.isEmpty()) {
                if (mo4637a(subscriber, u) && j != Long.MAX_VALUE) {
                    mo4638a(1L);
                }
                if (mo4639a(-1) == 0) {
                    return;
                }
            } else {
                simplePlainQueue.offer(u);
            }
        } else {
            simplePlainQueue.offer(u);
            if (!m4726f()) {
                return;
            }
        }
        QueueDrainHelper.m4630a(simplePlainQueue, subscriber, z, disposable, this);
    }

    @Override // io.reactivex.internal.util.QueueDrain
    /* renamed from: a */
    public final int mo4639a(int i) {
        return this.f39773a.addAndGet(i);
    }

    @Override // io.reactivex.internal.util.QueueDrain
    /* renamed from: a */
    public final long mo4638a(long j) {
        return this.f39772b.addAndGet(-j);
    }

    /* renamed from: b */
    public final void m4728b(long j) {
        if (SubscriptionHelper.m4703b(j)) {
            BackpressureHelper.m4693a(this.f39772b, j);
        }
    }
}
