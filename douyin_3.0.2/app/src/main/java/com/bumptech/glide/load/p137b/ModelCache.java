package com.bumptech.glide.load.p137b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.C1994h;
import com.bumptech.glide.util.C1996l;
import java.util.Queue;

/* renamed from: com.bumptech.glide.load.b.m */
/* loaded from: classes.dex */
public class ModelCache<A, B> {

    /* renamed from: a */
    private static final int f11604a = 250;

    /* renamed from: b */
    private final C1994h<C1813a<A>, B> f11605b;

    public ModelCache() {
        this(250L);
    }

    public ModelCache(long j) {
        this.f11605b = new C1994h<C1813a<A>, B>(j) { // from class: com.bumptech.glide.load.b.m.1
            @Override // com.bumptech.glide.util.C1994h
            /* renamed from: a */
            protected /* bridge */ /* synthetic */ void mo24202a(@NonNull Object obj, @Nullable Object obj2) {
                m25192a((C1813a) ((C1813a) obj), (C1813a<A>) obj2);
            }

            /* renamed from: a */
            protected void m25192a(@NonNull C1813a<A> aVar, @Nullable B b) {
                aVar.m25191a();
            }
        };
    }

    @Nullable
    /* renamed from: a */
    public B m25194a(A a, int i, int i2) {
        C1813a<A> a2 = C1813a.m25190a(a, i, i2);
        B c = this.f11605b.m24197c(a2);
        a2.m25191a();
        return c;
    }

    /* renamed from: a */
    public void m25193a(A a, int i, int i2, B b) {
        this.f11605b.m24199b(C1813a.m25190a(a, i, i2), b);
    }

    /* renamed from: a */
    public void m25195a() {
        this.f11605b.m24198c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ModelCache.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.b.m$a */
    /* loaded from: classes.dex */
    public static final class C1813a<A> {

        /* renamed from: a */
        private static final Queue<C1813a<?>> f11607a = C1996l.m24181a(0);

        /* renamed from: b */
        private int f11608b;

        /* renamed from: c */
        private int f11609c;

        /* renamed from: d */
        private A f11610d;

        /* renamed from: a */
        static <A> C1813a<A> m25190a(A a, int i, int i2) {
            C1813a<A> aVar;
            synchronized (f11607a) {
                aVar = (C1813a<A>) f11607a.poll();
            }
            if (aVar == null) {
                aVar = new C1813a<>();
            }
            aVar.m25189b(a, i, i2);
            return aVar;
        }

        private C1813a() {
        }

        /* renamed from: b */
        private void m25189b(A a, int i, int i2) {
            this.f11610d = a;
            this.f11609c = i;
            this.f11608b = i2;
        }

        /* renamed from: a */
        public void m25191a() {
            synchronized (f11607a) {
                f11607a.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C1813a)) {
                return false;
            }
            C1813a aVar = (C1813a) obj;
            return this.f11609c == aVar.f11609c && this.f11608b == aVar.f11608b && this.f11610d.equals(aVar.f11610d);
        }

        public int hashCode() {
            return (((this.f11608b * 31) + this.f11609c) * 31) + this.f11610d.hashCode();
        }
    }
}
