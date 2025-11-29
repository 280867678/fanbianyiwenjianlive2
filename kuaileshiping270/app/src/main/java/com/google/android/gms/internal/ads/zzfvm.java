package com.google.android.gms.internal.ads;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import javax.annotation.CheckForNull;

/* loaded from: classes6.dex */
public abstract class zzfvm<I, O, F, T> extends zzfwg<O> implements Runnable {
    public static final /* synthetic */ int zzc = 0;
    @CheckForNull
    public zzfxa<? extends I> zza;
    @CheckForNull
    public F zzb;

    public zzfvm(zzfxa<? extends I> zzfxaVar, F f) {
        if (zzfxaVar != null) {
            this.zza = zzfxaVar;
            if (f != null) {
                this.zzb = f;
                return;
            }
            throw null;
        }
        throw null;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        zzfxa<? extends I> zzfxaVar = this.zza;
        F f = this.zzb;
        boolean z = true;
        boolean isCancelled = isCancelled() | (zzfxaVar == null);
        if (f != null) {
            z = false;
        }
        if (!isCancelled && !z) {
            this.zza = null;
            if (zzfxaVar.isCancelled()) {
                zzu(zzfxaVar);
                return;
            }
            try {
                try {
                    Object zza = zza(f, zzfwq.zzp(zzfxaVar));
                    this.zzb = null;
                    zzb((zzfvm<I, O, F, T>) zza);
                } catch (Throwable th) {
                    try {
                        zzt(th);
                        this.zzb = null;
                    } catch (Throwable th2) {
                        this.zzb = null;
                        throw th2;
                    }
                }
            } catch (Error e) {
                zzt(e);
            } catch (CancellationException unused) {
                cancel(false);
            } catch (RuntimeException e2) {
                zzt(e2);
            } catch (ExecutionException e3) {
                zzt(e3.getCause());
            }
        }
    }

    public abstract T zza(F f, I i) throws Exception;

    public abstract void zzb(T t);

    @Override // com.google.android.gms.internal.ads.zzfvg
    @CheckForNull
    public final String zzd() {
        String str;
        zzfxa<? extends I> zzfxaVar = this.zza;
        F f = this.zzb;
        String zzd = super.zzd();
        if (zzfxaVar != null) {
            String obj = zzfxaVar.toString();
            StringBuilder sb = new StringBuilder(obj.length() + 16);
            sb.append("inputFuture=[");
            sb.append(obj);
            sb.append("], ");
            str = sb.toString();
        } else {
            str = "";
        }
        if (f != null) {
            String obj2 = f.toString();
            StringBuilder sb2 = new StringBuilder(str.length() + 11 + obj2.length());
            sb2.append(str);
            sb2.append("function=[");
            sb2.append(obj2);
            sb2.append("]");
            return sb2.toString();
        } else if (zzd != null) {
            return zzd.length() != 0 ? str.concat(zzd) : new String(str);
        } else {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfvg
    public final void zze() {
        zzq(this.zza);
        this.zza = null;
        this.zzb = null;
    }
}
