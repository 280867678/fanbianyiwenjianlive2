package rxc.internal.operators;

import java.io.Serializable;
import rxc.Notification;
import rxc.Observer;

/* loaded from: classes6.dex */
public final class NotificationLite<T> {
    private static final NotificationLite INSTANCE = new NotificationLite();
    private static final Object ON_COMPLETED_SENTINEL = new Serializable() { // from class: rxc.internal.operators.NotificationLite.1
        private static final long serialVersionUID = 1;

        public String toString() {
            return CryptoBox.decrypt("C8E624410AA68905059F1657ADE208599EAB5530AAC7F51D");
        }
    };
    private static final Object ON_NEXT_NULL_SENTINEL = new Serializable() { // from class: rxc.internal.operators.NotificationLite.2
        private static final long serialVersionUID = 2;

        public String toString() {
            return CryptoBox.decrypt("C8E624410AA68905E66940013291BF4A1FAE2E59FBDE2DF4");
        }
    };

    private NotificationLite() {
    }

    public static <T> NotificationLite<T> instance() {
        return INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public final class OnErrorSentinel implements Serializable {
        private static final long serialVersionUID = 3;

        /* renamed from: e */
        final Throwable f67597e;

        public OnErrorSentinel(Throwable th) {
            this.f67597e = th;
        }

        public String toString() {
            return CryptoBox.decrypt("C8E624410AA689057892A8D4692E08512CEB0609C0CE7B8D") + this.f67597e;
        }
    }

    public Object next(T t) {
        return t == null ? ON_NEXT_NULL_SENTINEL : t;
    }

    public Object completed() {
        return ON_COMPLETED_SENTINEL;
    }

    public Object error(Throwable th) {
        return new OnErrorSentinel(th);
    }

    public boolean accept(Observer<? super T> observer, Object obj) {
        if (obj == ON_COMPLETED_SENTINEL) {
            observer.onCompleted();
            return true;
        } else if (obj == ON_NEXT_NULL_SENTINEL) {
            observer.onNext(null);
            return false;
        } else if (obj == null) {
            throw new IllegalArgumentException(CryptoBox.decrypt("B6D4A6FB58D80BAA61EC17D40BFFBCD8856206B7BB32329D8E9AD1C6ED19E39518A00897BEDFE8E2"));
        } else if (obj.getClass() == OnErrorSentinel.class) {
            observer.onError(((OnErrorSentinel) obj).f67597e);
            return true;
        } else {
            observer.onNext(obj);
            return false;
        }
    }

    public boolean isCompleted(Object obj) {
        return obj == ON_COMPLETED_SENTINEL;
    }

    public boolean isError(Object obj) {
        return obj instanceof OnErrorSentinel;
    }

    public boolean isNull(Object obj) {
        return obj == ON_NEXT_NULL_SENTINEL;
    }

    public boolean isNext(Object obj) {
        return obj != null && !isError(obj) && !isCompleted(obj);
    }

    public Notification.Kind kind(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException(CryptoBox.decrypt("B6D4A6FB58D80BAA61EC17D40BFFBCD8856206B7BB32329D8E9AD1C6ED19E39518A00897BEDFE8E2"));
        } else if (obj == ON_COMPLETED_SENTINEL) {
            return Notification.Kind.OnCompleted;
        } else {
            if (obj instanceof OnErrorSentinel) {
                return Notification.Kind.OnError;
            }
            return Notification.Kind.OnNext;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T getValue(Object obj) {
        if (obj == ON_NEXT_NULL_SENTINEL) {
            return null;
        }
        return obj;
    }

    public Throwable getError(Object obj) {
        return ((OnErrorSentinel) obj).f67597e;
    }
}
