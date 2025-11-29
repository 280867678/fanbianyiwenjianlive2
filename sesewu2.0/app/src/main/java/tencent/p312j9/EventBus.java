package tencent.p312j9;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import tencent.p157ea.Event;
import tencent.p157ea.EventHandler;
import tencent.p157ea.Publisher;
import tencent.p157ea.Subscriber;

/* renamed from: tencent.j9.y */
/* loaded from: classes.dex */
public class EventBus implements Subscriber, Publisher {

    /* renamed from: a */
    public final Map<Class<?>, ConcurrentHashMap<EventHandler<Object>, Executor>> f11732a = new HashMap();

    /* renamed from: b */
    public Queue<Event<?>> f11733b = new ArrayDeque();

    public EventBus(Executor executor) {
    }

    @Override // tencent.p157ea.Subscriber
    /* renamed from: a */
    public synchronized <T> void mo7742a(Class<T> cls, Executor executor, EventHandler<? super T> bVar) {
        if (!this.f11732a.containsKey(cls)) {
            this.f11732a.put(cls, new ConcurrentHashMap<>());
        }
        this.f11732a.get(cls).put(bVar, executor);
    }
}
