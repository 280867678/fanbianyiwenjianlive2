package com.google.common.eventbus;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class Subscriber {

    /* renamed from: a */
    public EventBus f25714a;
    @VisibleForTesting

    /* renamed from: b */
    public final Object f25715b;

    /* renamed from: c */
    public final Method f25716c;

    /* renamed from: com.google.common.eventbus.Subscriber$1 */
    /* loaded from: classes2.dex */
    public class RunnableC37551 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Object f25717a;
        public final /* synthetic */ Subscriber this$0;

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.this$0.mo17491b(this.f25717a);
            } catch (InvocationTargetException e) {
                this.this$0.f25714a.m17497a(e.getCause(), this.this$0.m17492a(this.f25717a));
            }
        }
    }

    @VisibleForTesting
    /* loaded from: classes2.dex */
    static final class SynchronizedSubscriber extends Subscriber {
        @Override // com.google.common.eventbus.Subscriber
        /* renamed from: b */
        public void mo17491b(Object obj) throws InvocationTargetException {
            synchronized (this) {
                Subscriber.super.mo17491b(obj);
            }
        }
    }

    @VisibleForTesting
    /* renamed from: b */
    public void mo17491b(Object obj) throws InvocationTargetException {
        try {
            Method method = this.f25716c;
            Object obj2 = this.f25715b;
            Preconditions.m19035a(obj);
            method.invoke(obj2, obj);
        } catch (IllegalAccessException e) {
            throw new Error("Method became inaccessible: " + obj, e);
        } catch (IllegalArgumentException e2) {
            throw new Error("Method rejected target/argument: " + obj, e2);
        } catch (InvocationTargetException e3) {
            if (e3.getCause() instanceof Error) {
                throw ((Error) e3.getCause());
            }
            throw e3;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Subscriber)) {
            return false;
        }
        Subscriber subscriber = (Subscriber) obj;
        return this.f25715b == subscriber.f25715b && this.f25716c.equals(subscriber.f25716c);
    }

    public final int hashCode() {
        return ((this.f25716c.hashCode() + 31) * 31) + System.identityHashCode(this.f25715b);
    }

    /* renamed from: a */
    public final SubscriberExceptionContext m17492a(Object obj) {
        return new SubscriberExceptionContext(this.f25714a, obj, this.f25715b, this.f25716c);
    }
}
