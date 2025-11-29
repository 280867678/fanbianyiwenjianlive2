package com.hwangjr.rxbus;

import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.entity.DeadEvent;
import com.hwangjr.rxbus.entity.EventType;
import com.hwangjr.rxbus.entity.ProducerEvent;
import com.hwangjr.rxbus.entity.SubscriberEvent;
import com.hwangjr.rxbus.finder.Finder;
import com.hwangjr.rxbus.thread.ThreadEnforcer;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArraySet;
import p471rx.functions.Action1;

/* loaded from: classes.dex */
public class Bus {
    public static final String DEFAULT_IDENTIFIER = "default";
    private final ThreadEnforcer enforcer;
    private final Finder finder;
    private final ConcurrentMap<Class<?>, Set<Class<?>>> flattenHierarchyCache;
    private final String identifier;
    private final ConcurrentMap<EventType, ProducerEvent> producersByType;
    private final ConcurrentMap<EventType, Set<SubscriberEvent>> subscribersByType;

    public Bus() {
        this(DEFAULT_IDENTIFIER);
    }

    public Bus(String str) {
        this(ThreadEnforcer.MAIN, str);
    }

    public Bus(ThreadEnforcer threadEnforcer) {
        this(threadEnforcer, DEFAULT_IDENTIFIER);
    }

    public Bus(ThreadEnforcer threadEnforcer, String str) {
        this(threadEnforcer, str, Finder.ANNOTATED);
    }

    Bus(ThreadEnforcer threadEnforcer, String str, Finder finder) {
        this.subscribersByType = new ConcurrentHashMap();
        this.producersByType = new ConcurrentHashMap();
        this.flattenHierarchyCache = new ConcurrentHashMap();
        this.enforcer = threadEnforcer;
        this.identifier = str;
        this.finder = finder;
    }

    public String toString() {
        return "[Bus \"" + this.identifier + "\"]";
    }

    public void register(Object obj) {
        Set<SubscriberEvent> putIfAbsent;
        if (obj != null) {
            this.enforcer.enforce(this);
            Map<EventType, ProducerEvent> findAllProducers = this.finder.findAllProducers(obj);
            for (EventType eventType : findAllProducers.keySet()) {
                ProducerEvent producerEvent = findAllProducers.get(eventType);
                ProducerEvent putIfAbsent2 = this.producersByType.putIfAbsent(eventType, producerEvent);
                if (putIfAbsent2 == null) {
                    Set<SubscriberEvent> set = this.subscribersByType.get(eventType);
                    if (set != null && !set.isEmpty()) {
                        for (SubscriberEvent subscriberEvent : set) {
                            dispatchProducerResult(subscriberEvent, producerEvent);
                        }
                    }
                } else {
                    throw new IllegalArgumentException("Producer method for type " + eventType + " found on type " + producerEvent.getTarget().getClass() + ", but already registered by type " + putIfAbsent2.getTarget().getClass() + ".");
                }
            }
            Map<EventType, Set<SubscriberEvent>> findAllSubscribers = this.finder.findAllSubscribers(obj);
            for (EventType eventType2 : findAllSubscribers.keySet()) {
                Set<SubscriberEvent> set2 = this.subscribersByType.get(eventType2);
                if (set2 == null && (putIfAbsent = this.subscribersByType.putIfAbsent(eventType2, (set2 = new CopyOnWriteArraySet<>()))) != null) {
                    set2 = putIfAbsent;
                }
                if (!set2.addAll(findAllSubscribers.get(eventType2))) {
                    throw new IllegalArgumentException("Object already registered.");
                }
            }
            for (Map.Entry<EventType, Set<SubscriberEvent>> entry : findAllSubscribers.entrySet()) {
                ProducerEvent producerEvent2 = this.producersByType.get(entry.getKey());
                if (producerEvent2 != null && producerEvent2.isValid()) {
                    for (SubscriberEvent subscriberEvent2 : entry.getValue()) {
                        if (!producerEvent2.isValid()) {
                            break;
                        } else if (subscriberEvent2.isValid()) {
                            dispatchProducerResult(subscriberEvent2, producerEvent2);
                        }
                    }
                }
            }
            return;
        }
        throw new NullPointerException("Object to register must not be null.");
    }

    private void dispatchProducerResult(final SubscriberEvent subscriberEvent, ProducerEvent producerEvent) {
        producerEvent.produce().subscribe(new Action1<Object>() { // from class: com.hwangjr.rxbus.Bus.1
            @Override // p471rx.functions.Action1
            public void call(Object obj) {
                if (obj != null) {
                    Bus.this.dispatch(obj, subscriberEvent);
                }
            }
        });
    }

