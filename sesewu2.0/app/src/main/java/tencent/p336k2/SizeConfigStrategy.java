package tencent.p336k2;

import android.graphics.Bitmap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import tencent.p118d3.C1479j;
import tencent.p583s1.outline;

/* renamed from: tencent.k2.m */
/* loaded from: classes.dex */
public class SizeConfigStrategy implements LruPoolStrategy {

    /* renamed from: d */
    public static final Bitmap.Config[] f12364d;

    /* renamed from: e */
    public static final Bitmap.Config[] f12365e;

    /* renamed from: f */
    public static final Bitmap.Config[] f12366f = {Bitmap.Config.RGB_565};

    /* renamed from: g */
    public static final Bitmap.Config[] f12367g = {Bitmap.Config.ARGB_4444};

    /* renamed from: h */
    public static final Bitmap.Config[] f12368h = {Bitmap.Config.ALPHA_8};

    /* renamed from: a */
    public final C2822c f12369a = new C2822c();

    /* renamed from: b */
    public final GroupedLinkedMap<C2821b, Bitmap> f12370b = new GroupedLinkedMap<>();

    /* renamed from: c */
    public final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f12371c = new HashMap();

    /* compiled from: SizeConfigStrategy.java */
    /* renamed from: tencent.k2.m$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C2820a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f12372a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f12372a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12372a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12372a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12372a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: SizeConfigStrategy.java */
    /* renamed from: tencent.k2.m$b */
    /* loaded from: classes.dex */
    public static final class C2821b implements Poolable {

        /* renamed from: a */
        public final C2822c f12373a;

        /* renamed from: b */
        public int f12374b;

        /* renamed from: c */
        public Bitmap.Config f12375c;

        public C2821b(C2822c cVar) {
            this.f12373a = cVar;
        }

        @Override // tencent.p336k2.Poolable
        /* renamed from: a */
        public void mo7516a() {
            this.f12373a.m7549c(this);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C2821b)) {
                return false;
            }
            C2821b bVar = (C2821b) obj;
            return this.f12374b == bVar.f12374b && C1479j.m9255b(this.f12375c, bVar.f12375c);
        }

        public int hashCode() {
            int i = this.f12374b * 31;
            Bitmap.Config config = this.f12375c;
            return i + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return SizeConfigStrategy.m7520c(this.f12374b, this.f12375c);
        }
    }

    /* compiled from: SizeConfigStrategy.java */
    /* renamed from: tencent.k2.m$c */
    /* loaded from: classes.dex */
    public static class C2822c extends BaseKeyPool<C2821b> {
        @Override // tencent.p336k2.BaseKeyPool
        /* renamed from: a */
        public C2821b mo7515a() {
            return new C2821b(this);
        }

        /* renamed from: d */
        public C2821b m7514d(int i, Bitmap.Config config) {
            C2821b b = m7550b();
            b.f12374b = i;
            b.f12375c = config;
            return b;
        }
    }

    static {
        Bitmap.Config[] configArr = (Bitmap.Config[]) Arrays.copyOf(new Bitmap.Config[]{Bitmap.Config.ARGB_8888, null}, 3);
        configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        f12364d = configArr;
        f12365e = configArr;
    }

    /* renamed from: c */
    public static String m7520c(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    /* renamed from: a */
    public final void m7522a(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> d = m7519d(bitmap.getConfig());
        Integer num2 = (Integer) d.get(num);
        if (num2 == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + m7518e(bitmap) + ", this: " + this);
        } else if (num2.intValue() == 1) {
            d.remove(num);
        } else {
            d.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    /* renamed from: b */
    public Bitmap m7521b(int i, int i2, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int c = C1479j.m9254c(i, i2, config);
        C2821b b = this.f12369a.m7550b();
        b.f12374b = c;
        b.f12375c = config;
        int i3 = 0;
        if (Bitmap.Config.RGBA_F16.equals(config)) {
            configArr = f12365e;
        } else {
            int i4 = C2820a.f12372a[config.ordinal()];
            if (i4 == 1) {
                configArr = f12364d;
            } else if (i4 == 2) {
                configArr = f12366f;
            } else if (i4 != 3) {
                configArr = i4 != 4 ? new Bitmap.Config[]{config} : f12368h;
            } else {
                configArr = f12367g;
            }
        }
        int length = configArr.length;
        while (true) {
            if (i3 >= length) {
                break;
            }
            Bitmap.Config config2 = configArr[i3];
            Integer ceilingKey = m7519d(config2).ceilingKey(Integer.valueOf(c));
            if (ceilingKey == null || ceilingKey.intValue() > c * 8) {
                i3++;
            } else if (ceilingKey.intValue() != c || (config2 != null ? !config2.equals(config) : config != null)) {
                this.f12369a.m7549c(b);
                b = this.f12369a.m7514d(ceilingKey.intValue(), config2);
            }
        }
        Bitmap a = this.f12370b.m7548a(b);
        if (a != null) {
            m7522a(Integer.valueOf(b.f12374b), a);
            a.reconfigure(i, i2, config);
        }
        return a;
    }

    /* renamed from: d */
    public final NavigableMap<Integer, Integer> m7519d(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f12371c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f12371c.put(config, treeMap);
        return treeMap;
    }

    /* renamed from: e */
    public String m7518e(Bitmap bitmap) {
        return m7520c(C1479j.m9253d(bitmap), bitmap.getConfig());
    }

    /* renamed from: f */
    public void m7517f(Bitmap bitmap) {
        C2821b d = this.f12369a.m7514d(C1479j.m9253d(bitmap), bitmap.getConfig());
        this.f12370b.m7547b(d, bitmap);
        NavigableMap<Integer, Integer> d2 = m7519d(bitmap.getConfig());
        Integer num = (Integer) d2.get(Integer.valueOf(d.f12374b));
        Integer valueOf = Integer.valueOf(d.f12374b);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        d2.put(valueOf, Integer.valueOf(i));
    }

    public String toString() {
        StringBuilder T = outline.m3646T("SizeConfigStrategy{groupedMap=");
        T.append(this.f12370b);
        T.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f12371c.entrySet()) {
            T.append(entry.getKey());
            T.append('[');
            T.append(entry.getValue());
            T.append("], ");
        }
        if (!this.f12371c.isEmpty()) {
            T.replace(T.length() - 2, T.length(), "");
        }
        T.append(")}");
        return T.toString();
    }
}
