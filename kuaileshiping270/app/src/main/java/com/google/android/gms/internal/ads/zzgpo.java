package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes6.dex */
public final class zzgpo {
    public static <T> HashSet<T> zza(int i) {
        return new HashSet<>(zzd(i));
    }

    public static <K, V> LinkedHashMap<K, V> zzb(int i) {
        return new LinkedHashMap<>(zzd(i));
    }

    public static <T> List<T> zzc(int i) {
        if (i == 0) {
            return Collections.emptyList();
        }
        return new ArrayList(i);
    }

    public static int zzd(int i) {
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }
}
