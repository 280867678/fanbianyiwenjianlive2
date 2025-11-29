package com.hwangjr.rxbus.entity;

import com.hwangjr.rxbus.thread.EventThread;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p471rx.functions.Action1;
import p471rx.subjects.PublishSubject;
import p471rx.subjects.Subject;

/* loaded from: classes.dex */
public class SubscriberEvent extends Event {
    private final int hashCode;
    private final Method method;
    private Subject subject;
    private final Object target;
    private final EventThread thread;
    private boolean valid = true;

    @Override // com.hwangjr.rxbus.entity.Event
    public /* bridge */ /* synthetic */ void throwRuntimeException(String str, Throwable th) {
        super.throwRuntimeException(str, th);
    }

    @Override // com.hwangjr.rxbus.entity.Event
    public /* bridge */ /* synthetic */ void throwRuntimeException(String str, InvocationTargetException invocationTargetException) {
        super.throwRuntimeException(str, invocationTargetException);
    }

    public SubscriberEvent(Object obj, Method method, EventThread eventThread) {
        if (obj == null) {
            throw new NullPointerException("SubscriberEvent target cannot be null.");
        } else if (method == null) {
            throw new NullPointerException("SubscriberEvent method cannot be null.");
        } else if (eventThread != null) {
            this.target = obj;
            this.method = method;
            this.thread = eventThread;
            method.setAccessible(true);
            initObservable();
            this.hashCode = ((method.hashCode() + 31) * 31) + obj.hashCode();
        } else {
            throw new NullPointerException("SubscriberEvent thread cannot be null.");
        }
    }

    private void initObservable() {
        this.subject = PublishSubject.create();
        this.subject.onBackpressureBuffer().observeOn(EventThread.getScheduler(this.thread)).subscribe(new Action1<Object>() { // from class: com.hwangjr.rxbus.entity.SubscriberEvent.1
            @Override // p471rx.functions.Action1
            public void call(Object obj) {
                try {
                    if (SubscriberEvent.this.valid) {
                        SubscriberEvent.this.handleEvent(obj);
                    }
                } catch (InvocationTargetException e) {
                    SubscriberEvent subscriberEvent = SubscriberEvent.this;
                    subscriberEvent.throwRuntimeException("Could not dispatch event: " + obj.getClass() + " to subscriber " + SubscriberEvent.this, e);
                }
            }
        });
    }

    public boolean isValid() {
        return this.valid;
    }

    public void invalidate() {
        this.valid = false;
    }

    public void handle(Object obj) {
        this.subject.onNext(obj);
    }

    public Subject getSubject() {
        return this.subject;
    }

    protected void handleEvent(Object obj) throws InvocationTargetException {
        if (this.valid) {
            try {
                this.method.invoke(this.target, obj);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                if (e2.getCause() instanceof Error) {
                    throw ((Error) e2.getCause());
                }
                throw e2;
            }
        } else {
            throw new IllegalStateException(toString() + " has been invalidated and can no longer handle events.");
        }
    }

    public String toString() {
        return "[SubscriberEvent " + this.method + "]";
    }

    public int hashCode() {
        return this.hashCode;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SubscriberEvent subscriberEvent = (SubscriberEvent) obj;
        return this.method.equals(subscriberEvent.method) && this.target == subscriberEvent.target;
    }
}
