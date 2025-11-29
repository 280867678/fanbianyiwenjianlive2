package com.google.android.gms.common.util;

import androidx.annotation.Nullable;
import androidx.p013b.ArrayMap;
import androidx.p013b.ArraySet;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.h */
/* loaded from: classes.dex */
public final class C3321h {
    private C3321h() {
    }

    @KeepForSdk
    /* renamed from: a */
    public static boolean m21040a(@Nullable Collection<?> collection) {
        if (collection == null) {
            return true;
        }
        return collection.isEmpty();
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: a */
    public static <T> List<T> m21047a() {
        return Collections.emptyList();
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: a */
    public static <T> List<T> m21044a(T t) {
        return Collections.singletonList(t);
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: a */
    public static <T> List<T> m21039a(T... tArr) {
        switch (tArr.length) {
            case 0:
                return m21047a();
            case 1:
                return m21044a(tArr[0]);
            default:
                return Collections.unmodifiableList(Arrays.asList(tArr));
        }
    }

    /* renamed from: a */
    private static <T> Set<T> m21045a(int i, boolean z) {
        float f = z ? 0.75f : 1.0f;
        if (i <= (z ? 128 : 256)) {
            return new ArraySet(i);
        }
        return new HashSet(i, f);
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: a */
    public static <T> Set<T> m21043a(T t, T t2, T t3) {
        Set a = m21045a(3, false);
        a.add(t);
        a.add(t2);
        a.add(t3);
        return Collections.unmodifiableSet(a);
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: b */
    public static <T> Set<T> m21036b(T... tArr) {
        switch (tArr.length) {
            case 0:
                return Collections.emptySet();
            case 1:
                return Collections.singleton(tArr[0]);
            case 2:
                T t = tArr[0];
                T t2 = tArr[1];
                Set a = m21045a(2, false);
                a.add(t);
                a.add(t2);
                return Collections.unmodifiableSet(a);
            case 3:
                return m21043a(tArr[0], tArr[1], tArr[2]);
            case 4:
                T t3 = tArr[0];
                T t4 = tArr[1];
                T t5 = tArr[2];
                T t6 = tArr[3];
                Set a2 = m21045a(4, false);
                a2.add(t3);
                a2.add(t4);
                a2.add(t5);
                a2.add(t6);
                return Collections.unmodifiableSet(a2);
            default:
                Set a3 = m21045a(tArr.length, false);
                Collections.addAll(a3, tArr);
                return Collections.unmodifiableSet(a3);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static <T> Set<T> m21046a(int i) {
        if (i == 0) {
            return new ArraySet();
        }
        return m21045a(i, true);
    }

    /* renamed from: b */
    private static <K, V> Map<K, V> m21037b(int i, boolean z) {
        if (i <= 256) {
            return new ArrayMap(i);
        }
        return new HashMap(i, 1.0f);
    }

    @KeepForSdk
    /* renamed from: a */
    public static <K, V> Map<K, V> m21042a(K k, V v, K k2, V v2, K k3, V v3) {
        Map b = m21037b(3, false);
        b.put(k, v);
        b.put(k2, v2);
        b.put(k3, v3);
        return Collections.unmodifiableMap(b);
    }

    @KeepForSdk
    /* renamed from: a */
    public static <K, V> Map<K, V> m21041a(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6) {
        Map b = m21037b(6, false);
        b.put(k, v);
        b.put(k2, v2);
        b.put(k3, v3);
        b.put(k4, v4);
        b.put(k5, v5);
        b.put(k6, v6);
        return Collections.unmodifiableMap(b);
    }

    @KeepForSdk
    /* renamed from: a */
    public static <K, V> Map<K, V> m21038a(K[] kArr, V[] vArr) {
        if (kArr.length == vArr.length) {
            switch (kArr.length) {
                case 0:
                    return Collections.emptyMap();
                case 1:
                    return Collections.singletonMap(kArr[0], vArr[0]);
                default:
                    Map b = m21037b(kArr.length, false);
                    for (int i = 0; i < kArr.length; i++) {
                        b.put(kArr[i], vArr[i]);
                    }
                    return Collections.unmodifiableMap(b);
            }
        } else {
            int length = kArr.length;
            int length2 = vArr.length;
            StringBuilder sb = new StringBuilder(66);
            sb.append("Key and values array lengths not equal: ");
            sb.append(length);
            sb.append(" != ");
            sb.append(length2);
            throw new IllegalArgumentException(sb.toString());
        }
    }
}
