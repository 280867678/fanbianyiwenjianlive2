package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzhv;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public class zzhi {

    /* renamed from: a */
    public static volatile zzhi f20559a;

    /* renamed from: b */
    public static volatile zzhi f20560b;

    /* renamed from: c */
    public static final zzhi f20561c = new zzhi(true);

    /* renamed from: d */
    public final Map<zza, zzhv.zzf<?, ?>> f20562d;

    /* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
    /* loaded from: classes.dex */
    static final class zza {

        /* renamed from: a */
        public final Object f20563a;

        /* renamed from: b */
        public final int f20564b;

        public zza(Object obj, int i) {
            this.f20563a = obj;
            this.f20564b = i;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            return this.f20563a == zzaVar.f20563a && this.f20564b == zzaVar.f20564b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f20563a) * 65535) + this.f20564b;
        }
    }

    public zzhi() {
        this.f20562d = new HashMap();
    }

    /* renamed from: a */
    public static zzhi m23624a() {
        zzhi zzhiVar = f20559a;
        if (zzhiVar == null) {
            synchronized (zzhi.class) {
                zzhiVar = f20559a;
                if (zzhiVar == null) {
                    zzhiVar = f20561c;
                    f20559a = zzhiVar;
                }
            }
        }
        return zzhiVar;
    }

    /* renamed from: b */
    public static zzhi m23622b() {
        zzhi zzhiVar = f20560b;
        if (zzhiVar != null) {
            return zzhiVar;
        }
        synchronized (zzhi.class) {
            zzhi zzhiVar2 = f20560b;
            if (zzhiVar2 != null) {
                return zzhiVar2;
            }
            zzhi a = zzht.m23587a(zzhi.class);
            f20560b = a;
            return a;
        }
    }

    public zzhi(boolean z) {
        this.f20562d = Collections.emptyMap();
    }

    /* renamed from: a */
    public final <ContainingType extends zzjg> zzhv.zzf<ContainingType, ?> m23623a(ContainingType containingtype, int i) {
        return (zzhv.zzf<ContainingType, ?>) this.f20562d.get(new zza(containingtype, i));
    }
}
