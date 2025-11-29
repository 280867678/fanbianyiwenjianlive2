package com.google.android.gms.internal;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public final class zzfgy<K, V> extends LinkedHashMap<K, V> {
    private static final zzfgy zzpir;
    private boolean zzpfc = true;

    static {
        zzfgy zzfgy = new zzfgy();
        zzpir = zzfgy;
        zzfgy.zzpfc = false;
    }

    private zzfgy() {
    }

    private zzfgy(Map<K, V> map) {
        super(map);
    }

    private static int zzco(Object obj) {
        if (obj instanceof byte[]) {
            return zzffz.hashCode((byte[]) obj);
        }
        if (!(obj instanceof zzfga)) {
            return obj.hashCode();
        }
        throw new UnsupportedOperationException();
    }

    public static <K, V> zzfgy<K, V> zzcyp() {
        return zzpir;
    }

    private final void zzcyr() {
        if (!this.zzpfc) {
            throw new UnsupportedOperationException();
        }
    }

    public final void clear() {
        zzcyr();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final Set<Map.Entry<K, V>> entrySet() {
        return isEmpty() ? Collections.emptySet() : super.entrySet();
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x005c A[RETURN] */
    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this != map) {
                if (size() == map.size()) {
                    Iterator<Map.Entry<K, V>> it2 = entrySet().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Map.Entry<K, V> next = it2.next();
                        if (map.containsKey(next.getKey())) {
                            V value = next.getValue();
                            Object obj2 = map.get(next.getKey());
                            if (!(value instanceof byte[]) || !(obj2 instanceof byte[])) {
                                z2 = value.equals(obj2);
                                continue;
                            } else {
                                z2 = Arrays.equals((byte[]) value, (byte[]) obj2);
                                continue;
                            }
                            if (!z2) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                z = false;
                if (!z) {
                    return true;
                }
            }
            z = true;
            if (!z) {
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = 0;
        for (Map.Entry<K, V> entry : entrySet()) {
            i += zzco(entry.getValue()) ^ zzco(entry.getKey());
        }
        return i;
    }

    public final boolean isMutable() {
        return this.zzpfc;
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final V put(K k, V v) {
        zzcyr();
        zzffz.checkNotNull(k);
        zzffz.checkNotNull(v);
        return (V) super.put(k, v);
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final void putAll(Map<? extends K, ? extends V> map) {
        zzcyr();
        for (Object obj : map.keySet()) {
            zzffz.checkNotNull(obj);
            zzffz.checkNotNull(map.get(obj));
        }
        super.putAll(map);
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.HashMap
    public final V remove(Object obj) {
        zzcyr();
        return (V) super.remove(obj);
    }

    public final void zza(zzfgy<K, V> zzfgy) {
        zzcyr();
        if (!zzfgy.isEmpty()) {
            putAll(zzfgy);
        }
    }

    public final void zzbiy() {
        this.zzpfc = false;
    }

    public final zzfgy<K, V> zzcyq() {
        return isEmpty() ? new zzfgy<>() : new zzfgy<>(this);
    }
}
