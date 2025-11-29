package com.bumptech.glide.load.p278p;

import com.bumptech.glide.p295t.C3952g;
import com.bumptech.glide.p295t.C3957k;
import java.util.Queue;

/* renamed from: com.bumptech.glide.load.p.m */
/* loaded from: classes.dex */
public class C3704m<A, B> {

    /* renamed from: a */
    private final C3952g<C3706b<A>, B> f14453a;

    /* renamed from: com.bumptech.glide.load.p.m$a */
    /* loaded from: classes.dex */
    class C3705a extends C3952g<C3706b<A>, B> {
        C3705a(long j) {
            super(j);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.p295t.C3952g
        /* renamed from: n */
        public void mo12971j(C3706b<A> c3706b, B b) {
            c3706b.m13602c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.p.m$b */
    /* loaded from: classes.dex */
    public static final class C3706b<A> {

        /* renamed from: a */
        private static final Queue<C3706b<?>> f14455a = C3957k.m12954f(0);

        /* renamed from: b */
        private int f14456b;

        /* renamed from: c */
        private int f14457c;

        /* renamed from: d */
        private A f14458d;

        private C3706b() {
        }

        /* renamed from: a */
        static <A> C3706b<A> m13604a(A a, int i, int i2) {
            C3706b<A> c3706b;
            Queue<C3706b<?>> queue = f14455a;
            synchronized (queue) {
                c3706b = (C3706b<A>) queue.poll();
            }
            if (c3706b == null) {
                c3706b = new C3706b<>();
            }
            c3706b.m13603b(a, i, i2);
            return c3706b;
        }

        /* renamed from: b */
        private void m13603b(A a, int i, int i2) {
            this.f14458d = a;
            this.f14457c = i;
            this.f14456b = i2;
        }

        /* renamed from: c */
        public void m13602c() {
            Queue<C3706b<?>> queue = f14455a;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof C3706b) {
                C3706b c3706b = (C3706b) obj;
                return this.f14457c == c3706b.f14457c && this.f14456b == c3706b.f14456b && this.f14458d.equals(c3706b.f14458d);
            }
            return false;
        }

        public int hashCode() {
            return (((this.f14456b * 31) + this.f14457c) * 31) + this.f14458d.hashCode();
        }
    }

    public C3704m(long j) {
        this.f14453a = new C3705a(j);
    }

    /* renamed from: a */
    public B m13607a(A a, int i, int i2) {
        C3706b<A> m13604a = C3706b.m13604a(a, i, i2);
        B m12974g = this.f14453a.m12974g(m13604a);
        m13604a.m13602c();
        return m12974g;
    }

    /* renamed from: b */
    public void m13606b(A a, int i, int i2, B b) {
        this.f14453a.m12970k(C3706b.m13604a(a, i, i2), b);
    }
}
