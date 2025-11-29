package com.bumptech.glide.load.p275o.p276a0;

import android.graphics.Bitmap;
import android.os.Build;
import com.bumptech.glide.p296t.C3939k;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* renamed from: com.bumptech.glide.load.o.a0.n */
/* loaded from: classes.dex */
public class C3555n implements AbstractC3553l {

    /* renamed from: a */
    private static final Bitmap.Config[] f14135a;

    /* renamed from: b */
    private static final Bitmap.Config[] f14136b;

    /* renamed from: c */
    private static final Bitmap.Config[] f14137c;

    /* renamed from: d */
    private static final Bitmap.Config[] f14138d;

    /* renamed from: e */
    private static final Bitmap.Config[] f14139e;

    /* renamed from: f */
    private final C3558c f14140f = new C3558c();

    /* renamed from: g */
    private final C3544h<C3557b, Bitmap> f14141g = new C3544h<>();

    /* renamed from: h */
    private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f14142h = new HashMap();

    /* renamed from: com.bumptech.glide.load.o.a0.n$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C3556a {

        /* renamed from: a */
        static final /* synthetic */ int[] f14143a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f14143a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14143a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14143a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14143a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.o.a0.n$b */
    /* loaded from: classes.dex */
    public static final class C3557b implements AbstractC3554m {

        /* renamed from: a */
        private final C3558c f14144a;

        /* renamed from: b */
        int f14145b;

        /* renamed from: c */
        private Bitmap.Config f14146c;

        public C3557b(C3558c c3558c) {
            this.f14144a = c3558c;
        }

        /* renamed from: a */
        public void mo13070a(int i, Bitmap.Config config) {
            this.f14145b = i;
            this.f14146c = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C3557b) {
                C3557b c3557b = (C3557b) obj;
                return this.f14145b == c3557b.f14145b && C3939k.m17444d(this.f14146c, c3557b.f14146c);
            }
            return false;
        }

        public int hashCode() {
            int i = this.f14145b * 31;
            Bitmap.Config config = this.f14146c;
            return i + (config != null ? config.hashCode() : 0);
        }

        @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3554m
        public void offer() {
            this.f14144a.mo13043c(this);
        }

        public String toString() {
            return C3555n.m16149i(this.f14145b, this.f14146c);
        }
    }

    /* renamed from: com.bumptech.glide.load.o.a0.n$c */
    /* loaded from: classes.dex */
    public static class C3558c extends AbstractC3540d<C3557b> {
        C3558c() {
        }

        @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3540d
        /* renamed from: d */
        public C3557b mo13039a() {
            return new C3557b(this);
        }

        /* renamed from: e */
        public C3557b mo13075e(int i, Bitmap.Config config) {
            C3557b mo13042b = mo13042b();
            mo13042b.mo13070a(i, config);
            return mo13042b;
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f14135a = configArr;
        f14136b = configArr;
        f14137c = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f14138d = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f14139e = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    /* renamed from: g */
    private void m16147g(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> m16151k = m16151k(bitmap.getConfig());
        Integer num2 = (Integer) m16151k.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                m16151k.remove(num);
                return;
            } else {
                m16151k.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + mo13032f(bitmap) + ", this: " + this);
    }

    /* renamed from: h */
    private C3557b m16148h(int i, Bitmap.Config config) {
        Bitmap.Config[] m16150j;
        C3557b mo13075e = this.f14140f.mo13075e(i, config);
        for (Bitmap.Config config2 : m16150j(config)) {
            Integer ceilingKey = m16151k(config2).ceilingKey(Integer.valueOf(i));
            if (ceilingKey != null && ceilingKey.intValue() <= i * 8) {
                if (ceilingKey.intValue() == i) {
                    if (config2 == null) {
                        if (config == null) {
                            return mo13075e;
                        }
                    } else if (config2.equals(config)) {
                        return mo13075e;
                    }
                }
                this.f14140f.mo13043c(mo13075e);
                return this.f14140f.mo13075e(ceilingKey.intValue(), config2);
            }
        }
        return mo13075e;
    }

    /* renamed from: i */
    static String m16149i(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    /* renamed from: j */
    private static Bitmap.Config[] m16150j(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(config)) {
            int i = C3556a.f14143a[config.ordinal()];
            return i != 1 ? i != 2 ? i != 3 ? i != 4 ? new Bitmap.Config[]{config} : f14139e : f14138d : f14137c : f14135a;
        }
        return f14136b;
    }

    /* renamed from: k */
    private NavigableMap<Integer, Integer> m16151k(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f14142h.get(config);
        if (navigableMap == null) {
            TreeMap treeMap = new TreeMap();
            this.f14142h.put(config, treeMap);
            return treeMap;
        }
        return navigableMap;
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3553l
    /* renamed from: a */
    public Bitmap mo13027a() {
        Bitmap mo13053f = this.f14141g.mo13053f();
        if (mo13053f != null) {
            m16147g(Integer.valueOf(C3939k.m17448h(mo13053f)), mo13053f);
        }
        return mo13053f;
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3553l
    /* renamed from: b */
    public String mo13028b(int i, int i2, Bitmap.Config config) {
        return m16149i(C3939k.m17447g(i, i2, config), config);
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3553l
    /* renamed from: c */
    public void mo13029c(Bitmap bitmap) {
        C3557b mo13075e = this.f14140f.mo13075e(C3939k.m17448h(bitmap), bitmap.getConfig());
        this.f14141g.mo13052d(mo13075e, bitmap);
        NavigableMap<Integer, Integer> m16151k = m16151k(bitmap.getConfig());
        Integer num = (Integer) m16151k.get(Integer.valueOf(mo13075e.f14145b));
        Integer valueOf = Integer.valueOf(mo13075e.f14145b);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        m16151k.put(valueOf, Integer.valueOf(i));
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3553l
    /* renamed from: d */
    public Bitmap mo13030d(int i, int i2, Bitmap.Config config) {
        C3557b m16148h = m16148h(C3939k.m17447g(i, i2, config), config);
        Bitmap mo13051a = this.f14141g.mo13051a(m16148h);
        if (mo13051a != null) {
            m16147g(Integer.valueOf(m16148h.f14145b), mo13051a);
            mo13051a.reconfigure(i, i2, config);
        }
        return mo13051a;
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3553l
    /* renamed from: e */
    public int mo13031e(Bitmap bitmap) {
        return C3939k.m17448h(bitmap);
    }

    @Override // com.bumptech.glide.load.p275o.p276a0.AbstractC3553l
    /* renamed from: f */
    public String mo13032f(Bitmap bitmap) {
        return m16149i(C3939k.m17448h(bitmap), bitmap.getConfig());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.f14141g);
        sb.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f14142h.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.f14142h.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }
}