    @Deprecated
    public boolean hasRegistered(Object obj) {
        boolean z;
        if (obj != null) {
            Map<EventType, ProducerEvent> findAllProducers = this.finder.findAllProducers(obj);
            boolean z2 = false;
            for (EventType eventType : findAllProducers.keySet()) {
                z2 = this.producersByType.containsValue(findAllProducers.get(eventType));
                if (z2) {
                    break;
                }
            }
            if (!z2) {
                Map<EventType, Set<SubscriberEvent>> findAllSubscribers = this.finder.findAllSubscribers(obj);
                z = false;
                for (EventType eventType2 : findAllSubscribers.keySet()) {
                    Set<SubscriberEvent> set = this.subscribersByType.get(eventType2);
                    if (set != null && set.size() > 0) {
                        Set<SubscriberEvent> set2 = findAllSubscribers.get(eventType2);
                        z = set.contains(!set2.isEmpty() ? set2.iterator().next() : null);
                        if (z) {
                            break;
                        }
                    }
                }
            } else {
                z = false;
            }
            return z2 || z;
        }
        throw new NullPointerException("Object to register must not be null.");
    }

    public void unregister(Object obj) {
        if (obj != null) {
            this.enforcer.enforce(this);
            for (Map.Entry<EventType, ProducerEvent> entry : this.finder.findAllProducers(obj).entrySet()) {
                EventType key = entry.getKey();
                ProducerEvent producerForEventType = getProducerForEventType(key);
                ProducerEvent value = entry.getValue();
                if (value == null || !value.equals(producerForEventType)) {
                    throw new IllegalArgumentException("Missing event producer for an annotated method. Is " + obj.getClass() + " registered?");
                }
                this.producersByType.remove(key).invalidate();
            }
            for (Map.Entry<EventType, Set<SubscriberEvent>> entry2 : this.finder.findAllSubscribers(obj).entrySet()) {
                Set<SubscriberEvent> subscribersForEventType = getSubscribersForEventType(entry2.getKey());
                Set<SubscriberEvent> value2 = entry2.getValue();
                if (subscribersForEventType == null || !subscribersForEventType.containsAll(value2)) {
                    throw new IllegalArgumentException("Missing event subscriber for an annotated method. Is " + obj.getClass() + " registered?");
                }
                for (SubscriberEvent subscriberEvent : subscribersForEventType) {
                    if (value2.contains(subscriberEvent)) {
                        subscriberEvent.invalidate();
                    }
                }
                subscribersForEventType.removeAll(value2);
            }
            return;
        }
        throw new NullPointerException("Object to unregister must not be null.");
    }

    public void post(Object obj) {
        post(Tag.DEFAULT, obj);
    }

    public void post(String str, Object obj) {
        if (obj != null) {
            this.enforcer.enforce(this);
            boolean z = false;
            for (Class<?> cls : flattenHierarchy(obj.getClass())) {
                Set<SubscriberEvent> subscribersForEventType = getSubscribersForEventType(new EventType(str, cls));
                if (subscribersForEventType != null && !subscribersForEventType.isEmpty()) {
                    z = true;
                    for (SubscriberEvent subscriberEvent : subscribersForEventType) {
                        dispatch(obj, subscriberEvent);
                    }
                }
            }
            if (!(z || (obj instanceof DeadEvent))) {
                post(new DeadEvent(this, obj));
                return;
            }
            return;
        }
        throw new NullPointerException("Event to post must not be null.");
    }

    protected void dispatch(Object obj, SubscriberEvent subscriberEvent) {
        if (subscriberEvent.isValid()) {
            subscriberEvent.handle(obj);
        }
    }

    ProducerEvent getProducerForEventType(EventType eventType) {
        return this.producersByType.get(eventType);
    }

    Set<SubscriberEvent> getSubscribersForEventType(EventType eventType) {
        return this.subscribersByType.get(eventType);
    }

    Set<Class<?>> flattenHierarchy(Class<?> cls) {
        Set<Class<?>> set = this.flattenHierarchyCache.get(cls);
        if (set != null) {
            return set;
        }
        Set<Class<?>> classesFor = getClassesFor(cls);
        Set<Class<?>> putIfAbsent = this.flattenHierarchyCache.putIfAbsent(cls, classesFor);
        return putIfAbsent == null ? classesFor : putIfAbsent;
    }

    private Set<Class<?>> getClassesFor(Class<?> cls) {
        LinkedList linkedList = new LinkedList();
        HashSet hashSet = new HashSet();
        linkedList.add(cls);
        while (!linkedList.isEmpty()) {
            Class cls2 = (Class) linkedList.remove(0);
            hashSet.add(cls2);
            Class superclass = cls2.getSuperclass();
            if (superclass != null) {
                linkedList.add(superclass);
            }
        }
        return hashSet;
    }
}
