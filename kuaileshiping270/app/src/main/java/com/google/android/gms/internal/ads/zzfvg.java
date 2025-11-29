package com.google.android.gms.internal.ads;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;
import sun.misc.Unsafe;

/* loaded from: classes6.dex */
public abstract class zzfvg<V> extends zzfxs implements zzfxa<V> {
    public static final boolean zzaO;
    public static final Logger zzaR;
    public static final zza zzaS;
    public static final Object zzaT;
    @CheckForNull
    public volatile zzd listeners;
    @CheckForNull
    public volatile Object value;
    @CheckForNull
    public volatile zzk waiters;

    /* loaded from: classes6.dex */
    public abstract class zza {
        public /* synthetic */ zza(zzfvf zzfvfVar) {
        }

        public abstract void zza(zzk zzkVar, @CheckForNull zzk zzkVar2);

        public abstract void zzb(zzk zzkVar, Thread thread);

        public abstract boolean zzc(zzfvg<?> zzfvgVar, @CheckForNull zzd zzdVar, zzd zzdVar2);

        public abstract boolean zzd(zzfvg<?> zzfvgVar, @CheckForNull Object obj, Object obj2);

        public abstract boolean zze(zzfvg<?> zzfvgVar, @CheckForNull zzk zzkVar, @CheckForNull zzk zzkVar2);
    }

    /* loaded from: classes6.dex */
    public final class zzb {
        @CheckForNull
        public static final zzb zza;
        @CheckForNull
        public static final zzb zzb;
        public final boolean zzc;
        @CheckForNull
        public final Throwable zzd;

        static {
            if (zzfvg.zzaO) {
                zzb = null;
                zza = null;
                return;
            }
            zzb = new zzb(false, null);
            zza = new zzb(true, null);
        }

        public zzb(boolean z, @CheckForNull Throwable th) {
            this.zzc = z;
            this.zzd = th;
        }
    }

    /* loaded from: classes6.dex */
    public final class zzc {
        public static final zzc zza = new zzc(new Throwable("Failure occurred while trying to finish a future.") { // from class: com.google.android.gms.internal.ads.zzfvg.zzc.1
            {
                super("Failure occurred while trying to finish a future.");
            }

            @Override // java.lang.Throwable
            public final synchronized Throwable fillInStackTrace() {
                return this;
            }
        });
        public final Throwable zzb;

        public zzc(Throwable th) {
            if (th != null) {
                this.zzb = th;
                return;
            }
            throw null;
        }
    }

    /* loaded from: classes6.dex */
    public final class zzd {
        public static final zzd zza = new zzd();
        @CheckForNull
        public zzd next;
        @CheckForNull
        public final Runnable zzb;
        @CheckForNull
        public final Executor zzc;

        public zzd() {
            this.zzb = null;
            this.zzc = null;
        }

        public zzd(Runnable runnable, Executor executor) {
            this.zzb = runnable;
            this.zzc = executor;
        }
    }

    /* loaded from: classes6.dex */
    public final class zze extends zza {
        public final AtomicReferenceFieldUpdater<zzk, Thread> zza;
        public final AtomicReferenceFieldUpdater<zzk, zzk> zzb;
        public final AtomicReferenceFieldUpdater<zzfvg, zzk> zzc;
        public final AtomicReferenceFieldUpdater<zzfvg, zzd> zzd;
        public final AtomicReferenceFieldUpdater<zzfvg, Object> zze;

        public zze(AtomicReferenceFieldUpdater<zzk, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<zzk, zzk> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<zzfvg, zzk> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<zzfvg, zzd> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<zzfvg, Object> atomicReferenceFieldUpdater5) {
            super(null);
            this.zza = atomicReferenceFieldUpdater;
            this.zzb = atomicReferenceFieldUpdater2;
            this.zzc = atomicReferenceFieldUpdater3;
            this.zzd = atomicReferenceFieldUpdater4;
            this.zze = atomicReferenceFieldUpdater5;
        }

