package com.bumptech.glide.load.engine.p139a;

import android.graphics.Bitmap;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.C1996l;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

@RequiresApi(19)
/* renamed from: com.bumptech.glide.load.engine.a.o */
/* loaded from: classes.dex */
public class SizeConfigStrategy implements LruPoolStrategy {

    /* renamed from: a */
    private static final int f11724a = 8;

    /* renamed from: b */
    private static final Bitmap.Config[] f11725b;

    /* renamed from: c */
    private static final Bitmap.Config[] f11726c;

    /* renamed from: d */
    private static final Bitmap.Config[] f11727d;

    /* renamed from: e */
    private static final Bitmap.Config[] f11728e;

    /* renamed from: f */
    private static final Bitmap.Config[] f11729f;

    /* renamed from: g */
    private final C1853b f11730g = new C1853b();

    /* renamed from: h */
    private final GroupedLinkedMap<C1852a, Bitmap> f11731h = new GroupedLinkedMap<>();

    /* renamed from: i */
    private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f11732i = new HashMap();

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, configArr.length + 1);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f11725b = configArr;
        f11726c = f11725b;
        f11727d = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f11728e = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f11729f = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    @Override // com.bumptech.glide.load.engine.p139a.LruPoolStrategy
    /* renamed from: a */
    public void mo25040a(Bitmap bitmap) {
        C1852a a = this.f11730g.m25044a(C1996l.m24166b(bitmap), bitmap.getConfig());
        this.f11731h.m25108a(a, bitmap);
        NavigableMap<Integer, Integer> a2 = m25050a(bitmap.getConfig());
        Integer num = (Integer) a2.get(Integer.valueOf(a.f11734a));
        Integer valueOf = Integer.valueOf(a.f11734a);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        a2.put(valueOf, Integer.valueOf(i));
    }

    @Override // com.bumptech.glide.load.engine.p139a.LruPoolStrategy
    @Nullable
    /* renamed from: a */
    public Bitmap mo25041a(int i, int i2, Bitmap.Config config) {
        C1852a b = m25048b(C1996l.m24179a(i, i2, config), config);
        Bitmap a = this.f11731h.m25109a((GroupedLinkedMap<C1852a, Bitmap>) b);
        if (a != null) {
            m25049a(Integer.valueOf(b.f11734a), a);
            a.reconfigure(i, i2, config);
        }
        return a;
    }

    /* renamed from: b */
    private C1852a m25048b(int i, Bitmap.Config config) {
        Bitmap.Config[] b;
        C1852a a = this.f11730g.m25044a(i, config);
        for (Bitmap.Config config2 : m25047b(config)) {
            Integer ceilingKey = m25050a(config2).ceilingKey(Integer.valueOf(i));
            if (ceilingKey != null && ceilingKey.intValue() <= i * 8) {
                if (ceilingKey.intValue() == i) {
                    if (config2 == null) {
                        if (config == null) {
                            return a;
                        }
                    } else if (config2.equals(config)) {
                        return a;
                    }
                }
                this.f11730g.m25115a(a);
                return this.f11730g.m25044a(ceilingKey.intValue(), config2);
            }
        }
        return a;
    }

    @Override // com.bumptech.glide.load.engine.p139a.LruPoolStrategy
    @Nullable
    /* renamed from: a */
    public Bitmap mo25043a() {
        Bitmap a = this.f11731h.m25111a();
        if (a != null) {
            m25049a(Integer.valueOf(C1996l.m24166b(a)), a);
        }
        return a;
    }

    /* renamed from: a */
    private void m25049a(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> a = m25050a(bitmap.getConfig());
        Integer num2 = (Integer) a.get(num);
        if (num2 == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + mo25037b(bitmap) + ", this: " + this);
        } else if (num2.intValue() == 1) {
            a.remove(num);
        } else {
            a.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    /* renamed from: a */
    private NavigableMap<Integer, Integer> m25050a(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f11732i.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f11732i.put(config, treeMap);
        return treeMap;
    }

    @Override // com.bumptech.glide.load.engine.p139a.LruPoolStrategy
    /* renamed from: b */
    public String mo25037b(Bitmap bitmap) {
        return m25051a(C1996l.m24166b(bitmap), bitmap.getConfig());
    }

    @Override // com.bumptech.glide.load.engine.p139a.LruPoolStrategy
    /* renamed from: b */
    public String mo25038b(int i, int i2, Bitmap.Config config) {
        return m25051a(C1996l.m24179a(i, i2, config), config);
    }

    @Override // com.bumptech.glide.load.engine.p139a.LruPoolStrategy
    /* renamed from: c */
    public int mo25036c(Bitmap bitmap) {
        return C1996l.m24166b(bitmap);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.f11731h);
        sb.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f11732i.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.f11732i.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SizeConfigStrategy.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.a.o$b */
    /* loaded from: classes.dex */
    public static class C1853b extends BaseKeyPool<C1852a> {
        C1853b() {
        }

        /* renamed from: a */
        public C1852a m25044a(int i, Bitmap.Config config) {
            C1852a c = m25114c();
            c.m25046a(i, config);
            return c;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public C1852a mo25030b() {
            return new C1852a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SizeConfigStrategy.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.a.o$a */
    /* loaded from: classes.dex */
    public static final class C1852a implements Poolable {

        /* renamed from: a */
        int f11734a;

        /* renamed from: b */
        private final C1853b f11735b;

        /* renamed from: c */
        private Bitmap.Config f11736c;

        public C1852a(C1853b bVar) {
            this.f11735b = bVar;
        }

        @VisibleForTesting
        C1852a(C1853b bVar, int i, Bitmap.Config config) {
            this(bVar);
            m25046a(i, config);
        }

        /* renamed from: a */
        public void m25046a(int i, Bitmap.Config config) {
            this.f11734a = i;
            this.f11736c = config;
        }

        @Override // com.bumptech.glide.load.engine.p139a.Poolable
        /* renamed from: a */
        public void mo25034a() {
            this.f11735b.m25115a(this);
        }

        public String toString() {
            return SizeConfigStrategy.m25051a(this.f11734a, this.f11736c);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C1852a)) {
                return false;
            }
            C1852a aVar = (C1852a) obj;
            return this.f11734a == aVar.f11734a && C1996l.m24175a(this.f11736c, aVar.f11736c);
        }

        public int hashCode() {
            int i = this.f11734a * 31;
            Bitmap.Config config = this.f11736c;
            return i + (config != null ? config.hashCode() : 0);
        }
    }

    /* renamed from: a */
    static String m25051a(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    /* renamed from: b */
    private static Bitmap.Config[] m25047b(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && Bitmap.Config.RGBA_F16.equals(config)) {
            return f11726c;
        }
        switch (C18511.f11733a[config.ordinal()]) {
            case 1:
                return f11725b;
            case 2:
                return f11727d;
            case 3:
                return f11728e;
            case 4:
                return f11729f;
            default:
                return new Bitmap.Config[]{config};
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SizeConfigStrategy.java */
    /* renamed from: com.bumptech.glide.load.engine.a.o$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C18511 {

        /* renamed from: a */
        static final /* synthetic */ int[] f11733a = new int[Bitmap.Config.values().length];

        static {
            try {
                f11733a[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11733a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11733a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11733a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }
}
