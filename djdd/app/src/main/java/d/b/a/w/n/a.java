package d.b.a.w.n;

import a.b.a.g0;
import a.b.v.l.p;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FactoryPools.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7290a = "FactoryPools";

    /* renamed from: b  reason: collision with root package name */
    private static final int f7291b = 20;

    /* renamed from: c  reason: collision with root package name */
    private static final g<Object> f7292c = new C0183a();

    /* compiled from: FactoryPools.java */
    /* renamed from: d.b.a.w.n.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0183a implements g<Object> {
        C0183a() {
        }

        @Override // d.b.a.w.n.a.g
        public void a(@g0 Object obj) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FactoryPools.java */
    /* loaded from: classes.dex */
    public class b implements d<List<T>> {
        b() {
        }

        @Override // d.b.a.w.n.a.d
        @g0
        public List<T> a() {
            return new ArrayList();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FactoryPools.java */
    /* loaded from: classes.dex */
    public class c implements g<List<T>> {
        c() {
        }

        public void a(@g0 List<T> list) {
            list.clear();
        }
    }

    /* compiled from: FactoryPools.java */
    /* loaded from: classes.dex */
    public interface d<T> {
        T a();
    }

    /* compiled from: FactoryPools.java */
    /* loaded from: classes.dex */
    public interface f {
        @g0
        d.b.a.w.n.c d();
    }

    /* compiled from: FactoryPools.java */
    /* loaded from: classes.dex */
    public interface g<T> {
        void a(@g0 T t);
    }

    private a() {
    }

    @g0
    public static <T extends f> p.a<T> a(int i2, @g0 d<T> dVar) {
        return a(new p.b(i2), dVar);
    }

    @g0
    public static <T extends f> p.a<T> b(int i2, @g0 d<T> dVar) {
        return a(new p.c(i2), dVar);
    }

    @g0
    public static <T> p.a<List<T>> a(int i2) {
        return a(new p.c(i2), new b(), new c());
    }

    @g0
    public static <T> p.a<List<T>> b() {
        return a(20);
    }

    @g0
    private static <T extends f> p.a<T> a(@g0 p.a<T> aVar, @g0 d<T> dVar) {
        return a(aVar, dVar, a());
    }

    @g0
    private static <T> p.a<T> a(@g0 p.a<T> aVar, @g0 d<T> dVar, @g0 g<T> gVar) {
        return new e(aVar, dVar, gVar);
    }

    @g0
    private static <T> g<T> a() {
        return (g<T>) f7292c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FactoryPools.java */
    /* loaded from: classes.dex */
    public static final class e<T> implements p.a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final d<T> f7293a;

        /* renamed from: b  reason: collision with root package name */
        private final g<T> f7294b;

        /* renamed from: c  reason: collision with root package name */
        private final p.a<T> f7295c;

        e(@g0 p.a<T> aVar, @g0 d<T> dVar, @g0 g<T> gVar) {
            this.f7295c = aVar;
            this.f7293a = dVar;
            this.f7294b = gVar;
        }

        @Override // a.b.v.l.p.a
        public T a() {
            T a2 = this.f7295c.a();
            if (a2 == null) {
                a2 = this.f7293a.a();
                if (Log.isLoggable(a.f7290a, 2)) {
                    Log.v(a.f7290a, "Created new " + a2.getClass());
                }
            }
            if (a2 instanceof f) {
                ((f) a2).d().a(false);
            }
            return a2;
        }

        @Override // a.b.v.l.p.a
        public boolean a(@g0 T t) {
            if (t instanceof f) {
                ((f) t).d().a(true);
            }
            this.f7294b.a(t);
            return this.f7295c.a(t);
        }
    }
}
