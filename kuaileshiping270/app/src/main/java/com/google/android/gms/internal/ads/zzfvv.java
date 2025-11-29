package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzfvg;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

/* loaded from: classes6.dex */
public abstract class zzfvv<OutputT> extends zzfvg.zzi<OutputT> {
    public static final zzfvr zzaP;
    public static final Logger zzaQ = Logger.getLogger(zzfvv.class.getName());
    public volatile int remaining;
    @CheckForNull
    public volatile Set<Throwable> seenExceptions = null;

    static {
        Throwable th;
        zzfvr zzfvrVar;
        try {
            zzfvrVar = new zzfvs(AtomicReferenceFieldUpdater.newUpdater(zzfvv.class, Set.class, "seenExceptions"), AtomicIntegerFieldUpdater.newUpdater(zzfvv.class, "remaining"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            zzfvrVar = new zzfvu(null);
        }
        zzaP = zzfvrVar;
        if (th != null) {
            zzaQ.logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFutureState", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
    }

    public zzfvv(int i) {
        this.remaining = i;
    }

    public final int zzC() {
        return zzaP.zza(this);
    }

    public final Set<Throwable> zzE() {
        Set<Throwable> set = this.seenExceptions;
        if (set != null) {
            return set;
        }
        Set<Throwable> newSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        zza(newSetFromMap);
        zzaP.zzb(this, null, newSetFromMap);
        Set<Throwable> set2 = this.seenExceptions;
        set2.getClass();
        return set2;
    }

    public final void zzH() {
        this.seenExceptions = null;
    }

    public abstract void zza(Set<Throwable> set);
}
