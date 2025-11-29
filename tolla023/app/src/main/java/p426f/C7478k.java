package p426f;

import java.io.Serializable;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: f.k */
/* loaded from: classes2.dex */
public final class C7478k<T> implements Serializable {

    /* renamed from: a */
    public static final C7479a f29892a = new C7479a(null);

    /* renamed from: f.k$a */
    /* loaded from: classes2.dex */
    public static final class C7479a {
        private C7479a() {
        }

        public /* synthetic */ C7479a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: f.k$b */
    /* loaded from: classes2.dex */
    public static final class C7480b implements Serializable {

        /* renamed from: a */
        public final Throwable f29893a;

        public C7480b(Throwable th) {
            C7603l.m1980e(th, "exception");
            this.f29893a = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof C7480b) && C7603l.m1984a(this.f29893a, ((C7480b) obj).f29893a);
        }

        public int hashCode() {
            return this.f29893a.hashCode();
        }

        public String toString() {
            return "Failure(" + this.f29893a + ')';
        }
    }

    /* renamed from: a */
    public static Object m2200a(Object obj) {
        return obj;
    }
}
