package org1.greenrobot.eventbus;

/* renamed from: h.a.a.m */
/* loaded from: classes2.dex */
public final class SubscriberExceptionEvent {

    /* renamed from: a */
    public final Throwable f20977a;

    /* renamed from: b */
    public final Object f20978b;

    /* renamed from: c */
    public final Object f20979c;

    public SubscriberExceptionEvent(EventBus cVar, Throwable th, Object obj, Object obj2) {
        this.f20977a = th;
        this.f20978b = obj;
        this.f20979c = obj2;
    }
}
