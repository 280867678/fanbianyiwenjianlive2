package p423f;

import java.io.Serializable;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: f.k */
/* loaded from: classes2.dex */
public final class C7109k<T> implements Serializable {

    /* renamed from: a */
    public static final C7110a f26285a = new C7110a(null);

    /* renamed from: f.k$a */
    /* loaded from: classes2.dex */
    public static final class C7110a {
        private C7110a() {
        }

        public /* synthetic */ C7110a(C7229g c7229g) {
            this();
        }
    }

    /* renamed from: f.k$b */
    /* loaded from: classes2.dex */
    public static final class C7111b implements Serializable {

        /* renamed from: a */
        public final Throwable f26286a;

        public C7111b(Throwable th) {
            C7234l.m30617e(th, "exception");
            this.f26286a = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof C7111b) && C7234l.m30613a(this.f26286a, ((C7111b) obj).f26286a);
        }

        public int hashCode() {
            return this.f26286a.hashCode();
        }

        public String toString() {
            return "Failure(" + this.f26286a + ')';
        }
    }

    /* renamed from: a */
    public static Object m30387a(Object obj) {
        return obj;
    }
}
