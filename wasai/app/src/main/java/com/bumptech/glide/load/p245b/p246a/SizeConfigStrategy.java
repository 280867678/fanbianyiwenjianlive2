package com.bumptech.glide.load.p245b.p246a;

import android.graphics.Bitmap;
import android.os.Build;
import com.bumptech.glide.p241g.C2726k;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* renamed from: com.bumptech.glide.load.b.a.n */
/* loaded from: classes.dex */
public class SizeConfigStrategy implements LruPoolStrategy {

    /* renamed from: a */
    private static final Bitmap.Config[] f13807a;

    /* renamed from: b */
    private static final Bitmap.Config[] f13808b;

    /* renamed from: c */
    private static final Bitmap.Config[] f13809c;

    /* renamed from: d */
    private static final Bitmap.Config[] f13810d;

    /* renamed from: e */
    private static final Bitmap.Config[] f13811e;

    /* renamed from: f */
    private final C2760b f13812f = new C2760b();

    /* renamed from: g */
    private final GroupedLinkedMap<C2759a, Bitmap> f13813g = new GroupedLinkedMap<>();

    /* renamed from: h */
    private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f13814h = new HashMap();

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, configArr.length + 1);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f13807a = configArr;
        f13808b = f13807a;
        f13809c = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f13810d = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f13811e = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    @Override // com.bumptech.glide.load.p245b.p246a.LruPoolStrategy
    /* renamed from: a */
    public void mo10999a(Bitmap bitmap) {
        C2759a a = this.f13812f.m10989a(C2726k.m11202a(bitmap), bitmap.getConfig());
        this.f13813g.m11053a(a, bitmap);
        NavigableMap<Integer, Integer> a2 = m11000a(bitmap.getConfig());
        Integer num = (Integer) a2.get(Integer.valueOf(a.f13816a));
        Integer valueOf = Integer.valueOf(a.f13816a);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        a2.put(valueOf, Integer.valueOf(i));
    }

    @Override // com.bumptech.glide.load.p245b.p246a.LruPoolStrategy
    /* renamed from: a */
    public Bitmap mo11002a(int i, int i2, Bitmap.Config config) {
        C2759a b = m10996b(C2726k.m11204a(i, i2, config), config);
        Bitmap a = this.f13813g.m11054a((GroupedLinkedMap<C2759a, Bitmap>) b);
        if (a != null) {
            m10998a(Integer.valueOf(b.f13816a), a);
            a.reconfigure(i, i2, config);
        }
        return a;
    }

    /* renamed from: b */
    private C2759a m10996b(int i, Bitmap.Config config) {
        Bitmap.Config[] b;
        C2759a a = this.f13812f.m10989a(i, config);
        for (Bitmap.Config config2 : m10995b(config)) {
            Integer ceilingKey = m11000a(config2).ceilingKey(Integer.valueOf(i));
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
                this.f13812f.m11060a(a);
                return this.f13812f.m10989a(ceilingKey.intValue(), config2);
            }
        }
        return a;
    }

    @Override // com.bumptech.glide.load.p245b.p246a.LruPoolStrategy
    /* renamed from: a */
    public Bitmap mo11003a() {
        Bitmap a = this.f13813g.m11056a();
        if (a != null) {
            m10998a(Integer.valueOf(C2726k.m11202a(a)), a);
        }
        return a;
    }

    /* renamed from: a */
    private void m10998a(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> a = m11000a(bitmap.getConfig());
        Integer num2 = (Integer) a.get(num);
        if (num2 == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + mo10994b(bitmap) + ", this: " + this);
        } else if (num2.intValue() == 1) {
            a.remove(num);
        } else {
            a.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    /* renamed from: a */
    private NavigableMap<Integer, Integer> m11000a(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f13814h.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f13814h.put(config, treeMap);
        return treeMap;
    }

    @Override // com.bumptech.glide.load.p245b.p246a.LruPoolStrategy
    /* renamed from: b */
    public String mo10994b(Bitmap bitmap) {
        return m11001a(C2726k.m11202a(bitmap), bitmap.getConfig());
    }

    @Override // com.bumptech.glide.load.p245b.p246a.LruPoolStrategy
    /* renamed from: b */
    public String mo10997b(int i, int i2, Bitmap.Config config) {
        return m11001a(C2726k.m11204a(i, i2, config), config);
    }

    @Override // com.bumptech.glide.load.p245b.p246a.LruPoolStrategy
    /* renamed from: c */
    public int mo10993c(Bitmap bitmap) {
        return C2726k.m11202a(bitmap);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.f13813g);
        sb.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f13814h.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.f13814h.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SizeConfigStrategy.java */
    /* renamed from: com.bumptech.glide.load.b.a.n$b */
    /* loaded from: classes.dex */
    public static class C2760b extends BaseKeyPool<C2759a> {
        C2760b() {
        }

        /* renamed from: a */
        public C2759a m10989a(int i, Bitmap.Config config) {
            C2759a c = m11059c();
            c.m10991a(i, config);
            return c;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public C2759a mo10988b() {
            return new C2759a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SizeConfigStrategy.java */
    /* renamed from: com.bumptech.glide.load.b.a.n$a */
    /* loaded from: classes.dex */
    public static final class C2759a implements Poolable {

        /* renamed from: a */
        int f13816a;

        /* renamed from: b */
        private final C2760b f13817b;

        /* renamed from: c */
        private Bitmap.Config f13818c;

        public C2759a(C2760b bVar) {
            this.f13817b = bVar;
        }

        /* renamed from: a */
        public void m10991a(int i, Bitmap.Config config) {
            this.f13816a = i;
            this.f13818c = config;
        }

        @Override // com.bumptech.glide.load.p245b.p246a.Poolable
        /* renamed from: a */
        public void mo10992a() {
            this.f13817b.m11060a(this);
        }

        public String toString() {
            return SizeConfigStrategy.m11001a(this.f13816a, this.f13818c);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C2759a)) {
                return false;
            }
            C2759a aVar = (C2759a) obj;
            return this.f13816a == aVar.f13816a && C2726k.m11200a(this.f13818c, aVar.f13818c);
        }

        public int hashCode() {
            int i = this.f13816a * 31;
            Bitmap.Config config = this.f13818c;
            return i + (config != null ? config.hashCode() : 0);
        }
    }

    /* renamed from: a */
    static String m11001a(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    /* renamed from: b */
    private static Bitmap.Config[] m10995b(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && Bitmap.Config.RGBA_F16.equals(config)) {
            return f13808b;
        }
        switch (C27581.f13815a[config.ordinal()]) {
            case 1:
                return f13807a;
            case 2:
                return f13809c;
            case 3:
                return f13810d;
            case 4:
                return f13811e;
            default:
                return new Bitmap.Config[]{config};
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SizeConfigStrategy.java */
    /* renamed from: com.bumptech.glide.load.b.a.n$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C27581 {

        /* renamed from: a */
        static final /* synthetic */ int[] f13815a = new int[Bitmap.Config.values().length];

        static {
            try {
                f13815a[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13815a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13815a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13815a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }
}