        @Override // com.google.android.gms.internal.ads.zzfvg.zza
        public final void zza(zzk zzkVar, @CheckForNull zzk zzkVar2) {
            this.zzb.lazySet(zzkVar, zzkVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzfvg.zza
        public final void zzb(zzk zzkVar, Thread thread) {
            this.zza.lazySet(zzkVar, thread);
        }

        @Override // com.google.android.gms.internal.ads.zzfvg.zza
        public final boolean zzc(zzfvg<?> zzfvgVar, @CheckForNull zzd zzdVar, zzd zzdVar2) {
            return this.zzd.compareAndSet(zzfvgVar, zzdVar, zzdVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzfvg.zza
        public final boolean zzd(zzfvg<?> zzfvgVar, @CheckForNull Object obj, Object obj2) {
            return this.zze.compareAndSet(zzfvgVar, obj, obj2);
        }

        @Override // com.google.android.gms.internal.ads.zzfvg.zza
        public final boolean zze(zzfvg<?> zzfvgVar, @CheckForNull zzk zzkVar, @CheckForNull zzk zzkVar2) {
            return this.zzc.compareAndSet(zzfvgVar, zzkVar, zzkVar2);
        }
    }

    /* loaded from: classes6.dex */
    public final class zzf<V> implements Runnable {
        public final zzfvg<V> zza;
        public final zzfxa<? extends V> zzb;

        public zzf(zzfvg<V> zzfvgVar, zzfxa<? extends V> zzfxaVar) {
            this.zza = zzfvgVar;
            this.zzb = zzfxaVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.zza.value == this) {
                if (zzfvg.zzaS.zzd(this.zza, this, zzfvg.zza(this.zzb))) {
                    zzfvg.zzz(this.zza);
                }
            }
        }
    }

    /* loaded from: classes6.dex */
    public final class zzg extends zza {
        public zzg() {
            super(null);
        }

        public /* synthetic */ zzg(zzfvh zzfvhVar) {
            super(null);
        }

        @Override // com.google.android.gms.internal.ads.zzfvg.zza
        public final void zza(zzk zzkVar, @CheckForNull zzk zzkVar2) {
            zzkVar.next = zzkVar2;
        }

        @Override // com.google.android.gms.internal.ads.zzfvg.zza
        public final void zzb(zzk zzkVar, Thread thread) {
            zzkVar.thread = thread;
        }

        @Override // com.google.android.gms.internal.ads.zzfvg.zza
        public final boolean zzc(zzfvg<?> zzfvgVar, @CheckForNull zzd zzdVar, zzd zzdVar2) {
            synchronized (zzfvgVar) {
                if (zzfvgVar.listeners != zzdVar) {
                    return false;
                }
                zzfvgVar.listeners = zzdVar2;
                return true;
            }
        }

        @Override // com.google.android.gms.internal.ads.zzfvg.zza
        public final boolean zzd(zzfvg<?> zzfvgVar, @CheckForNull Object obj, Object obj2) {
            synchronized (zzfvgVar) {
                if (zzfvgVar.value != obj) {
                    return false;
                }
                zzfvgVar.value = obj2;
                return true;
            }
        }

        @Override // com.google.android.gms.internal.ads.zzfvg.zza
        public final boolean zze(zzfvg<?> zzfvgVar, @CheckForNull zzk zzkVar, @CheckForNull zzk zzkVar2) {
            synchronized (zzfvgVar) {
                if (zzfvgVar.waiters != zzkVar) {
                    return false;
                }
                zzfvgVar.waiters = zzkVar2;
                return true;
            }
        }
    }

    /* loaded from: classes6.dex */
    public interface zzh<V> extends zzfxa<V> {
    }

    /* loaded from: classes6.dex */
    public abstract class zzi<V> extends zzfvg<V> implements zzh<V> {
    }

    /* loaded from: classes6.dex */
    public final class zzj extends zza {
        public static final Unsafe zza;
        public static final long zzb;
        public static final long zzc;
        public static final long zzd;
        public static final long zze;
        public static final long zzf;

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e) {
                    throw new RuntimeException("Could not initialize intrinsics", e.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction<Unsafe>() { // from class: com.google.android.gms.internal.ads.zzfvg.zzj.1
                    public static final Unsafe zza() throws Exception {
                        Field[] declaredFields;
                        for (Field field : Unsafe.class.getDeclaredFields()) {
                            field.setAccessible(true);
                            Object obj = field.get(null);
                            if (Unsafe.class.isInstance(obj)) {
                                return (Unsafe) Unsafe.class.cast(obj);
                            }
                        }
                        throw new NoSuchFieldError("the Unsafe");
                    }

                    @Override // java.security.PrivilegedExceptionAction
                    public final /* bridge */ /* synthetic */ Unsafe run() throws Exception {
                        return zza();
                    }
                });
            }
            try {
                zzc = unsafe.objectFieldOffset(zzfvg.class.getDeclaredField("waiters"));
                zzb = unsafe.objectFieldOffset(zzfvg.class.getDeclaredField("listeners"));
                zzd = unsafe.objectFieldOffset(zzfvg.class.getDeclaredField(AppMeasurementSdk.ConditionalUserProperty.VALUE));
                zze = unsafe.objectFieldOffset(zzk.class.getDeclaredField("thread"));
                zzf = unsafe.objectFieldOffset(zzk.class.getDeclaredField("next"));
                zza = unsafe;
            } catch (Exception e2) {
                zzfqt.zzb(e2);
                throw new RuntimeException(e2);
            }
        }

        public zzj() {
            super(null);
        }

        public /* synthetic */ zzj(zzfvi zzfviVar) {
            super(null);
        }

        @Override // com.google.android.gms.internal.ads.zzfvg.zza
        public final void zza(zzk zzkVar, @CheckForNull zzk zzkVar2) {
            zza.putObject(zzkVar, zzf, zzkVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzfvg.zza
        public final void zzb(zzk zzkVar, Thread thread) {
            zza.putObject(zzkVar, zze, thread);
        }

        @Override // com.google.android.gms.internal.ads.zzfvg.zza
        public final boolean zzc(zzfvg<?> zzfvgVar, @CheckForNull zzd zzdVar, zzd zzdVar2) {
            return zza.compareAndSwapObject(zzfvgVar, zzb, zzdVar, zzdVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzfvg.zza
        public final boolean zzd(zzfvg<?> zzfvgVar, @CheckForNull Object obj, Object obj2) {
            return zza.compareAndSwapObject(zzfvgVar, zzd, obj, obj2);
        }

        @Override // com.google.android.gms.internal.ads.zzfvg.zza
        public final boolean zze(zzfvg<?> zzfvgVar, @CheckForNull zzk zzkVar, @CheckForNull zzk zzkVar2) {
            return zza.compareAndSwapObject(zzfvgVar, zzc, zzkVar, zzkVar2);
        }
    }

    /* loaded from: classes6.dex */
    public final class zzk {
        public static final zzk zza = new zzk(false);
        @CheckForNull
        public volatile zzk next;
        @CheckForNull
        public volatile Thread thread;

        public zzk() {
            zzfvg.zzaS.zzb(this, Thread.currentThread());
        }

        public zzk(boolean z) {
        }
    }

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        zza zzaVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        zzaO = z;
        zzaR = Logger.getLogger(zzfvg.class.getName());
        try {
            zzaVar = new zzj(null);
            th2 = null;
            th = null;
        } catch (Throwable th3) {
            try {
                th2 = th3;
                zzaVar = new zze(AtomicReferenceFieldUpdater.newUpdater(zzk.class, Thread.class, "thread"), AtomicReferenceFieldUpdater.newUpdater(zzk.class, zzk.class, "next"), AtomicReferenceFieldUpdater.newUpdater(zzfvg.class, zzk.class, "waiters"), AtomicReferenceFieldUpdater.newUpdater(zzfvg.class, zzd.class, "listeners"), AtomicReferenceFieldUpdater.newUpdater(zzfvg.class, Object.class, AppMeasurementSdk.ConditionalUserProperty.VALUE));
                th = null;
            } catch (Throwable th4) {
                th = th4;
                zzaVar = new zzg(null);
                th2 = th3;
            }
        }
        zzaS = zzaVar;
        if (th != null) {
            zzaR.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            zzaR.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        zzaT = new Object();
    }

    public static void zzA(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            Logger logger = zzaR;
            Level level = Level.SEVERE;
            String valueOf = String.valueOf(runnable);
            String valueOf2 = String.valueOf(executor);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 57 + String.valueOf(valueOf2).length());
            sb.append("RuntimeException while executing runnable ");
            sb.append(valueOf);
            sb.append(" with executor ");
            sb.append(valueOf2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "executeListener", sb.toString(), (Throwable) e);
        }
    }

    private final void zzB(zzk zzkVar) {
        zzkVar.thread = null;
        while (true) {
            zzk zzkVar2 = this.waiters;
            if (zzkVar2 != zzk.zza) {
                zzk zzkVar3 = null;
                while (zzkVar2 != null) {
                    zzk zzkVar4 = zzkVar2.next;
                    if (zzkVar2.thread != null) {
                        zzkVar3 = zzkVar2;
                    } else if (zzkVar3 != null) {
                        zzkVar3.next = zzkVar4;
                        if (zzkVar3.thread == null) {
                            break;
                        }
                    } else if (!zzaS.zze(this, zzkVar2, zzkVar4)) {
                        break;
                    }
                    zzkVar2 = zzkVar4;
                }
                return;
            }
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final V zzC(Object obj) throws ExecutionException {
        if (obj instanceof zzb) {
            Throwable th = ((zzb) obj).zzd;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        } else if (obj instanceof zzc) {
            throw new ExecutionException(((zzc) obj).zzb);
        } else if (obj == zzaT) {
            return null;
        } else {
            return obj;
        }
    }

    public static Object zza(zzfxa<?> zzfxaVar) {
        Throwable zzk2;
        if (zzfxaVar instanceof zzh) {
            Object obj = ((zzfvg) zzfxaVar).value;
            if (obj instanceof zzb) {
                zzb zzbVar = (zzb) obj;
                if (zzbVar.zzc) {
                    Throwable th = zzbVar.zzd;
                    obj = th != null ? new zzb(false, th) : zzb.zzb;
                }
            }
            obj.getClass();
            return obj;
        } else if ((zzfxaVar instanceof zzfxs) && (zzk2 = ((zzfxs) zzfxaVar).zzk()) != null) {
            return new zzc(zzk2);
        } else {
            boolean isCancelled = zzfxaVar.isCancelled();
            if ((!zzaO) && isCancelled) {
                zzb zzbVar2 = zzb.zzb;
                zzbVar2.getClass();
                return zzbVar2;
            }
            try {
                Object zzb2 = zzb(zzfxaVar);
                if (!isCancelled) {
                    return zzb2 == null ? zzaT : zzb2;
                }
                String valueOf = String.valueOf(zzfxaVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 84);
                sb.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
                sb.append(valueOf);
                return new zzb(false, new IllegalArgumentException(sb.toString()));
            } catch (CancellationException e) {
                if (isCancelled) {
                    return new zzb(false, e);
                }
                String valueOf2 = String.valueOf(zzfxaVar);
                String.valueOf(valueOf2).length();
                return new zzc(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(valueOf2)), e));
            } catch (ExecutionException e2) {
                if (!isCancelled) {
                    return new zzc(e2.getCause());
                }
                String valueOf3 = String.valueOf(zzfxaVar);
                String.valueOf(valueOf3).length();
                return new zzb(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(valueOf3)), e2));
            } catch (Throwable th2) {
                return new zzc(th2);
            }
        }
    }

