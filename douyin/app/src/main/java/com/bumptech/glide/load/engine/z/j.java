package com.bumptech.glide.load.engine.z;

import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.k;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* compiled from: LruArrayPool.java */
/* loaded from: classes.dex */
public final class j implements com.bumptech.glide.load.engine.z.b {
    private static final int h = 4194304;
    @VisibleForTesting
    static final int i = 8;
    private static final int j = 2;

    /* renamed from: b  reason: collision with root package name */
    private final h<a, Object> f3881b;

    /* renamed from: c  reason: collision with root package name */
    private final b f3882c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<Class<?>, NavigableMap<Integer, Integer>> f3883d;
    private final Map<Class<?>, com.bumptech.glide.load.engine.z.a<?>> e;
    private final int f;
    private int g;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LruArrayPool.java */
    /* loaded from: classes.dex */
    public static final class b extends d<a> {
        b() {
        }

        a a(int i, Class<?> cls) {
            a b2 = b();
            b2.a(i, cls);
            return b2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bumptech.glide.load.engine.z.d
        public a a() {
            return new a(this);
        }
    }

    @VisibleForTesting
    public j() {
        this.f3881b = new h<>();
        this.f3882c = new b();
        this.f3883d = new HashMap();
        this.e = new HashMap();
        this.f = 4194304;
    }

    private boolean c(int i2) {
        return i2 <= this.f / 2;
    }

    private boolean d() {
        int i2 = this.g;
        return i2 == 0 || this.f / i2 >= 2;
    }

    @Override // com.bumptech.glide.load.engine.z.b
    @Deprecated
    public <T> void a(T t, Class<T> cls) {
        put(t);
    }

    @Override // com.bumptech.glide.load.engine.z.b
    public synchronized <T> T b(int i2, Class<T> cls) {
        a aVar;
        Integer ceilingKey = b((Class<?>) cls).ceilingKey(Integer.valueOf(i2));
        if (a(i2, ceilingKey)) {
            aVar = this.f3882c.a(ceilingKey.intValue(), cls);
        } else {
            aVar = this.f3882c.a(i2, cls);
        }
        return (T) a(aVar, (Class<Object>) cls);
    }

    @Override // com.bumptech.glide.load.engine.z.b
    public synchronized <T> void put(T t) {
        Class<?> cls = t.getClass();
        com.bumptech.glide.load.engine.z.a<T> a2 = a((Class) cls);
        int a3 = a2.a(t);
        int a4 = a2.a() * a3;
        if (c(a4)) {
            a a5 = this.f3882c.a(a3, cls);
            this.f3881b.a(a5, t);
            NavigableMap<Integer, Integer> b2 = b(cls);
            Integer num = (Integer) b2.get(Integer.valueOf(a5.f3885b));
            Integer valueOf = Integer.valueOf(a5.f3885b);
            int i2 = 1;
            if (num != null) {
                i2 = 1 + num.intValue();
            }
            b2.put(valueOf, Integer.valueOf(i2));
            this.g += a4;
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LruArrayPool.java */
    /* loaded from: classes.dex */
    public static final class a implements m {

        /* renamed from: a  reason: collision with root package name */
        private final b f3884a;

        /* renamed from: b  reason: collision with root package name */
        int f3885b;

        /* renamed from: c  reason: collision with root package name */
        private Class<?> f3886c;

        a(b bVar) {
            this.f3884a = bVar;
        }

        void a(int i, Class<?> cls) {
            this.f3885b = i;
            this.f3886c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f3885b == aVar.f3885b && this.f3886c == aVar.f3886c;
        }

        public int hashCode() {
            int i = this.f3885b * 31;
            Class<?> cls = this.f3886c;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f3885b + "array=" + this.f3886c + '}';
        }

        @Override // com.bumptech.glide.load.engine.z.m
        public void a() {
            this.f3884a.a(this);
        }
    }

    private void c() {
        b(this.f);
    }

    @Override // com.bumptech.glide.load.engine.z.b
    public synchronized <T> T a(int i2, Class<T> cls) {
        return (T) a(this.f3882c.a(i2, cls), (Class<Object>) cls);
    }

    private void c(int i2, Class<?> cls) {
        NavigableMap<Integer, Integer> b2 = b(cls);
        Integer num = (Integer) b2.get(Integer.valueOf(i2));
        if (num == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + i2 + ", this: " + this);
        } else if (num.intValue() == 1) {
            b2.remove(Integer.valueOf(i2));
        } else {
            b2.put(Integer.valueOf(i2), Integer.valueOf(num.intValue() - 1));
        }
    }

    private <T> T a(a aVar, Class<T> cls) {
        com.bumptech.glide.load.engine.z.a<T> a2 = a((Class) cls);
        T t = (T) a(aVar);
        if (t != null) {
            this.g -= a2.a(t) * a2.a();
            c(a2.a(t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(a2.getTag(), 2)) {
            Log.v(a2.getTag(), "Allocated " + aVar.f3885b + " bytes");
        }
        return a2.newArray(aVar.f3885b);
    }

    private void b(int i2) {
        while (this.g > i2) {
            Object a2 = this.f3881b.a();
            k.a(a2);
            com.bumptech.glide.load.engine.z.a a3 = a((j) a2);
            this.g -= a3.a(a2) * a3.a();
            c(a3.a(a2), a2.getClass());
            if (Log.isLoggable(a3.getTag(), 2)) {
                Log.v(a3.getTag(), "evicted: " + a3.a(a2));
            }
        }
    }

    public j(int i2) {
        this.f3881b = new h<>();
        this.f3882c = new b();
        this.f3883d = new HashMap();
        this.e = new HashMap();
        this.f = i2;
    }

    @Nullable
    private <T> T a(a aVar) {
        return (T) this.f3881b.a((h<a, Object>) aVar);
    }

    private boolean a(int i2, Integer num) {
        return num != null && (d() || num.intValue() <= i2 * 8);
    }

    @Override // com.bumptech.glide.load.engine.z.b
    public synchronized void a() {
        b(0);
    }

    private NavigableMap<Integer, Integer> b(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f3883d.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f3883d.put(cls, treeMap);
        return treeMap;
    }

    @Override // com.bumptech.glide.load.engine.z.b
    public synchronized void a(int i2) {
        try {
            if (i2 >= 40) {
                a();
            } else if (i2 >= 20 || i2 == 15) {
                b(this.f / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    int b() {
        int i2 = 0;
        for (Class<?> cls : this.f3883d.keySet()) {
            for (Integer num : this.f3883d.get(cls).keySet()) {
                i2 += num.intValue() * ((Integer) this.f3883d.get(cls).get(num)).intValue() * a((Class) cls).a();
            }
        }
        return i2;
    }

    private <T> com.bumptech.glide.load.engine.z.a<T> a(T t) {
        return a((Class) t.getClass());
    }

    private <T> com.bumptech.glide.load.engine.z.a<T> a(Class<T> cls) {
        g gVar = (com.bumptech.glide.load.engine.z.a<T>) this.e.get(cls);
        if (gVar == null) {
            if (cls.equals(int[].class)) {
                gVar = new i();
            } else if (cls.equals(byte[].class)) {
                gVar = new g();
            } else {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            this.e.put(cls, gVar);
        }
        return gVar;
    }
}
