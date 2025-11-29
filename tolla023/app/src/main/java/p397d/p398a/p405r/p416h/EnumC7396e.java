package p397d.p398a.p405r.p416h;

import java.io.Serializable;
import p397d.p398a.AbstractC7256j;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p405r.p407b.C7310b;
import p468j.p474b.AbstractC8013a;
import p468j.p474b.AbstractC8014b;

/* renamed from: d.a.r.h.e */
/* loaded from: classes2.dex */
public enum EnumC7396e {
    COMPLETE;

    /* renamed from: d.a.r.h.e$a */
    /* loaded from: classes2.dex */
    static final class C7397a implements Serializable {

        /* renamed from: a */
        final AbstractC7270b f29766a;

        C7397a(AbstractC7270b abstractC7270b) {
            this.f29766a = abstractC7270b;
        }

        public String toString() {
            return "NotificationLite.Disposable[" + this.f29766a + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.h.e$b */
    /* loaded from: classes2.dex */
    public static final class C7398b implements Serializable {

        /* renamed from: a */
        final Throwable f29767a;

        C7398b(Throwable th) {
            this.f29767a = th;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C7398b) {
                return C7310b.m2529c(this.f29767a, ((C7398b) obj).f29767a);
            }
            return false;
        }

        public int hashCode() {
            return this.f29767a.hashCode();
        }

        public String toString() {
            return "NotificationLite.Error[" + this.f29767a + "]";
        }
    }

    /* renamed from: d.a.r.h.e$c */
    /* loaded from: classes2.dex */
    static final class C7399c implements Serializable {

        /* renamed from: a */
        final AbstractC8014b f29768a;

        C7399c(AbstractC8014b abstractC8014b) {
            this.f29768a = abstractC8014b;
        }

        public String toString() {
            return "NotificationLite.Subscription[" + this.f29768a + "]";
        }
    }

    public static <T> boolean accept(Object obj, AbstractC7256j<? super T> abstractC7256j) {
        if (obj == COMPLETE) {
            abstractC7256j.onComplete();
            return true;
        } else if (obj instanceof C7398b) {
            abstractC7256j.mo248a(((C7398b) obj).f29767a);
            return true;
        } else {
            abstractC7256j.mo246c(obj);
            return false;
        }
    }

    public static <T> boolean accept(Object obj, AbstractC8013a<? super T> abstractC8013a) {
        if (obj == COMPLETE) {
            abstractC8013a.onComplete();
            return true;
        } else if (obj instanceof C7398b) {
            abstractC8013a.m408a(((C7398b) obj).f29767a);
            return true;
        } else {
            abstractC8013a.m406c(obj);
            return false;
        }
    }

    public static <T> boolean acceptFull(Object obj, AbstractC7256j<? super T> abstractC7256j) {
        if (obj == COMPLETE) {
            abstractC7256j.onComplete();
            return true;
        } else if (obj instanceof C7398b) {
            abstractC7256j.mo248a(((C7398b) obj).f29767a);
            return true;
        } else if (obj instanceof C7397a) {
            abstractC7256j.mo247b(((C7397a) obj).f29766a);
            return false;
        } else {
            abstractC7256j.mo246c(obj);
            return false;
        }
    }

    public static <T> boolean acceptFull(Object obj, AbstractC8013a<? super T> abstractC8013a) {
        if (obj == COMPLETE) {
            abstractC8013a.onComplete();
            return true;
        } else if (obj instanceof C7398b) {
            abstractC8013a.m408a(((C7398b) obj).f29767a);
            return true;
        } else if (obj instanceof C7399c) {
            abstractC8013a.m407b(((C7399c) obj).f29768a);
            return false;
        } else {
            abstractC8013a.m406c(obj);
            return false;
        }
    }

    public static Object complete() {
        return COMPLETE;
    }

    public static Object disposable(AbstractC7270b abstractC7270b) {
        return new C7397a(abstractC7270b);
    }

    public static Object error(Throwable th) {
        return new C7398b(th);
    }

    public static AbstractC7270b getDisposable(Object obj) {
        return ((C7397a) obj).f29766a;
    }

    public static Throwable getError(Object obj) {
        return ((C7398b) obj).f29767a;
    }

    public static AbstractC8014b getSubscription(Object obj) {
        return ((C7399c) obj).f29768a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T getValue(Object obj) {
        return obj;
    }

    public static boolean isComplete(Object obj) {
        return obj == COMPLETE;
    }

    public static boolean isDisposable(Object obj) {
        return obj instanceof C7397a;
    }

    public static boolean isError(Object obj) {
        return obj instanceof C7398b;
    }

    public static boolean isSubscription(Object obj) {
        return obj instanceof C7399c;
    }

    public static <T> Object next(T t) {
        return t;
    }

    public static Object subscription(AbstractC8014b abstractC8014b) {
        return new C7399c(abstractC8014b);
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }
}
