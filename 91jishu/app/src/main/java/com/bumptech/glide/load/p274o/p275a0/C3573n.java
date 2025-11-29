package com.bumptech.glide.load.p274o.p275a0;

import android.graphics.Bitmap;
import android.os.Build;
import com.bumptech.glide.p295t.C3957k;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* renamed from: com.bumptech.glide.load.o.a0.n */
/* loaded from: classes.dex */
public class C3573n implements AbstractC3571l {

    /* renamed from: a */
    private static final Bitmap.Config[] f14141a;

    /* renamed from: b */
    private static final Bitmap.Config[] f14142b;

    /* renamed from: c */
    private static final Bitmap.Config[] f14143c;

    /* renamed from: d */
    private static final Bitmap.Config[] f14144d;

    /* renamed from: e */
    private static final Bitmap.Config[] f14145e;

    /* renamed from: f */
    private final C3576c f14146f = new C3576c();

    /* renamed from: g */
    private final C3562h<C3575b, Bitmap> f14147g = new C3562h<>();

    /* renamed from: h */
    private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f14148h = new HashMap();

    /* renamed from: com.bumptech.glide.load.o.a0.n$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C3574a {

        /* renamed from: a */
        static final /* synthetic */ int[] f14149a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f14149a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14149a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14149a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14149a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.o.a0.n$b */
    /* loaded from: classes.dex */
    public static final class C3575b implements AbstractC3572m {

        /* renamed from: a */
        private final C3576c f14150a;

        /* renamed from: b */
        int f14151b;

        /* renamed from: c */
        private Bitmap.Config f14152c;

        public C3575b(C3576c c3576c) {
            this.f14150a = c3576c;
        }

        /* renamed from: a */
        public void m13842a(int i, Bitmap.Config config) {
            this.f14151b = i;
            this.f14152c = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C3575b) {
                C3575b c3575b = (C3575b) obj;
                return this.f14151b == c3575b.f14151b && C3957k.m12956d(this.f14152c, c3575b.f14152c);
            }
            return false;
        }

        public int hashCode() {
            int i = this.f14151b * 31;
            Bitmap.Config config = this.f14152c;
            return i + (config != null ? config.hashCode() : 0);
        }

        @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3572m
        public void offer() {
            this.f14150a.m13908c(this);
        }

        public String toString() {
            return C3573n.m13845i(this.f14151b, this.f14152c);
        }
    }

    /* renamed from: com.bumptech.glide.load.o.a0.n$c */
    /* loaded from: classes.dex */
    public static class C3576c extends AbstractC3558d<C3575b> {
        C3576c() {
        }

        @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3558d
        /* renamed from: d */
        public C3575b mo13841a() {
            return new C3575b(this);
        }

        /* renamed from: e */
        public C3575b m13839e(int i, Bitmap.Config config) {
            C3575b m13909b = m13909b();
            m13909b.m13842a(i, config);
            return m13909b;
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f14141a = configArr;
        f14142b = configArr;
        f14143c = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f14144d = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f14145e = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    /* renamed from: g */
    private void m13847g(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> m13843k = m13843k(bitmap.getConfig());
        Integer num2 = (Integer) m13843k.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                m13843k.remove(num);
                return;
            } else {
                m13843k.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + mo13848f(bitmap) + ", this: " + this);
    }

    /* renamed from: h */
    private C3575b m13846h(int i, Bitmap.Config config) {
        Bitmap.Config[] m13844j;
        C3575b m13839e = this.f14146f.m13839e(i, config);
        for (Bitmap.Config config2 : m13844j(config)) {
            Integer ceilingKey = m13843k(config2).ceilingKey(Integer.valueOf(i));
            if (ceilingKey != null && ceilingKey.intValue() <= i * 8) {
                if (ceilingKey.intValue() == i) {
                    if (config2 == null) {
                        if (config == null) {
                            return m13839e;
                        }
                    } else if (config2.equals(config)) {
                        return m13839e;
                    }
                }
                this.f14146f.m13908c(m13839e);
                return this.f14146f.m13839e(ceilingKey.intValue(), config2);
            }
        }
        return m13839e;
    }

    /* renamed from: i */
    static String m13845i(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    /* renamed from: j */
    private static Bitmap.Config[] m13844j(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(config)) {
            int i = C3574a.f14149a[config.ordinal()];
            return i != 1 ? i != 2 ? i != 3 ? i != 4 ? new Bitmap.Config[]{config} : f14145e : f14144d : f14143c : f14141a;
        }
        return f14142b;
    }

    /* renamed from: k */
    private NavigableMap<Integer, Integer> m13843k(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f14148h.get(config);
        if (navigableMap == null) {
            TreeMap treeMap = new TreeMap();
            this.f14148h.put(config, treeMap);
            return treeMap;
        }
        return navigableMap;
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3571l
    /* renamed from: a */
    public Bitmap mo13853a() {
        Bitmap m13900f = this.f14147g.m13900f();
        if (m13900f != null) {
            m13847g(Integer.valueOf(C3957k.m12952h(m13900f)), m13900f);
        }
        return m13900f;
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3571l
    /* renamed from: b */
    public String mo13852b(int i, int i2, Bitmap.Config config) {
        return m13845i(C3957k.m12953g(i, i2, config), config);
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3571l
    /* renamed from: c */
    public void mo13851c(Bitmap bitmap) {
        C3575b m13839e = this.f14146f.m13839e(C3957k.m12952h(bitmap), bitmap.getConfig());
        this.f14147g.m13902d(m13839e, bitmap);
        NavigableMap<Integer, Integer> m13843k = m13843k(bitmap.getConfig());
        Integer num = (Integer) m13843k.get(Integer.valueOf(m13839e.f14151b));
        Integer valueOf = Integer.valueOf(m13839e.f14151b);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        m13843k.put(valueOf, Integer.valueOf(i));
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3571l
    /* renamed from: d */
    public Bitmap mo13850d(int i, int i2, Bitmap.Config config) {
        C3575b m13846h = m13846h(C3957k.m12953g(i, i2, config), config);
        Bitmap m13905a = this.f14147g.m13905a(m13846h);
        if (m13905a != null) {
            m13847g(Integer.valueOf(m13846h.f14151b), m13905a);
            m13905a.reconfigure(i, i2, config);
        }
        return m13905a;
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3571l
    /* renamed from: e */
    public int mo13849e(Bitmap bitmap) {
        return C3957k.m12952h(bitmap);
    }

    @Override // com.bumptech.glide.load.p274o.p275a0.AbstractC3571l
    /* renamed from: f */
    public String mo13848f(Bitmap bitmap) {
        return m13845i(C3957k.m12952h(bitmap), bitmap.getConfig());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.f14147g);
        sb.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f14148h.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.f14148h.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }
}
