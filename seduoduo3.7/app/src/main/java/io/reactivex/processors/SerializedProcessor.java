package io.reactivex.processors;

import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class SerializedProcessor<T> extends FlowableProcessor<T> {

    /* renamed from: b */
    public final FlowableProcessor<T> f39992b;

    /* renamed from: c */
    public boolean f39993c;

    /* renamed from: d */
    public AppendOnlyLinkedArrayList<Object> f39994d;

    /* renamed from: e */
    public volatile boolean f39995e;

    public SerializedProcessor(FlowableProcessor<T> flowableProcessor) {
        this.f39992b = flowableProcessor;
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo289a(Subscription subscription) {
        boolean z = true;
        if (!this.f39995e) {
            synchronized (this) {
                if (!this.f39995e) {
                    if (this.f39993c) {
                        AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.f39994d;
                        if (appendOnlyLinkedArrayList == null) {
                            appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>(4);
                            this.f39994d = appendOnlyLinkedArrayList;
                        }
                        appendOnlyLinkedArrayList.m4699a((AppendOnlyLinkedArrayList<Object>) NotificationLite.m4658a(subscription));
                        return;
                    }
                    this.f39993c = true;
                    z = false;
                }
            }
        }
        if (z) {
            subscription.cancel();
            return;
        }
        this.f39992b.mo289a(subscription);
        m4540l();
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f39992b.mo292a((Subscriber) subscriber);
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: c */
    public void mo288c() {
        if (!this.f39995e) {
            synchronized (this) {
                if (!this.f39995e) {
                    this.f39995e = true;
                    if (this.f39993c) {
                        AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.f39994d;
                        if (appendOnlyLinkedArrayList == null) {
                            appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>(4);
                            this.f39994d = appendOnlyLinkedArrayList;
                        }
                        appendOnlyLinkedArrayList.m4699a((AppendOnlyLinkedArrayList<Object>) NotificationLite.m4654c());
                        return;
                    }
                    this.f39993c = true;
                    this.f39992b.mo288c();
                }
            }
        }
    }

    /* renamed from: l */
    public void m4540l() {
        AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList;
        while (true) {
            synchronized (this) {
                appendOnlyLinkedArrayList = this.f39994d;
                if (appendOnlyLinkedArrayList == null) {
                    this.f39993c = false;
                    return;
                }
                this.f39994d = null;
            }
            appendOnlyLinkedArrayList.m4698a((Subscriber) this.f39992b);
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo291a(T t) {
        if (!this.f39995e) {
            synchronized (this) {
                if (!this.f39995e) {
                    if (this.f39993c) {
                        AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.f39994d;
                        if (appendOnlyLinkedArrayList == null) {
                            appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>(4);
                            this.f39994d = appendOnlyLinkedArrayList;
                        }
                        NotificationLite.m4651e(t);
                        appendOnlyLinkedArrayList.m4699a((AppendOnlyLinkedArrayList<Object>) t);
                        return;
                    }
                    this.f39993c = true;
                    this.f39992b.mo291a((FlowableProcessor<T>) t);
                    m4540l();
                }
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo290a(Throwable th) {
        boolean z;
        if (this.f39995e) {
            RxJavaPlugins.m4582b(th);
            return;
        }
        synchronized (this) {
            if (this.f39995e) {
                z = true;
            } else {
                this.f39995e = true;
                if (this.f39993c) {
                    AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.f39994d;
                    if (appendOnlyLinkedArrayList == null) {
                        appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>(4);
                        this.f39994d = appendOnlyLinkedArrayList;
                    }
                    appendOnlyLinkedArrayList.m4697b(NotificationLite.m4659a(th));
                    return;
                }
                z = false;
                this.f39993c = true;
            }
            if (z) {
                RxJavaPlugins.m4582b(th);
            } else {
                this.f39992b.mo290a(th);
            }
        }
    }
}
