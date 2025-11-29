package tencent.p429n2;

import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;
import tencent.p118d3.C1479j;
import tencent.p118d3.LruCache;

/* renamed from: tencent.n2.m */
/* loaded from: classes.dex */
public class ModelCache<A, B> {

    /* renamed from: a */
    public final LruCache<C3363b<A>, B> f14217a;

    /* compiled from: ModelCache.java */
    /* renamed from: tencent.n2.m$a */
    /* loaded from: classes.dex */
    public class C3362a extends LruCache<C3363b<A>, B> {
        public C3362a(ModelCache mVar, long j) {
            super(j);
        }

        @Override // tencent.p118d3.LruCache
        /* renamed from: c */
        public void mo6889c(Object obj, Object obj2) {
            C3363b<?> bVar = (C3363b) obj;
            Objects.requireNonNull(bVar);
            Queue<C3363b<?>> queue = C3363b.f14218d;
            synchronized (queue) {
                queue.offer(bVar);
            }
        }
    }

    /* compiled from: ModelCache.java */
    /* renamed from: tencent.n2.m$b */
    /* loaded from: classes.dex */
    public static final class C3363b<A> {

        /* renamed from: d */
        public static final Queue<C3363b<?>> f14218d = new ArrayDeque(0);

        /* renamed from: a */
        public int f14219a;

        /* renamed from: b */
        public int f14220b;

        /* renamed from: c */
        public A f14221c;

        static {
            char[] cArr = C1479j.f7212a;
        }

        /* renamed from: a */
        public static <A> C3363b<A> m6888a(A a, int i, int i2) {
            C3363b<A> bVar;
            Queue<C3363b<?>> queue = f14218d;
            synchronized (queue) {
                bVar = (C3363b<A>) queue.poll();
            }
            if (bVar == null) {
                bVar = new C3363b<>();
            }
            bVar.f14221c = a;
            bVar.f14220b = i;
            bVar.f14219a = i2;
            return bVar;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C3363b)) {
                return false;
            }
            C3363b bVar = (C3363b) obj;
            return this.f14220b == bVar.f14220b && this.f14219a == bVar.f14219a && this.f14221c.equals(bVar.f14221c);
        }

        public int hashCode() {
            return this.f14221c.hashCode() + (((this.f14219a * 31) + this.f14220b) * 31);
        }
    }

    public ModelCache(long j) {
        this.f14217a = new C3362a(this, j);
    }
}
