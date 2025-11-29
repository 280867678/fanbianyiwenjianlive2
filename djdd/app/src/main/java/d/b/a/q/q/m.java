package d.b.a.q.q;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.w0;
import d.b.a.w.g;
import d.b.a.w.l;
import java.util.Queue;

/* compiled from: ModelCache.java */
/* loaded from: classes.dex */
public class m<A, B> {

    /* renamed from: b  reason: collision with root package name */
    private static final int f6863b = 250;

    /* renamed from: a  reason: collision with root package name */
    private final g<b<A>, B> f6864a;

    /* compiled from: ModelCache.java */
    /* loaded from: classes.dex */
    class a extends g<b<A>, B> {
        a(long j2) {
            super(j2);
        }

        @Override // d.b.a.w.g
        protected /* bridge */ /* synthetic */ void a(@g0 Object obj, @h0 Object obj2) {
            a((b) ((b) obj), (b<A>) obj2);
        }

        protected void a(@g0 b<A> bVar, @h0 B b2) {
            bVar.a();
        }
    }

    public m() {
        this(250L);
    }

    @h0
    public B a(A a2, int i2, int i3) {
        b<A> a3 = b.a(a2, i2, i3);
        B b2 = this.f6864a.b(a3);
        a3.a();
        return b2;
    }

    public m(long j2) {
        this.f6864a = new a(j2);
    }

    public void a(A a2, int i2, int i3, B b2) {
        this.f6864a.b(b.a(a2, i2, i3), b2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ModelCache.java */
    @w0
    /* loaded from: classes.dex */
    public static final class b<A> {

        /* renamed from: d  reason: collision with root package name */
        private static final Queue<b<?>> f6866d = l.a(0);

        /* renamed from: a  reason: collision with root package name */
        private int f6867a;

        /* renamed from: b  reason: collision with root package name */
        private int f6868b;

        /* renamed from: c  reason: collision with root package name */
        private A f6869c;

        private b() {
        }

        static <A> b<A> a(A a2, int i2, int i3) {
            b<A> bVar;
            synchronized (f6866d) {
                bVar = (b<A>) f6866d.poll();
            }
            if (bVar == null) {
                bVar = new b<>();
            }
            bVar.b(a2, i2, i3);
            return bVar;
        }

        private void b(A a2, int i2, int i3) {
            this.f6869c = a2;
            this.f6868b = i2;
            this.f6867a = i3;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f6868b == bVar.f6868b && this.f6867a == bVar.f6867a && this.f6869c.equals(bVar.f6869c);
        }

        public int hashCode() {
            return (((this.f6867a * 31) + this.f6868b) * 31) + this.f6869c.hashCode();
        }

        public void a() {
            synchronized (f6866d) {
                f6866d.offer(this);
            }
        }
    }

    public void a() {
        this.f6864a.a();
    }
}
