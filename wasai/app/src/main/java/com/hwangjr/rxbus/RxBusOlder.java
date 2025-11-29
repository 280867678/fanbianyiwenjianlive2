package com.hwangjr.rxbus;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p463e.p464a.Timber;
import p471rx.Observable;
import p471rx.subjects.PublishSubject;
import p471rx.subjects.SerializedSubject;
import p471rx.subjects.Subject;

@Deprecated
/* loaded from: classes.dex */
public class RxBusOlder {
    private static final boolean DEBUG = true;
    private static RxBusOlder sInstance;
    private ConcurrentHashMap<Object, List<Subject>> mSubjectsMapper = new ConcurrentHashMap<>();

    public static synchronized RxBusOlder instance() {
        RxBusOlder rxBusOlder;
        synchronized (RxBusOlder.class) {
            if (sInstance == null) {
                sInstance = new RxBusOlder();
            }
            rxBusOlder = sInstance;
        }
        return rxBusOlder;
    }

    private RxBusOlder() {
    }

    public <T> Observable<T> register(Object obj, Class<T> cls) {
        List<Subject> list = this.mSubjectsMapper.get(obj);
        if (list == null) {
            list = new ArrayList<>();
            this.mSubjectsMapper.put(obj, list);
        }
        SerializedSubject serializedSubject = new SerializedSubject(PublishSubject.create());
        list.add(serializedSubject);
        Timber.m168a("[register] mSubjectsMapper: " + this.mSubjectsMapper, new Object[0]);
        return serializedSubject;
    }

    public void unregister(Object obj, Observable observable) {
        List<Subject> list = this.mSubjectsMapper.get(obj);
        if (list != null) {
            list.remove(observable);
            if (list.isEmpty()) {
                this.mSubjectsMapper.remove(obj);
            }
            Timber.m168a("[unregister] mSubjectsMapper: " + this.mSubjectsMapper, new Object[0]);
        }
    }

    public void post(Object obj, Object obj2) {
        List<Subject> list = this.mSubjectsMapper.get(obj);
        if (list != null && !list.isEmpty()) {
            for (Subject subject : list) {
                subject.onNext(obj2);
            }
        }
        Timber.m168a("[send] mSubjectsMapper: " + this.mSubjectsMapper, new Object[0]);
    }
}
