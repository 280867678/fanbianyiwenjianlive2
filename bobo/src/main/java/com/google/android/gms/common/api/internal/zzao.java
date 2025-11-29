package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.zzan;
import com.google.android.gms.common.internal.zzbt;
import com.google.android.gms.common.internal.zzr;
import com.google.android.gms.common.internal.zzt;
import com.google.android.gms.common.zzf;
import com.google.android.gms.internal.zzcxd;
import com.google.android.gms.internal.zzcxe;
import com.google.android.gms.internal.zzcxq;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;

public final class zzao implements zzbh {
    private final Context mContext;
    private final Api.zza<? extends zzcxd, zzcxe> zzfmz;
    private final Lock zzfps;
    private final zzr zzfpx;
    private final Map<Api<?>, Boolean> zzfqa;
    private final zzf zzfqc;
    private ConnectionResult zzfql;
    private final zzbi zzfqv;
    private int zzfqy;
    private int zzfqz = 0;
    private int zzfra;
    private final Bundle zzfrb = new Bundle();
    private final Set<Api.zzc> zzfrc = new HashSet();
    private zzcxd zzfrd;
    private boolean zzfre;
    private boolean zzfrf;
    private boolean zzfrg;
    private zzan zzfrh;
    private boolean zzfri;
    private boolean zzfrj;
    private ArrayList<Future<?>> zzfrk = new ArrayList<>();

    public zzao(zzbi zzbi, zzr zzr, Map<Api<?>, Boolean> map, zzf zzf, Api.zza<? extends zzcxd, zzcxe> zza, Lock lock, Context context) {
        this.zzfqv = zzbi;
        this.zzfpx = zzr;
        this.zzfqa = map;
        this.zzfqc = zzf;
        this.zzfmz = zza;
        this.zzfps = lock;
        this.mContext = context;
    }

