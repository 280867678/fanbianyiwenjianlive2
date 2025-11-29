package dagger.internal;

import java.util.HashSet;
import java.util.LinkedHashMap;

/* loaded from: classes2.dex */
public final class DaggerCollections {
    /* renamed from: a */
    public static int m6134a(int i) {
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    /* renamed from: b */
    public static <T> HashSet<T> m6133b(int i) {
        return new HashSet<>(m6134a(i));
    }

    /* renamed from: c */
    public static <K, V> LinkedHashMap<K, V> m6132c(int i) {
        return new LinkedHashMap<>(m6134a(i));
    }
}
