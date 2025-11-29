package com.google.android.gms.internal.ads;

import java.util.Map;
import javax.annotation.CheckForNull;

/* loaded from: classes6.dex */
public final class zzftr {
    @CheckForNull
    public static <V> V zza(Map<?, V> map, @CheckForNull Object obj) {
        if (map != null) {
            try {
                return map.get(obj);
            } catch (ClassCastException | NullPointerException unused) {
                return null;
            }
        } else {
            throw null;
        }
    }
}
