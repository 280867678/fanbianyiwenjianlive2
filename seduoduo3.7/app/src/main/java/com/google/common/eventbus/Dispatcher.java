package com.google.common.eventbus;

import com.google.common.collect.Queues;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes2.dex */
public abstract class Dispatcher {

    /* loaded from: classes2.dex */
    private static final class ImmediateDispatcher extends Dispatcher {

        /* renamed from: a */
        public static final ImmediateDispatcher f25703a = new ImmediateDispatcher();
    }

    /* loaded from: classes2.dex */
    private static final class LegacyAsyncDispatcher extends Dispatcher {

        /* renamed from: a */
        public final ConcurrentLinkedQueue<EventWithSubscriber> f25704a = Queues.m17829b();

        /* loaded from: classes2.dex */
        private static final class EventWithSubscriber {
        }
    }

    /* loaded from: classes2.dex */
    private static final class PerThreadQueuedDispatcher extends Dispatcher {

        /* renamed from: a */
        public final ThreadLocal<Queue<Event>> f25705a;

        /* renamed from: b */
        public final ThreadLocal<Boolean> f25706b;

        /* loaded from: classes2.dex */
        private static final class Event {
        }

        public PerThreadQueuedDispatcher() {
            this.f25705a = new ThreadLocal<Queue<Event>>() { // from class: com.google.common.eventbus.Dispatcher.PerThreadQueuedDispatcher.1
                @Override // java.lang.ThreadLocal
                public Queue<Event> initialValue() {
                    return Queues.m17830a();
                }
            };
            this.f25706b = new ThreadLocal<Boolean>() { // from class: com.google.common.eventbus.Dispatcher.PerThreadQueuedDispatcher.2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.lang.ThreadLocal
                public Boolean initialValue() {
                    return false;
                }
            };
        }
    }

    /* renamed from: a */
    public static Dispatcher m17499a() {
        return new PerThreadQueuedDispatcher();
    }
}
