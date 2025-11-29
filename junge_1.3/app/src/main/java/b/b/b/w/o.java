package b.b.b.w;

import b.b.b.i;
import b.b.b.t;
import b.b.b.u;
import b.b.b.y.c;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class o implements u, Cloneable {

    /* renamed from: d  reason: collision with root package name */
    public static final o f2449d = new o();

    /* renamed from: b  reason: collision with root package name */
    public List<b.b.b.a> f2450b = Collections.emptyList();

    /* renamed from: c  reason: collision with root package name */
    public List<b.b.b.a> f2451c = Collections.emptyList();

    /* loaded from: classes.dex */
    public class a extends t<T> {

        /* renamed from: a  reason: collision with root package name */
        public t<T> f2452a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f2453b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ boolean f2454c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ i f2455d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ b.b.b.x.a f2456e;

        public a(boolean z, boolean z2, i iVar, b.b.b.x.a aVar) {
            this.f2453b = z;
            this.f2454c = z2;
            this.f2455d = iVar;
            this.f2456e = aVar;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
        @Override // b.b.b.t
        public T a(b.b.b.y.a aVar) {
            if (!this.f2453b) {
                return c().a(aVar);
            }
            aVar.Y();
            return null;
        }

        @Override // b.b.b.t
        public void b(c cVar, T t) {
            if (this.f2454c) {
                cVar.G();
            } else {
                c().b(cVar, t);
            }
        }

        public final t<T> c() {
            t<T> tVar = this.f2452a;
            if (tVar != 0) {
                return tVar;
            }
            i iVar = this.f2455d;
            o oVar = o.this;
            b.b.b.x.a aVar = this.f2456e;
            boolean z = !iVar.f2422c.contains(oVar);
            for (u uVar : iVar.f2422c) {
                if (z) {
                    t<T> a2 = uVar.a(iVar, aVar);
                    if (a2 != 0) {
                        this.f2452a = a2;
                        return a2;
                    }
                } else if (uVar == oVar) {
                    z = true;
                }
            }
            throw new IllegalArgumentException("GSON cannot serialize " + aVar);
        }
    }

    @Override // b.b.b.u
    public <T> t<T> a(i iVar, b.b.b.x.a<T> aVar) {
        Class<? super T> cls = aVar.f2544a;
        boolean b2 = b(cls, true);
        boolean b3 = b(cls, false);
        if (b2 || b3) {
            return new a(b3, b2, iVar, aVar);
        }
        return null;
    }

    public boolean b(Class<?> cls, boolean z) {
        if (c(cls)) {
            return true;
        }
        for (b.b.b.a aVar : z ? this.f2450b : this.f2451c) {
            if (aVar.a(cls)) {
                return true;
            }
        }
        return false;
    }

    public final boolean c(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    public Object clone() {
        try {
            return (o) super.clone();
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }
}
