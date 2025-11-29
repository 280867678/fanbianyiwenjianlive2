package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.util.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.zzr;
import com.google.android.gms.common.internal.zzt;
import com.google.android.gms.common.zzf;
import com.google.android.gms.internal.zzbha;
import com.google.android.gms.internal.zzcxd;
import com.google.android.gms.internal.zzcxe;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

public final class zzaa implements zzcc {
    private final Looper zzall;
    private final zzbm zzfmi;
    private final Lock zzfps;
    private final zzr zzfpx;
    private final Map<Api.zzc<?>, zzz<?>> zzfpy = new HashMap();
    private final Map<Api.zzc<?>, zzz<?>> zzfpz = new HashMap();
    private final Map<Api<?>, Boolean> zzfqa;
    private final zzba zzfqb;
    private final zzf zzfqc;
    private final Condition zzfqd;
    private final boolean zzfqe;
    private final boolean zzfqf;
    private final Queue<zzm<?, ?>> zzfqg = new LinkedList();
    private boolean zzfqh;
    private Map<zzh<?>, ConnectionResult> zzfqi;
    private Map<zzh<?>, ConnectionResult> zzfqj;
    private zzad zzfqk;
    private ConnectionResult zzfql;

    public zzaa(Context context, Lock lock, Looper looper, zzf zzf, Map<Api.zzc<?>, Api.zze> map, zzr zzr, Map<Api<?>, Boolean> map2, Api.zza<? extends zzcxd, zzcxe> zza, ArrayList<zzt> arrayList, zzba zzba, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        this.zzfps = lock;
        this.zzall = looper;
        this.zzfqd = lock.newCondition();
        this.zzfqc = zzf;
        this.zzfqb = zzba;
        this.zzfqa = map2;
        this.zzfpx = zzr;
        this.zzfqe = z;
        HashMap hashMap = new HashMap();
        for (Api<?> api : map2.keySet()) {
            hashMap.put(api.zzagf(), api);
        }
        HashMap hashMap2 = new HashMap();
        ArrayList<zzt> arrayList2 = arrayList;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            zzt zzt = arrayList2.get(i);
            i++;
            zzt zzt2 = zzt;
            hashMap2.put(zzt2.zzfin, zzt2);
        }
        boolean z5 = true;
        boolean z6 = false;
        boolean z7 = true;
        boolean z8 = false;
        for (Map.Entry<Api.zzc<?>, Api.zze> entry : map.entrySet()) {
            Api api2 = (Api) hashMap.get(entry.getKey());
            Api.zze value = entry.getValue();
            if (value.zzagg()) {
                if (!this.zzfqa.get(api2).booleanValue()) {
                    z3 = z7;
                    z4 = true;
                } else {
                    z3 = z7;
                    z4 = z8;
                }
                z2 = true;
            } else {
                z2 = z6;
                z4 = z8;
                z3 = false;
            }
            zzz<?> zzz = new zzz<>(context, api2, looper, value, (zzt) hashMap2.get(api2), zzr, zza);
            this.zzfpy.put(entry.getKey(), zzz);
            if (value.zzaay()) {
                this.zzfpz.put(entry.getKey(), zzz);
            }
            z8 = z4;
            z7 = z3;
            z6 = z2;
        }
        this.zzfqf = (!z6 || z7 || z8) ? false : z5;
        this.zzfmi = zzbm.zzaiq();
    }

    /* access modifiers changed from: private */
    public final boolean zza(zzz<?> zzz, ConnectionResult connectionResult) {
        return !connectionResult.isSuccess() && !connectionResult.hasResolution() && this.zzfqa.get(zzz.zzagl()).booleanValue() && zzz.zzahp().zzagg() && this.zzfqc.isUserResolvableError(connectionResult.getErrorCode());
    }

    private final boolean zzahq() {
        this.zzfps.lock();
        try {
            if (this.zzfqh) {
                if (this.zzfqe) {
                    for (Api.zzc<?> zzc : this.zzfpz.keySet()) {
                        ConnectionResult zzb = zzb(zzc);
                        if (zzb != null) {
                            if (!zzb.isSuccess()) {
                            }
                        }
                    }
                    this.zzfps.unlock();
                    return true;
                }
            }
            return false;
        } finally {
            this.zzfps.unlock();
        }
    }

    /* access modifiers changed from: private */
    public final void zzahr() {
        Set<Scope> hashSet;
        zzba zzba;
        zzr zzr = this.zzfpx;
        if (zzr == null) {
            zzba = this.zzfqb;
            hashSet = Collections.emptySet();
        } else {
            hashSet = new HashSet<>(zzr.zzakv());
            Map<Api<?>, zzt> zzakx = this.zzfpx.zzakx();
            for (Api<?> api : zzakx.keySet()) {
                ConnectionResult connectionResult = getConnectionResult(api);
                if (connectionResult != null && connectionResult.isSuccess()) {
                    hashSet.addAll(zzakx.get(api).zzehs);
                }
            }
            zzba = this.zzfqb;
        }
        zzba.zzfsc = hashSet;
    }

    /* access modifiers changed from: private */
    public final void zzahs() {
        while (!this.zzfqg.isEmpty()) {
            zze(this.zzfqg.remove());
        }
        this.zzfqb.zzj(null);
    }

    /* access modifiers changed from: private */
    @Nullable
    public final ConnectionResult zzaht() {
        ConnectionResult connectionResult = null;
        ConnectionResult connectionResult2 = null;
        int i = 0;
        int i2 = 0;
        for (zzz<?> zzz : this.zzfpy.values()) {
            Api<?> zzagl = zzz.zzagl();
            ConnectionResult connectionResult3 = this.zzfqi.get(zzz.zzagn());
            if (!connectionResult3.isSuccess() && (!this.zzfqa.get(zzagl).booleanValue() || connectionResult3.hasResolution() || this.zzfqc.isUserResolvableError(connectionResult3.getErrorCode()))) {
                if (connectionResult3.getErrorCode() != 4 || !this.zzfqe) {
                    int priority = zzagl.zzagd().getPriority();
                    if (connectionResult == null || i > priority) {
                        connectionResult = connectionResult3;
                        i = priority;
                    }
                } else {
                    int priority2 = zzagl.zzagd().getPriority();
                    if (connectionResult2 == null || i2 > priority2) {
                        connectionResult2 = connectionResult3;
                        i2 = priority2;
                    }
                }
            }
        }
        return (connectionResult == null || connectionResult2 == null || i <= i2) ? connectionResult : connectionResult2;
    }

    @Nullable
    private final ConnectionResult zzb(@NonNull Api.zzc<?> zzc) {
        this.zzfps.lock();
        try {
            zzz<?> zzz = this.zzfpy.get(zzc);
            if (this.zzfqi != null && zzz != null) {
                return this.zzfqi.get(zzz.zzagn());
            }
            this.zzfps.unlock();
            return null;
        } finally {
            this.zzfps.unlock();
        }
    }

    private final <T extends zzm<? extends Result, ? extends Api.zzb>> boolean zzg(@NonNull T t) {
        Api.zzc<?> zzagf = t.zzagf();
        ConnectionResult zzb = zzb(zzagf);
        if (zzb == null || zzb.getErrorCode() != 4) {
            return false;
        }
        t.zzu(new Status(4, null, this.zzfmi.zza(this.zzfpy.get(zzagf).zzagn(), System.identityHashCode(this.zzfqb))));
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    public final ConnectionResult blockingConnect() {
        connect();
        while (isConnecting()) {
            try {
                this.zzfqd.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
        }
        if (isConnected()) {
            return ConnectionResult.zzfkr;
        }
        ConnectionResult connectionResult = this.zzfql;
        return connectionResult != null ? connectionResult : new ConnectionResult(13, null);
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    public final ConnectionResult blockingConnect(long j, TimeUnit timeUnit) {
        connect();
        long nanos = timeUnit.toNanos(j);
        while (isConnecting()) {
            if (nanos <= 0) {
                try {
                    disconnect();
                    return new ConnectionResult(14, null);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return new ConnectionResult(15, null);
                }
            } else {
                nanos = this.zzfqd.awaitNanos(nanos);
            }
        }
        if (isConnected()) {
            return ConnectionResult.zzfkr;
        }
        ConnectionResult connectionResult = this.zzfql;
        return connectionResult != null ? connectionResult : new ConnectionResult(13, null);
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    public final void connect() {
        this.zzfps.lock();
        try {
            if (!this.zzfqh) {
                this.zzfqh = true;
                this.zzfqi = null;
                this.zzfqj = null;
                this.zzfqk = null;
                this.zzfql = null;
                this.zzfmi.zzagz();
                this.zzfmi.zza(this.zzfpy.values()).addOnCompleteListener(new zzbha(this.zzall), new zzac(this));
            }
        } finally {
            this.zzfps.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    public final void disconnect() {
        this.zzfps.lock();
        try {
            this.zzfqh = false;
            this.zzfqi = null;
            this.zzfqj = null;
            if (this.zzfqk != null) {
                this.zzfqk.cancel();
                this.zzfqk = null;
            }
            this.zzfql = null;
            while (!this.zzfqg.isEmpty()) {
                zzm<?, ?> remove = this.zzfqg.remove();
                remove.zza((zzdm) null);
                remove.cancel();
            }
            this.zzfqd.signalAll();
        } finally {
            this.zzfps.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    @Nullable
    public final ConnectionResult getConnectionResult(@NonNull Api<?> api) {
        return zzb(api.zzagf());
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    public final boolean isConnected() {
        this.zzfps.lock();
        try {
            return this.zzfqi != null && this.zzfql == null;
        } finally {
            this.zzfps.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    public final boolean isConnecting() {
        this.zzfps.lock();
        try {
            return this.zzfqi == null && this.zzfqh;
        } finally {
            this.zzfps.unlock();
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // com.google.android.gms.common.api.internal.zzcc
    public final boolean zza(zzcu zzcu) {
        this.zzfps.lock();
        try {
            if (!this.zzfqh || zzahq()) {
                this.zzfps.unlock();
                return false;
            }
            this.zzfmi.zzagz();
            this.zzfqk = new zzad(this, zzcu);
            this.zzfmi.zza(this.zzfpz.values()).addOnCompleteListener(new zzbha(this.zzall), this.zzfqk);
            this.zzfps.unlock();
            return true;
        } catch (Throwable th) {
            this.zzfps.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    public final void zzags() {
        this.zzfps.lock();
        try {
            this.zzfmi.zzags();
            if (this.zzfqk != null) {
                this.zzfqk.cancel();
                this.zzfqk = null;
            }
            if (this.zzfqj == null) {
                this.zzfqj = new ArrayMap(this.zzfpz.size());
            }
            ConnectionResult connectionResult = new ConnectionResult(4);
            for (zzz<?> zzz : this.zzfpz.values()) {
                this.zzfqj.put(zzz.zzagn(), connectionResult);
            }
            if (this.zzfqi != null) {
                this.zzfqi.putAll(this.zzfqj);
            }
        } finally {
            this.zzfps.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    public final void zzahk() {
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    public final <A extends Api.zzb, R extends Result, T extends zzm<R, A>> T zzd(@NonNull T t) {
        if (this.zzfqe && zzg(t)) {
            return t;
        }
        if (!isConnected()) {
            this.zzfqg.add(t);
            return t;
        }
        this.zzfqb.zzfsh.zzb(t);
        return (T) this.zzfpy.get(t.zzagf()).zza(t);
    }

    @Override // com.google.android.gms.common.api.internal.zzcc
    public final <A extends Api.zzb, T extends zzm<? extends Result, A>> T zze(@NonNull T t) {
        Api.zzc<A> zzagf = t.zzagf();
        if (this.zzfqe && zzg(t)) {
            return t;
        }
        this.zzfqb.zzfsh.zzb(t);
        return (T) this.zzfpy.get(zzagf).zzb(t);
    }
}
