package com.bumptech.glide.load.p250c;

import com.bumptech.glide.p241g.C2724g;
import com.bumptech.glide.p241g.C2726k;
import java.util.Queue;

/* renamed from: com.bumptech.glide.load.c.m */
/* loaded from: classes.dex */
public class ModelCache<A, B> {

    /* renamed from: a */
    private final C2724g<C2844a<A>, B> f14143a;

    public ModelCache() {
        this(250L);
    }

    public ModelCache(long j) {
        this.f14143a = new C2724g<C2844a<A>, B>(j) { // from class: com.bumptech.glide.load.c.m.1
            @Override // com.bumptech.glide.p241g.C2724g
            /* renamed from: a */
            protected /* bridge */ /* synthetic */ void mo10739a(Object obj, Object obj2) {
                m10740a((C2844a) ((C2844a) obj), (C2844a<A>) obj2);
            }

            /* renamed from: a */
            protected void m10740a(C2844a<A> aVar, B b) {
                aVar.m10738a();
            }
        };
    }

    /* renamed from: a */
    public B m10742a(A a, int i, int i2) {
        C2844a<A> a2 = C2844a.m10737a(a, i, i2);
        B b = this.f14143a.m11221b(a2);
        a2.m10738a();
        return b;
    }

    /* renamed from: a */
    public void m10741a(A a, int i, int i2, B b) {
        this.f14143a.m11220b(C2844a.m10737a(a, i, i2), b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ModelCache.java */
    /* renamed from: com.bumptech.glide.load.c.m$a */
    /* loaded from: classes.dex */
    public static final class C2844a<A> {

        /* renamed from: a */
        private static final Queue<C2844a<?>> f14145a = C2726k.m11206a(0);

        /* renamed from: b */
        private int f14146b;

        /* renamed from: c */
        private int f14147c;

        /* renamed from: d */
        private A f14148d;

        /* renamed from: a */
        static <A> C2844a<A> m10737a(A a, int i, int i2) {
            C2844a<A> aVar;
            synchronized (f14145a) {
                aVar = (C2844a<A>) f14145a.poll();
            }
            if (aVar == null) {
                aVar = new C2844a<>();
            }
            aVar.m10736b(a, i, i2);
            return aVar;
        }

        private C2844a() {
        }

        /* renamed from: b */
        private void m10736b(A a, int i, int i2) {
            this.f14148d = a;
            this.f14147c = i;
            this.f14146b = i2;
        }

        /* renamed from: a */
        public void m10738a() {
            synchronized (f14145a) {
                f14145a.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C2844a)) {
                return false;
            }
            C2844a aVar = (C2844a) obj;
            return this.f14147c == aVar.f14147c && this.f14146b == aVar.f14146b && this.f14148d.equals(aVar.f14148d);
        }

        public int hashCode() {
            return (((this.f14146b * 31) + this.f14147c) * 31) + this.f14148d.hashCode();
        }
    }
}
