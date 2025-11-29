package com.google.android.gms.internal;

import com.slzhibo.library.utils.LogConstants;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

final class zzfhn {
    private static final zzfhn zzpjb = new zzfhn();
    private final zzfhw zzpjc;
    private final ConcurrentMap<Class<?>, zzfhv<?>> zzpjd = new ConcurrentHashMap();

    private zzfhn() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        zzfhw zzfhw = null;
        for (int i = 0; i <= 0; i++) {
            zzfhw = zztw(strArr[0]);
            if (zzfhw != null) {
                break;
            }
        }
        this.zzpjc = zzfhw == null ? new zzfgq() : zzfhw;
    }

    public static zzfhn zzcyz() {
        return zzpjb;
    }

    private static zzfhw zztw(String str) {
        try {
            return (zzfhw) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final <T> zzfhv<T> zzl(Class<T> cls) {
        zzffz.zzc(cls, LogConstants.MESSAGE_TYPE);
        zzfhv<T> zzfhv = (zzfhv<T>) this.zzpjd.get(cls);
        if (zzfhv != null) {
            return zzfhv;
        }
        zzfhv<T> zzk = this.zzpjc.zzk(cls);
        zzffz.zzc(cls, LogConstants.MESSAGE_TYPE);
        zzffz.zzc(zzk, "schema");
        zzfhv<T> zzfhv2 = (zzfhv<T>) this.zzpjd.putIfAbsent(cls, zzk);
        return zzfhv2 != null ? zzfhv2 : zzk;
    }
}
