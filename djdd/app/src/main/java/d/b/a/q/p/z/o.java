package d.b.a.q.p.z;

import a.b.a.h0;
import a.b.a.l0;
import a.b.a.w0;
import android.graphics.Bitmap;
import android.os.Build;
import d.b.a.w.l;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* compiled from: SizeConfigStrategy.java */
@l0(19)
/* loaded from: classes.dex */
public class o implements l {

    /* renamed from: d  reason: collision with root package name */
    private static final int f6793d = 8;

    /* renamed from: e  reason: collision with root package name */
    private static final Bitmap.Config[] f6794e;

    /* renamed from: f  reason: collision with root package name */
    private static final Bitmap.Config[] f6795f;

    /* renamed from: g  reason: collision with root package name */
    private static final Bitmap.Config[] f6796g;

    /* renamed from: h  reason: collision with root package name */
    private static final Bitmap.Config[] f6797h;

    /* renamed from: i  reason: collision with root package name */
    private static final Bitmap.Config[] f6798i;

    /* renamed from: a  reason: collision with root package name */
    private final c f6799a = new c();

    /* renamed from: b  reason: collision with root package name */
    private final h<b, Bitmap> f6800b = new h<>();

    /* renamed from: c  reason: collision with root package name */
    private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f6801c = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SizeConfigStrategy.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6802a = new int[Bitmap.Config.values().length];

        static {
            try {
                f6802a[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6802a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6802a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6802a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SizeConfigStrategy.java */
    @w0
    /* loaded from: classes.dex */
    public static class c extends d<b> {
        c() {
        }

        public b a(int i2, Bitmap.Config config) {
            b b2 = b();
            b2.a(i2, config);
            return b2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // d.b.a.q.p.z.d
        public b a() {
            return new b(this);
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, configArr.length + 1);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f6794e = configArr;
        f6795f = f6794e;
        f6796g = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f6797h = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f6798i = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    private NavigableMap<Integer, Integer> b(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f6801c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f6801c.put(config, treeMap);
        return treeMap;
    }

    @Override // d.b.a.q.p.z.l
    public void a(Bitmap bitmap) {
        b a2 = this.f6799a.a(l.a(bitmap), bitmap.getConfig());
        this.f6800b.a(a2, bitmap);
        NavigableMap<Integer, Integer> b2 = b(bitmap.getConfig());
        Integer num = (Integer) b2.get(Integer.valueOf(a2.f6804b));
        Integer valueOf = Integer.valueOf(a2.f6804b);
        int i2 = 1;
        if (num != null) {
            i2 = 1 + num.intValue();
        }
        b2.put(valueOf, Integer.valueOf(i2));
    }

    @Override // d.b.a.q.p.z.l
    public String c(Bitmap bitmap) {
        return b(l.a(bitmap), bitmap.getConfig());
    }

    @Override // d.b.a.q.p.z.l
    @h0
    public Bitmap removeLast() {
        Bitmap a2 = this.f6800b.a();
        if (a2 != null) {
            a(Integer.valueOf(l.a(a2)), a2);
        }
        return a2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.f6800b);
        sb.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f6801c.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.f6801c.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SizeConfigStrategy.java */
    @w0
    /* loaded from: classes.dex */
    public static final class b implements m {

        /* renamed from: a  reason: collision with root package name */
        private final c f6803a;

        /* renamed from: b  reason: collision with root package name */
        int f6804b;

        /* renamed from: c  reason: collision with root package name */
        private Bitmap.Config f6805c;

        public b(c cVar) {
            this.f6803a = cVar;
        }

        public void a(int i2, Bitmap.Config config) {
            this.f6804b = i2;
            this.f6805c = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f6804b == bVar.f6804b && l.b(this.f6805c, bVar.f6805c);
        }

        public int hashCode() {
            int i2 = this.f6804b * 31;
            Bitmap.Config config = this.f6805c;
            return i2 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return o.b(this.f6804b, this.f6805c);
        }

        @w0
        b(c cVar, int i2, Bitmap.Config config) {
            this(cVar);
            a(i2, config);
        }

        @Override // d.b.a.q.p.z.m
        public void a() {
            this.f6803a.a(this);
        }
    }

    @Override // d.b.a.q.p.z.l
    public String b(int i2, int i3, Bitmap.Config config) {
        return b(l.a(i2, i3, config), config);
    }

    @Override // d.b.a.q.p.z.l
    public int b(Bitmap bitmap) {
        return l.a(bitmap);
    }

    static String b(int i2, Bitmap.Config config) {
        return "[" + i2 + "](" + config + ")";
    }

    @Override // d.b.a.q.p.z.l
    @h0
    public Bitmap a(int i2, int i3, Bitmap.Config config) {
        b a2 = a(l.a(i2, i3, config), config);
        Bitmap a3 = this.f6800b.a((h<b, Bitmap>) a2);
        if (a3 != null) {
            a(Integer.valueOf(a2.f6804b), a3);
            a3.reconfigure(i2, i3, a3.getConfig() != null ? a3.getConfig() : Bitmap.Config.ARGB_8888);
        }
        return a3;
    }

    private b a(int i2, Bitmap.Config config) {
        Bitmap.Config[] a2;
        b a3 = this.f6799a.a(i2, config);
        for (Bitmap.Config config2 : a(config)) {
            Integer ceilingKey = b(config2).ceilingKey(Integer.valueOf(i2));
            if (ceilingKey != null && ceilingKey.intValue() <= i2 * 8) {
                if (ceilingKey.intValue() == i2) {
                    if (config2 == null) {
                        if (config == null) {
                            return a3;
                        }
                    } else if (config2.equals(config)) {
                        return a3;
                    }
                }
                this.f6799a.a(a3);
                return this.f6799a.a(ceilingKey.intValue(), config2);
            }
        }
        return a3;
    }

    private void a(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> b2 = b(bitmap.getConfig());
        Integer num2 = (Integer) b2.get(num);
        if (num2 == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + c(bitmap) + ", this: " + this);
        } else if (num2.intValue() == 1) {
            b2.remove(num);
        } else {
            b2.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    private static Bitmap.Config[] a(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && Bitmap.Config.RGBA_F16.equals(config)) {
            return f6795f;
        }
        int i2 = a.f6802a[config.ordinal()];
        if (i2 == 1) {
            return f6794e;
        }
        if (i2 == 2) {
            return f6796g;
        }
        if (i2 != 3) {
            return i2 != 4 ? new Bitmap.Config[]{config} : f6798i;
        }
        return f6797h;
    }
}
