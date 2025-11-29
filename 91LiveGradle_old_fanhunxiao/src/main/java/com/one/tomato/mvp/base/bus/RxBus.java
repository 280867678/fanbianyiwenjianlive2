package com.one.tomato.mvp.base.bus;

import java.util.concurrent.ConcurrentHashMap;
import p114io.reactivex.Observable;
import p114io.reactivex.subjects.PublishSubject;
import p114io.reactivex.subjects.Subject;

public class RxBus {
    private static volatile RxBus mDefaultInstance;
    private final Subject<Object> mBus = PublishSubject.create().toSerialized();

    public RxBus() {
        new ConcurrentHashMap();
    }

    public static RxBus getDefault() {
        if (mDefaultInstance == null) {
            synchronized (RxBus.class) {
                if (mDefaultInstance == null) {
                    mDefaultInstance = new RxBus();
                }
            }
        }
        return mDefaultInstance;
    }

    public void post(Object obj) {
        this.mBus.onNext(obj);
    }

    /* JADX DEBUG: Type inference failed for r2v1. Raw type applied. Possible types: io.reactivex.Observable<U>, io.reactivex.Observable<T> */
    public <T> Observable<T> toObservable(Class<T> cls) {
        return (Observable<U>) this.mBus.ofType(cls);
    }
}
