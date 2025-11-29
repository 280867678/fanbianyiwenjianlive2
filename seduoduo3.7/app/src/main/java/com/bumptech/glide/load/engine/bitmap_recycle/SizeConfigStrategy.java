package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.Util;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* loaded from: classes.dex */
public class SizeConfigStrategy implements LruPoolStrategy {

    /* renamed from: a */
    public static final Bitmap.Config[] f11717a;

    /* renamed from: b */
    public static final Bitmap.Config[] f11718b;

    /* renamed from: c */
    public static final Bitmap.Config[] f11719c;

    /* renamed from: d */
    public static final Bitmap.Config[] f11720d;

    /* renamed from: e */
    public static final Bitmap.Config[] f11721e;

    /* renamed from: f */
    public final KeyPool f11722f = new KeyPool();

    /* renamed from: g */
    public final GroupedLinkedMap<Key, Bitmap> f11723g = new GroupedLinkedMap<>();

    /* renamed from: h */
    public final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f11724h = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.SizeConfigStrategy$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C28471 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f11725a = new int[Bitmap.Config.values().length];

        static {
            try {
                f11725a[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11725a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11725a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11725a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static class KeyPool extends BaseKeyPool<Key> {
        /* renamed from: a */
        public Key m32758a(int i, Bitmap.Config config) {
            Key b = m32812b();
            b.m32759a(i, config);
            return b;
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.BaseKeyPool
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Key mo32747a() {
            return new Key(this);
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, configArr.length + 1);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f11717a = configArr;
        f11718b = f11717a;
        f11719c = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f11720d = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f11721e = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    /* renamed from: a */
    public void mo32755a(Bitmap bitmap) {
        Key a = this.f11722f.m32758a(Util.m32069a(bitmap), bitmap.getConfig());
        this.f11723g.m32807a(a, bitmap);
        NavigableMap<Integer, Integer> b = m32760b(bitmap.getConfig());
        Integer num = (Integer) b.get(Integer.valueOf(a.f11727b));
        Integer valueOf = Integer.valueOf(a.f11727b);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        b.put(valueOf, Integer.valueOf(i));
    }

    /* renamed from: b */
    public final NavigableMap<Integer, Integer> m32760b(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f11724h.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f11724h.put(config, treeMap);
        return treeMap;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    /* renamed from: c */
    public int mo32751c(Bitmap bitmap) {
        return Util.m32069a(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    @Nullable
    public Bitmap removeLast() {
        Bitmap a = this.f11723g.m32810a();
        if (a != null) {
            m32762a(Integer.valueOf(Util.m32069a(a)), a);
        }
        return a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.f11723g);
        sb.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f11724h.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.f11724h.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static final class Key implements Poolable {

        /* renamed from: a */
        public final KeyPool f11726a;

        /* renamed from: b */
        public int f11727b;

        /* renamed from: c */
        public Bitmap.Config f11728c;

        public Key(KeyPool keyPool) {
            this.f11726a = keyPool;
        }

        /* renamed from: a */
        public void m32759a(int i, Bitmap.Config config) {
            this.f11727b = i;
            this.f11728c = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Key)) {
                return false;
            }
            Key key = (Key) obj;
            return this.f11727b == key.f11727b && Util.m32058b(this.f11728c, key.f11728c);
        }

        public int hashCode() {
            int i = this.f11727b * 31;
            Bitmap.Config config = this.f11728c;
            return i + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return SizeConfigStrategy.m32761b(this.f11727b, this.f11728c);
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.Poolable
        /* renamed from: a */
        public void mo32749a() {
            this.f11726a.m32813a(this);
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    /* renamed from: b */
    public String mo32752b(Bitmap bitmap) {
        return m32761b(Util.m32069a(bitmap), bitmap.getConfig());
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    /* renamed from: b */
    public String mo32753b(int i, int i2, Bitmap.Config config) {
        return m32761b(Util.m32071a(i, i2, config), config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    @Nullable
    /* renamed from: a */
    public Bitmap mo32756a(int i, int i2, Bitmap.Config config) {
        Key a = m32764a(Util.m32071a(i, i2, config), config);
        Bitmap a2 = this.f11723g.m32808a((GroupedLinkedMap<Key, Bitmap>) a);
        if (a2 != null) {
            m32762a(Integer.valueOf(a.f11727b), a2);
            a2.reconfigure(i, i2, config);
        }
        return a2;
    }

    /* renamed from: b */
    public static String m32761b(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    /* renamed from: a */
    public final Key m32764a(int i, Bitmap.Config config) {
        Bitmap.Config[] a;
        Key a2 = this.f11722f.m32758a(i, config);
        for (Bitmap.Config config2 : m32763a(config)) {
            Integer ceilingKey = m32760b(config2).ceilingKey(Integer.valueOf(i));
            if (ceilingKey != null && ceilingKey.intValue() <= i * 8) {
                if (ceilingKey.intValue() == i) {
                    if (config2 == null) {
                        if (config == null) {
                            return a2;
                        }
                    } else if (config2.equals(config)) {
                        return a2;
                    }
                }
                this.f11722f.m32813a(a2);
                return this.f11722f.m32758a(ceilingKey.intValue(), config2);
            }
        }
        return a2;
    }

    /* renamed from: a */
    public final void m32762a(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> b = m32760b(bitmap.getConfig());
        Integer num2 = (Integer) b.get(num);
        if (num2 == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + mo32752b(bitmap) + ", this: " + this);
        } else if (num2.intValue() == 1) {
            b.remove(num);
        } else {
            b.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    /* renamed from: a */
    public static Bitmap.Config[] m32763a(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && Bitmap.Config.RGBA_F16.equals(config)) {
            return f11718b;
        }
        int i = C28471.f11725a[config.ordinal()];
        if (i == 1) {
            return f11717a;
        }
        if (i == 2) {
            return f11719c;
        }
        if (i != 3) {
            return i != 4 ? new Bitmap.Config[]{config} : f11721e;
        }
        return f11720d;
    }
}
