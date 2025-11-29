package tencent.p300is;

import java.io.Serializable;
import tencent.p583s1.outline;
import tencent.p640tr.Disposable;

/* renamed from: tencent.is.d */
/* loaded from: classes.dex */
public enum NotificationLite {
    COMPLETE;

    /* compiled from: NotificationLite.java */
    /* renamed from: tencent.is.d$a */
    /* loaded from: classes.dex */
    public static final class C2494a implements Serializable {
        private static final long serialVersionUID = -7482590109178395495L;
        public final Disposable upstream;

        public C2494a(Disposable bVar) {
            this.upstream = bVar;
        }

        public String toString() {
            StringBuilder T = outline.m3646T("NotificationLite.Disposable[");
            T.append(this.upstream);
            T.append("]");
            return T.toString();
        }
    }

    /* compiled from: NotificationLite.java */
    /* renamed from: tencent.is.d$b */
    /* loaded from: classes.dex */
    public static final class C2495b implements Serializable {
        private static final long serialVersionUID = -8759979445933046293L;

        /* renamed from: e */
        public final Throwable f10997e;

        public C2495b(Throwable th) {
            this.f10997e = th;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C2495b)) {
                return false;
            }
            Throwable th = this.f10997e;
            Throwable th2 = ((C2495b) obj).f10997e;
            return th == th2 || (th != null && th.equals(th2));
        }

        public int hashCode() {
            return this.f10997e.hashCode();
        }

        public String toString() {
            StringBuilder T = outline.m3646T("NotificationLite.Error[");
            T.append(this.f10997e);
            T.append("]");
            return T.toString();
        }
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }
}
