package com.bumptech.glide.load.k;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.h;
import com.bumptech.glide.util.l;
import java.util.Queue;

/* compiled from: ModelCache.java */
/* loaded from: classes.dex */
public class m<A, B> {

    /* renamed from: b  reason: collision with root package name */
    private static final int f3959b = 250;

    /* renamed from: a  reason: collision with root package name */
    private final h<b<A>, B> f3960a;

    /* compiled from: ModelCache.java */
    /* loaded from: classes.dex */
    class a extends h<b<A>, B> {
        a(long j) {
            super(j);
        }

        @Override // com.bumptech.glide.util.h
        protected /* bridge */ /* synthetic */ void a(@NonNull Object obj, @Nullable Object obj2) {
            a((b) ((b) obj), (b<A>) obj2);
        }

        protected void a(@NonNull b<A> bVar, @Nullable B b2) {
            bVar.a();
        }
    }

    public m() {
        this(250L);
    }

    @Nullable
    public B a(A a2, int i, int i2) {
        b<A> a3 = b.a(a2, i, i2);
        B b2 = this.f3960a.b(a3);
        a3.a();
        return b2;
    }

    public m(long j) {
        this.f3960a = new a(j);
    }

    public void a(A a2, int i, int i2, B b2) {
        this.f3960a.b(b.a(a2, i, i2), b2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ModelCache.java */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static final class b<A> {

        /* renamed from: d  reason: collision with root package name */
        private static final Queue<b<?>> f3961d = l.a(0);

        /* renamed from: a  reason: collision with root package name */
        private int f3962a;

        /* renamed from: b  reason: collision with root package name */
        private int f3963b;

        /* renamed from: c  reason: collision with root package name */
        private A f3964c;

        private b() {
        }

        static <A> b<A> a(A a2, int i, int i2) {
            b<A> bVar;
            synchronized (f3961d) {
                bVar = (b<A>) f3961d.poll();
            }
            if (bVar == null) {
                bVar = new b<>();
            }
            bVar.b(a2, i, i2);
            return bVar;
        }

        private void b(A a2, int i, int i2) {
            this.f3964c = a2;
            this.f3963b = i;
            this.f3962a = i2;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f3963b == bVar.f3963b && this.f3962a == bVar.f3962a && this.f3964c.equals(bVar.f3964c);
        }

        public int hashCode() {
            return (((this.f3962a * 31) + this.f3963b) * 31) + this.f3964c.hashCode();
        }

        public void a() {
            synchronized (f3961d) {
                f3961d.offer(this);
            }
        }
    }

    public void a() {
        this.f3960a.a();
    }
}
