package com.bumptech.glide.load.p283p;

import com.bumptech.glide.p300t.C4025g;
import com.bumptech.glide.p300t.C4030k;
import java.util.Queue;

/* renamed from: com.bumptech.glide.load.p.m */
/* loaded from: classes.dex */
public class C3777m<A, B> {

    /* renamed from: a */
    private final C4025g<C3779b<A>, B> f14626a;

    /* renamed from: com.bumptech.glide.load.p.m$a */
    /* loaded from: classes.dex */
    class C3778a extends C4025g<C3779b<A>, B> {
        C3778a(long j) {
            super(j);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.p300t.C4025g
        /* renamed from: n */
        public void mo13882j(C3779b<A> c3779b, B b) {
            c3779b.m14513c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.p.m$b */
    /* loaded from: classes.dex */
    public static final class C3779b<A> {

        /* renamed from: a */
        private static final Queue<C3779b<?>> f14628a = C4030k.m13865f(0);

        /* renamed from: b */
        private int f14629b;

        /* renamed from: c */
        private int f14630c;

        /* renamed from: d */
        private A f14631d;

        private C3779b() {
        }

        /* renamed from: a */
        static <A> C3779b<A> m14515a(A a, int i, int i2) {
            C3779b<A> c3779b;
            Queue<C3779b<?>> queue = f14628a;
            synchronized (queue) {
                c3779b = (C3779b<A>) queue.poll();
            }
            if (c3779b == null) {
                c3779b = new C3779b<>();
            }
            c3779b.m14514b(a, i, i2);
            return c3779b;
        }

        /* renamed from: b */
        private void m14514b(A a, int i, int i2) {
            this.f14631d = a;
            this.f14630c = i;
            this.f14629b = i2;
        }

        /* renamed from: c */
        public void m14513c() {
            Queue<C3779b<?>> queue = f14628a;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof C3779b) {
                C3779b c3779b = (C3779b) obj;
                return this.f14630c == c3779b.f14630c && this.f14629b == c3779b.f14629b && this.f14631d.equals(c3779b.f14631d);
            }
            return false;
        }

        public int hashCode() {
            return (((this.f14629b * 31) + this.f14630c) * 31) + this.f14631d.hashCode();
        }
    }

    public C3777m(long j) {
        this.f14626a = new C3778a(j);
    }

    /* renamed from: a */
    public B m14518a(A a, int i, int i2) {
        C3779b<A> m14515a = C3779b.m14515a(a, i, i2);
        B m13885g = this.f14626a.m13885g(m14515a);
        m14515a.m14513c();
        return m13885g;
    }

    /* renamed from: b */
    public void m14517b(A a, int i, int i2, B b) {
        this.f14626a.m13881k(C3779b.m14515a(a, i, i2), b);
    }
}
