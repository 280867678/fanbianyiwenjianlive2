package com.bumptech.glide.load.p144b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.C2279h;
import com.bumptech.glide.util.C2281l;
import java.util.Queue;

/* renamed from: com.bumptech.glide.load.b.m */
/* loaded from: classes.dex */
public class ModelCache<A, B> {

    /* renamed from: a */
    private static final int f13348a = 250;

    /* renamed from: b */
    private final C2279h<C2097a<A>, B> f13349b;

    public ModelCache() {
        this(250L);
    }

    public ModelCache(long j) {
        this.f13349b = new C2279h<C2097a<A>, B>(j) { // from class: com.bumptech.glide.load.b.m.1
            @Override // com.bumptech.glide.util.C2279h
            /* renamed from: a */
            protected /* bridge */ /* synthetic */ void mo27335a(@NonNull Object obj, @Nullable Object obj2) {
                m28325a((C2097a) ((C2097a) obj), (C2097a<A>) obj2);
            }

            /* renamed from: a */
            protected void m28325a(@NonNull C2097a<A> aVar, @Nullable B b) {
                aVar.m28324a();
            }
        };
    }

    @Nullable
    /* renamed from: a */
    public B m28327a(A a, int i, int i2) {
        C2097a<A> a2 = C2097a.m28323a(a, i, i2);
        B c = this.f13349b.m27330c(a2);
        a2.m28324a();
        return c;
    }

    /* renamed from: a */
    public void m28326a(A a, int i, int i2, B b) {
        this.f13349b.m27332b(C2097a.m28323a(a, i, i2), b);
    }

    /* renamed from: a */
    public void m28328a() {
        this.f13349b.m27331c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ModelCache.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.b.m$a */
    /* loaded from: classes.dex */
    public static final class C2097a<A> {

        /* renamed from: a */
        private static final Queue<C2097a<?>> f13351a = C2281l.m27314a(0);

        /* renamed from: b */
        private int f13352b;

        /* renamed from: c */
        private int f13353c;

        /* renamed from: d */
        private A f13354d;

        /* renamed from: a */
        static <A> C2097a<A> m28323a(A a, int i, int i2) {
            C2097a<A> aVar;
            synchronized (f13351a) {
                aVar = (C2097a<A>) f13351a.poll();
            }
            if (aVar == null) {
                aVar = new C2097a<>();
            }
            aVar.m28322b(a, i, i2);
            return aVar;
        }

        private C2097a() {
        }

        /* renamed from: b */
        private void m28322b(A a, int i, int i2) {
            this.f13354d = a;
            this.f13353c = i;
            this.f13352b = i2;
        }

        /* renamed from: a */
        public void m28324a() {
            synchronized (f13351a) {
                f13351a.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C2097a)) {
                return false;
            }
            C2097a aVar = (C2097a) obj;
            return this.f13353c == aVar.f13353c && this.f13352b == aVar.f13352b && this.f13354d.equals(aVar.f13354d);
        }

        public int hashCode() {
            return (((this.f13352b * 31) + this.f13353c) * 31) + this.f13354d.hashCode();
        }
    }
}
