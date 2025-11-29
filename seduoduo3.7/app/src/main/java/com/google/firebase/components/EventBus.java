package com.google.firebase.components;

import com.google.firebase.events.Event;
import com.google.firebase.events.EventHandler;
import com.google.firebase.events.Publisher;
import com.google.firebase.events.Subscriber;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* compiled from: com.google.firebase:firebase-components@@16.0.0 */
/* loaded from: classes2.dex */
public class EventBus implements Subscriber, Publisher {

    /* renamed from: a */
    public final Map<Class<?>, ConcurrentHashMap<EventHandler<Object>, Executor>> f26798a = new HashMap();

    /* renamed from: b */
    public Queue<Event<?>> f26799b = new ArrayDeque();

    /* renamed from: c */
    public final Executor f26800c;

    public EventBus(Executor executor) {
        this.f26800c = executor;
    }

    /* renamed from: b */
    public void m16570b(Event<?> event) {
        Preconditions.m16568a(event);
        synchronized (this) {
            if (this.f26799b != null) {
                this.f26799b.add(event);
                return;
            }
            for (Map.Entry<EventHandler<Object>, Executor> entry : m16572a(event)) {
                entry.getValue().execute(EventBus$$Lambda$1.m16569a(entry, event));
            }
        }
    }

    /* renamed from: a */
    public final synchronized Set<Map.Entry<EventHandler<Object>, Executor>> m16572a(Event<?> event) {
        ConcurrentHashMap<EventHandler<Object>, Executor> concurrentHashMap;
        concurrentHashMap = this.f26798a.get(event.m15614b());
        return concurrentHashMap == null ? Collections.emptySet() : concurrentHashMap.entrySet();
    }

    @Override // com.google.firebase.events.Subscriber
    /* renamed from: a */
    public synchronized <T> void mo15612a(Class<T> cls, Executor executor, EventHandler<? super T> eventHandler) {
        Preconditions.m16568a(cls);
        Preconditions.m16568a(eventHandler);
        Preconditions.m16568a(executor);
        if (!this.f26798a.containsKey(cls)) {
            this.f26798a.put(cls, new ConcurrentHashMap<>());
        }
        this.f26798a.get(cls).put(eventHandler, executor);
    }

    /* renamed from: a */
    public void m16573a() {
        Queue<Event<?>> queue;
        synchronized (this) {
            if (this.f26799b != null) {
                queue = this.f26799b;
                this.f26799b = null;
            } else {
                queue = null;
            }
        }
        if (queue != null) {
            for (Event<?> event : queue) {
                m16570b(event);
            }
        }
    }
}
