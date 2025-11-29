package com.bumptech.glide.load.p279p;

import com.bumptech.glide.p296t.C3934g;
import com.bumptech.glide.p296t.C3939k;
import java.util.Queue;

/* renamed from: com.bumptech.glide.load.p.m */
/* loaded from: classes.dex */
public class C3686m<A, B> {

    /* renamed from: a */
    private final C3934g<C3688b<A>, B> f14447a;

    /* renamed from: com.bumptech.glide.load.p.m$a */
    /* loaded from: classes.dex */
    class C3687a extends C3934g<C3688b<A>, B> {
        C3687a(long j) {
            super(j);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.p296t.C3934g
        /* renamed from: n */
        public void mo13091j(C3688b<A> c3688b, B b) {
            c3688b.mo13304c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.p.m$b */
    /* loaded from: classes.dex */
    public static final class C3688b<A> {

        /* renamed from: a */
        private static final Queue<C3688b<?>> f14449a = C3939k.m17446f(0);

        /* renamed from: b */
        private int f14450b;

        /* renamed from: c */
        private int f14451c;

        /* renamed from: d */
        private A f14452d;

        private C3688b() {
        }

        /* renamed from: a */
        static <A> C3688b<A> m16521a(A a, int i, int i2) {
            C3688b<A> c3688b;
            Queue<C3688b<?>> queue = f14449a;
            synchronized (queue) {
                c3688b = (C3688b<A>) queue.poll();
            }
            if (c3688b == null) {
                c3688b = new C3688b<>();
            }
            c3688b.m16522b(a, i, i2);
            return c3688b;
        }

        /* renamed from: b */
        private void m16522b(A a, int i, int i2) {
            this.f14452d = a;
            this.f14451c = i;
            this.f14450b = i2;
        }

        /* renamed from: c */
        public void mo13304c() {
            Queue<C3688b<?>> queue = f14449a;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof C3688b) {
                C3688b c3688b = (C3688b) obj;
                return this.f14451c == c3688b.f14451c && this.f14450b == c3688b.f14450b && this.f14452d.equals(c3688b.f14452d);
            }
            return false;
        }

        public int hashCode() {
            return (((this.f14450b * 31) + this.f14451c) * 31) + this.f14452d.hashCode();
        }
    }

    public C3686m(long j) {
        this.f14447a = new C3687a(j);
    }

    /* renamed from: a */
    public B mo13301a(A a, int i, int i2) {
        C3688b<A> m16521a = C3688b.m16521a(a, i, i2);
        B mo13727g = this.f14447a.mo13727g(m16521a);
        m16521a.mo13304c();
        return mo13727g;
    }

    /* renamed from: b */
    public void mo13302b(A a, int i, int i2, B b) {
        this.f14447a.mo13729k(C3688b.m16521a(a, i, i2), b);
    }
}
