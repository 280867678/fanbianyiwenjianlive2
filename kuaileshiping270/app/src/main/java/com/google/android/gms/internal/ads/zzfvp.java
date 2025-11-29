package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

/* loaded from: classes6.dex */
public abstract class zzfvp<InputT, OutputT> extends zzfvv<OutputT> {
    public static final Logger zza = Logger.getLogger(zzfvp.class.getName());
    @CheckForNull
    public zzfsn<? extends zzfxa<? extends InputT>> zzb;
    public final boolean zzc;
    public final boolean zzd;

    public zzfvp(zzfsn<? extends zzfxa<? extends InputT>> zzfsnVar, boolean z, boolean z2) {
        super(zzfsnVar.size());
        if (zzfsnVar != null) {
            this.zzb = zzfsnVar;
            this.zzc = z;
            this.zzd = z2;
            return;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzI(int i, Future<? extends InputT> future) {
        try {
            zzb(i, zzfwq.zzp(future));
        } catch (ExecutionException e) {
            zzK(e.getCause());
        } catch (Throwable th) {
            zzK(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzJ */
    public final void zzz(@CheckForNull zzfsn<? extends Future<? extends InputT>> zzfsnVar) {
        int zzC = zzC();
        int i = 0;
        zzfqg.zzg(zzC >= 0, "Less than 0 remaining futures");
        if (zzC == 0) {
            if (zzfsnVar != null) {
                zzfuu<? extends Future<? extends InputT>> zze = zzfsnVar.iterator();
                while (zze.hasNext()) {
                    Future<? extends InputT> next = zze.next();
                    if (!next.isCancelled()) {
                        zzI(i, next);
                    }
                    i++;
                }
            }
            zzH();
            zzw();
            zzA(2);
        }
    }

    private final void zzK(Throwable th) {
        if (th == null) {
            throw null;
        } else if (this.zzc && !zzt(th) && zzM(zzE(), th)) {
            zzL(th);
        } else if (th instanceof Error) {
            zzL(th);
        }
    }

    public static void zzL(Throwable th) {
        zza.logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFuture", "log", true != (th instanceof Error) ? "Got more than one input Future failure. Logging failures after the first" : "Input Future failed with Error", th);
    }

    public static boolean zzM(Set<Throwable> set, Throwable th) {
        while (th != null) {
            if (!set.add(th)) {
                return false;
            }
            th = th.getCause();
        }
        return true;
    }

    public void zzA(int i) {
        this.zzb = null;
    }

    @Override // com.google.android.gms.internal.ads.zzfvv
    public final void zza(Set<Throwable> set) {
        if (set == null) {
            throw null;
        } else if (!isCancelled()) {
            Throwable zzk = zzk();
            zzk.getClass();
            zzM(set, zzk);
        }
    }

    public abstract void zzb(int i, InputT inputt);

    @Override // com.google.android.gms.internal.ads.zzfvg
    @CheckForNull
    public final String zzd() {
        zzfsn<? extends zzfxa<? extends InputT>> zzfsnVar = this.zzb;
        return zzfsnVar != null ? "futures=".concat(zzfsnVar.toString()) : super.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzfvg
    public final void zze() {
        zzfsn<? extends zzfxa<? extends InputT>> zzfsnVar = this.zzb;
        boolean z = true;
        zzA(1);
        boolean isCancelled = isCancelled();
        if (zzfsnVar == null) {
            z = false;
        }
        if (z && isCancelled) {
            boolean zzv = zzv();
            zzfuu<? extends zzfxa<? extends InputT>> zze = zzfsnVar.iterator();
            while (zze.hasNext()) {
                zze.next().cancel(zzv);
            }
        }
    }

    public abstract void zzw();

    public final void zzx() {
        zzfsn<? extends zzfxa<? extends InputT>> zzfsnVar = this.zzb;
        zzfsnVar.getClass();
        if (zzfsnVar.isEmpty()) {
            zzw();
        } else if (this.zzc) {
            zzfuu<? extends zzfxa<? extends InputT>> zze = this.zzb.iterator();
            final int i = 0;
            while (zze.hasNext()) {
                final zzfxa<? extends InputT> next = zze.next();
                i++;
                next.zzc(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfvo
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzfvp.this.zzy(next, i);
                    }
                }, zzfwe.INSTANCE);
            }
        } else {
            final zzfsn<? extends zzfxa<? extends InputT>> zzfsnVar2 = this.zzd ? this.zzb : null;
            Runnable zzfvnVar = new Runnable() { // from class: com.google.android.gms.internal.ads.zzfvn
                @Override // java.lang.Runnable
                public final void run() {
                    zzfvp.this.zzz(zzfsnVar2);
                }
            };
            zzfuu<? extends zzfxa<? extends InputT>> zze2 = this.zzb.iterator();
            while (zze2.hasNext()) {
                zze2.next().zzc(zzfvnVar, zzfwe.INSTANCE);
            }
        }
    }

    public final /* synthetic */ void zzy(zzfxa zzfxaVar, int i) {
        try {
            if (zzfxaVar.isCancelled()) {
                this.zzb = null;
                cancel(false);
            } else {
                zzI(i, zzfxaVar);
            }
        } finally {
            zzz(null);
        }
    }
}
