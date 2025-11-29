package com.google.common.eventbus;

import com.google.common.base.Preconditions;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class SubscriberExceptionContext {

    /* renamed from: a */
    public final EventBus f25718a;

    /* renamed from: b */
    public final Object f25719b;

    /* renamed from: c */
    public final Object f25720c;

    /* renamed from: d */
    public final Method f25721d;

    public SubscriberExceptionContext(EventBus eventBus, Object obj, Object obj2, Method method) {
        Preconditions.m19035a(eventBus);
        this.f25718a = eventBus;
        Preconditions.m19035a(obj);
        this.f25719b = obj;
        Preconditions.m19035a(obj2);
        this.f25720c = obj2;
        Preconditions.m19035a(method);
        this.f25721d = method;
    }

    /* renamed from: a */
    public Object m17490a() {
        return this.f25719b;
    }

    /* renamed from: b */
    public EventBus m17489b() {
        return this.f25718a;
    }

    /* renamed from: c */
    public Object m17488c() {
        return this.f25720c;
    }

    /* renamed from: d */
    public Method m17487d() {
        return this.f25721d;
    }
}
