package org.greenrobot.eventbus;

/* loaded from: classes3.dex */
public final class SubscriberExceptionEvent {

    /* renamed from: a */
    public final EventBus f44288a;

    /* renamed from: b */
    public final Throwable f44289b;

    /* renamed from: c */
    public final Object f44290c;

    /* renamed from: d */
    public final Object f44291d;

    public SubscriberExceptionEvent(EventBus eventBus, Throwable th, Object obj, Object obj2) {
        this.f44288a = eventBus;
        this.f44289b = th;
        this.f44290c = obj;
        this.f44291d = obj2;
    }
}
