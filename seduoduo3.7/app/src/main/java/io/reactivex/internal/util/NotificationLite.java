package io.reactivex.internal.util;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.io.Serializable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public enum NotificationLite {
    COMPLETE;

    /* loaded from: classes2.dex */
    static final class DisposableNotification implements Serializable {

        /* renamed from: a */
        public final Disposable f39829a;

        public DisposableNotification(Disposable disposable) {
            this.f39829a = disposable;
        }

        public String toString() {
            return "NotificationLite.Disposable[" + this.f39829a + "]";
        }
    }

    /* loaded from: classes2.dex */
    static final class ErrorNotification implements Serializable {

        /* renamed from: a */
        public final Throwable f39830a;

        public ErrorNotification(Throwable th) {
            this.f39830a = th;
        }

        public boolean equals(Object obj) {
            if (obj instanceof ErrorNotification) {
                return ObjectHelper.m5574a(this.f39830a, ((ErrorNotification) obj).f39830a);
            }
            return false;
        }

        public int hashCode() {
            return this.f39830a.hashCode();
        }

        public String toString() {
            return "NotificationLite.Error[" + this.f39830a + "]";
        }
    }

    /* loaded from: classes2.dex */
    static final class SubscriptionNotification implements Serializable {

        /* renamed from: a */
        public final Subscription f39831a;

        public SubscriptionNotification(Subscription subscription) {
            this.f39831a = subscription;
        }

        public String toString() {
            return "NotificationLite.Subscription[" + this.f39831a + "]";
        }
    }

    /* renamed from: a */
    public static Object m4659a(Throwable th) {
        return new ErrorNotification(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static <T> T m4657b(Object obj) {
        return obj;
    }

    /* renamed from: b */
    public static <T> boolean m4655b(Object obj, Subscriber<? super T> subscriber) {
        if (obj == COMPLETE) {
            subscriber.mo288c();
            return true;
        } else if (obj instanceof ErrorNotification) {
            subscriber.mo290a(((ErrorNotification) obj).f39830a);
            return true;
        } else if (obj instanceof SubscriptionNotification) {
            subscriber.mo289a(((SubscriptionNotification) obj).f39831a);
            return false;
        } else {
            subscriber.mo291a((Subscriber<? super T>) obj);
            return false;
        }
    }

    /* renamed from: c */
    public static Object m4654c() {
        return COMPLETE;
    }

    /* renamed from: d */
    public static boolean m4652d(Object obj) {
        return obj instanceof ErrorNotification;
    }

    /* renamed from: e */
    public static <T> Object m4651e(T t) {
        return t;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }

    /* renamed from: a */
    public static Object m4658a(Subscription subscription) {
        return new SubscriptionNotification(subscription);
    }

    /* renamed from: c */
    public static boolean m4653c(Object obj) {
        return obj == COMPLETE;
    }

    /* renamed from: a */
    public static Object m4663a(Disposable disposable) {
        return new DisposableNotification(disposable);
    }

    /* renamed from: a */
    public static Throwable m4662a(Object obj) {
        return ((ErrorNotification) obj).f39830a;
    }

    /* renamed from: a */
    public static <T> boolean m4660a(Object obj, Subscriber<? super T> subscriber) {
        if (obj == COMPLETE) {
            subscriber.mo288c();
            return true;
        } else if (obj instanceof ErrorNotification) {
            subscriber.mo290a(((ErrorNotification) obj).f39830a);
            return true;
        } else {
            subscriber.mo291a((Subscriber<? super T>) obj);
            return false;
        }
    }

    /* renamed from: b */
    public static <T> boolean m4656b(Object obj, Observer<? super T> observer) {
        if (obj == COMPLETE) {
            observer.mo115c();
            return true;
        } else if (obj instanceof ErrorNotification) {
            observer.mo117a(((ErrorNotification) obj).f39830a);
            return true;
        } else if (obj instanceof DisposableNotification) {
            observer.mo119a(((DisposableNotification) obj).f39829a);
            return false;
        } else {
            observer.mo118a((Observer<? super T>) obj);
            return false;
        }
    }

    /* renamed from: a */
    public static <T> boolean m4661a(Object obj, Observer<? super T> observer) {
        if (obj == COMPLETE) {
            observer.mo115c();
            return true;
        } else if (obj instanceof ErrorNotification) {
            observer.mo117a(((ErrorNotification) obj).f39830a);
            return true;
        } else {
            observer.mo118a((Observer<? super T>) obj);
            return false;
        }
    }
}
