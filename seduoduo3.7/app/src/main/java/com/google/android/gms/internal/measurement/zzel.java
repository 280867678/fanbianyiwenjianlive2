package com.google.android.gms.internal.measurement;

import com.lody.virtual.remote.InstalledAppInfo;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzel<K, V> extends AbstractMap<K, V> implements Serializable {

    /* renamed from: a */
    public static final Object f20427a = new Object();

    /* renamed from: b */
    public transient Object f20428b;

    /* renamed from: c */
    public transient int[] f20429c;

    /* renamed from: d */
    public transient Object[] f20430d;

    /* renamed from: e */
    public transient Object[] f20431e;

    /* renamed from: f */
    public transient int f20432f = zzfu.m23818a(3, 1, 1073741823);

    /* renamed from: g */
    public transient int f20433g;

    /* renamed from: h */
    public transient Set<K> f20434h;

    /* renamed from: i */
    public transient Set<Map.Entry<K, V>> f20435i;

    /* renamed from: j */
    public transient Collection<V> f20436j;

    public zzel() {
        zzdw.m23893a(true, (Object) "Expected size must be >= 0");
    }

    /* renamed from: b */
    public static int m23873b(int i, int i2) {
        return i - 1;
    }

    /* renamed from: a */
    public final int m23879a(int i, int i2, int i3, int i4) {
        Object a = zzes.m23856a(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            zzes.m23853a(a, i3 & i5, i4 + 1);
        }
        Object obj = this.f20428b;
        int[] iArr = this.f20429c;
        for (int i6 = 0; i6 <= i; i6++) {
            int a2 = zzes.m23854a(obj, i6);
            while (a2 != 0) {
                int i7 = a2 - 1;
                int i8 = iArr[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int a3 = zzes.m23854a(a, i10);
                zzes.m23853a(a, i10, a2);
                iArr[i7] = zzes.m23855a(i9, a3, i5);
                a2 = i8 & i;
            }
        }
        this.f20428b = a;
        m23874b(i5);
        return i5;
    }

    /* renamed from: b */
    public final boolean m23875b() {
        return this.f20428b == null;
    }

    /* renamed from: c */
    public final Map<K, V> m23869c() {
        Object obj = this.f20428b;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (!m23875b()) {
            m23867d();
            Map<K, V> c = m23869c();
            if (c != null) {
                this.f20432f = zzfu.m23818a(size(), 3, 1073741823);
                c.clear();
                this.f20428b = null;
                this.f20433g = 0;
                return;
            }
            Arrays.fill(this.f20430d, 0, this.f20433g, (Object) null);
            Arrays.fill(this.f20431e, 0, this.f20433g, (Object) null);
            Object obj = this.f20428b;
            if (obj instanceof byte[]) {
                Arrays.fill((byte[]) obj, (byte) 0);
            } else if (obj instanceof short[]) {
                Arrays.fill((short[]) obj, (short) 0);
            } else {
                Arrays.fill((int[]) obj, 0);
            }
            Arrays.fill(this.f20429c, 0, this.f20433g, 0);
            this.f20433g = 0;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map<K, V> c = m23869c();
        if (c != null) {
            return c.containsKey(obj);
        }
        return m23876a(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map<K, V> c = m23869c();
        if (c != null) {
            return c.containsValue(obj);
        }
        for (int i = 0; i < this.f20433g; i++) {
            if (zzdu.m23899a(obj, this.f20431e[i])) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public final void m23867d() {
        this.f20432f += 32;
    }

    /* renamed from: e */
    public final int m23865e() {
        return isEmpty() ? -1 : 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f20435i;
        if (set != null) {
            return set;
        }
        zzep zzepVar = new zzep(this);
        this.f20435i = zzepVar;
        return zzepVar;
    }

    /* renamed from: f */
    public final Iterator<K> m23864f() {
        Map<K, V> c = m23869c();
        if (c != null) {
            return c.keySet().iterator();
        }
        return new zzek(this);
    }

    /* renamed from: g */
    public final Iterator<Map.Entry<K, V>> m23863g() {
        Map<K, V> c = m23869c();
        if (c != null) {
            return c.entrySet().iterator();
        }
        return new zzen(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Map<K, V> c = m23869c();
        if (c != null) {
            return c.get(obj);
        }
        int a = m23876a(obj);
        if (a == -1) {
            return null;
        }
        return (V) this.f20431e[a];
    }

    /* renamed from: i */
    public final Iterator<V> m23862i() {
        Map<K, V> c = m23869c();
        if (c != null) {
            return c.values().iterator();
        }
        return new zzem(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        Set<K> set = this.f20434h;
        if (set != null) {
            return set;
        }
        zzer zzerVar = new zzer(this);
        this.f20434h = zzerVar;
        return zzerVar;
    }

    /* renamed from: l */
    public final int m23860l() {
        return (1 << (this.f20432f & 31)) - 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k, V v) {
        int min;
        if (m23875b()) {
            zzdw.m23891b(m23875b(), "Arrays already allocated");
            int i = this.f20432f;
            int max = Math.max(i + 1, 2);
            int highestOneBit = Integer.highestOneBit(max);
            int max2 = Math.max(4, (max <= ((int) (((double) highestOneBit) * 1.0d)) || (highestOneBit = highestOneBit << 1) > 0) ? highestOneBit : InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
            this.f20428b = zzes.m23856a(max2);
            m23874b(max2 - 1);
            this.f20429c = new int[i];
            this.f20430d = new Object[i];
            this.f20431e = new Object[i];
        }
        Map<K, V> c = m23869c();
        if (c != null) {
            return c.put(k, v);
        }
        int[] iArr = this.f20429c;
        Object[] objArr = this.f20430d;
        Object[] objArr2 = this.f20431e;
        int i2 = this.f20433g;
        int i3 = i2 + 1;
        int a = zzeu.m23849a(k);
        int l = m23860l();
        int i4 = a & l;
        int a2 = zzes.m23854a(this.f20428b, i4);
        if (a2 != 0) {
            int i5 = ~l;
            int i6 = a & i5;
            int i7 = 0;
            while (true) {
                int i8 = a2 - 1;
                int i9 = iArr[i8];
                if ((i9 & i5) != i6 || !zzdu.m23899a(k, objArr[i8])) {
                    int i10 = i9 & l;
                    objArr = objArr;
                    int i11 = i7 + 1;
                    if (i10 != 0) {
                        i7 = i11;
                        a2 = i10;
                    } else if (i11 >= 9) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(m23860l() + 1, 1.0f);
                        int e = m23865e();
                        while (e >= 0) {
                            linkedHashMap.put(this.f20430d[e], this.f20431e[e]);
                            e = m23881a(e);
                        }
                        this.f20428b = linkedHashMap;
                        this.f20429c = null;
                        this.f20430d = null;
                        this.f20431e = null;
                        m23867d();
                        return (V) linkedHashMap.put(k, v);
                    } else if (i3 > l) {
                        l = m23879a(l, zzes.m23851b(l), a, i2);
                    } else {
                        iArr[i8] = zzes.m23855a(i9, i3, l);
                    }
                } else {
                    V v2 = (V) objArr2[i8];
                    objArr2[i8] = v;
                    return v2;
                }
            }
        } else if (i3 > l) {
            l = m23879a(l, zzes.m23851b(l), a, i2);
        } else {
            zzes.m23853a(this.f20428b, i4, i3);
        }
        int length = this.f20429c.length;
        if (i3 > length && (min = Math.min(1073741823, 1 | (Math.max(1, length >>> 1) + length))) != length) {
            this.f20429c = Arrays.copyOf(this.f20429c, min);
            this.f20430d = Arrays.copyOf(this.f20430d, min);
            this.f20431e = Arrays.copyOf(this.f20431e, min);
        }
        this.f20429c[i2] = zzes.m23855a(a, 0, l);
        this.f20430d[i2] = k;
        this.f20431e[i2] = v;
        this.f20433g = i3;
        m23867d();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        Map<K, V> c = m23869c();
        if (c != null) {
            return c.remove(obj);
        }
        V v = (V) m23870b(obj);
        if (v == f20427a) {
            return null;
        }
        return v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map<K, V> c = m23869c();
        return c != null ? c.size() : this.f20433g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        Collection<V> collection = this.f20436j;
        if (collection != null) {
            return collection;
        }
        zzet zzetVar = new zzet(this);
        this.f20436j = zzetVar;
        return zzetVar;
    }

    /* renamed from: d */
    public static /* synthetic */ int m23866d(zzel zzelVar) {
        int i = zzelVar.f20433g;
        zzelVar.f20433g = i - 1;
        return i;
    }

    /* renamed from: b */
    public final void m23874b(int i) {
        this.f20432f = zzes.m23855a(this.f20432f, 32 - Integer.numberOfLeadingZeros(i), 31);
    }

    /* renamed from: b */
    public final Object m23870b(Object obj) {
        if (m23875b()) {
            return f20427a;
        }
        int l = m23860l();
        int a = zzes.m23852a(obj, null, l, this.f20428b, this.f20429c, this.f20430d, null);
        if (a == -1) {
            return f20427a;
        }
        Object obj2 = this.f20431e[a];
        m23880a(a, l);
        this.f20433g--;
        m23867d();
        return obj2;
    }

    /* renamed from: a */
    public final int m23876a(Object obj) {
        if (m23875b()) {
            return -1;
        }
        int a = zzeu.m23849a(obj);
        int l = m23860l();
        int a2 = zzes.m23854a(this.f20428b, a & l);
        if (a2 == 0) {
            return -1;
        }
        int i = ~l;
        int i2 = a & i;
        do {
            int i3 = a2 - 1;
            int i4 = this.f20429c[i3];
            if ((i4 & i) == i2 && zzdu.m23899a(obj, this.f20430d[i3])) {
                return i3;
            }
            a2 = i4 & l;
        } while (a2 != 0);
        return -1;
    }

    /* renamed from: a */
    public final void m23880a(int i, int i2) {
        int size = size() - 1;
        if (i < size) {
            Object[] objArr = this.f20430d;
            Object obj = objArr[size];
            objArr[i] = obj;
            Object[] objArr2 = this.f20431e;
            objArr2[i] = objArr2[size];
            objArr[size] = null;
            objArr2[size] = null;
            int[] iArr = this.f20429c;
            iArr[i] = iArr[size];
            iArr[size] = 0;
            int a = zzeu.m23849a(obj) & i2;
            int a2 = zzes.m23854a(this.f20428b, a);
            int i3 = size + 1;
            if (a2 == i3) {
                zzes.m23853a(this.f20428b, a, i + 1);
                return;
            }
            while (true) {
                int i4 = a2 - 1;
                int[] iArr2 = this.f20429c;
                int i5 = iArr2[i4];
                int i6 = i5 & i2;
                if (i6 == i3) {
                    iArr2[i4] = zzes.m23855a(i5, i + 1, i2);
                    return;
                }
                a2 = i6;
            }
        } else {
            this.f20430d[i] = null;
            this.f20431e[i] = null;
            this.f20429c[i] = 0;
        }
    }

    /* renamed from: a */
    public final int m23881a(int i) {
        int i2 = i + 1;
        if (i2 < this.f20433g) {
            return i2;
        }
        return -1;
    }
}
