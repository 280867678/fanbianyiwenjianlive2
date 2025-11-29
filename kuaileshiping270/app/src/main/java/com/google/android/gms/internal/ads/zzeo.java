package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.CheckResult;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes6.dex */
public final class zzeo<T> {
    public final zzdz zza;
    public final zzei zzb;
    public final zzem<T> zzc;
    public final CopyOnWriteArraySet<zzen<T>> zzd;
    public final ArrayDeque<Runnable> zze;
    public final ArrayDeque<Runnable> zzf;
    public boolean zzg;

    public zzeo(Looper looper, zzdz zzdzVar, zzem<T> zzemVar) {
        this(new CopyOnWriteArraySet(), looper, zzdzVar, zzemVar);
    }

    public static /* synthetic */ boolean zzg(zzeo zzeoVar, Message message) {
        Iterator<zzen<T>> it = zzeoVar.zzd.iterator();
        while (it.hasNext()) {
            it.next().zzb(zzeoVar.zzc);
            if (zzeoVar.zzb.zzf(0)) {
                return true;
            }
        }
        return true;
    }

    @CheckResult
    public final zzeo<T> zza(Looper looper, zzem<T> zzemVar) {
        return new zzeo<>(this.zzd, looper, this.zza, zzemVar);
    }

    public final void zzb(T t) {
        if (this.zzg) {
            return;
        }
        if (t != null) {
            this.zzd.add(new zzen<>(t));
            return;
        }
        throw null;
    }

    public final void zzc() {
        if (!this.zzf.isEmpty()) {
            if (!this.zzb.zzf(0)) {
                zzei zzeiVar = this.zzb;
                zzeiVar.zzj(zzeiVar.zza(0));
            }
            boolean isEmpty = this.zze.isEmpty();
            this.zze.addAll(this.zzf);
            this.zzf.clear();
            if (!(!isEmpty)) {
                while (!this.zze.isEmpty()) {
                    this.zze.peekFirst().run();
                    this.zze.removeFirst();
                }
            }
        }
    }

    public final void zzd(final int i, final zzel<T> zzelVar) {
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.zzd);
        this.zzf.add(new Runnable() { // from class: com.google.android.gms.internal.ads.zzek
            @Override // java.lang.Runnable
            public final void run() {
                CopyOnWriteArraySet copyOnWriteArraySet2 = copyOnWriteArraySet;
                int i2 = i;
                zzel zzelVar2 = zzelVar;
                Iterator it = copyOnWriteArraySet2.iterator();
                while (it.hasNext()) {
                    ((zzen) it.next()).zza(i2, zzelVar2);
                }
            }
        });
    }

    public final void zze() {
        Iterator<zzen<T>> it = this.zzd.iterator();
        while (it.hasNext()) {
            it.next().zzc(this.zzc);
        }
        this.zzd.clear();
        this.zzg = true;
    }

    public final void zzf(T t) {
        Iterator<zzen<T>> it = this.zzd.iterator();
        while (it.hasNext()) {
            zzen<T> next = it.next();
            if (next.zza.equals(t)) {
                next.zzc(this.zzc);
                this.zzd.remove(next);
            }
        }
    }

    public zzeo(CopyOnWriteArraySet<zzen<T>> copyOnWriteArraySet, Looper looper, zzdz zzdzVar, zzem<T> zzemVar) {
        this.zza = zzdzVar;
        this.zzd = copyOnWriteArraySet;
        this.zzc = zzemVar;
        this.zze = new ArrayDeque<>();
        this.zzf = new ArrayDeque<>();
        this.zzb = zzdzVar.zza(looper, new Handler.Callback() { // from class: com.google.android.gms.internal.ads.zzej
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                zzeo.zzg(zzeo.this, message);
                return true;
            }
        });
    }
}
