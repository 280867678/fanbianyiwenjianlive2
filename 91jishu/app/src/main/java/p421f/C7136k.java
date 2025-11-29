package p421f;

import java.io.Serializable;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: f.k */
/* loaded from: classes2.dex */
public final class C7136k<T> implements Serializable {

    /* renamed from: a */
    public static final C7137a f29134a = new C7137a(null);

    /* renamed from: f.k$a */
    /* loaded from: classes2.dex */
    public static final class C7137a {
        private C7137a() {
        }

        public /* synthetic */ C7137a(C7256g c7256g) {
            this();
        }
    }

    /* renamed from: f.k$b */
    /* loaded from: classes2.dex */
    public static final class C7138b implements Serializable {

        /* renamed from: a */
        public final Throwable f29135a;

        public C7138b(Throwable th) {
            C7261l.m1863e(th, "exception");
            this.f29135a = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof C7138b) && C7261l.m1867a(this.f29135a, ((C7138b) obj).f29135a);
        }

        public int hashCode() {
            return this.f29135a.hashCode();
        }

        public String toString() {
            return "Failure(" + this.f29135a + ')';
        }
    }

    /* renamed from: a */
    public static Object m2076a(Object obj) {
        return obj;
    }
}
