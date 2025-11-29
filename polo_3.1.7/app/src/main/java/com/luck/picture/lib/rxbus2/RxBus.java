package com.luck.picture.lib.rxbus2;

import f.a.a0.e;
import f.a.a0.h;
import f.a.a0.j;
import f.a.f;
import f.a.g0.c;
import f.a.s;
import f.a.x.c.a;
import f.a.y.b;
import io.reactivex.BackpressureStrategy;
import io.reactivex.subjects.PublishSubject;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class RxBus {
    public static final String LOG_BUS = "RXBUS_LOG";
    public static volatile RxBus defaultInstance;
    public Map<Class, List<b>> subscriptionsByEventType = new HashMap();
    public Map<Object, List<Class>> eventTypesBySubscriber = new HashMap();
    public Map<Class, List<SubscriberMethod>> subscriberMethodByEventType = new HashMap();
    public final c<Object> bus = PublishSubject.m().l();

    /* renamed from: com.luck.picture.lib.rxbus2.RxBus$4  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass4 {
        public static final /* synthetic */ int[] $SwitchMap$com$luck$picture$lib$rxbus2$ThreadMode = new int[ThreadMode.values().length];

        static {
            try {
                $SwitchMap$com$luck$picture$lib$rxbus2$ThreadMode[ThreadMode.MAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$luck$picture$lib$rxbus2$ThreadMode[ThreadMode.NEW_THREAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$luck$picture$lib$rxbus2$ThreadMode[ThreadMode.CURRENT_THREAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes.dex */
    public class Message {
        public int code;
        public Object object;

        /* JADX INFO: Access modifiers changed from: private */
        public int getCode() {
            return this.code;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object getObject() {
            return this.object;
        }

        public void setCode(int i2) {
            this.code = i2;
        }

        public void setObject(Object obj) {
            this.object = obj;
        }

        public Message() {
        }

        public Message(int i2, Object obj) {
            this.code = i2;
            this.object = obj;
        }
    }

    private void addEventTypeToMap(Object obj, Class cls) {
        List<Class> list = this.eventTypesBySubscriber.get(obj);
        if (list == null) {
            list = new ArrayList<>();
            this.eventTypesBySubscriber.put(obj, list);
        }
        if (!list.contains(cls)) {
            list.add(cls);
        }
    }

    private void addSubscriber(final SubscriberMethod subscriberMethod) {
        f fVar;
        int i2 = subscriberMethod.code;
        if (i2 == -1) {
            fVar = toObservable(subscriberMethod.eventType);
        } else {
            fVar = toObservable(i2, subscriberMethod.eventType);
        }
        addSubscriptionToMap(subscriberMethod.subscriber.getClass(), postToObservable(fVar, subscriberMethod).c(new e<Object>() { // from class: com.luck.picture.lib.rxbus2.RxBus.3
            @Override // f.a.a0.e
            public void accept(Object obj) throws Exception {
                RxBus.this.callEvent(subscriberMethod, obj);
            }
        }));
    }

    private void addSubscriberToMap(Class cls, SubscriberMethod subscriberMethod) {
        List<SubscriberMethod> list = this.subscriberMethodByEventType.get(cls);
        if (list == null) {
            list = new ArrayList<>();
            this.subscriberMethodByEventType.put(cls, list);
        }
        if (!list.contains(subscriberMethod)) {
            list.add(subscriberMethod);
        }
    }

    private void addSubscriptionToMap(Class cls, b bVar) {
        List<b> list = this.subscriptionsByEventType.get(cls);
        if (list == null) {
            list = new ArrayList<>();
            this.subscriptionsByEventType.put(cls, list);
        }
        if (!list.contains(bVar)) {
            list.add(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callEvent(SubscriberMethod subscriberMethod, Object obj) {
        List<SubscriberMethod> list = this.subscriberMethodByEventType.get(obj.getClass());
        if (list != null && list.size() > 0) {
            for (SubscriberMethod subscriberMethod2 : list) {
                if (((Subscribe) subscriberMethod2.method.getAnnotation(Subscribe.class)).code() == subscriberMethod.code && subscriberMethod.subscriber.equals(subscriberMethod2.subscriber) && subscriberMethod.method.equals(subscriberMethod2.method)) {
                    subscriberMethod2.invoke(obj);
                }
            }
        }
    }

    public static RxBus getDefault() {
        RxBus rxBus = defaultInstance;
        if (defaultInstance == null) {
            synchronized (RxBus.class) {
                rxBus = defaultInstance;
                if (defaultInstance == null) {
                    rxBus = new RxBus();
                    defaultInstance = rxBus;
                }
            }
        }
        return rxBus;
    }

    private f postToObservable(f fVar, SubscriberMethod subscriberMethod) {
        s sVar;
        int i2 = AnonymousClass4.$SwitchMap$com$luck$picture$lib$rxbus2$ThreadMode[subscriberMethod.threadMode.ordinal()];
        if (i2 == 1) {
            sVar = a.a();
        } else if (i2 == 2) {
            sVar = f.a.f0.b.c();
        } else if (i2 == 3) {
            sVar = f.a.f0.b.d();
        } else {
            throw new IllegalStateException("Unknown thread mode: " + subscriberMethod.threadMode);
        }
        return fVar.a(sVar);
    }

    private void unSubscribeByEventType(Class cls) {
        List<b> list = this.subscriptionsByEventType.get(cls);
        if (list != null) {
            Iterator<b> it = list.iterator();
            while (it.hasNext()) {
                b next = it.next();
                if (next != null && !next.isDisposed()) {
                    next.dispose();
                    it.remove();
                }
            }
        }
    }

    private void unSubscribeMethodByEventType(Object obj, Class cls) {
        List<SubscriberMethod> list = this.subscriberMethodByEventType.get(cls);
        if (list != null) {
            Iterator<SubscriberMethod> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().subscriber.equals(obj)) {
                    it.remove();
                }
            }
        }
    }

    public synchronized boolean isRegistered(Object obj) {
        return this.eventTypesBySubscriber.containsKey(obj);
    }

    public void post(Object obj) {
        this.bus.onNext(obj);
    }

    public void register(Object obj) {
        Method[] declaredMethods;
        for (Method method : obj.getClass().getDeclaredMethods()) {
            if (method.isAnnotationPresent(Subscribe.class)) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes != null && parameterTypes.length == 1) {
                    Class<?> cls = parameterTypes[0];
                    addEventTypeToMap(obj, cls);
                    Subscribe subscribe = (Subscribe) method.getAnnotation(Subscribe.class);
                    SubscriberMethod subscriberMethod = new SubscriberMethod(obj, method, cls, subscribe.code(), subscribe.threadMode());
                    addSubscriberToMap(cls, subscriberMethod);
                    addSubscriber(subscriberMethod);
                } else if (parameterTypes == null || parameterTypes.length == 0) {
                    addEventTypeToMap(obj, BusData.class);
                    Subscribe subscribe2 = (Subscribe) method.getAnnotation(Subscribe.class);
                    SubscriberMethod subscriberMethod2 = new SubscriberMethod(obj, method, BusData.class, subscribe2.code(), subscribe2.threadMode());
                    addSubscriberToMap(BusData.class, subscriberMethod2);
                    addSubscriber(subscriberMethod2);
                }
            }
        }
    }

    public void send(int i2, Object obj) {
        this.bus.onNext(new Message(i2, obj));
    }

    public <T> f<T> toObservable(Class<T> cls) {
        return (f<T>) this.bus.a(BackpressureStrategy.BUFFER).b(cls);
    }

    public void unregister(Object obj) {
        List<Class> list = this.eventTypesBySubscriber.get(obj);
        if (list != null) {
            for (Class cls : list) {
                unSubscribeByEventType(obj.getClass());
                unSubscribeMethodByEventType(obj, cls);
            }
            this.eventTypesBySubscriber.remove(obj);
        }
    }

    private <T> f<T> toObservable(final int i2, final Class<T> cls) {
        return this.bus.a(BackpressureStrategy.BUFFER).b(Message.class).a(new j<Message>() { // from class: com.luck.picture.lib.rxbus2.RxBus.2
            public boolean test(Message message) throws Exception {
                return message.getCode() == i2 && cls.isInstance(message.getObject());
            }
        }).a((h) new h<Message, Object>() { // from class: com.luck.picture.lib.rxbus2.RxBus.1
            public Object apply(Message message) throws Exception {
                return message.getObject();
            }
        }).a((Class) cls);
    }

    public void send(int i2) {
        this.bus.onNext(new Message(i2, new BusData()));
    }
}
