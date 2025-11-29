package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.util.ArrayMap;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.zzbq;
import com.google.android.gms.common.internal.zzr;
import com.google.android.gms.common.zzf;
import com.google.android.gms.internal.zzcxd;
import com.google.android.gms.internal.zzcxe;
import com.microsoft.appcenter.Constants;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupFlag;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;

/* access modifiers changed from: package-private */
public final class zzv implements zzcc {
    private final Context mContext;
    private final Looper zzall;
    private final zzba zzfpi;
    private final zzbi zzfpj;
    private final zzbi zzfpk;
    private final Map<Api.zzc<?>, zzbi> zzfpl;
    private final Set<zzcu> zzfpm = Collections.newSetFromMap(new WeakHashMap());
    private final Api.zze zzfpn;
    private Bundle zzfpo;
    private ConnectionResult zzfpp = null;
    private ConnectionResult zzfpq = null;
    private boolean zzfpr = false;
    private final Lock zzfps;
    private int zzfpt = 0;

    private zzv(Context context, zzba zzba, Lock lock, Looper looper, zzf zzf, Map<Api.zzc<?>, Api.zze> map, Map<Api.zzc<?>, Api.zze> map2, zzr zzr, Api.zza<? extends zzcxd, zzcxe> zza, Api.zze zze, ArrayList<zzt> arrayList, ArrayList<zzt> arrayList2, Map<Api<?>, Boolean> map3, Map<Api<?>, Boolean> map4) {
        this.mContext = context;
        this.zzfpi = zzba;
        this.zzfps = lock;
        this.zzall = looper;
        this.zzfpn = zze;
        this.zzfpj = new zzbi(context, this.zzfpi, lock, looper, zzf, map2, null, map4, null, arrayList2, new zzx(this, null));
        this.zzfpk = new zzbi(context, this.zzfpi, lock, looper, zzf, map, zzr, map3, zza, arrayList, new zzy(this, null));
        ArrayMap arrayMap = new ArrayMap();
        for (Api.zzc<?> zzc : map2.keySet()) {
            arrayMap.put(zzc, this.zzfpj);
        }
        for (Api.zzc<?> zzc2 : map.keySet()) {
            arrayMap.put(zzc2, this.zzfpk);
        }
        this.zzfpl = Collections.unmodifiableMap(arrayMap);
    }

