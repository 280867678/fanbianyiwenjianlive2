package com.google.android.datatransport.cct.p336a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.p336a.zzk;
import java.util.List;

/* renamed from: com.google.android.datatransport.cct.a.zzr */
/* loaded from: classes.dex */
public abstract class zzr {

    /* renamed from: com.google.android.datatransport.cct.a.zzr$zza */
    /* loaded from: classes.dex */
    public static abstract class zza {
        @NonNull
        /* renamed from: a */
        public zza m31121a(int i) {
            return mo31117a(Integer.valueOf(i));
        }

        @NonNull
        /* renamed from: a */
        public abstract zza mo31120a(long j);

        @NonNull
        /* renamed from: a */
        public abstract zza mo31119a(@Nullable zzp zzpVar);

        @NonNull
        /* renamed from: a */
        public abstract zza mo31118a(@Nullable zzu zzuVar);

        @NonNull
        /* renamed from: a */
        public abstract zza mo31117a(@Nullable Integer num);

        @NonNull
        /* renamed from: a */
        public abstract zza mo31116a(@Nullable String str);

        @NonNull
        /* renamed from: a */
        public abstract zza mo31115a(@Nullable List<zzq> list);

        @NonNull
        /* renamed from: a */
        public abstract zzr mo31122a();

        @NonNull
        /* renamed from: b */
        public abstract zza mo31114b(long j);

        @NonNull
        /* renamed from: b */
        public zza m31113b(@NonNull String str) {
            return mo31116a(str);
        }
    }

    @NonNull
    /* renamed from: a */
    public static zza m31130a() {
        return new zzk.zza();
    }

    @Nullable
    /* renamed from: b */
    public abstract zzp mo31129b();

    @Nullable
    /* renamed from: c */
    public abstract List<zzq> mo31128c();

    @Nullable
    /* renamed from: d */
    public abstract Integer mo31127d();

    @Nullable
    /* renamed from: e */
    public abstract String mo31126e();

    @Nullable
    /* renamed from: f */
    public abstract zzu mo31125f();

    /* renamed from: g */
    public abstract long mo31124g();

    /* renamed from: h */
    public abstract long mo31123h();
}
