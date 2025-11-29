package com.google.android.datatransport.cct.p336a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.p336a.zzg;
import com.shuyu.gsyvideoplayer.utils.NetInfoModule;

/* renamed from: com.google.android.datatransport.cct.a.zzp */
/* loaded from: classes.dex */
public abstract class zzp {

    /* renamed from: com.google.android.datatransport.cct.a.zzp$zza */
    /* loaded from: classes.dex */
    public static abstract class zza {
        @NonNull
        /* renamed from: a */
        public abstract zza mo31147a(@Nullable com.google.android.datatransport.cct.p336a.zza zzaVar);

        @NonNull
        /* renamed from: a */
        public abstract zza mo31146a(@Nullable zzb zzbVar);

        @NonNull
        /* renamed from: a */
        public abstract zzp mo31148a();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* renamed from: com.google.android.datatransport.cct.a.zzp$zzb */
    /* loaded from: classes.dex */
    public static final class zzb extends Enum<zzb> {

        /* renamed from: a */
        public static final zzb f13375a = new zzb(NetInfoModule.CONNECTION_TYPE_UNKNOWN, 0, 0);

        /* renamed from: b */
        public static final zzb f13376b = new zzb("ANDROID_FIREBASE", 1, 23);

        static {
            zzb[] zzbVarArr = {f13375a, f13376b};
        }

        public zzb(String str, int i, int i2) {
        }
    }

    @NonNull
    /* renamed from: a */
    public static zza m31151a() {
        return new zzg.zza();
    }

    @Nullable
    /* renamed from: b */
    public abstract com.google.android.datatransport.cct.p336a.zza mo31150b();

    @Nullable
    /* renamed from: c */
    public abstract zzb mo31149c();
}
