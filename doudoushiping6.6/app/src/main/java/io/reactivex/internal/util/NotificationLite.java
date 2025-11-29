package io.reactivex.internal.util;

import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.functions.C17871a;
import java.io.Serializable;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public enum NotificationLite {
    COMPLETE;

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T getValue(Object obj) {
        return obj;
    }

    public static <T> Object next(T t) {
        return t;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class ErrorNotification implements Serializable {
        private static final long serialVersionUID = -8759979445933046293L;

        /* renamed from: e */
        final Throwable f58989e;

        ErrorNotification(Throwable th) {
            this.f58989e = th;
        }

        public String toString() {
            return "NotificationLite.Error[" + this.f58989e + "]";
        }

        public int hashCode() {
            return this.f58989e.hashCode();
        }

        public boolean equals(Object obj) {
            if (obj instanceof ErrorNotification) {
                return C17871a.m16932a(this.f58989e, ((ErrorNotification) obj).f58989e);
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    static final class SubscriptionNotification implements Serializable {
        private static final long serialVersionUID = -1322257508628817540L;

        /* renamed from: s */
        final AbstractC20361d f58990s;

        SubscriptionNotification(AbstractC20361d dVar) {
            this.f58990s = dVar;
        }

        public String toString() {
            return "NotificationLite.Subscription[" + this.f58990s + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class DisposableNotification implements Serializable {
        private static final long serialVersionUID = -7482590109178395495L;

        /* renamed from: d */
        final AbstractC17789b f58988d;

        DisposableNotification(AbstractC17789b bVar) {
            this.f58988d = bVar;
        }

        public String toString() {
            return "NotificationLite.Disposable[" + this.f58988d + "]";
        }
    }

    public static Object complete() {
        return COMPLETE;
    }

    public static Object error(Throwable th) {
        return new ErrorNotification(th);
    }

    public static Object subscription(AbstractC20361d dVar) {
        return new SubscriptionNotification(dVar);
    }

    public static Object disposable(AbstractC17789b bVar) {
        return new DisposableNotification(bVar);
    }

    public static boolean isComplete(Object obj) {
        return obj == COMPLETE;
    }

    public static boolean isError(Object obj) {
        return obj instanceof ErrorNotification;
    }

    public static boolean isSubscription(Object obj) {
        return obj instanceof SubscriptionNotification;
    }

    public static boolean isDisposable(Object obj) {
        return obj instanceof DisposableNotification;
    }

    public static Throwable getError(Object obj) {
        return ((ErrorNotification) obj).f58989e;
    }

    public static AbstractC20361d getSubscription(Object obj) {
        return ((SubscriptionNotification) obj).f58990s;
    }

    public static AbstractC17789b getDisposable(Object obj) {
        return ((DisposableNotification) obj).f58988d;
    }

    public static <T> boolean accept(Object obj, AbstractC20360c<? super T> cVar) {
        if (obj == COMPLETE) {
            cVar.onComplete();
            return true;
        } else if (obj instanceof ErrorNotification) {
            cVar.onError(((ErrorNotification) obj).f58989e);
            return true;
        } else {
            cVar.onNext(obj);
            return false;
        }
    }

    public static <T> boolean accept(Object obj, AbstractC17742ag<? super T> agVar) {
        if (obj == COMPLETE) {
            agVar.onComplete();
            return true;
        } else if (obj instanceof ErrorNotification) {
            agVar.onError(((ErrorNotification) obj).f58989e);
            return true;
        } else {
            agVar.onNext(obj);
            return false;
        }
    }

    public static <T> boolean acceptFull(Object obj, AbstractC20360c<? super T> cVar) {
        if (obj == COMPLETE) {
            cVar.onComplete();
            return true;
        } else if (obj instanceof ErrorNotification) {
            cVar.onError(((ErrorNotification) obj).f58989e);
            return true;
        } else if (obj instanceof SubscriptionNotification) {
            cVar.onSubscribe(((SubscriptionNotification) obj).f58990s);
            return false;
        } else {
            cVar.onNext(obj);
            return false;
        }
    }

    public static <T> boolean acceptFull(Object obj, AbstractC17742ag<? super T> agVar) {
        if (obj == COMPLETE) {
            agVar.onComplete();
            return true;
        } else if (obj instanceof ErrorNotification) {
            agVar.onError(((ErrorNotification) obj).f58989e);
            return true;
        } else if (obj instanceof DisposableNotification) {
            agVar.onSubscribe(((DisposableNotification) obj).f58988d);
            return false;
        } else {
            agVar.onNext(obj);
            return false;
        }
    }
}
