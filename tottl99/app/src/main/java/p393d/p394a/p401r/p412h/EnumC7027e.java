package p393d.p394a.p401r.p412h;

import java.io.Serializable;
import p393d.p394a.AbstractC6887j;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p401r.p403b.C6941b;
import p465j.p471b.AbstractC7620a;
import p465j.p471b.AbstractC7621b;

/* renamed from: d.a.r.h.e */
/* loaded from: classes2.dex */
public enum EnumC7027e {
    COMPLETE;

    /* renamed from: d.a.r.h.e$a */
    /* loaded from: classes2.dex */
    static final class C7028a implements Serializable {

        /* renamed from: a */
        final AbstractC6901b f26159a;

        C7028a(AbstractC6901b abstractC6901b) {
            this.f26159a = abstractC6901b;
        }

        public String toString() {
            return "NotificationLite.Disposable[" + this.f26159a + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.h.e$b */
    /* loaded from: classes2.dex */
    public static final class C7029b implements Serializable {

        /* renamed from: a */
        final Throwable f26160a;

        C7029b(Throwable th) {
            this.f26160a = th;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C7029b) {
                return C6941b.m29981c(this.f26160a, ((C7029b) obj).f26160a);
            }
            return false;
        }

        public int hashCode() {
            return this.f26160a.hashCode();
        }

        public String toString() {
            return "NotificationLite.Error[" + this.f26160a + "]";
        }
    }

    /* renamed from: d.a.r.h.e$c */
    /* loaded from: classes2.dex */
    static final class C7030c implements Serializable {

        /* renamed from: a */
        final AbstractC7621b f26161a;

        C7030c(AbstractC7621b abstractC7621b) {
            this.f26161a = abstractC7621b;
        }

        public String toString() {
            return "NotificationLite.Subscription[" + this.f26161a + "]";
        }
    }

    public static <T> boolean accept(Object obj, AbstractC6887j<? super T> abstractC6887j) {
        if (obj == COMPLETE) {
            abstractC6887j.onComplete();
            return true;
        } else if (obj instanceof C7029b) {
            abstractC6887j.mo10572a(((C7029b) obj).f26160a);
            return true;
        } else {
            abstractC6887j.mo10574c(obj);
            return false;
        }
    }

    public static <T> boolean accept(Object obj, AbstractC7620a<? super T> abstractC7620a) {
        if (obj == COMPLETE) {
            abstractC7620a.onComplete();
            return true;
        } else if (obj instanceof C7029b) {
            abstractC7620a.mo26243a(((C7029b) obj).f26160a);
            return true;
        } else {
            abstractC7620a.mo26245c(obj);
            return false;
        }
    }

    public static <T> boolean acceptFull(Object obj, AbstractC6887j<? super T> abstractC6887j) {
        if (obj == COMPLETE) {
            abstractC6887j.onComplete();
            return true;
        } else if (obj instanceof C7029b) {
            abstractC6887j.mo10572a(((C7029b) obj).f26160a);
            return true;
        } else if (obj instanceof C7028a) {
            abstractC6887j.mo10573b(((C7028a) obj).f26159a);
            return false;
        } else {
            abstractC6887j.mo10574c(obj);
            return false;
        }
    }

    public static <T> boolean acceptFull(Object obj, AbstractC7620a<? super T> abstractC7620a) {
        if (obj == COMPLETE) {
            abstractC7620a.onComplete();
            return true;
        } else if (obj instanceof C7029b) {
            abstractC7620a.mo26243a(((C7029b) obj).f26160a);
            return true;
        } else if (obj instanceof C7030c) {
            abstractC7620a.mo26244b(((C7030c) obj).f26161a);
            return false;
        } else {
            abstractC7620a.mo26245c(obj);
            return false;
        }
    }

    public static Object complete() {
        return COMPLETE;
    }

    public static Object disposable(AbstractC6901b abstractC6901b) {
        return new C7028a(abstractC6901b);
    }

    public static Object error(Throwable th) {
        return new C7029b(th);
    }

    public static AbstractC6901b getDisposable(Object obj) {
        return ((C7028a) obj).f26159a;
    }

    public static Throwable getError(Object obj) {
        return ((C7029b) obj).f26160a;
    }

    public static AbstractC7621b getSubscription(Object obj) {
        return ((C7030c) obj).f26161a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T getValue(Object obj) {
        return obj;
    }

    public static boolean isComplete(Object obj) {
        return obj == COMPLETE;
    }

    public static boolean isDisposable(Object obj) {
        return obj instanceof C7028a;
    }

    public static boolean isError(Object obj) {
        return obj instanceof C7029b;
    }

    public static boolean isSubscription(Object obj) {
        return obj instanceof C7030c;
    }

    public static <T> Object next(T t) {
        return t;
    }

    public static Object subscription(AbstractC7621b abstractC7621b) {
        return new C7030c(abstractC7621b);
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }
}