    public static <V> V zzb(Future<V> future) throws ExecutionException {
        V v;
        boolean z = false;
        while (true) {
            try {
                v = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return v;
    }

    private final void zzw(StringBuilder sb) {
        try {
            Object zzb2 = zzb(this);
            sb.append("SUCCESS, result=[");
            if (zzb2 == null) {
                sb.append("null");
            } else if (zzb2 == this) {
                sb.append("this future");
            } else {
                sb.append(zzb2.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(zzb2)));
            }
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    private final void zzx(StringBuilder sb) {
        String str;
        int length = sb.length();
        sb.append("PENDING");
        Object obj = this.value;
        if (obj instanceof zzf) {
            sb.append(", setFuture=[");
            zzy(sb, ((zzf) obj).zzb);
            sb.append("]");
        } else {
            try {
                str = zzfqr.zza(zzd());
            } catch (RuntimeException | StackOverflowError e) {
                String valueOf = String.valueOf(e.getClass());
                String.valueOf(valueOf).length();
                str = "Exception thrown from implementation: ".concat(String.valueOf(valueOf));
            }
            if (str != null) {
                sb.append(", info=[");
                sb.append(str);
                sb.append("]");
            }
        }
        if (isDone()) {
            sb.delete(length, sb.length());
            zzw(sb);
        }
    }

    private final void zzy(StringBuilder sb, @CheckForNull Object obj) {
        try {
            if (obj == this) {
                sb.append("this future");
            } else {
                sb.append(obj);
            }
        } catch (RuntimeException | StackOverflowError e) {
            sb.append("Exception thrown from implementation: ");
            sb.append(e.getClass());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.google.android.gms.internal.ads.zzfvg$zza] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.google.android.gms.internal.ads.zzfvg<?>] */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.google.android.gms.internal.ads.zzfvg] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.google.android.gms.internal.ads.zzfvg<V>, com.google.android.gms.internal.ads.zzfvg] */
    public static void zzz(zzfvg<?> zzfvgVar) {
        zzd zzdVar;
        zzd zzdVar2;
        zzd zzdVar3 = null;
        while (true) {
            zzk zzkVar = ((zzfvg) zzfvgVar).waiters;
            if (zzaS.zze((zzfvg) zzfvgVar, zzkVar, zzk.zza)) {
                while (zzkVar != null) {
                    Thread thread = zzkVar.thread;
                    if (thread != null) {
                        zzkVar.thread = null;
                        LockSupport.unpark(thread);
                    }
                    zzkVar = zzkVar.next;
                }
                ((zzfvg) zzfvgVar).zze();
                do {
                    zzdVar = ((zzfvg) zzfvgVar).listeners;
                } while (!zzaS.zzc((zzfvg) zzfvgVar, zzdVar, zzd.zza));
                while (true) {
                    zzdVar2 = zzdVar3;
                    zzdVar3 = zzdVar;
                    if (zzdVar3 != null) {
                        zzdVar = zzdVar3.next;
                        zzdVar3.next = zzdVar2;
                    }
                }
                while (zzdVar2 != null) {
                    zzdVar3 = zzdVar2.next;
                    Runnable runnable = zzdVar2.zzb;
                    runnable.getClass();
                    if (runnable instanceof zzf) {
                        zzf zzfVar = (zzf) runnable;
                        zzfvgVar = zzfVar.zza;
                        if (zzfvgVar.value == zzfVar) {
                            if (zzaS.zzd(zzfvgVar, zzfVar, zza(zzfVar.zzb))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        Executor executor = zzdVar2.zzc;
                        executor.getClass();
                        zzA(runnable, executor);
                    }
                    zzdVar2 = zzdVar3;
                }
                return;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        zzb zzbVar;
        Object obj = this.value;
        if (!(obj == null) && !(obj instanceof zzf)) {
            return false;
        }
        if (zzaO) {
            zzbVar = new zzb(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                zzbVar = zzb.zza;
            } else {
                zzbVar = zzb.zzb;
            }
            zzbVar.getClass();
        }
        boolean z2 = false;
        zzfvg<V> zzfvgVar = this;
        while (true) {
            if (zzaS.zzd(zzfvgVar, obj, zzbVar)) {
                if (z) {
                    zzfvgVar.zzp();
                }
                zzz(zzfvgVar);
                if (!(obj instanceof zzf)) {
                    break;
                }
                zzfxa<? extends V> zzfxaVar = ((zzf) obj).zzb;
                if (!(zzfxaVar instanceof zzh)) {
                    zzfxaVar.cancel(z);
                    break;
                }
                zzfvgVar = (zzfvg) zzfxaVar;
                obj = zzfvgVar.value;
                if (!(obj == null) && !(obj instanceof zzf)) {
                    break;
                }
                z2 = true;
            } else {
                obj = zzfvgVar.value;
                if (!(obj instanceof zzf)) {
                    return z2;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
        java.util.concurrent.locks.LockSupport.park(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
        if (java.lang.Thread.interrupted() != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
        r0 = r6.value;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
        if (r0 == null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0041, code lost:
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0046, code lost:
        if ((r4 & (!(r0 instanceof com.google.android.gms.internal.ads.zzfvg.zzf))) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004c, code lost:
        return (V) zzC(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004d, code lost:
        zzB(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0055, code lost:
        throw new java.lang.InterruptedException();
     */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public V get() throws java.lang.InterruptedException, java.util.concurrent.ExecutionException {
        /*
            r6 = this;
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L66
            java.lang.Object r0 = r6.value
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Le
            r3 = 1
            goto Lf
        Le:
            r3 = 0
        Lf:
            boolean r4 = r0 instanceof com.google.android.gms.internal.ads.zzfvg.zzf
            r4 = r4 ^ r2
            r3 = r3 & r4
            if (r3 == 0) goto L1a
            java.lang.Object r0 = zzC(r0)
            return r0
        L1a:
            com.google.android.gms.internal.ads.zzfvg$zzk r0 = r6.waiters
            com.google.android.gms.internal.ads.zzfvg$zzk r3 = com.google.android.gms.internal.ads.zzfvg.zzk.zza
            if (r0 == r3) goto L5c
            com.google.android.gms.internal.ads.zzfvg$zzk r3 = new com.google.android.gms.internal.ads.zzfvg$zzk
            r3.<init>()
        L25:
            com.google.android.gms.internal.ads.zzfvg$zza r4 = com.google.android.gms.internal.ads.zzfvg.zzaS
            r4.zza(r3, r0)
            com.google.android.gms.internal.ads.zzfvg$zza r4 = com.google.android.gms.internal.ads.zzfvg.zzaS
            boolean r0 = r4.zze(r6, r0, r3)
            if (r0 == 0) goto L56
        L32:
            java.util.concurrent.locks.LockSupport.park(r6)
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L4d
            java.lang.Object r0 = r6.value
            if (r0 == 0) goto L41
            r4 = 1
            goto L42
        L41:
            r4 = 0
        L42:
            boolean r5 = r0 instanceof com.google.android.gms.internal.ads.zzfvg.zzf
            r5 = r5 ^ r2
            r4 = r4 & r5
            if (r4 == 0) goto L32
            java.lang.Object r0 = zzC(r0)
            return r0
        L4d:
            r6.zzB(r3)
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        L56:
            com.google.android.gms.internal.ads.zzfvg$zzk r0 = r6.waiters
            com.google.android.gms.internal.ads.zzfvg$zzk r4 = com.google.android.gms.internal.ads.zzfvg.zzk.zza
            if (r0 != r4) goto L25
        L5c:
            java.lang.Object r0 = r6.value
            r0.getClass()
            java.lang.Object r0 = zzC(r0)
            return r0
        L66:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfvg.get():java.lang.Object");
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.value instanceof zzb;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.value;
        return (!(obj instanceof zzf)) & (obj != null);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            zzw(sb);
        } else {
            zzx(sb);
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfxa
    public void zzc(Runnable runnable, Executor executor) {
        zzd zzdVar;
        zzfqg.zzc(runnable, "Runnable was null.");
        zzfqg.zzc(executor, "Executor was null.");
        if (isDone() || (zzdVar = this.listeners) == zzd.zza) {
            zzA(runnable, executor);
        }
        zzd zzdVar2 = new zzd(runnable, executor);
        do {
            zzdVar2.next = zzdVar;
            if (!zzaS.zzc(this, zzdVar, zzdVar2)) {
                zzdVar = this.listeners;
            } else {
                return;
            }
        } while (zzdVar != zzd.zza);
        zzA(runnable, executor);
    }

    @CheckForNull
    public String zzd() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
        StringBuilder sb = new StringBuilder(41);
        sb.append("remaining delay=[");
        sb.append(delay);
        sb.append(" ms]");
        return sb.toString();
    }

    public void zze() {
    }

    @Override // com.google.android.gms.internal.ads.zzfxs
    @CheckForNull
    public final Throwable zzk() {
        if (!(this instanceof zzh)) {
            return null;
        }
        Object obj = this.value;
        if (obj instanceof zzc) {
            return ((zzc) obj).zzb;
        }
        return null;
    }

    public void zzp() {
    }

    public final void zzq(@CheckForNull Future<?> future) {
        if ((future != null) && isCancelled()) {
            future.cancel(zzv());
        }
    }

    public boolean zzs(V v) {
        if (v == null) {
            v = (V) zzaT;
        }
        if (!zzaS.zzd(this, null, v)) {
            return false;
        }
        zzz(this);
        return true;
    }

    public boolean zzt(Throwable th) {
        if (th != null) {
            if (!zzaS.zzd(this, null, new zzc(th))) {
                return false;
            }
            zzz(this);
            return true;
        }
        throw null;
    }

    public final boolean zzu(zzfxa<? extends V> zzfxaVar) {
        zzc zzcVar;
        if (zzfxaVar != null) {
            Object obj = this.value;
            if (obj == null) {
                if (zzfxaVar.isDone()) {
                    if (!zzaS.zzd(this, null, zza(zzfxaVar))) {
                        return false;
                    }
                    zzz(this);
                    return true;
                }
                zzf zzfVar = new zzf(this, zzfxaVar);
                if (zzaS.zzd(this, null, zzfVar)) {
                    try {
                        zzfxaVar.zzc(zzfVar, zzfwe.INSTANCE);
                    } catch (Throwable th) {
                        try {
                            zzcVar = new zzc(th);
                        } catch (Throwable unused) {
                            zzcVar = zzc.zza;
                        }
                        zzaS.zzd(this, zzfVar, zzcVar);
                    }
                    return true;
                }
                obj = this.value;
            }
            if (obj instanceof zzb) {
                zzfxaVar.cancel(((zzb) obj).zzc);
            }
            return false;
        }
        throw null;
    }

    public final boolean zzv() {
        Object obj = this.value;
        return (obj instanceof zzb) && ((zzb) obj).zzc;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
        java.util.concurrent.locks.LockSupport.parkNanos(r18, java.lang.Math.min(r4, 2147483647999999999L));
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
        if (java.lang.Thread.interrupted() != false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0060, code lost:
        r4 = r18.value;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0062, code lost:
        if (r4 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006b, code lost:
        if ((r5 & (!(r4 instanceof com.google.android.gms.internal.ads.zzfvg.zzf))) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0071, code lost:
        return (V) zzC(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0072, code lost:
        r4 = r11 - java.lang.System.nanoTime();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007a, code lost:
        if (r4 >= 1000) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007c, code lost:
        zzB(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0080, code lost:
        zzB(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0088, code lost:
        throw new java.lang.InterruptedException();
     */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public V get(long r19, java.util.concurrent.TimeUnit r21) throws java.lang.InterruptedException, java.util.concurrent.TimeoutException, java.util.concurrent.ExecutionException {
        /*
            Method dump skipped, instructions count: 469
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfvg.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }
}
