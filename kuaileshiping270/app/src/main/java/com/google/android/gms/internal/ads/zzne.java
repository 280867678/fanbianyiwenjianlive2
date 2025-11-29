package com.google.android.gms.internal.ads;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes6.dex */
public final class zzne {
    public final int zza;
    @Nullable
    public final zzpz zzb;
    public final CopyOnWriteArrayList<zznd> zzc;

    public zzne() {
        this(new CopyOnWriteArrayList(), 0, null);
    }

    public zzne(CopyOnWriteArrayList<zznd> copyOnWriteArrayList, int i, @Nullable zzpz zzpzVar) {
        this.zzc = copyOnWriteArrayList;
        this.zza = i;
        this.zzb = zzpzVar;
    }

    @CheckResult
    public final zzne zza(int i, @Nullable zzpz zzpzVar) {
        return new zzne(this.zzc, i, zzpzVar);
    }

    public final void zzb(Handler handler, zznf zznfVar) {
        this.zzc.add(new zznd(handler, zznfVar));
    }

    public final void zzc(zznf zznfVar) {
        Iterator<zznd> it = this.zzc.iterator();
        while (it.hasNext()) {
            zznd next = it.next();
            if (next.zzb == zznfVar) {
                this.zzc.remove(next);
            }
        }
    }
}
