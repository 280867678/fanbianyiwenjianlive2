package com.bumptech.glide.load.engine.bitmap_recycle;

import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.Preconditions;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class LruArrayPool implements ArrayPool {

    /* renamed from: a */
    public final GroupedLinkedMap<Key, Object> f11696a;

    /* renamed from: b */
    public final KeyPool f11697b;

    /* renamed from: c */
    public final Map<Class<?>, NavigableMap<Integer, Integer>> f11698c;

    /* renamed from: d */
    public final Map<Class<?>, ArrayAdapterInterface<?>> f11699d;

    /* renamed from: e */
    public final int f11700e;

    /* renamed from: f */
    public int f11701f;

    /* loaded from: classes.dex */
    private static final class KeyPool extends BaseKeyPool<Key> {
        /* renamed from: a */
        public Key m32782a(int i, Class<?> cls) {
            Key b = m32812b();
            b.m32783a(i, cls);
            return b;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.BaseKeyPool
        /* renamed from: a */
        public Key mo32747a() {
            return new Key(this);
        }
    }

    @VisibleForTesting
    public LruArrayPool() {
        this.f11696a = new GroupedLinkedMap<>();
        this.f11697b = new KeyPool();
        this.f11698c = new HashMap();
        this.f11699d = new HashMap();
        this.f11700e = SKWinNTUtils.MEM_PHYSICAL;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    /* renamed from: a */
    public synchronized <T> T mo32795a(int i, Class<T> cls) {
        Key key;
        Integer ceilingKey = m32786b((Class<?>) cls).ceilingKey(Integer.valueOf(i));
        if (m32794a(i, ceilingKey)) {
            key = this.f11697b.m32782a(ceilingKey.intValue(), cls);
        } else {
            key = this.f11697b.m32782a(i, cls);
        }
        return (T) m32792a(key, cls);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    /* renamed from: b */
    public synchronized <T> T mo32787b(int i, Class<T> cls) {
        return (T) m32792a(this.f11697b.m32782a(i, cls), cls);
    }

    /* renamed from: c */
    public final boolean m32785c() {
        int i = this.f11701f;
        return i == 0 || this.f11700e / i >= 2;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public synchronized <T> void put(T t) {
        Class<?> cls = t.getClass();
        ArrayAdapterInterface<T> a = m32791a((Class) cls);
        int a2 = a.mo32799a(t);
        int a3 = a.mo32800a() * a2;
        if (m32788b(a3)) {
            Key a4 = this.f11697b.m32782a(a2, cls);
            this.f11696a.m32807a(a4, t);
            NavigableMap<Integer, Integer> b = m32786b(cls);
            Integer num = (Integer) b.get(Integer.valueOf(a4.f11703b));
            Integer valueOf = Integer.valueOf(a4.f11703b);
            int i = 1;
            if (num != null) {
                i = 1 + num.intValue();
            }
            b.put(valueOf, Integer.valueOf(i));
            this.f11701f += a3;
            m32789b();
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public synchronized void trimMemory(int i) {
        try {
            if (i >= 40) {
                mo32797a();
            } else if (i >= 20 || i == 15) {
                m32796a(this.f11700e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class Key implements Poolable {

        /* renamed from: a */
        public final KeyPool f11702a;

        /* renamed from: b */
        public int f11703b;

        /* renamed from: c */
        public Class<?> f11704c;

        public Key(KeyPool keyPool) {
            this.f11702a = keyPool;
        }

        /* renamed from: a */
        public void m32783a(int i, Class<?> cls) {
            this.f11703b = i;
            this.f11704c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Key)) {
                return false;
            }
            Key key = (Key) obj;
            return this.f11703b == key.f11703b && this.f11704c == key.f11704c;
        }

        public int hashCode() {
            int i = this.f11703b * 31;
            Class<?> cls = this.f11704c;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f11703b + "array=" + this.f11704c + '}';
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.Poolable
        /* renamed from: a */
        public void mo32749a() {
            this.f11702a.m32813a(this);
        }
    }

    /* renamed from: c */
    public final void m32784c(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> b = m32786b(cls);
        Integer num = (Integer) b.get(Integer.valueOf(i));
        if (num == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
        } else if (num.intValue() == 1) {
            b.remove(Integer.valueOf(i));
        } else {
            b.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
        }
    }

    /* renamed from: b */
    public final boolean m32788b(int i) {
        return i <= this.f11700e / 2;
    }

    /* renamed from: b */
    public final void m32789b() {
        m32796a(this.f11700e);
    }

    /* renamed from: b */
    public final NavigableMap<Integer, Integer> m32786b(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.f11698c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f11698c.put(cls, treeMap);
        return treeMap;
    }

    /* renamed from: a */
    public final <T> T m32792a(Key key, Class<T> cls) {
        ArrayAdapterInterface<T> a = m32791a((Class) cls);
        T t = (T) m32793a(key);
        if (t != null) {
            this.f11701f -= a.mo32799a(t) * a.mo32800a();
            m32784c(a.mo32799a(t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(a.getTag(), 2)) {
            Log.v(a.getTag(), "Allocated " + key.f11703b + " bytes");
        }
        return a.newArray(key.f11703b);
    }

    public LruArrayPool(int i) {
        this.f11696a = new GroupedLinkedMap<>();
        this.f11697b = new KeyPool();
        this.f11698c = new HashMap();
        this.f11699d = new HashMap();
        this.f11700e = i;
    }

    @Nullable
    /* renamed from: a */
    public final <T> T m32793a(Key key) {
        return (T) this.f11696a.m32808a((GroupedLinkedMap<Key, Object>) key);
    }

    /* renamed from: a */
    public final boolean m32794a(int i, Integer num) {
        return num != null && (m32785c() || num.intValue() <= i * 8);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    /* renamed from: a */
    public synchronized void mo32797a() {
        m32796a(0);
    }

    /* renamed from: a */
    public final void m32796a(int i) {
        while (this.f11701f > i) {
            Object a = this.f11696a.m32810a();
            Preconditions.m32081a(a);
            ArrayAdapterInterface a2 = m32790a((LruArrayPool) a);
            this.f11701f -= a2.mo32799a(a) * a2.mo32800a();
            m32784c(a2.mo32799a(a), a.getClass());
            if (Log.isLoggable(a2.getTag(), 2)) {
                Log.v(a2.getTag(), "evicted: " + a2.mo32799a(a));
            }
        }
    }

    /* renamed from: a */
    public final <T> ArrayAdapterInterface<T> m32790a(T t) {
        return m32791a((Class) t.getClass());
    }

    /* renamed from: a */
    public final <T> ArrayAdapterInterface<T> m32791a(Class<T> cls) {
        ByteArrayAdapter byteArrayAdapter = (ArrayAdapterInterface<T>) this.f11699d.get(cls);
        if (byteArrayAdapter == null) {
            if (cls.equals(int[].class)) {
                byteArrayAdapter = new IntegerArrayAdapter();
            } else if (cls.equals(byte[].class)) {
                byteArrayAdapter = new ByteArrayAdapter();
            } else {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            this.f11699d.put(cls, byteArrayAdapter);
        }
        return byteArrayAdapter;
    }
}
