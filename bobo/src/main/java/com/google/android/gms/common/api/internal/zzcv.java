package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.BinderThread;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.zzbq;
import com.google.android.gms.common.internal.zzbt;
import com.google.android.gms.common.internal.zzr;
import com.google.android.gms.internal.zzcxa;
import com.google.android.gms.internal.zzcxd;
import com.google.android.gms.internal.zzcxe;
import com.google.android.gms.internal.zzcxi;
import com.google.android.gms.internal.zzcxq;
import java.util.Set;

public final class zzcv extends zzcxi implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
    private static Api.zza<? extends zzcxd, zzcxe> zzfut = zzcxa.zzebg;
    private final Context mContext;
    private final Handler mHandler;
    private Set<Scope> zzehs;
    private final Api.zza<? extends zzcxd, zzcxe> zzfls;
    private zzr zzfpx;
    private zzcxd zzfrd;
    private zzcy zzfuu;

    @WorkerThread
    public zzcv(Context context, Handler handler, @NonNull zzr zzr) {
        this(context, handler, zzr, zzfut);
    }

    @WorkerThread
    public zzcv(Context context, Handler handler, @NonNull zzr zzr, Api.zza<? extends zzcxd, zzcxe> zza) {
        this.mContext = context;
        this.mHandler = handler;
        this.zzfpx = (zzr) zzbq.checkNotNull(zzr, "ClientSettings must not be null");
        this.zzehs = zzr.zzakv();
        this.zzfls = zza;
    }

    /* access modifiers changed from: private */
    @WorkerThread
    public final void zzc(zzcxq zzcxq) {
        ConnectionResult zzahf = zzcxq.zzahf();
        if (zzahf.isSuccess()) {
            zzbt zzbdi = zzcxq.zzbdi();
            zzahf = zzbdi.zzahf();
            if (!zzahf.isSuccess()) {
                String valueOf = String.valueOf(zzahf);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 48);
                sb.append("Sign-in succeeded with resolve account failure: ");
                sb.append(valueOf);
                Log.wtf("SignInCoordinator", sb.toString(), new Exception());
            } else {
                this.zzfuu.zzb(zzbdi.zzalp(), this.zzehs);
                this.zzfrd.disconnect();
            }
        }
        this.zzfuu.zzh(zzahf);
        this.zzfrd.disconnect();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    @WorkerThread
    public final void onConnected(@Nullable Bundle bundle) {
        this.zzfrd.zza(this);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
    @WorkerThread
    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        this.zzfuu.zzh(connectionResult);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    @WorkerThread
    public final void onConnectionSuspended(int i) {
        this.zzfrd.disconnect();
    }

    @WorkerThread
    public final void zza(zzcy zzcy) {
        zzcxd zzcxd = this.zzfrd;
        if (zzcxd != null) {
            zzcxd.disconnect();
        }
        this.zzfpx.zzc(Integer.valueOf(System.identityHashCode(this)));
        Api.zza<? extends zzcxd, zzcxe> zza = this.zzfls;
        Context context = this.mContext;
        Looper looper = this.mHandler.getLooper();
        zzr zzr = this.zzfpx;
        this.zzfrd = (zzcxd) zza.zza(context, looper, zzr, zzr.zzalb(), this, this);
        this.zzfuu = zzcy;
        Set<Scope> set = this.zzehs;
        if (set == null || set.isEmpty()) {
            this.mHandler.post(new zzcw(this));
        } else {
            this.zzfrd.connect();
        }
    }

    public final zzcxd zzaje() {
        return this.zzfrd;
    }

    public final void zzajq() {
        zzcxd zzcxd = this.zzfrd;
        if (zzcxd != null) {
            zzcxd.disconnect();
        }
    }

    @Override // com.google.android.gms.internal.zzcxi, com.google.android.gms.internal.zzcxj
    @BinderThread
    public final void zzb(zzcxq zzcxq) {
        this.mHandler.post(new zzcx(this, zzcxq));
    }
}
