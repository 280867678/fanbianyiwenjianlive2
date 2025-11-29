package com.luck.picture.lib.rxbus2;

import io.reactivex.BackpressureStrategy;
import io.reactivex.subjects.PublishSubject;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import io1.reactivex.AbstractC6211s;
import io1.reactivex.Flowable;
import io1.reactivex.functions.AbstractC6140j;
import io1.reactivex.functions.Consumer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.subjects.Subject;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* loaded from: classes.dex */
public class RxBus {
    public static final String LOG_BUS = "RXBUS_LOG";
    public static volatile RxBus defaultInstance;
    public Map<Class, List<Disposable>> subscriptionsByEventType = new HashMap();
    public Map<Object, List<Class>> eventTypesBySubscriber = new HashMap();
    public Map<Class, List<SubscriberMethod>> subscriberMethodByEventType = new HashMap();
    public final Subject<Object> bus = PublishSubject.m98m().m537l();

    /* renamed from: com.luck.picture.lib.rxbus2.RxBus$4 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C17084 {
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

        public void setCode(int i) {
            this.code = i;
        }

        public void setObject(Object obj) {
            this.object = obj;
        }

        public Message() {
        }

        public Message(int i, Object obj) {
            this.code = i;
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
        Flowable fVar;
        int i = subscriberMethod.code;
        if (i == -1) {
            fVar = toObservable(subscriberMethod.eventType);
        } else {
            fVar = toObservable(i, subscriberMethod.eventType);
        }
        addSubscriptionToMap(subscriberMethod.subscriber.getClass(), postToObservable(fVar, subscriberMethod).m554c(new Consumer<Object>() { // from class: com.luck.picture.lib.rxbus2.RxBus.3
            @Override // p481f.p482a.p483a0.Consumer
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

    private void addSubscriptionToMap(Class cls, Disposable bVar) {
        List<Disposable> list = this.subscriptionsByEventType.get(cls);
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

    private Flowable postToObservable(Flowable fVar, SubscriberMethod subscriberMethod) {
        AbstractC6211s sVar;
        int i = C17084.$SwitchMap$com$luck$picture$lib$rxbus2$ThreadMode[subscriberMethod.threadMode.ordinal()];
        if (i == 1) {
            sVar = AndroidSchedulers.m453a();
        } else if (i == 2) {
            sVar = Schedulers.m548c();
        } else if (i == 3) {
            sVar = Schedulers.m547d();
        } else {
            throw new IllegalStateException("Unknown thread mode: " + subscriberMethod.threadMode);
        }
        return fVar.m563a(sVar);
    }

    private void unSubscribeByEventType(Class cls) {
        List<Disposable> list = this.subscriptionsByEventType.get(cls);
        if (list != null) {
            Iterator<Disposable> it = list.iterator();
            while (it.hasNext()) {
                Disposable next = it.next();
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

    public void send(int i, Object obj) {
        this.bus.onNext(new Message(i, obj));
    }

    public <T> Flowable<T> toObservable(Class<T> cls) {
        return (Flowable<T>) this.bus.m505a(BackpressureStrategy.BUFFER).m556b(cls);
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

    private <T> Flowable<T> toObservable(final int i, final Class<T> cls) {
        return this.bus.m505a(BackpressureStrategy.BUFFER).m556b(Message.class).m565a(new AbstractC6140j<Message>() { // from class: com.luck.picture.lib.rxbus2.RxBus.2
            public boolean test(Message message) throws Exception {
                return message.getCode() == i && cls.isInstance(message.getObject());
            }
        }).m566a((Function) new Function<Message, Object>() { // from class: com.luck.picture.lib.rxbus2.RxBus.1
            public Object apply(Message message) throws Exception {
                return message.getObject();
            }
        }).m560a((Class) cls);
    }

    public void send(int i) {
        this.bus.onNext(new Message(i, new BusData()));
    }
}
