package com.luck.picture.lib.rxbus2;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p114io.reactivex.BackpressureStrategy;
import p114io.reactivex.Flowable;
import p114io.reactivex.Scheduler;
import p114io.reactivex.android.schedulers.AndroidSchedulers;
import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Consumer;
import p114io.reactivex.functions.Function;
import p114io.reactivex.functions.Predicate;
import p114io.reactivex.schedulers.Schedulers;
import p114io.reactivex.subjects.PublishSubject;
import p114io.reactivex.subjects.Subject;

public class RxBus {
    private static volatile RxBus defaultInstance;
    private final Subject<Object> bus = PublishSubject.create().toSerialized();
    private Map<Object, List<Class>> eventTypesBySubscriber = new HashMap();
    private Map<Class, List<SubscriberMethod>> subscriberMethodByEventType = new HashMap();
    private Map<Class, List<Disposable>> subscriptionsByEventType = new HashMap();

    private RxBus() {
    }

    public static RxBus getDefault() {
        if (defaultInstance == null) {
            synchronized (RxBus.class) {
                if (defaultInstance == null) {
                    defaultInstance = new RxBus();
                }
            }
        }
        return defaultInstance;
    }

    /* JADX DEBUG: Type inference failed for r3v1. Raw type applied. Possible types: io.reactivex.Flowable<U>, io.reactivex.Flowable<T> */
    public <T> Flowable<T> toObservable(Class<T> cls) {
        return (Flowable<U>) this.bus.toFlowable(BackpressureStrategy.BUFFER).ofType(cls);
    }

    /* JADX DEBUG: Type inference failed for r3v3. Raw type applied. Possible types: io.reactivex.Flowable<U>, io.reactivex.Flowable<T> */
    private <T> Flowable<T> toObservable(final int i, final Class<T> cls) {
        return (Flowable<U>) this.bus.toFlowable(BackpressureStrategy.BUFFER).ofType(Message.class).filter(new Predicate<Message>(this) {
            /* class com.luck.picture.lib.rxbus2.RxBus.C22012 */

            public boolean test(Message message) throws Exception {
                return message.getCode() == i && cls.isInstance(message.getObject());
            }
        }).map(new Function<Message, Object>(this) {
            /* class com.luck.picture.lib.rxbus2.RxBus.C22001 */

            public Object apply(Message message) throws Exception {
                return message.getObject();
            }
        }).cast(cls);
    }

    public void register(Object obj) {
        Method[] declaredMethods = obj.getClass().getDeclaredMethods();
        for (Method method : declaredMethods) {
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

    private void addSubscriptionToMap(Class cls, Disposable disposable) {
        List<Disposable> list = this.subscriptionsByEventType.get(cls);
        if (list == null) {
            list = new ArrayList<>();
            this.subscriptionsByEventType.put(cls, list);
        }
        if (!list.contains(disposable)) {
            list.add(disposable);
        }
    }

    private void addSubscriber(final SubscriberMethod subscriberMethod) {
        Flowable flowable;
        int i = subscriberMethod.code;
        if (i == -1) {
            flowable = toObservable(subscriberMethod.eventType);
        } else {
            flowable = toObservable(i, subscriberMethod.eventType);
        }
        addSubscriptionToMap(subscriberMethod.subscriber.getClass(), postToObservable(flowable, subscriberMethod).subscribe(new Consumer<Object>() {
            /* class com.luck.picture.lib.rxbus2.RxBus.C22023 */

            @Override // p114io.reactivex.functions.Consumer
            public void accept(Object obj) throws Exception {
                RxBus.this.callEvent(subscriberMethod, obj);
            }
        }));
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.luck.picture.lib.rxbus2.RxBus$4 */
    public static /* synthetic */ class C22034 {
        static final /* synthetic */ int[] $SwitchMap$com$luck$picture$lib$rxbus2$ThreadMode = new int[ThreadMode.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|8) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001f */
        static {
            $SwitchMap$com$luck$picture$lib$rxbus2$ThreadMode[ThreadMode.MAIN.ordinal()] = 1;
            $SwitchMap$com$luck$picture$lib$rxbus2$ThreadMode[ThreadMode.NEW_THREAD.ordinal()] = 2;
            try {
                $SwitchMap$com$luck$picture$lib$rxbus2$ThreadMode[ThreadMode.CURRENT_THREAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private Flowable postToObservable(Flowable flowable, SubscriberMethod subscriberMethod) {
        Scheduler scheduler;
        int i = C22034.$SwitchMap$com$luck$picture$lib$rxbus2$ThreadMode[subscriberMethod.threadMode.ordinal()];
        if (i == 1) {
            scheduler = AndroidSchedulers.mainThread();
        } else if (i == 2) {
            scheduler = Schedulers.newThread();
        } else if (i == 3) {
            scheduler = Schedulers.trampoline();
        } else {
            throw new IllegalStateException("Unknown thread mode: " + subscriberMethod.threadMode);
        }
        return flowable.observeOn(scheduler);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void callEvent(SubscriberMethod subscriberMethod, Object obj) {
        List<SubscriberMethod> list = this.subscriberMethodByEventType.get(obj.getClass());
        if (list != null && list.size() > 0) {
            for (SubscriberMethod subscriberMethod2 : list) {
                if (((Subscribe) subscriberMethod2.method.getAnnotation(Subscribe.class)).code() == subscriberMethod.code && subscriberMethod.subscriber.equals(subscriberMethod2.subscriber) && subscriberMethod.method.equals(subscriberMethod2.method)) {
                    subscriberMethod2.invoke(obj);
                }
            }
        }
    }

    public synchronized boolean isRegistered(Object obj) {
        return this.eventTypesBySubscriber.containsKey(obj);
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

    public void post(Object obj) {
        this.bus.onNext(obj);
    }

    /* access modifiers changed from: private */
    public class Message {
        private int code;
        private Object object;

        /* access modifiers changed from: private */
        /* access modifiers changed from: public */
        private int getCode() {
            return this.code;
        }

        /* access modifiers changed from: private */
        /* access modifiers changed from: public */
        private Object getObject() {
            return this.object;
        }
    }
}
