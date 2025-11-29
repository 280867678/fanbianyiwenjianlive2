package com.bumptech.glide.load.engine.p146a;

import android.graphics.Bitmap;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.C2281l;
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
    private static final int f13468a = 8;

    /* renamed from: b */
    private static final Bitmap.Config[] f13469b;

    /* renamed from: c */
    private static final Bitmap.Config[] f13470c;

    /* renamed from: d */
    private static final Bitmap.Config[] f13471d;

    /* renamed from: e */
    private static final Bitmap.Config[] f13472e;

    /* renamed from: f */
    private static final Bitmap.Config[] f13473f;

    /* renamed from: g */
    private final C2138b f13474g = new C2138b();

    /* renamed from: h */
    private final GroupedLinkedMap<C2137a, Bitmap> f13475h = new GroupedLinkedMap<>();

    /* renamed from: i */
    private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f13476i = new HashMap();

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, configArr.length + 1);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f13469b = configArr;
        f13470c = f13469b;
        f13471d = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f13472e = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f13473f = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    @Override // com.bumptech.glide.load.engine.p146a.LruPoolStrategy
    /* renamed from: a */
    public void mo28173a(Bitmap bitmap) {
        C2137a a = this.f13474g.m28177a(C2281l.m27299b(bitmap), bitmap.getConfig());
        this.f13475h.m28241a(a, bitmap);
        NavigableMap<Integer, Integer> a2 = m28183a(bitmap.getConfig());
        Integer num = (Integer) a2.get(Integer.valueOf(a.f13478a));
        Integer valueOf = Integer.valueOf(a.f13478a);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        a2.put(valueOf, Integer.valueOf(i));
    }

    @Override // com.bumptech.glide.load.engine.p146a.LruPoolStrategy
    @Nullable
    /* renamed from: a */
    public Bitmap mo28174a(int i, int i2, Bitmap.Config config) {
        C2137a b = m28181b(C2281l.m27312a(i, i2, config), config);
        Bitmap a = this.f13475h.m28242a((GroupedLinkedMap<C2137a, Bitmap>) b);
        if (a != null) {
            m28182a(Integer.valueOf(b.f13478a), a);
            a.reconfigure(i, i2, config);
        }
        return a;
    }

    /* renamed from: b */
    private C2137a m28181b(int i, Bitmap.Config config) {
        Bitmap.Config[] b;
        C2137a a = this.f13474g.m28177a(i, config);
        for (Bitmap.Config config2 : m28180b(config)) {
            Integer ceilingKey = m28183a(config2).ceilingKey(Integer.valueOf(i));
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
                this.f13474g.m28248a(a);
                return this.f13474g.m28177a(ceilingKey.intValue(), config2);
            }
        }
        return a;
    }

    @Override // com.bumptech.glide.load.engine.p146a.LruPoolStrategy
    @Nullable
    /* renamed from: a */
    public Bitmap mo28176a() {
        Bitmap a = this.f13475h.m28244a();
        if (a != null) {
            m28182a(Integer.valueOf(C2281l.m27299b(a)), a);
        }
        return a;
    }

    /* renamed from: a */
    private void m28182a(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> a = m28183a(bitmap.getConfig());
        Integer num2 = (Integer) a.get(num);
        if (num2 == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + mo28170b(bitmap) + ", this: " + this);
        } else if (num2.intValue() == 1) {
            a.remove(num);
        } else {
            a.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    /* renamed from: a */
    private NavigableMap<Integer, Integer> m28183a(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f13476i.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f13476i.put(config, treeMap);
        return treeMap;
    }

    @Override // com.bumptech.glide.load.engine.p146a.LruPoolStrategy
    /* renamed from: b */
    public String mo28170b(Bitmap bitmap) {
        return m28184a(C2281l.m27299b(bitmap), bitmap.getConfig());
    }

    @Override // com.bumptech.glide.load.engine.p146a.LruPoolStrategy
    /* renamed from: b */
    public String mo28171b(int i, int i2, Bitmap.Config config) {
        return m28184a(C2281l.m27312a(i, i2, config), config);
    }

    @Override // com.bumptech.glide.load.engine.p146a.LruPoolStrategy
    /* renamed from: c */
    public int mo28169c(Bitmap bitmap) {
        return C2281l.m27299b(bitmap);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.f13475h);
        sb.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f13476i.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.f13476i.isEmpty()) {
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
    public static class C2138b extends BaseKeyPool<C2137a> {
        C2138b() {
        }

        /* renamed from: a */
        public C2137a m28177a(int i, Bitmap.Config config) {
            C2137a c = m28247c();
            c.m28179a(i, config);
            return c;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public C2137a mo28163b() {
            return new C2137a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SizeConfigStrategy.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.a.o$a */
    /* loaded from: classes.dex */
    public static final class C2137a implements Poolable {

        /* renamed from: a */
        int f13478a;

        /* renamed from: b */
        private final C2138b f13479b;

        /* renamed from: c */
        private Bitmap.Config f13480c;

        public C2137a(C2138b bVar) {
            this.f13479b = bVar;
        }

        @VisibleForTesting
        C2137a(C2138b bVar, int i, Bitmap.Config config) {
            this(bVar);
            m28179a(i, config);
        }

        /* renamed from: a */
        public void m28179a(int i, Bitmap.Config config) {
            this.f13478a = i;
            this.f13480c = config;
        }

        @Override // com.bumptech.glide.load.engine.p146a.Poolable
        /* renamed from: a */
        public void mo28167a() {
            this.f13479b.m28248a(this);
        }

        public String toString() {
            return SizeConfigStrategy.m28184a(this.f13478a, this.f13480c);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C2137a)) {
                return false;
            }
            C2137a aVar = (C2137a) obj;
            return this.f13478a == aVar.f13478a && C2281l.m27308a(this.f13480c, aVar.f13480c);
        }

        public int hashCode() {
            int i = this.f13478a * 31;
            Bitmap.Config config = this.f13480c;
            return i + (config != null ? config.hashCode() : 0);
        }
    }

    /* renamed from: a */
    static String m28184a(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    /* renamed from: b */
    private static Bitmap.Config[] m28180b(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && Bitmap.Config.RGBA_F16.equals(config)) {
            return f13470c;
        }
        switch (C21361.f13477a[config.ordinal()]) {
            case 1:
                return f13469b;
            case 2:
                return f13471d;
            case 3:
                return f13472e;
            case 4:
                return f13473f;
            default:
                return new Bitmap.Config[]{config};
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SizeConfigStrategy.java */
    /* renamed from: com.bumptech.glide.load.engine.a.o$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C21361 {

        /* renamed from: a */
        static final /* synthetic */ int[] f13477a = new int[Bitmap.Config.values().length];

        static {
            try {
                f13477a[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13477a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13477a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13477a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }
}
