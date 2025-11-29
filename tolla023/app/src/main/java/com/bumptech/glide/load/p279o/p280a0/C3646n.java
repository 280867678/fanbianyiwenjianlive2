package com.bumptech.glide.load.p279o.p280a0;

import android.graphics.Bitmap;
import android.os.Build;
import com.bumptech.glide.p300t.C4030k;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* renamed from: com.bumptech.glide.load.o.a0.n */
/* loaded from: classes.dex */
public class C3646n implements AbstractC3644l {

    /* renamed from: a */
    private static final Bitmap.Config[] f14314a;

    /* renamed from: b */
    private static final Bitmap.Config[] f14315b;

    /* renamed from: c */
    private static final Bitmap.Config[] f14316c;

    /* renamed from: d */
    private static final Bitmap.Config[] f14317d;

    /* renamed from: e */
    private static final Bitmap.Config[] f14318e;

    /* renamed from: f */
    private final C3649c f14319f = new C3649c();

    /* renamed from: g */
    private final C3635h<C3648b, Bitmap> f14320g = new C3635h<>();

    /* renamed from: h */
    private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f14321h = new HashMap();

    /* renamed from: com.bumptech.glide.load.o.a0.n$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C3647a {

        /* renamed from: a */
        static final /* synthetic */ int[] f14322a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f14322a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14322a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14322a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14322a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.o.a0.n$b */
    /* loaded from: classes.dex */
    public static final class C3648b implements AbstractC3645m {

        /* renamed from: a */
        private final C3649c f14323a;

        /* renamed from: b */
        int f14324b;

        /* renamed from: c */
        private Bitmap.Config f14325c;

        public C3648b(C3649c c3649c) {
            this.f14323a = c3649c;
        }

        /* renamed from: a */
        public void m14753a(int i, Bitmap.Config config) {
            this.f14324b = i;
            this.f14325c = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C3648b) {
                C3648b c3648b = (C3648b) obj;
                return this.f14324b == c3648b.f14324b && C4030k.m13867d(this.f14325c, c3648b.f14325c);
            }
            return false;
        }

        public int hashCode() {
            int i = this.f14324b * 31;
            Bitmap.Config config = this.f14325c;
            return i + (config != null ? config.hashCode() : 0);
        }

        @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3645m
        public void offer() {
            this.f14323a.m14819c(this);
        }

        public String toString() {
            return C3646n.m14756i(this.f14324b, this.f14325c);
        }
    }

    /* renamed from: com.bumptech.glide.load.o.a0.n$c */
    /* loaded from: classes.dex */
    public static class C3649c extends AbstractC3631d<C3648b> {
        C3649c() {
        }

        @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3631d
        /* renamed from: d */
        public C3648b mo14752a() {
            return new C3648b(this);
        }

        /* renamed from: e */
        public C3648b m14750e(int i, Bitmap.Config config) {
            C3648b m14820b = m14820b();
            m14820b.m14753a(i, config);
            return m14820b;
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f14314a = configArr;
        f14315b = configArr;
        f14316c = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f14317d = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f14318e = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    /* renamed from: g */
    private void m14758g(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> m14754k = m14754k(bitmap.getConfig());
        Integer num2 = (Integer) m14754k.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                m14754k.remove(num);
                return;
            } else {
                m14754k.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + mo14759f(bitmap) + ", this: " + this);
    }

    /* renamed from: h */
    private C3648b m14757h(int i, Bitmap.Config config) {
        Bitmap.Config[] m14755j;
        C3648b m14750e = this.f14319f.m14750e(i, config);
        for (Bitmap.Config config2 : m14755j(config)) {
            Integer ceilingKey = m14754k(config2).ceilingKey(Integer.valueOf(i));
            if (ceilingKey != null && ceilingKey.intValue() <= i * 8) {
                if (ceilingKey.intValue() == i) {
                    if (config2 == null) {
                        if (config == null) {
                            return m14750e;
                        }
                    } else if (config2.equals(config)) {
                        return m14750e;
                    }
                }
                this.f14319f.m14819c(m14750e);
                return this.f14319f.m14750e(ceilingKey.intValue(), config2);
            }
        }
        return m14750e;
    }

    /* renamed from: i */
    static String m14756i(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    /* renamed from: j */
    private static Bitmap.Config[] m14755j(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(config)) {
            int i = C3647a.f14322a[config.ordinal()];
            return i != 1 ? i != 2 ? i != 3 ? i != 4 ? new Bitmap.Config[]{config} : f14318e : f14317d : f14316c : f14314a;
        }
        return f14315b;
    }

    /* renamed from: k */
    private NavigableMap<Integer, Integer> m14754k(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f14321h.get(config);
        if (navigableMap == null) {
            TreeMap treeMap = new TreeMap();
            this.f14321h.put(config, treeMap);
            return treeMap;
        }
        return navigableMap;
    }

    @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3644l
    /* renamed from: a */
    public Bitmap mo14764a() {
        Bitmap m14811f = this.f14320g.m14811f();
        if (m14811f != null) {
            m14758g(Integer.valueOf(C4030k.m13863h(m14811f)), m14811f);
        }
        return m14811f;
    }

    @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3644l
    /* renamed from: b */
    public String mo14763b(int i, int i2, Bitmap.Config config) {
        return m14756i(C4030k.m13864g(i, i2, config), config);
    }

    @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3644l
    /* renamed from: c */
    public void mo14762c(Bitmap bitmap) {
        C3648b m14750e = this.f14319f.m14750e(C4030k.m13863h(bitmap), bitmap.getConfig());
        this.f14320g.m14813d(m14750e, bitmap);
        NavigableMap<Integer, Integer> m14754k = m14754k(bitmap.getConfig());
        Integer num = (Integer) m14754k.get(Integer.valueOf(m14750e.f14324b));
        Integer valueOf = Integer.valueOf(m14750e.f14324b);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        m14754k.put(valueOf, Integer.valueOf(i));
    }

    @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3644l
    /* renamed from: d */
    public Bitmap mo14761d(int i, int i2, Bitmap.Config config) {
        C3648b m14757h = m14757h(C4030k.m13864g(i, i2, config), config);
        Bitmap m14816a = this.f14320g.m14816a(m14757h);
        if (m14816a != null) {
            m14758g(Integer.valueOf(m14757h.f14324b), m14816a);
            m14816a.reconfigure(i, i2, config);
        }
        return m14816a;
    }

    @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3644l
    /* renamed from: e */
    public int mo14760e(Bitmap bitmap) {
        return C4030k.m13863h(bitmap);
    }

    @Override // com.bumptech.glide.load.p279o.p280a0.AbstractC3644l
    /* renamed from: f */
    public String mo14759f(Bitmap bitmap) {
        return m14756i(C4030k.m13863h(bitmap), bitmap.getConfig());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.f14320g);
        sb.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f14321h.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.f14321h.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }
}
