package com;

import android.graphics.Bitmap;
import android.os.Build;
import arm.r9;
import arm.x9;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* compiled from: ۢۢۖۖۖۢۖۢۖۖۖۖۖۢۢۢۢۖۖۢۢۖۢۖۖۢۢۖۢۢ */
/* renamed from: com.rO */
/* loaded from: classes6.dex */
public class C11435rO implements AbstractC11368qA {

    /* renamed from: d */
    public static final Bitmap.Config[] f39149d;

    /* renamed from: e */
    public static final Bitmap.Config[] f39150e;

    /* renamed from: f */
    public static final Bitmap.Config[] f39151f;

    /* renamed from: g */
    public static final Bitmap.Config[] f39152g;

    /* renamed from: h */
    public static final Bitmap.Config[] f39153h;

    /* renamed from: a */
    public final C11434rN f39154a = new C11434rN();

    /* renamed from: b */
    public final r9<x9.b, Bitmap> f39155b = new C8542nc();

    /* renamed from: c */
    public final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f39156c = new HashMap();

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f39149d = configArr;
        f39150e = configArr;
        f39151f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f39152g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f39153h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    /* renamed from: a */
    public static String m33567a(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    @Override // com.AbstractC11368qA
    /* renamed from: a */
    public Bitmap mo33569a() {
        Bitmap bitmap = (Bitmap) this.f39155b.m42168a();
        if (bitmap != null) {
            m33564a(Integer.valueOf(C12065tH.m31487a(bitmap)), bitmap);
        }
        return bitmap;
    }

    @Override // com.AbstractC11368qA
    /* renamed from: a */
    public Bitmap mo33568a(int i, int i2, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int a = C12065tH.m31488a(i, i2, config);
        C11433rM rMVar = (C11433rM) this.f39154a.m43621b();
        rMVar.f39147b = a;
        rMVar.f39148c = config;
        int i3 = 0;
        if (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(config)) {
            int i4 = C11432rL.f39145a[config.ordinal()];
            configArr = i4 != 1 ? i4 != 2 ? i4 != 3 ? i4 != 4 ? new Bitmap.Config[]{config} : f39153h : f39152g : f39151f : f39149d;
        } else {
            configArr = f39150e;
        }
        int length = configArr.length;
        while (true) {
            if (i3 >= length) {
                break;
            }
            Bitmap.Config config2 = configArr[i3];
            Integer ceilingKey = m33566a(config2).ceilingKey(Integer.valueOf(a));
            if (ceilingKey == null || ceilingKey.intValue() > a * 8) {
                i3++;
            } else if (ceilingKey.intValue() != a || (config2 != null ? !config2.equals(config) : config != null)) {
                this.f39154a.m43622a(rMVar);
                rMVar = this.f39154a.m33570a(ceilingKey.intValue(), config2);
            }
        }
        Bitmap bitmap = (Bitmap) this.f39155b.m42167a(rMVar);
        if (bitmap != null) {
            m33564a(Integer.valueOf(rMVar.f39147b), bitmap);
            bitmap.reconfigure(i, i2, config);
        }
        return bitmap;
    }

    /* renamed from: a */
    public final NavigableMap<Integer, Integer> m33566a(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f39156c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f39156c.put(config, treeMap);
        return treeMap;
    }

    @Override // com.AbstractC11368qA
    /* renamed from: a */
    public void mo33565a(Bitmap bitmap) {
        C11433rM a = this.f39154a.m33570a(C12065tH.m31487a(bitmap), bitmap.getConfig());
        this.f39155b.m42166a(a, bitmap);
        NavigableMap<Integer, Integer> a2 = m33566a(bitmap.getConfig());
        Integer num = (Integer) a2.get(Integer.valueOf(a.f39147b));
        Integer valueOf = Integer.valueOf(a.f39147b);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        a2.put(valueOf, Integer.valueOf(i));
    }

    /* renamed from: a */
    public final void m33564a(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> a = m33566a(bitmap.getConfig());
        Integer num2 = (Integer) a.get(num);
        if (num2 == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + mo33562b(bitmap) + ", this: " + this);
        } else if (num2.intValue() == 1) {
            a.remove(num);
        } else {
            a.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    @Override // com.AbstractC11368qA
    /* renamed from: b */
    public String mo33563b(int i, int i2, Bitmap.Config config) {
        return m33567a(C12065tH.m31488a(i, i2, config), config);
    }

    @Override // com.AbstractC11368qA
    /* renamed from: b */
    public String mo33562b(Bitmap bitmap) {
        return m33567a(C12065tH.m31487a(bitmap), bitmap.getConfig());
    }

    @Override // com.AbstractC11368qA
    /* renamed from: c */
    public int mo33561c(Bitmap bitmap) {
        return C12065tH.m31487a(bitmap);
    }

    public String toString() {
        StringBuilder a = C7565hQ.m44562a("SizeConfigStrategy{groupedMap=");
        a.append(this.f39155b);
        a.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f39156c.entrySet()) {
            a.append(entry.getKey());
            a.append('[');
            a.append(entry.getValue());
            a.append("], ");
        }
        if (!this.f39156c.isEmpty()) {
            a.replace(a.length() - 2, a.length(), "");
        }
        a.append(")}");
        return a.toString();
    }
}
