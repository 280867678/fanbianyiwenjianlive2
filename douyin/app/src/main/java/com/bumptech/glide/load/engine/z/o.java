package com.bumptech.glide.load.engine.z;

import android.graphics.Bitmap;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.l;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* compiled from: SizeConfigStrategy.java */
@RequiresApi(19)
/* loaded from: classes.dex */
public class o implements l {

    /* renamed from: d  reason: collision with root package name */
    private static final int f3892d = 8;
    private static final Bitmap.Config[] e;
    private static final Bitmap.Config[] f;
    private static final Bitmap.Config[] g;
    private static final Bitmap.Config[] h;
    private static final Bitmap.Config[] i;

    /* renamed from: a  reason: collision with root package name */
    private final c f3893a = new c();

    /* renamed from: b  reason: collision with root package name */
    private final h<b, Bitmap> f3894b = new h<>();

    /* renamed from: c  reason: collision with root package name */
    private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f3895c = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SizeConfigStrategy.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3896a = new int[Bitmap.Config.values().length];

        static {
            try {
                f3896a[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3896a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3896a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3896a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SizeConfigStrategy.java */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static class c extends d<b> {
        c() {
        }

        public b a(int i, Bitmap.Config config) {
            b b2 = b();
            b2.a(i, config);
            return b2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.load.engine.z.d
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
        e = configArr;
        f = e;
        g = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        h = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        i = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    private NavigableMap<Integer, Integer> b(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f3895c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f3895c.put(config, treeMap);
        return treeMap;
    }

    @Override // com.bumptech.glide.load.engine.z.l
    public void a(Bitmap bitmap) {
        b a2 = this.f3893a.a(l.a(bitmap), bitmap.getConfig());
        this.f3894b.a(a2, bitmap);
        NavigableMap<Integer, Integer> b2 = b(bitmap.getConfig());
        Integer num = (Integer) b2.get(Integer.valueOf(a2.f3898b));
        Integer valueOf = Integer.valueOf(a2.f3898b);
        int i2 = 1;
        if (num != null) {
            i2 = 1 + num.intValue();
        }
        b2.put(valueOf, Integer.valueOf(i2));
    }

    @Override // com.bumptech.glide.load.engine.z.l
    public String c(Bitmap bitmap) {
        return b(l.a(bitmap), bitmap.getConfig());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.f3894b);
        sb.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f3895c.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.f3895c.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SizeConfigStrategy.java */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static final class b implements m {

        /* renamed from: a  reason: collision with root package name */
        private final c f3897a;

        /* renamed from: b  reason: collision with root package name */
        int f3898b;

        /* renamed from: c  reason: collision with root package name */
        private Bitmap.Config f3899c;

        public b(c cVar) {
            this.f3897a = cVar;
        }

        public void a(int i, Bitmap.Config config) {
            this.f3898b = i;
            this.f3899c = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f3898b == bVar.f3898b && l.b(this.f3899c, bVar.f3899c);
        }

        public int hashCode() {
            int i = this.f3898b * 31;
            Bitmap.Config config = this.f3899c;
            return i + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return o.b(this.f3898b, this.f3899c);
        }

        @VisibleForTesting
        b(c cVar, int i, Bitmap.Config config) {
            this(cVar);
            a(i, config);
        }

        @Override // com.bumptech.glide.load.engine.z.m
        public void a() {
            this.f3897a.a(this);
        }
    }

    @Override // com.bumptech.glide.load.engine.z.l
    public String b(int i2, int i3, Bitmap.Config config) {
        return b(l.a(i2, i3, config), config);
    }

    @Override // com.bumptech.glide.load.engine.z.l
    public int b(Bitmap bitmap) {
        return l.a(bitmap);
    }

    static String b(int i2, Bitmap.Config config) {
        return "[" + i2 + "](" + config + ")";
    }

    @Override // com.bumptech.glide.load.engine.z.l
    @Nullable
    public Bitmap a(int i2, int i3, Bitmap.Config config) {
        b a2 = a(l.a(i2, i3, config), config);
        Bitmap a3 = this.f3894b.a((h<b, Bitmap>) a2);
        if (a3 != null) {
            a(Integer.valueOf(a2.f3898b), a3);
            a3.reconfigure(i2, i3, config);
        }
        return a3;
    }

    private b a(int i2, Bitmap.Config config) {
        Bitmap.Config[] a2;
        b a3 = this.f3893a.a(i2, config);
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
                this.f3893a.a(a3);
                return this.f3893a.a(ceilingKey.intValue(), config2);
            }
        }
        return a3;
    }

    @Override // com.bumptech.glide.load.engine.z.l
    @Nullable
    public Bitmap a() {
        Bitmap a2 = this.f3894b.a();
        if (a2 != null) {
            a(Integer.valueOf(l.a(a2)), a2);
        }
        return a2;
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
            return f;
        }
        int i2 = a.f3896a[config.ordinal()];
        if (i2 == 1) {
            return e;
        }
        if (i2 == 2) {
            return g;
        }
        if (i2 != 3) {
            return i2 != 4 ? new Bitmap.Config[]{config} : i;
        }
        return h;
    }
}
