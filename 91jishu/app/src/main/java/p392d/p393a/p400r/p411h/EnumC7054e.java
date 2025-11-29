package p392d.p393a.p400r.p411h;

import java.io.Serializable;
import p392d.p393a.AbstractC6914j;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p400r.p402b.C6968b;
import p462j.p468b.AbstractC7647a;
import p462j.p468b.AbstractC7648b;

/* renamed from: d.a.r.h.e */
/* loaded from: classes2.dex */
public enum EnumC7054e {
    COMPLETE;

    /* renamed from: d.a.r.h.e$a */
    /* loaded from: classes2.dex */
    static final class C7055a implements Serializable {

        /* renamed from: a */
        final AbstractC6928b f29008a;

        C7055a(AbstractC6928b abstractC6928b) {
            this.f29008a = abstractC6928b;
        }

        public String toString() {
            return "NotificationLite.Disposable[" + this.f29008a + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.h.e$b */
    /* loaded from: classes2.dex */
    public static final class C7056b implements Serializable {

        /* renamed from: a */
        final Throwable f29009a;

        C7056b(Throwable th) {
            this.f29009a = th;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C7056b) {
                return C6968b.m2400c(this.f29009a, ((C7056b) obj).f29009a);
            }
            return false;
        }

        public int hashCode() {
            return this.f29009a.hashCode();
        }

        public String toString() {
            return "NotificationLite.Error[" + this.f29009a + "]";
        }
    }

    /* renamed from: d.a.r.h.e$c */
    /* loaded from: classes2.dex */
    static final class C7057c implements Serializable {

        /* renamed from: a */
        final AbstractC7648b f29010a;

        C7057c(AbstractC7648b abstractC7648b) {
            this.f29010a = abstractC7648b;
        }

        public String toString() {
            return "NotificationLite.Subscription[" + this.f29010a + "]";
        }
    }

    public static <T> boolean accept(Object obj, AbstractC6914j<? super T> abstractC6914j) {
        if (obj == COMPLETE) {
            abstractC6914j.onComplete();
            return true;
        } else if (obj instanceof C7056b) {
            abstractC6914j.mo216a(((C7056b) obj).f29009a);
            return true;
        } else {
            abstractC6914j.mo214c(obj);
            return false;
        }
    }

    public static <T> boolean accept(Object obj, AbstractC7647a<? super T> abstractC7647a) {
        if (obj == COMPLETE) {
            abstractC7647a.onComplete();
            return true;
        } else if (obj instanceof C7056b) {
            abstractC7647a.m376a(((C7056b) obj).f29009a);
            return true;
        } else {
            abstractC7647a.m374c(obj);
            return false;
        }
    }

    public static <T> boolean acceptFull(Object obj, AbstractC6914j<? super T> abstractC6914j) {
        if (obj == COMPLETE) {
            abstractC6914j.onComplete();
            return true;
        } else if (obj instanceof C7056b) {
            abstractC6914j.mo216a(((C7056b) obj).f29009a);
            return true;
        } else if (obj instanceof C7055a) {
            abstractC6914j.mo215b(((C7055a) obj).f29008a);
            return false;
        } else {
            abstractC6914j.mo214c(obj);
            return false;
        }
    }

    public static <T> boolean acceptFull(Object obj, AbstractC7647a<? super T> abstractC7647a) {
        if (obj == COMPLETE) {
            abstractC7647a.onComplete();
            return true;
        } else if (obj instanceof C7056b) {
            abstractC7647a.m376a(((C7056b) obj).f29009a);
            return true;
        } else if (obj instanceof C7057c) {
            abstractC7647a.m375b(((C7057c) obj).f29010a);
            return false;
        } else {
            abstractC7647a.m374c(obj);
            return false;
        }
    }

    public static Object complete() {
        return COMPLETE;
    }

    public static Object disposable(AbstractC6928b abstractC6928b) {
        return new C7055a(abstractC6928b);
    }

    public static Object error(Throwable th) {
        return new C7056b(th);
    }

    public static AbstractC6928b getDisposable(Object obj) {
        return ((C7055a) obj).f29008a;
    }

    public static Throwable getError(Object obj) {
        return ((C7056b) obj).f29009a;
    }

    public static AbstractC7648b getSubscription(Object obj) {
        return ((C7057c) obj).f29010a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T getValue(Object obj) {
        return obj;
    }

    public static boolean isComplete(Object obj) {
        return obj == COMPLETE;
    }

    public static boolean isDisposable(Object obj) {
        return obj instanceof C7055a;
    }

    public static boolean isError(Object obj) {
        return obj instanceof C7056b;
    }

    public static boolean isSubscription(Object obj) {
        return obj instanceof C7057c;
    }

    public static <T> Object next(T t) {
        return t;
    }

    public static Object subscription(AbstractC7648b abstractC7648b) {
        return new C7057c(abstractC7648b);
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }
}
