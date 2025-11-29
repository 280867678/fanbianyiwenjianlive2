package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.util.concurrent.internal.InternalFutureFailureAccess;
import com.google.common.util.concurrent.internal.InternalFutures;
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
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: classes2.dex */
public abstract class AbstractFuture<V> extends InternalFutureFailureAccess implements ListenableFuture<V> {

    /* renamed from: a */
    public static final boolean f26397a = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: b */
    public static final Logger f26398b = Logger.getLogger(AbstractFuture.class.getName());

    /* renamed from: c */
    public static final AtomicHelper f26399c;

    /* renamed from: d */
    public static final Object f26400d;

    /* renamed from: e */
    public volatile Object f26401e;

    /* renamed from: f */
    public volatile Listener f26402f;

    /* renamed from: g */
    public volatile Waiter f26403g;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static abstract class AtomicHelper {
        public AtomicHelper() {
        }

        /* renamed from: a */
        public abstract void mo16916a(Waiter waiter, Waiter waiter2);

        /* renamed from: a */
        public abstract void mo16915a(Waiter waiter, Thread thread);

        /* renamed from: a */
        public abstract boolean mo16914a(AbstractFuture<?> abstractFuture, Listener listener, Listener listener2);

        /* renamed from: a */
        public abstract boolean mo16913a(AbstractFuture<?> abstractFuture, Waiter waiter, Waiter waiter2);

        /* renamed from: a */
        public abstract boolean mo16912a(AbstractFuture<?> abstractFuture, Object obj, Object obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class Cancellation {

        /* renamed from: a */
        public static final Cancellation f26404a;

        /* renamed from: b */
        public static final Cancellation f26405b;

        /* renamed from: c */
        public final boolean f26406c;

        /* renamed from: d */
        public final Throwable f26407d;

        static {
            if (AbstractFuture.f26397a) {
                f26405b = null;
                f26404a = null;
                return;
            }
            f26405b = new Cancellation(false, null);
            f26404a = new Cancellation(true, null);
        }

        public Cancellation(boolean z, Throwable th) {
            this.f26406c = z;
            this.f26407d = th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class Failure {

        /* renamed from: a */
        public static final Failure f26408a = new Failure(new Throwable("Failure occurred while trying to finish a future.") { // from class: com.google.common.util.concurrent.AbstractFuture.Failure.1
            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        });

        /* renamed from: b */
        public final Throwable f26409b;

        public Failure(Throwable th) {
            Preconditions.m19035a(th);
            this.f26409b = th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class Listener {

        /* renamed from: a */
        public static final Listener f26410a = new Listener(null, null);

        /* renamed from: b */
        public final Runnable f26411b;

        /* renamed from: c */
        public final Executor f26412c;

        /* renamed from: d */
        public Listener f26413d;

        public Listener(Runnable runnable, Executor executor) {
            this.f26411b = runnable;
            this.f26412c = executor;
        }
    }

    /* loaded from: classes2.dex */
    private static final class SafeAtomicHelper extends AtomicHelper {

        /* renamed from: a */
        public final AtomicReferenceFieldUpdater<Waiter, Thread> f26414a;

        /* renamed from: b */
        public final AtomicReferenceFieldUpdater<Waiter, Waiter> f26415b;

        /* renamed from: c */
        public final AtomicReferenceFieldUpdater<AbstractFuture, Waiter> f26416c;

        /* renamed from: d */
        public final AtomicReferenceFieldUpdater<AbstractFuture, Listener> f26417d;

        /* renamed from: e */
        public final AtomicReferenceFieldUpdater<AbstractFuture, Object> f26418e;

        public SafeAtomicHelper(AtomicReferenceFieldUpdater<Waiter, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<Waiter, Waiter> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<AbstractFuture, Waiter> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<AbstractFuture, Listener> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<AbstractFuture, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f26414a = atomicReferenceFieldUpdater;
            this.f26415b = atomicReferenceFieldUpdater2;
            this.f26416c = atomicReferenceFieldUpdater3;
            this.f26417d = atomicReferenceFieldUpdater4;
            this.f26418e = atomicReferenceFieldUpdater5;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* renamed from: a */
        public void mo16915a(Waiter waiter, Thread thread) {
            this.f26414a.lazySet(waiter, thread);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* renamed from: a */
        public void mo16916a(Waiter waiter, Waiter waiter2) {
            this.f26415b.lazySet(waiter, waiter2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* renamed from: a */
        public boolean mo16913a(AbstractFuture<?> abstractFuture, Waiter waiter, Waiter waiter2) {
            return this.f26416c.compareAndSet(abstractFuture, waiter, waiter2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* renamed from: a */
        public boolean mo16914a(AbstractFuture<?> abstractFuture, Listener listener, Listener listener2) {
            return this.f26417d.compareAndSet(abstractFuture, listener, listener2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* renamed from: a */
        public boolean mo16912a(AbstractFuture<?> abstractFuture, Object obj, Object obj2) {
            return this.f26418e.compareAndSet(abstractFuture, obj, obj2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class SetFuture<V> implements Runnable {

        /* renamed from: a */
        public final AbstractFuture<V> f26419a;

        /* renamed from: b */
        public final ListenableFuture<? extends V> f26420b;

        public SetFuture(AbstractFuture<V> abstractFuture, ListenableFuture<? extends V> listenableFuture) {
            this.f26419a = abstractFuture;
            this.f26420b = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f26419a.f26401e == this) {
                if (AbstractFuture.f26399c.mo16912a((AbstractFuture<?>) this.f26419a, (Object) this, AbstractFuture.m16927b((ListenableFuture<?>) this.f26420b))) {
                    AbstractFuture.m16919e(this.f26419a);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    private static final class SynchronizedHelper extends AtomicHelper {
        public SynchronizedHelper() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* renamed from: a */
        public void mo16915a(Waiter waiter, Thread thread) {
            waiter.f26428b = thread;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* renamed from: a */
        public void mo16916a(Waiter waiter, Waiter waiter2) {
            waiter.f26429c = waiter2;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* renamed from: a */
        public boolean mo16913a(AbstractFuture<?> abstractFuture, Waiter waiter, Waiter waiter2) {
            synchronized (abstractFuture) {
                if (abstractFuture.f26403g != waiter) {
                    return false;
                }
                abstractFuture.f26403g = waiter2;
                return true;
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* renamed from: a */
        public boolean mo16914a(AbstractFuture<?> abstractFuture, Listener listener, Listener listener2) {
            synchronized (abstractFuture) {
                if (abstractFuture.f26402f != listener) {
                    return false;
                }
                abstractFuture.f26402f = listener2;
                return true;
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* renamed from: a */
        public boolean mo16912a(AbstractFuture<?> abstractFuture, Object obj, Object obj2) {
            synchronized (abstractFuture) {
                if (abstractFuture.f26401e != obj) {
                    return false;
                }
                abstractFuture.f26401e = obj2;
                return true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface Trusted<V> extends ListenableFuture<V> {
    }

    /* loaded from: classes2.dex */
    static abstract class TrustedFuture<V> extends AbstractFuture<V> implements Trusted<V> {
        @Override // com.google.common.util.concurrent.AbstractFuture, com.google.common.util.concurrent.ListenableFuture
        /* renamed from: a */
        public final void mo16792a(Runnable runnable, Executor executor) {
            AbstractFuture.super.mo16792a(runnable, executor);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean cancel(boolean z) {
            return AbstractFuture.super.cancel(z);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final V get() throws InterruptedException, ExecutionException {
            return (V) AbstractFuture.super.get();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean isCancelled() {
            return AbstractFuture.super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean isDone() {
            return AbstractFuture.super.isDone();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final V get(long j, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
            return (V) AbstractFuture.super.get(j, timeUnit);
        }
    }

    /* loaded from: classes2.dex */
    private static final class UnsafeAtomicHelper extends AtomicHelper {

        /* renamed from: a */
        public static final Unsafe f26421a;

        /* renamed from: b */
        public static final long f26422b;

        /* renamed from: c */
        public static final long f26423c;

        /* renamed from: d */
        public static final long f26424d;

        /* renamed from: e */
        public static final long f26425e;

        /* renamed from: f */
        public static final long f26426f;

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e) {
                    throw new RuntimeException("Could not initialize intrinsics", e.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction<Unsafe>() { // from class: com.google.common.util.concurrent.AbstractFuture.UnsafeAtomicHelper.1
                    @Override // java.security.PrivilegedExceptionAction
                    public Unsafe run() throws Exception {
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
                });
            }
            try {
                f26423c = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField("g"));
                f26422b = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField("f"));
                f26424d = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField("e"));
                f26425e = unsafe.objectFieldOffset(Waiter.class.getDeclaredField("b"));
                f26426f = unsafe.objectFieldOffset(Waiter.class.getDeclaredField("c"));
                f26421a = unsafe;
            } catch (Exception e2) {
                Throwables.m18945c(e2);
                throw new RuntimeException(e2);
            }
        }

        public UnsafeAtomicHelper() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* renamed from: a */
        public void mo16915a(Waiter waiter, Thread thread) {
            f26421a.putObject(waiter, f26425e, thread);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* renamed from: a */
        public void mo16916a(Waiter waiter, Waiter waiter2) {
            f26421a.putObject(waiter, f26426f, waiter2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* renamed from: a */
        public boolean mo16913a(AbstractFuture<?> abstractFuture, Waiter waiter, Waiter waiter2) {
            return f26421a.compareAndSwapObject(abstractFuture, f26423c, waiter, waiter2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* renamed from: a */
        public boolean mo16914a(AbstractFuture<?> abstractFuture, Listener listener, Listener listener2) {
            return f26421a.compareAndSwapObject(abstractFuture, f26422b, listener, listener2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.AtomicHelper
        /* renamed from: a */
        public boolean mo16912a(AbstractFuture<?> abstractFuture, Object obj, Object obj2) {
            return f26421a.compareAndSwapObject(abstractFuture, f26424d, obj, obj2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class Waiter {

        /* renamed from: a */
        public static final Waiter f26427a = new Waiter(false);

        /* renamed from: b */
        public volatile Thread f26428b;

        /* renamed from: c */
        public volatile Waiter f26429c;

        public Waiter(boolean z) {
        }

        /* renamed from: a */
        public void m16910a(Waiter waiter) {
            AbstractFuture.f26399c.mo16916a(this, waiter);
        }

        public Waiter() {
            AbstractFuture.f26399c.mo16915a(this, Thread.currentThread());
        }

        /* renamed from: a */
        public void m16911a() {
            Thread thread = this.f26428b;
            if (thread != null) {
                this.f26428b = null;
                LockSupport.unpark(thread);
            }
        }
    }

    static {
        Throwable th;
        AtomicHelper atomicHelper;
        Throwable th2 = null;
        try {
            atomicHelper = new UnsafeAtomicHelper();
            th = null;
        } catch (Throwable th3) {
            try {
                th = th3;
                atomicHelper = new SafeAtomicHelper(AtomicReferenceFieldUpdater.newUpdater(Waiter.class, Thread.class, "b"), AtomicReferenceFieldUpdater.newUpdater(Waiter.class, Waiter.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Waiter.class, "g"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Listener.class, "f"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Object.class, "e"));
            } catch (Throwable th4) {
                th2 = th4;
                th = th3;
                atomicHelper = new SynchronizedHelper();
            }
        }
        f26399c = atomicHelper;
        if (th2 != null) {
            f26398b.log(Level.SEVERE, "UnsafeAtomicHelper is broken!", th);
            f26398b.log(Level.SEVERE, "SafeAtomicHelper is broken!", th2);
        }
        f26400d = new Object();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.google.common.util.concurrent.AbstractFuture$AtomicHelper] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.google.common.util.concurrent.AbstractFuture<?>] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.google.common.util.concurrent.AbstractFuture] */
    /* JADX WARN: Type inference failed for: r4v6, types: [com.google.common.util.concurrent.AbstractFuture<V>, com.google.common.util.concurrent.AbstractFuture] */
    /* renamed from: e */
    public static void m16919e(AbstractFuture<?> abstractFuture) {
        Listener listener = null;
        while (true) {
            abstractFuture.m16918g();
            abstractFuture.mo16711d();
            Listener a = abstractFuture.m16940a(listener);
            while (a != null) {
                listener = a.f26413d;
                Runnable runnable = a.f26411b;
                if (runnable instanceof SetFuture) {
                    SetFuture setFuture = (SetFuture) runnable;
                    abstractFuture = setFuture.f26419a;
                    if (abstractFuture.f26401e == setFuture) {
                        if (f26399c.mo16912a(abstractFuture, setFuture, m16927b((ListenableFuture<?>) setFuture.f26420b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    m16926b(runnable, a.f26412c);
                }
                a = listener;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        Object obj = this.f26401e;
        if (!(obj == null) && !(obj instanceof SetFuture)) {
            return false;
        }
        Cancellation cancellation = f26397a ? new Cancellation(z, new CancellationException("Future.cancel() was called.")) : z ? Cancellation.f26404a : Cancellation.f26405b;
        boolean z2 = false;
        Object obj2 = obj;
        AbstractFuture<V> abstractFuture = this;
        while (true) {
            if (f26399c.mo16912a((AbstractFuture<?>) abstractFuture, obj2, (Object) cancellation)) {
                if (z) {
                    abstractFuture.m16920e();
                }
                m16919e(abstractFuture);
                if (!(obj2 instanceof SetFuture)) {
                    return true;
                }
                ListenableFuture<? extends V> listenableFuture = ((SetFuture) obj2).f26420b;
                if (listenableFuture instanceof Trusted) {
                    abstractFuture = (AbstractFuture) listenableFuture;
                    obj2 = abstractFuture.f26401e;
                    if (!(obj2 == null) && !(obj2 instanceof SetFuture)) {
                        return true;
                    }
                    z2 = true;
                } else {
                    listenableFuture.cancel(z);
                    return true;
                }
            } else {
                obj2 = abstractFuture.f26401e;
                if (!(obj2 instanceof SetFuture)) {
                    return z2;
                }
            }
        }
    }

    @Beta
    /* renamed from: d */
    public void mo16711d() {
    }

    /* renamed from: e */
    public void m16920e() {
    }

    /* renamed from: f */
    public String mo16710f() {
        Object obj = this.f26401e;
        if (obj instanceof SetFuture) {
            return "setFuture=[" + m16922c((Object) ((SetFuture) obj).f26420b) + "]";
        } else if (!(this instanceof ScheduledFuture)) {
            return null;
        } else {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        }
    }

    /* renamed from: g */
    public final void m16918g() {
        Waiter waiter;
        do {
            waiter = this.f26403g;
        } while (!f26399c.mo16913a((AbstractFuture<?>) this, waiter, Waiter.f26427a));
        while (waiter != null) {
            waiter.m16911a();
            waiter = waiter.f26429c;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0050, code lost:
        java.util.concurrent.locks.LockSupport.parkNanos(r19, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0057, code lost:
        if (java.lang.Thread.interrupted() != false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0059, code lost:
        r4 = r19.f26401e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005b, code lost:
        if (r4 == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005d, code lost:
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005f, code lost:
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0062, code lost:
        if ((r4 instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture) != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0064, code lost:
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0066, code lost:
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0068, code lost:
        if ((r5 & r6) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006e, code lost:
        return m16933a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006f, code lost:
        r4 = r11 - java.lang.System.nanoTime();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0077, code lost:
        if (r4 >= 1000) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0079, code lost:
        m16939a(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007d, code lost:
        m16939a(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0085, code lost:
        throw new java.lang.InterruptedException();
     */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public V get(long r20, java.util.concurrent.TimeUnit r22) throws java.lang.InterruptedException, java.util.concurrent.TimeoutException, java.util.concurrent.ExecutionException {
        /*
            Method dump skipped, instructions count: 448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.util.concurrent.AbstractFuture.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    /* renamed from: h */
    public final boolean m16917h() {
        Object obj = this.f26401e;
        return (obj instanceof Cancellation) && ((Cancellation) obj).f26406c;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f26401e instanceof Cancellation;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.f26401e;
        boolean z = true;
        boolean z2 = obj != null;
        if (obj instanceof SetFuture) {
            z = false;
        }
        return z2 & z;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            m16931a(sb);
        } else {
            try {
                str = mo16710f();
            } catch (RuntimeException e) {
                str = "Exception thrown from implementation: " + e.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                m16931a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* renamed from: b */
    public boolean mo16733b(V v) {
        if (v == null) {
            v = (V) f26400d;
        }
        if (!f26399c.mo16912a((AbstractFuture<?>) this, (Object) null, (Object) v)) {
            return false;
        }
        m16919e(this);
        return true;
    }

    @Beta
    /* renamed from: c */
    public boolean mo16732c(ListenableFuture<? extends V> listenableFuture) {
        Failure failure;
        Preconditions.m19035a(listenableFuture);
        Object obj = this.f26401e;
        if (obj == null) {
            if (listenableFuture.isDone()) {
                if (!f26399c.mo16912a((AbstractFuture<?>) this, (Object) null, m16927b((ListenableFuture<?>) listenableFuture))) {
                    return false;
                }
                m16919e(this);
                return true;
            }
            SetFuture setFuture = new SetFuture(this, listenableFuture);
            if (f26399c.mo16912a((AbstractFuture<?>) this, (Object) null, (Object) setFuture)) {
                try {
                    listenableFuture.mo16792a(setFuture, DirectExecutor.INSTANCE);
                } catch (Throwable th) {
                    try {
                        failure = new Failure(th);
                    } catch (Throwable unused) {
                        failure = Failure.f26408a;
                    }
                    f26399c.mo16912a((AbstractFuture<?>) this, (Object) setFuture, (Object) failure);
                }
                return true;
            }
            obj = this.f26401e;
        }
        if (obj instanceof Cancellation) {
            listenableFuture.cancel(((Cancellation) obj).f26406c);
        }
        return false;
    }

    /* renamed from: b */
    public static Object m16927b(ListenableFuture<?> listenableFuture) {
        Throwable a;
        if (listenableFuture instanceof Trusted) {
            Object obj = ((AbstractFuture) listenableFuture).f26401e;
            if (!(obj instanceof Cancellation)) {
                return obj;
            }
            Cancellation cancellation = (Cancellation) obj;
            if (!cancellation.f26406c) {
                return obj;
            }
            Throwable th = cancellation.f26407d;
            return th != null ? new Cancellation(false, th) : Cancellation.f26405b;
        } else if ((listenableFuture instanceof InternalFutureFailureAccess) && (a = InternalFutures.m16698a((InternalFutureFailureAccess) listenableFuture)) != null) {
            return new Failure(a);
        } else {
            boolean isCancelled = listenableFuture.isCancelled();
            if ((!f26397a) && isCancelled) {
                return Cancellation.f26405b;
            }
            try {
                Object a2 = m16930a((Future<Object>) listenableFuture);
                if (!isCancelled) {
                    return a2 == null ? f26400d : a2;
                }
                return new Cancellation(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + listenableFuture));
            } catch (CancellationException e) {
                if (isCancelled) {
                    return new Cancellation(false, e);
                }
                return new Failure(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + listenableFuture, e));
            } catch (ExecutionException e2) {
                if (!isCancelled) {
                    return new Failure(e2.getCause());
                }
                return new Cancellation(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + listenableFuture, e2));
            } catch (Throwable th2) {
                return new Failure(th2);
            }
        }
    }

    /* renamed from: a */
    public final void m16939a(Waiter waiter) {
        waiter.f26428b = null;
        while (true) {
            Waiter waiter2 = this.f26403g;
            if (waiter2 != Waiter.f26427a) {
                Waiter waiter3 = null;
                while (waiter2 != null) {
                    Waiter waiter4 = waiter2.f26429c;
                    if (waiter2.f26428b != null) {
                        waiter3 = waiter2;
                    } else if (waiter3 != null) {
                        waiter3.f26429c = waiter4;
                        if (waiter3.f26428b == null) {
                            break;
                        }
                    } else if (!f26399c.mo16913a((AbstractFuture<?>) this, waiter2, waiter4)) {
                        break;
                    }
                    waiter2 = waiter4;
                }
                return;
            }
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final V m16933a(Object obj) throws ExecutionException {
        if (obj instanceof Cancellation) {
            throw m16932a("Task was cancelled.", ((Cancellation) obj).f26407d);
        } else if (obj instanceof Failure) {
            throw new ExecutionException(((Failure) obj).f26409b);
        } else if (obj == f26400d) {
            return null;
        } else {
            return obj;
        }
    }

    /* renamed from: c */
    public final String m16922c(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    /* renamed from: a */
    public void mo16792a(Runnable runnable, Executor executor) {
        Listener listener;
        Preconditions.m19034a(runnable, "Runnable was null.");
        Preconditions.m19034a(executor, "Executor was null.");
        if (isDone() || (listener = this.f26402f) == Listener.f26410a) {
            m16926b(runnable, executor);
        }
        Listener listener2 = new Listener(runnable, executor);
        do {
            listener2.f26413d = listener;
            if (!f26399c.mo16914a((AbstractFuture<?>) this, listener, listener2)) {
                listener = this.f26402f;
            } else {
                return;
            }
        } while (listener != Listener.f26410a);
        m16926b(runnable, executor);
    }

    /* renamed from: b */
    public final void m16925b(Future<?> future) {
        if ((future != null) && isCancelled()) {
            future.cancel(m16917h());
        }
    }

    /* renamed from: b */
    public static void m16926b(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            Logger logger = f26398b;
            Level level = Level.SEVERE;
            logger.log(level, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    /* renamed from: a */
    public boolean mo16734a(Throwable th) {
        Preconditions.m19035a(th);
        if (!f26399c.mo16912a((AbstractFuture<?>) this, (Object) null, (Object) new Failure(th))) {
            return false;
        }
        m16919e(this);
        return true;
    }

    /* renamed from: a */
    public static <V> V m16930a(Future<V> future) throws ExecutionException {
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

    @Override // com.google.common.util.concurrent.internal.InternalFutureFailureAccess
    /* renamed from: a */
    public final Throwable mo16699a() {
        if (!(this instanceof Trusted)) {
            return null;
        }
        Object obj = this.f26401e;
        if (obj instanceof Failure) {
            return ((Failure) obj).f26409b;
        }
        return null;
    }

    /* renamed from: a */
    public final Listener m16940a(Listener listener) {
        Listener listener2;
        do {
            listener2 = this.f26402f;
        } while (!f26399c.mo16914a((AbstractFuture<?>) this, listener2, Listener.f26410a));
        Listener listener3 = listener;
        Listener listener4 = listener2;
        while (listener4 != null) {
            Listener listener5 = listener4.f26413d;
            listener4.f26413d = listener3;
            listener3 = listener4;
            listener4 = listener5;
        }
        return listener3;
    }

    /* renamed from: a */
    public final void m16931a(StringBuilder sb) {
        try {
            Object a = m16930a((Future<Object>) this);
            sb.append("SUCCESS, result=[");
            sb.append(m16922c(a));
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

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0034, code lost:
        java.util.concurrent.locks.LockSupport.park(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003b, code lost:
        if (java.lang.Thread.interrupted() != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003d, code lost:
        r0 = r6.f26401e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003f, code lost:
        if (r0 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0041, code lost:
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0043, code lost:
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0046, code lost:
        if ((r0 instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture) != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0048, code lost:
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004a, code lost:
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004c, code lost:
        if ((r4 & r5) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0052, code lost:
        return m16933a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0053, code lost:
        m16939a(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005b, code lost:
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
            if (r0 != 0) goto L69
            java.lang.Object r0 = r6.f26401e
            r1 = 1
            r2 = 0
            if (r0 == 0) goto Le
            r3 = 1
            goto Lf
        Le:
            r3 = 0
        Lf:
            boolean r4 = r0 instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture
            if (r4 != 0) goto L15
            r4 = 1
            goto L16
        L15:
            r4 = 0
        L16:
            r3 = r3 & r4
            if (r3 == 0) goto L1e
            java.lang.Object r0 = r6.m16933a(r0)
            return r0
        L1e:
            com.google.common.util.concurrent.AbstractFuture$Waiter r0 = r6.f26403g
            com.google.common.util.concurrent.AbstractFuture$Waiter r3 = com.google.common.util.concurrent.AbstractFuture.Waiter.f26427a
            if (r0 == r3) goto L62
            com.google.common.util.concurrent.AbstractFuture$Waiter r3 = new com.google.common.util.concurrent.AbstractFuture$Waiter
            r3.<init>()
        L29:
            r3.m16910a(r0)
            com.google.common.util.concurrent.AbstractFuture$AtomicHelper r4 = com.google.common.util.concurrent.AbstractFuture.f26399c
            boolean r0 = r4.mo16913a(r6, r0, r3)
            if (r0 == 0) goto L5c
        L34:
            java.util.concurrent.locks.LockSupport.park(r6)
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L53
            java.lang.Object r0 = r6.f26401e
            if (r0 == 0) goto L43
            r4 = 1
            goto L44
        L43:
            r4 = 0
        L44:
            boolean r5 = r0 instanceof com.google.common.util.concurrent.AbstractFuture.SetFuture
            if (r5 != 0) goto L4a
            r5 = 1
            goto L4b
        L4a:
            r5 = 0
        L4b:
            r4 = r4 & r5
            if (r4 == 0) goto L34
            java.lang.Object r0 = r6.m16933a(r0)
            return r0
        L53:
            r6.m16939a(r3)
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        L5c:
            com.google.common.util.concurrent.AbstractFuture$Waiter r0 = r6.f26403g
            com.google.common.util.concurrent.AbstractFuture$Waiter r4 = com.google.common.util.concurrent.AbstractFuture.Waiter.f26427a
            if (r0 != r4) goto L29
        L62:
            java.lang.Object r0 = r6.f26401e
            java.lang.Object r0 = r6.m16933a(r0)
            return r0
        L69:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.util.concurrent.AbstractFuture.get():java.lang.Object");
    }

    /* renamed from: a */
    public static CancellationException m16932a(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }
}
