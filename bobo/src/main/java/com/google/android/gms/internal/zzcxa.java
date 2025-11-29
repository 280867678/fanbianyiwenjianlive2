package com.google.android.gms.internal;

import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;

public final class zzcxa {
    public static final Api<zzcxe> API = new Api<>("SignIn.API", zzebg, zzebf);
    private static Api.zzf<zzcxn> zzebf = new Api.zzf<>();
    public static final Api.zza<zzcxn, zzcxe> zzebg = new zzcxb();
    private static Scope zzehi = new Scope(Scopes.PROFILE);
    private static Scope zzehj = new Scope("email");
    private static Api<Object> zzgjb = new Api<>("SignIn.INTERNAL_API", zzkbr, zzkbq);
    private static Api.zzf<zzcxn> zzkbq = new Api.zzf<>();
    private static Api.zza<zzcxn, Object> zzkbr = new zzcxc();
}
