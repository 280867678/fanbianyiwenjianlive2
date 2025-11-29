package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.LruCache;
import com.bumptech.glide.util.Util;
import java.util.Queue;

/* loaded from: classes.dex */
public class ModelCache<A, B> {

    /* renamed from: a */
    public final LruCache<ModelKey<A>, B> f11853a;

    public ModelCache() {
        this(250L);
    }

    @Nullable
    /* renamed from: a */
    public B m32653a(A a, int i, int i2) {
        ModelKey<A> a2 = ModelKey.m32649a(a, i, i2);
        B a3 = this.f11853a.m32092a((LruCache<ModelKey<A>, B>) a2);
        a2.m32650a();
        return a3;
    }

    public ModelCache(long j) {
        this.f11853a = new LruCache<ModelKey<A>, B>(j) { // from class: com.bumptech.glide.load.model.ModelCache.1
            @Override // com.bumptech.glide.util.LruCache
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo32091a(@NonNull Object obj, @Nullable Object obj2) {
                m32651a((ModelKey) ((ModelKey) obj), (ModelKey<A>) obj2);
            }

            /* renamed from: a */
            public void m32651a(@NonNull ModelKey<A> modelKey, @Nullable B b) {
                modelKey.m32650a();
            }
        };
    }

    /* renamed from: a */
    public void m32652a(A a, int i, int i2, B b) {
        this.f11853a.m32088b(ModelKey.m32649a(a, i, i2), b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static final class ModelKey<A> {

        /* renamed from: a */
        public static final Queue<ModelKey<?>> f11854a = Util.m32073a(0);

        /* renamed from: b */
        public int f11855b;

        /* renamed from: c */
        public int f11856c;

        /* renamed from: d */
        public A f11857d;

        /* renamed from: a */
        public static <A> ModelKey<A> m32649a(A a, int i, int i2) {
            ModelKey<A> modelKey;
            synchronized (f11854a) {
                modelKey = (ModelKey<A>) f11854a.poll();
            }
            if (modelKey == null) {
                modelKey = new ModelKey<>();
            }
            modelKey.m32648b(a, i, i2);
            return modelKey;
        }

        /* renamed from: b */
        public final void m32648b(A a, int i, int i2) {
            this.f11857d = a;
            this.f11856c = i;
            this.f11855b = i2;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof ModelKey)) {
                return false;
            }
            ModelKey modelKey = (ModelKey) obj;
            return this.f11856c == modelKey.f11856c && this.f11855b == modelKey.f11855b && this.f11857d.equals(modelKey.f11857d);
        }

        public int hashCode() {
            return (((this.f11855b * 31) + this.f11856c) * 31) + this.f11857d.hashCode();
        }

        /* renamed from: a */
        public void m32650a() {
            synchronized (f11854a) {
                f11854a.offer(this);
            }
        }
    }
}