    public static zzv zza(Context context, zzba zzba, Lock lock, Looper looper, zzf zzf, Map<Api.zzc<?>, Api.zze> map, zzr zzr, Map<Api<?>, Boolean> map2, Api.zza<? extends zzcxd, zzcxe> zza, ArrayList<zzt> arrayList) {
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = new ArrayMap();
        Api.zze zze = null;
        for (Map.Entry<Api.zzc<?>, Api.zze> entry : map.entrySet()) {
            Api.zze value = entry.getValue();
            if (value.zzabj()) {
                zze = value;
            }
            if (value.zzaay()) {
                arrayMap.put(entry.getKey(), value);
            } else {
                arrayMap2.put(entry.getKey(), value);
            }
        }
        zzbq.zza(!arrayMap.isEmpty(), "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
        ArrayMap arrayMap3 = new ArrayMap();
        ArrayMap arrayMap4 = new ArrayMap();
        for (Api<?> api : map2.keySet()) {
            Api.zzc<?> zzagf = api.zzagf();
            if (arrayMap.containsKey(zzagf)) {
                arrayMap3.put(api, map2.get(api));
            } else if (arrayMap2.containsKey(zzagf)) {
                arrayMap4.put(api, map2.get(api));
            } else {
                throw new IllegalStateException("Each API in the isOptionalMap must have a corresponding client in the clients map.");
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList<zzt> arrayList4 = arrayList;
        int size = arrayList4.size();
        int i = 0;
        while (i < size) {
            zzt zzt = arrayList4.get(i);
            i++;
            zzt zzt2 = zzt;
            if (arrayMap3.containsKey(zzt2.zzfin)) {
                arrayList2.add(zzt2);
            } else if (arrayMap4.containsKey(zzt2.zzfin)) {
                arrayList3.add(zzt2);
            } else {
                throw new IllegalStateException("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
            }
        }
        return new zzv(context, zzba, lock, looper, zzf, arrayMap, arrayMap2, zzr, zza, zze, arrayList2, arrayList3, arrayMap3, arrayMap4);
    }

    private final void zza(ConnectionResult connectionResult) {
        int i = this.zzfpt;
        if (i != 1) {
            if (i != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.zzfpt = 0;
            }
            this.zzfpi.zzc(connectionResult);
        }
        zzahm();
        this.zzfpt = 0;
    }

    /* access modifiers changed from: private */
    public final void zzahl() {
        if (zzb(this.zzfpp)) {
            if (zzb(this.zzfpq) || zzahn()) {
                int i = this.zzfpt;
                if (i != 1) {
                    if (i != 2) {
                        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                        this.zzfpt = 0;
                        return;
                    }
                    this.zzfpi.zzj(this.zzfpo);
                }
                zzahm();
                this.zzfpt = 0;
                return;
            }
            ConnectionResult connectionResult = this.zzfpq;
            if (connectionResult == null) {
                return;
            }
            if (this.zzfpt == 1) {
                zzahm();
                return;
            }
            zza(connectionResult);
            this.zzfpj.disconnect();
        } else if (this.zzfpp == null || !zzb(this.zzfpq)) {
            ConnectionResult connectionResult2 = this.zzfpp;
            if (connectionResult2 != null && this.zzfpq != null) {
                if (this.zzfpk.zzfst < this.zzfpj.zzfst) {
                    connectionResult2 = this.zzfpq;
                }
                zza(connectionResult2);
            }
        } else {
            this.zzfpk.disconnect();
            zza(this.zzfpp);
        }
    }

    private final void zzahm() {
        for (zzcu zzcu : this.zzfpm) {
            zzcu.zzabi();
        }
        this.zzfpm.clear();
    }

    private final boolean zzahn() {
        ConnectionResult connectionResult = this.zzfpq;
        return connectionResult != null && connectionResult.getErrorCode() == 4;
    }

    @Nullable
    private final PendingIntent zzaho() {
        if (this.zzfpn == null) {
            return null;
        }
        return PendingIntent.getActivity(this.mContext, System.identityHashCode(this.zzfpi), this.zzfpn.getSignInIntent(), BasePopupFlag.TOUCHABLE);
    }

    private static boolean zzb(ConnectionResult connectionResult) {
        return connectionResult != null && connectionResult.isSuccess();
    }

    /* access modifiers changed from: private */
    public final void zze(int i, boolean z) {
        this.zzfpi.zzf(i, z);
        this.zzfpq = null;
        this.zzfpp = null;
    }

    private final boolean zzf(zzm<? extends Result, ? extends Api.zzb> zzm) {
        Api.zzc<? extends Api.zzb> zzagf = zzm.zzagf();
        zzbq.checkArgument(this.zzfpl.containsKey(zzagf), "GoogleApiClient is not configured to use the API required for this call.");
        return this.zzfpl.get(zzagf).equals(this.zzfpk);
    }

    /* access modifiers changed from: private */
    public final void zzi(Bundle bundle) {
        Bundle bundle2 = this.zzfpo;
        if (bundle2 == null) {
            this.zzfpo = bundle;
        } else if (bundle != null) {
            bundle2.putAll(bundle);
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    public final ConnectionResult blockingConnect() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    public final ConnectionResult blockingConnect(long j, @NonNull TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    public final void connect() {
        this.zzfpt = 2;
        this.zzfpr = false;
        this.zzfpq = null;
        this.zzfpp = null;
        this.zzfpj.connect();
        this.zzfpk.connect();
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    public final void disconnect() {
        this.zzfpq = null;
        this.zzfpp = null;
        this.zzfpt = 0;
        this.zzfpj.disconnect();
        this.zzfpk.disconnect();
        zzahm();
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(Constants.COMMON_SCHEMA_PREFIX_SEPARATOR);
        this.zzfpk.dump(String.valueOf(str).concat(ConstantUtils.PLACEHOLDER_STR_TWO), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(Constants.COMMON_SCHEMA_PREFIX_SEPARATOR);
        this.zzfpj.dump(String.valueOf(str).concat(ConstantUtils.PLACEHOLDER_STR_TWO), fileDescriptor, printWriter, strArr);
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    @Nullable
    public final ConnectionResult getConnectionResult(@NonNull Api<?> api) {
        return this.zzfpl.get(api.zzagf()).equals(this.zzfpk) ? zzahn() ? new ConnectionResult(4, zzaho()) : this.zzfpk.getConnectionResult(api) : this.zzfpj.getConnectionResult(api);
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    public final boolean isConnected() {
        this.zzfps.lock();
        try {
            boolean z = true;
            if (!this.zzfpj.isConnected() || (!this.zzfpk.isConnected() && !zzahn() && this.zzfpt != 1)) {
                z = false;
            }
            return z;
        } finally {
            this.zzfps.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    public final boolean isConnecting() {
        this.zzfps.lock();
        try {
            return this.zzfpt == 2;
        } finally {
            this.zzfps.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    public final boolean zza(zzcu zzcu) {
        this.zzfps.lock();
        try {
            if ((isConnecting() || isConnected()) && !this.zzfpk.isConnected()) {
                this.zzfpm.add(zzcu);
                if (this.zzfpt == 0) {
                    this.zzfpt = 1;
                }
                this.zzfpq = null;
                this.zzfpk.connect();
                return true;
            }
            this.zzfps.unlock();
            return false;
        } finally {
            this.zzfps.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    public final void zzags() {
        this.zzfps.lock();
        try {
            boolean isConnecting = isConnecting();
            this.zzfpk.disconnect();
            this.zzfpq = new ConnectionResult(4);
            if (isConnecting) {
                new Handler(this.zzall).post(new zzw(this));
            } else {
                zzahm();
            }
        } finally {
            this.zzfps.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    public final void zzahk() {
        this.zzfpj.zzahk();
        this.zzfpk.zzahk();
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    public final <A extends Api.zzb, R extends Result, T extends zzm<R, A>> T zzd(@NonNull T t) {
        if (!zzf(t)) {
            return (T) this.zzfpj.zzd(t);
        }
        if (!zzahn()) {
            return (T) this.zzfpk.zzd(t);
        }
        t.zzu(new Status(4, null, zzaho()));
        return t;
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    public final <A extends Api.zzb, T extends zzm<? extends Result, A>> T zze(@NonNull T t) {
        if (!zzf(t)) {
            return (T) this.zzfpj.zze(t);
        }
        if (!zzahn()) {
            return (T) this.zzfpk.zze(t);
        }
        t.zzu(new Status(4, null, zzaho()));
        return t;
    }
}
