package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes6.dex */
public final class zzfb {
    @Nullable
    public static zzfb zza;
    public final Handler zzb = new Handler(Looper.getMainLooper());
    public final CopyOnWriteArrayList<WeakReference<zztl>> zzc = new CopyOnWriteArrayList<>();
    public final Object zzd = new Object();
    @GuardedBy("networkTypeLock")
    public int zze = 0;

    public zzfb(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new zzey(this, null), intentFilter);
    }

    public static synchronized zzfb zzb(Context context) {
        zzfb zzfbVar;
        synchronized (zzfb.class) {
            if (zza == null) {
                zza = new zzfb(context);
            }
            zzfbVar = zza;
        }
        return zzfbVar;
    }

    public static /* synthetic */ void zzc(zzfb zzfbVar, int i) {
        synchronized (zzfbVar.zzd) {
            if (zzfbVar.zze != i) {
                zzfbVar.zze = i;
                Iterator<WeakReference<zztl>> it = zzfbVar.zzc.iterator();
                while (it.hasNext()) {
                    WeakReference<zztl> next = it.next();
                    zztl zztlVar = next.get();
                    if (zztlVar != null) {
                        zztlVar.zza.zzk(i);
                    } else {
                        zzfbVar.zzc.remove(next);
                    }
                }
            }
        }
    }

    public final int zza() {
        int i;
        synchronized (this.zzd) {
            i = this.zze;
        }
        return i;
    }

    public final void zzd(final zztl zztlVar) {
        Iterator<WeakReference<zztl>> it = this.zzc.iterator();
        while (it.hasNext()) {
            WeakReference<zztl> next = it.next();
            if (next.get() == null) {
                this.zzc.remove(next);
            }
        }
        this.zzc.add(new WeakReference<>(zztlVar));
        this.zzb.post(new Runnable(zztlVar, null) { // from class: com.google.android.gms.internal.ads.zzev
            public final /* synthetic */ zztl zzb;

            @Override // java.lang.Runnable
            public final void run() {
                zzfb zzfbVar = zzfb.this;
                zztl zztlVar2 = this.zzb;
                zztlVar2.zza.zzk(zzfbVar.zza());
            }
        });
    }
}