    /* access modifiers changed from: public */
    private final void zza(zzcxq zzcxq) {
        if (zzbt(0)) {
            ConnectionResult zzahf = zzcxq.zzahf();
            if (zzahf.isSuccess()) {
                zzbt zzbdi = zzcxq.zzbdi();
                ConnectionResult zzahf2 = zzbdi.zzahf();
                if (!zzahf2.isSuccess()) {
                    String valueOf = String.valueOf(zzahf2);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 48);
                    sb.append("Sign-in succeeded with resolve account failure: ");
                    sb.append(valueOf);
                    Log.wtf("GoogleApiClientConnecting", sb.toString(), new Exception());
                    zze(zzahf2);
                    return;
                }
                this.zzfrg = true;
                this.zzfrh = zzbdi.zzalp();
                this.zzfri = zzbdi.zzalq();
                this.zzfrj = zzbdi.zzalr();
                zzaid();
            } else if (zzd(zzahf)) {
                zzaif();
                zzaid();
            } else {
                zze(zzahf);
            }
        }
    }

    /* access modifiers changed from: public */
    private final boolean zzaic() {
        ConnectionResult connectionResult;
        this.zzfra--;
        int i = this.zzfra;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            Log.w("GoogleApiClientConnecting", this.zzfqv.zzfpi.zzaim());
            Log.wtf("GoogleApiClientConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            connectionResult = new ConnectionResult(8, null);
        } else {
            connectionResult = this.zzfql;
            if (connectionResult == null) {
                return true;
            }
            this.zzfqv.zzfst = this.zzfqy;
        }
        zze(connectionResult);
        return false;
    }

    /* access modifiers changed from: public */
    private final void zzaid() {
        if (this.zzfra == 0) {
            if (!this.zzfrf || this.zzfrg) {
                ArrayList arrayList = new ArrayList();
                this.zzfqz = 1;
                this.zzfra = this.zzfqv.zzfsb.size();
                for (Api.zzc<?> zzc : this.zzfqv.zzfsb.keySet()) {
                    if (!this.zzfqv.zzfsq.containsKey(zzc)) {
                        arrayList.add(this.zzfqv.zzfsb.get(zzc));
                    } else if (zzaic()) {
                        zzaie();
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.zzfrk.add(zzbl.zzaip().submit(new zzau(this, arrayList)));
                }
            }
        }
    }

    private final void zzaie() {
        this.zzfqv.zzaio();
        zzbl.zzaip().execute(new zzap(this));
        zzcxd zzcxd = this.zzfrd;
        if (zzcxd != null) {
            if (this.zzfri) {
                zzcxd.zza(this.zzfrh, this.zzfrj);
            }
            zzbg(false);
        }
        for (Api.zzc<?> zzc : this.zzfqv.zzfsq.keySet()) {
            this.zzfqv.zzfsb.get(zzc).disconnect();
        }
        this.zzfqv.zzfsu.zzj(this.zzfrb.isEmpty() ? null : this.zzfrb);
    }

    /* access modifiers changed from: public */
    private final void zzaif() {
        this.zzfrf = false;
        this.zzfqv.zzfpi.zzfsc = Collections.emptySet();
        for (Api.zzc<?> zzc : this.zzfrc) {
            if (!this.zzfqv.zzfsq.containsKey(zzc)) {
                this.zzfqv.zzfsq.put(zzc, new ConnectionResult(17, null));
            }
        }
    }

    private final void zzaig() {
        ArrayList<Future<?>> arrayList = this.zzfrk;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Future<?> future = arrayList.get(i);
            i++;
            future.cancel(true);
        }
        this.zzfrk.clear();
    }

    /* access modifiers changed from: public */
    private final Set<Scope> zzaih() {
        zzr zzr = this.zzfpx;
        if (zzr == null) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet(zzr.zzakv());
        Map<Api<?>, zzt> zzakx = this.zzfpx.zzakx();
        for (Api<?> api : zzakx.keySet()) {
            if (!this.zzfqv.zzfsq.containsKey(api.zzagf())) {
                hashSet.addAll(zzakx.get(api).zzehs);
            }
        }
        return hashSet;
    }

    /* access modifiers changed from: public */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0022, code lost:
        if ((r5.hasResolution() || r4.zzfqc.zzbp(r5.getErrorCode()) != null) != false) goto L_0x0024;
     */
    private final void zzb(ConnectionResult connectionResult, Api<?> api, boolean z) {
        int priority = api.zzagd().getPriority();
        boolean z2 = false;
        if (z) {
        }
        if (this.zzfql == null || priority < this.zzfqy) {
            z2 = true;
        }
        if (z2) {
            this.zzfql = connectionResult;
            this.zzfqy = priority;
        }
        this.zzfqv.zzfsq.put(api.zzagf(), connectionResult);
    }

    private final void zzbg(boolean z) {
        zzcxd zzcxd = this.zzfrd;
        if (zzcxd != null) {
            if (zzcxd.isConnected() && z) {
                this.zzfrd.zzbdb();
            }
            this.zzfrd.disconnect();
            this.zzfrh = null;
        }
    }

    /* access modifiers changed from: public */
    private final boolean zzbt(int i) {
        if (this.zzfqz == i) {
            return true;
        }
        Log.w("GoogleApiClientConnecting", this.zzfqv.zzfpi.zzaim());
        String valueOf = String.valueOf(this);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 23);
        sb.append("Unexpected callback in ");
        sb.append(valueOf);
        Log.w("GoogleApiClientConnecting", sb.toString());
        int i2 = this.zzfra;
        StringBuilder sb2 = new StringBuilder(33);
        sb2.append("mRemainingConnections=");
        sb2.append(i2);
        Log.w("GoogleApiClientConnecting", sb2.toString());
        String zzbu = zzbu(this.zzfqz);
        String zzbu2 = zzbu(i);
        StringBuilder sb3 = new StringBuilder(String.valueOf(zzbu).length() + 70 + String.valueOf(zzbu2).length());
        sb3.append("GoogleApiClient connecting is in step ");
        sb3.append(zzbu);
        sb3.append(" but received callback for step ");
        sb3.append(zzbu2);
        Log.wtf("GoogleApiClientConnecting", sb3.toString(), new Exception());
        zze(new ConnectionResult(8, null));
        return false;
    }

    private static String zzbu(int i) {
        return i != 0 ? i != 1 ? "UNKNOWN" : "STEP_GETTING_REMOTE_SERVICE" : "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
    }

    /* access modifiers changed from: public */
    private final boolean zzd(ConnectionResult connectionResult) {
        return this.zzfre && !connectionResult.hasResolution();
    }

    /* access modifiers changed from: public */
    private final void zze(ConnectionResult connectionResult) {
        zzaig();
        zzbg(!connectionResult.hasResolution());
        this.zzfqv.zzg(connectionResult);
        this.zzfqv.zzfsu.zzc(connectionResult);
    }

    @Override // com.google.android.gms.common.api.internal.zzbh
    public final void begin() {
        this.zzfqv.zzfsq.clear();
        this.zzfrf = false;
        this.zzfql = null;
        this.zzfqz = 0;
        this.zzfre = true;
        this.zzfrg = false;
        this.zzfri = false;
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (Api<?> api : this.zzfqa.keySet()) {
            Api.zze zze = this.zzfqv.zzfsb.get(api.zzagf());
            z |= api.zzagd().getPriority() == 1;
            boolean booleanValue = this.zzfqa.get(api).booleanValue();
            if (zze.zzaay()) {
                this.zzfrf = true;
                if (booleanValue) {
                    this.zzfrc.add(api.zzagf());
                } else {
                    this.zzfre = false;
                }
            }
            hashMap.put(zze, new zzaq(this, api, booleanValue));
        }
        if (z) {
            this.zzfrf = false;
        }
        if (this.zzfrf) {
            this.zzfpx.zzc(Integer.valueOf(System.identityHashCode(this.zzfqv.zzfpi)));
            zzax zzax = new zzax(this, null);
            Api.zza<? extends zzcxd, zzcxe> zza = this.zzfmz;
            Context context = this.mContext;
            Looper looper = this.zzfqv.zzfpi.getLooper();
            zzr zzr = this.zzfpx;
            this.zzfrd = (zzcxd) zza.zza(context, looper, zzr, zzr.zzalb(), zzax, zzax);
        }
        this.zzfra = this.zzfqv.zzfsb.size();
        this.zzfrk.add(zzbl.zzaip().submit(new zzar(this, hashMap)));
    }

    @Override // com.google.android.gms.common.api.internal.zzbh
    public final void connect() {
    }

    @Override // com.google.android.gms.common.api.internal.zzbh
    public final boolean disconnect() {
        zzaig();
        zzbg(true);
        this.zzfqv.zzg(null);
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.zzbh
    public final void onConnected(Bundle bundle) {
        if (zzbt(1)) {
            if (bundle != null) {
                this.zzfrb.putAll(bundle);
            }
            if (zzaic()) {
                zzaie();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzbh
    public final void onConnectionSuspended(int i) {
        zze(new ConnectionResult(8, null));
    }

    @Override // com.google.android.gms.common.api.internal.zzbh
    public final void zza(ConnectionResult connectionResult, Api<?> api, boolean z) {
        if (zzbt(1)) {
            zzb(connectionResult, api, z);
            if (zzaic()) {
                zzaie();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzbh
    public final <A extends Api.zzb, R extends Result, T extends zzm<R, A>> T zzd(T t) {
        this.zzfqv.zzfpi.zzfqg.add(t);
        return t;
    }

    @Override // com.google.android.gms.common.api.internal.zzbh
    public final <A extends Api.zzb, T extends zzm<? extends Result, A>> T zze(T t) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }
}
