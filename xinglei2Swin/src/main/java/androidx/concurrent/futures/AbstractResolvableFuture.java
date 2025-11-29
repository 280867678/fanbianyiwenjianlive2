package androidx.concurrent.futures;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import com.google.common.util.concurrent.ListenableFuture;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.Locale;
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

@RestrictTo({Scope.LIBRARY_GROUP_PREFIX})
public abstract class AbstractResolvableFuture<V> implements ListenableFuture<V> {
    static final AtomicHelper ATOMIC_HELPER;
    static final boolean GENERATE_CANCELLATION_CAUSES = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    private static final Object NULL = new Object();
    private static final long SPIN_THRESHOLD_NANOS = 1000;
    private static final Logger log = Logger.getLogger(AbstractResolvableFuture.class.getName());
    @Nullable
    volatile Listener listeners;
    @Nullable
    volatile Object value;
    @Nullable
    volatile Waiter waiters;

    private static abstract class AtomicHelper {
        abstract boolean casListeners(AbstractResolvableFuture<?> abstractResolvableFuture, Listener listener, Listener listener2);

        abstract boolean casValue(AbstractResolvableFuture<?> abstractResolvableFuture, Object obj, Object obj2);

        abstract boolean casWaiters(AbstractResolvableFuture<?> abstractResolvableFuture, Waiter waiter, Waiter waiter2);

        abstract void putNext(Waiter waiter, Waiter waiter2);

        abstract void putThread(Waiter waiter, Thread thread);

        private AtomicHelper() {
        }
    }

    private static final class Cancellation {
        static final Cancellation CAUSELESS_CANCELLED;
        static final Cancellation CAUSELESS_INTERRUPTED;
        @Nullable
        final Throwable cause;
        final boolean wasInterrupted;

        static {
            if (AbstractResolvableFuture.GENERATE_CANCELLATION_CAUSES) {
                CAUSELESS_CANCELLED = null;
                CAUSELESS_INTERRUPTED = null;
                return;
            }
            CAUSELESS_CANCELLED = new Cancellation(false, null);
            CAUSELESS_INTERRUPTED = new Cancellation(true, null);
        }

        Cancellation(boolean z, @Nullable Throwable th) {
            this.wasInterrupted = z;
            this.cause = th;
        }
    }

    private static final class Failure {
        static final Failure FALLBACK_INSTANCE = new Failure(new Throwable("Failure occurred while trying to finish a future.") {
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        });
        final Throwable exception;

        Failure(Throwable th) {
            this.exception = (Throwable) AbstractResolvableFuture.checkNotNull(th);
        }
    }

    private static final class Listener {
        static final Listener TOMBSTONE = new Listener(null, null);
        final Executor executor;
        @Nullable
        Listener next;
        final Runnable task;

        Listener(Runnable runnable, Executor executor) {
            this.task = runnable;
            this.executor = executor;
        }
    }

    private static final class SafeAtomicHelper extends AtomicHelper {
        final AtomicReferenceFieldUpdater<AbstractResolvableFuture, Listener> listenersUpdater;
        final AtomicReferenceFieldUpdater<AbstractResolvableFuture, Object> valueUpdater;
        final AtomicReferenceFieldUpdater<Waiter, Waiter> waiterNextUpdater;
        final AtomicReferenceFieldUpdater<Waiter, Thread> waiterThreadUpdater;
        final AtomicReferenceFieldUpdater<AbstractResolvableFuture, Waiter> waitersUpdater;

        SafeAtomicHelper(AtomicReferenceFieldUpdater<Waiter, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<Waiter, Waiter> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<AbstractResolvableFuture, Waiter> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<AbstractResolvableFuture, Listener> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<AbstractResolvableFuture, Object> atomicReferenceFieldUpdater5) {
            super();
            this.waiterThreadUpdater = atomicReferenceFieldUpdater;
            this.waiterNextUpdater = atomicReferenceFieldUpdater2;
            this.waitersUpdater = atomicReferenceFieldUpdater3;
            this.listenersUpdater = atomicReferenceFieldUpdater4;
            this.valueUpdater = atomicReferenceFieldUpdater5;
        }

        void putThread(Waiter waiter, Thread thread) {
            this.waiterThreadUpdater.lazySet(waiter, thread);
        }

        void putNext(Waiter waiter, Waiter waiter2) {
            this.waiterNextUpdater.lazySet(waiter, waiter2);
        }

        boolean casWaiters(AbstractResolvableFuture<?> abstractResolvableFuture, Waiter waiter, Waiter waiter2) {
            return this.waitersUpdater.compareAndSet(abstractResolvableFuture, waiter, waiter2);
        }

        boolean casListeners(AbstractResolvableFuture<?> abstractResolvableFuture, Listener listener, Listener listener2) {
            return this.listenersUpdater.compareAndSet(abstractResolvableFuture, listener, listener2);
        }

        boolean casValue(AbstractResolvableFuture<?> abstractResolvableFuture, Object obj, Object obj2) {
            return this.valueUpdater.compareAndSet(abstractResolvableFuture, obj, obj2);
        }
    }

    private static final class SetFuture<V> implements Runnable {
        final ListenableFuture<? extends V> future;
        final AbstractResolvableFuture<V> owner;

        SetFuture(AbstractResolvableFuture<V> abstractResolvableFuture, ListenableFuture<? extends V> listenableFuture) {
            this.owner = abstractResolvableFuture;
            this.future = listenableFuture;
        }

        public void run() {
            if (this.owner.value == this) {
                if (AbstractResolvableFuture.ATOMIC_HELPER.casValue(this.owner, this, AbstractResolvableFuture.getFutureValue(this.future))) {
                    AbstractResolvableFuture.complete(this.owner);
                }
            }
        }
    }

    private static final class SynchronizedHelper extends AtomicHelper {
        SynchronizedHelper() {
            super();
        }

        void putThread(Waiter waiter, Thread thread) {
            waiter.thread = thread;
        }

        void putNext(Waiter waiter, Waiter waiter2) {
            waiter.next = waiter2;
        }

        boolean casWaiters(AbstractResolvableFuture<?> abstractResolvableFuture, Waiter waiter, Waiter waiter2) {
            synchronized (abstractResolvableFuture) {
                if (abstractResolvableFuture.waiters == waiter) {
                    abstractResolvableFuture.waiters = waiter2;
                    return true;
                }
                return null;
            }
        }

        boolean casListeners(AbstractResolvableFuture<?> abstractResolvableFuture, Listener listener, Listener listener2) {
            synchronized (abstractResolvableFuture) {
                if (abstractResolvableFuture.listeners == listener) {
                    abstractResolvableFuture.listeners = listener2;
                    return true;
                }
                return null;
            }
        }

        boolean casValue(AbstractResolvableFuture<?> abstractResolvableFuture, Object obj, Object obj2) {
            synchronized (abstractResolvableFuture) {
                if (abstractResolvableFuture.value == obj) {
                    abstractResolvableFuture.value = obj2;
                    return true;
                }
                return null;
            }
        }
    }

    private static final class Waiter {
        static final Waiter TOMBSTONE = new Waiter(false);
        @Nullable
        volatile Waiter next;
        @Nullable
        volatile Thread thread;

        Waiter(boolean z) {
        }

        Waiter() {
            AbstractResolvableFuture.ATOMIC_HELPER.putThread(this, Thread.currentThread());
        }

        void setNext(Waiter waiter) {
            AbstractResolvableFuture.ATOMIC_HELPER.putNext(this, waiter);
        }

        void unpark() {
            Thread thread = this.thread;
            if (thread != null) {
                this.thread = null;
                LockSupport.unpark(thread);
            }
        }
    }

    protected void afterDone() {
    }

    protected void interruptTask() {
    }

    static {
        Throwable th;
        AtomicHelper synchronizedHelper;
        Class cls = Waiter.class;
        try {
            AtomicHelper safeAtomicHelper = new SafeAtomicHelper(AtomicReferenceFieldUpdater.newUpdater(cls, Thread.class, "thread"), AtomicReferenceFieldUpdater.newUpdater(cls, cls, "next"), AtomicReferenceFieldUpdater.newUpdater(AbstractResolvableFuture.class, cls, "waiters"), AtomicReferenceFieldUpdater.newUpdater(AbstractResolvableFuture.class, Listener.class, "listeners"), AtomicReferenceFieldUpdater.newUpdater(AbstractResolvableFuture.class, Object.class, "value"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            synchronizedHelper = new SynchronizedHelper();
        }
        ATOMIC_HELPER = synchronizedHelper;
        Class cls2 = LockSupport.class;
        if (th != null) {
            log.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }

    private void removeWaiter(Waiter waiter) {
        waiter.thread = null;
        while (true) {
            waiter = this.waiters;
            if (waiter != Waiter.TOMBSTONE) {
                Waiter waiter2 = null;
                while (waiter != null) {
                    Waiter waiter3 = waiter.next;
                    if (waiter.thread != null) {
                        waiter2 = waiter;
                    } else if (waiter2 != null) {
                        waiter2.next = waiter3;
                        if (waiter2.thread == null) {
                        }
                    } else if (ATOMIC_HELPER.casWaiters(this, waiter, waiter3) == null) {
                    }
                    waiter = waiter3;
                }
                return;
            }
            return;
        }
    }

    protected AbstractResolvableFuture() {
    }

    public final V get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException, ExecutionException {
        AbstractResolvableFuture abstractResolvableFuture = this;
        long j2 = j;
        TimeUnit timeUnit2 = timeUnit;
        long toNanos = timeUnit2.toNanos(j2);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = abstractResolvableFuture.value;
        if (((obj != null ? 1 : 0) & ((obj instanceof SetFuture) ^ 1)) != 0) {
            return getDoneValue(obj);
        }
        Object obj2;
        StringBuilder stringBuilder;
        long nanoTime = toNanos > 0 ? System.nanoTime() + toNanos : 0;
        if (toNanos >= 1000) {
            Waiter waiter = abstractResolvableFuture.waiters;
            if (waiter != Waiter.TOMBSTONE) {
                Waiter waiter2 = new Waiter();
                do {
                    waiter2.setNext(waiter);
                    if (ATOMIC_HELPER.casWaiters(abstractResolvableFuture, waiter, waiter2)) {
                        do {
                            LockSupport.parkNanos(abstractResolvableFuture, toNanos);
                            if (Thread.interrupted()) {
                                removeWaiter(waiter2);
                                throw new InterruptedException();
                            }
                            obj2 = abstractResolvableFuture.value;
                            if (((obj2 != null ? 1 : 0) & ((obj2 instanceof SetFuture) ^ 1)) != 0) {
                                return getDoneValue(obj2);
                            }
                            toNanos = nanoTime - System.nanoTime();
                        } while (toNanos >= 1000);
                        removeWaiter(waiter2);
                    } else {
                        waiter = abstractResolvableFuture.waiters;
                    }
                } while (waiter != Waiter.TOMBSTONE);
            }
            return getDoneValue(abstractResolvableFuture.value);
        }
        while (toNanos > 0) {
            obj2 = abstractResolvableFuture.value;
            if (((obj2 != null ? 1 : 0) & ((obj2 instanceof SetFuture) ^ 1)) != 0) {
                return getDoneValue(obj2);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            toNanos = nanoTime - System.nanoTime();
        }
        String abstractResolvableFuture2 = toString();
        String toLowerCase = timeUnit.toString().toLowerCase(Locale.ROOT);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Waited ");
        stringBuilder2.append(j2);
        String str = ConstantUtils.PLACEHOLDER_STR_ONE;
        stringBuilder2.append(str);
        stringBuilder2.append(timeUnit.toString().toLowerCase(Locale.ROOT));
        String stringBuilder3 = stringBuilder2.toString();
        if (toNanos + 1000 < 0) {
            Object obj3;
            StringBuilder stringBuilder4;
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(stringBuilder3);
            stringBuilder2.append(" (plus ");
            stringBuilder3 = stringBuilder2.toString();
            toNanos = -toNanos;
            nanoTime = timeUnit2.convert(toNanos, TimeUnit.NANOSECONDS);
            toNanos -= timeUnit2.toNanos(nanoTime);
            if (nanoTime != 0) {
                if (toNanos <= 1000) {
                    obj3 = null;
                    if (nanoTime > 0) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(stringBuilder3);
                        stringBuilder.append(nanoTime);
                        stringBuilder.append(str);
                        stringBuilder.append(toLowerCase);
                        stringBuilder3 = stringBuilder.toString();
                        if (obj3 != null) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append(stringBuilder3);
                            stringBuilder.append(",");
                            stringBuilder3 = stringBuilder.toString();
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(stringBuilder3);
                        stringBuilder.append(str);
                        stringBuilder3 = stringBuilder.toString();
                    }
                    if (obj3 != null) {
                        stringBuilder4 = new StringBuilder();
                        stringBuilder4.append(stringBuilder3);
                        stringBuilder4.append(toNanos);
                        stringBuilder4.append(" nanoseconds ");
                        stringBuilder3 = stringBuilder4.toString();
                    }
                    stringBuilder4 = new StringBuilder();
                    stringBuilder4.append(stringBuilder3);
                    stringBuilder4.append("delay)");
                    stringBuilder3 = stringBuilder4.toString();
                }
            }
            obj3 = 1;
            if (nanoTime > 0) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(stringBuilder3);
                stringBuilder.append(nanoTime);
                stringBuilder.append(str);
                stringBuilder.append(toLowerCase);
                stringBuilder3 = stringBuilder.toString();
                if (obj3 != null) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(stringBuilder3);
                    stringBuilder.append(",");
                    stringBuilder3 = stringBuilder.toString();
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append(stringBuilder3);
                stringBuilder.append(str);
                stringBuilder3 = stringBuilder.toString();
            }
            if (obj3 != null) {
                stringBuilder4 = new StringBuilder();
                stringBuilder4.append(stringBuilder3);
                stringBuilder4.append(toNanos);
                stringBuilder4.append(" nanoseconds ");
                stringBuilder3 = stringBuilder4.toString();
            }
            stringBuilder4 = new StringBuilder();
            stringBuilder4.append(stringBuilder3);
            stringBuilder4.append("delay)");
            stringBuilder3 = stringBuilder4.toString();
        }
        if (isDone()) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(stringBuilder3);
            stringBuilder.append(" but future completed as timeout expired");
            throw new TimeoutException(stringBuilder.toString());
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(stringBuilder3);
        stringBuilder.append(" for ");
        stringBuilder.append(abstractResolvableFuture2);
        throw new TimeoutException(stringBuilder.toString());
    }

    public final V get() throws InterruptedException, ExecutionException {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.value;
        if (((obj != null ? 1 : 0) & ((obj instanceof SetFuture) ^ 1)) != 0) {
            return getDoneValue(obj);
        }
        Waiter waiter = this.waiters;
        if (waiter != Waiter.TOMBSTONE) {
            Waiter waiter2 = new Waiter();
            do {
                waiter2.setNext(waiter);
                if (ATOMIC_HELPER.casWaiters(this, waiter, waiter2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            removeWaiter(waiter2);
                            throw new InterruptedException();
                        }
                        obj = this.value;
                    } while (((obj != null ? 1 : 0) & ((obj instanceof SetFuture) ^ 1)) == 0);
                    return getDoneValue(obj);
                }
                waiter = this.waiters;
            } while (waiter != Waiter.TOMBSTONE);
        }
        return getDoneValue(this.value);
    }

    private V getDoneValue(Object obj) throws ExecutionException {
        if (obj instanceof Cancellation) {
            throw cancellationExceptionWithCause("Task was cancelled.", ((Cancellation) obj).cause);
        } else if (!(obj instanceof Failure)) {
            return obj == NULL ? null : obj;
        } else {
            throw new ExecutionException(((Failure) obj).exception);
        }
    }

    public final boolean isDone() {
        Object obj = this.value;
        return ((obj instanceof SetFuture) ^ 1) & (obj != null ? 1 : 0);
    }

    public final boolean isCancelled() {
        return this.value instanceof Cancellation;
    }

    public final boolean cancel(boolean z) {
        Object obj = this.value;
        if (((obj == null ? 1 : 0) | (obj instanceof SetFuture)) == 0) {
            return false;
        }
        Object cancellation = GENERATE_CANCELLATION_CAUSES ? new Cancellation(z, new CancellationException("Future.cancel() was called.")) : z ? Cancellation.CAUSELESS_INTERRUPTED : Cancellation.CAUSELESS_CANCELLED;
        boolean z2 = false;
        Object obj2 = obj;
        AbstractResolvableFuture abstractResolvableFuture = this;
        while (true) {
            if (ATOMIC_HELPER.casValue(abstractResolvableFuture, obj2, cancellation)) {
                if (z) {
                    abstractResolvableFuture.interruptTask();
                }
                complete(abstractResolvableFuture);
                if (!(obj2 instanceof SetFuture)) {
                    return true;
                }
                Future future = ((SetFuture) obj2).future;
                if (future instanceof AbstractResolvableFuture) {
                    abstractResolvableFuture = (AbstractResolvableFuture) future;
                    obj2 = abstractResolvableFuture.value;
                    if (((obj2 == null ? 1 : 0) | (obj2 instanceof SetFuture)) == 0) {
                        return true;
                    }
                    z2 = true;
                } else {
                    future.cancel(z);
                    return true;
                }
            }
            obj2 = abstractResolvableFuture.value;
            if (!(obj2 instanceof SetFuture)) {
                return z2;
            }
        }
    }

    protected final boolean wasInterrupted() {
        Object obj = this.value;
        return (obj instanceof Cancellation) && ((Cancellation) obj).wasInterrupted;
    }

    public final void addListener(Runnable runnable, Executor executor) {
        checkNotNull(runnable);
        checkNotNull(executor);
        Listener listener = this.listeners;
        if (listener != Listener.TOMBSTONE) {
            Listener listener2 = new Listener(runnable, executor);
            do {
                listener2.next = listener;
                if (!ATOMIC_HELPER.casListeners(this, listener, listener2)) {
                    listener = this.listeners;
                } else {
                    return;
                }
            } while (listener != Listener.TOMBSTONE);
        }
        executeListener(runnable, executor);
    }

    protected boolean set(@Nullable V v) {
        if (v == null) {
            v = NULL;
        }
        if (ATOMIC_HELPER.casValue(this, null, v) == null) {
            return null;
        }
        complete(this);
        return true;
    }

    protected boolean setException(Throwable th) {
        if (ATOMIC_HELPER.casValue(this, null, new Failure((Throwable) checkNotNull(th))) == null) {
            return null;
        }
        complete(this);
        return true;
    }

    protected boolean setFuture(com.google.common.util.concurrent.ListenableFuture<? extends V> r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        checkNotNull(r6);
        r0 = r5.value;
        r1 = 0;
        if (r0 != 0) goto L_0x0045;
    L_0x0008:
        r0 = r6.isDone();
        r2 = 1;
        r3 = 0;
        if (r0 == 0) goto L_0x0021;
    L_0x0010:
        r6 = getFutureValue(r6);
        r0 = ATOMIC_HELPER;
        r6 = r0.casValue(r5, r3, r6);
        if (r6 == 0) goto L_0x0020;
    L_0x001c:
        complete(r5);
        return r2;
    L_0x0020:
        return r1;
    L_0x0021:
        r0 = new androidx.concurrent.futures.AbstractResolvableFuture$SetFuture;
        r0.<init>(r5, r6);
        r4 = ATOMIC_HELPER;
        r3 = r4.casValue(r5, r3, r0);
        if (r3 == 0) goto L_0x0043;
    L_0x002e:
        r1 = androidx.concurrent.futures.DirectExecutor.INSTANCE;	 Catch:{ all -> 0x0034 }
        r6.addListener(r0, r1);	 Catch:{ all -> 0x0034 }
        goto L_0x0042;
    L_0x0034:
        r6 = move-exception;
        r1 = new androidx.concurrent.futures.AbstractResolvableFuture$Failure;	 Catch:{ all -> 0x003b }
        r1.<init>(r6);	 Catch:{ all -> 0x003b }
        goto L_0x003d;
    L_0x003b:
        r1 = androidx.concurrent.futures.AbstractResolvableFuture.Failure.FALLBACK_INSTANCE;
    L_0x003d:
        r6 = ATOMIC_HELPER;
        r6.casValue(r5, r0, r1);
    L_0x0042:
        return r2;
    L_0x0043:
        r0 = r5.value;
    L_0x0045:
        r2 = r0 instanceof androidx.concurrent.futures.AbstractResolvableFuture.Cancellation;
        if (r2 == 0) goto L_0x0050;
    L_0x0049:
        r0 = (androidx.concurrent.futures.AbstractResolvableFuture.Cancellation) r0;
        r0 = r0.wasInterrupted;
        r6.cancel(r0);
    L_0x0050:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.concurrent.futures.AbstractResolvableFuture.setFuture(com.google.common.util.concurrent.ListenableFuture):boolean");
    }

    static Object getFutureValue(ListenableFuture<?> listenableFuture) {
        if (listenableFuture instanceof AbstractResolvableFuture) {
            listenableFuture = ((AbstractResolvableFuture) listenableFuture).value;
            if (listenableFuture instanceof Cancellation) {
                Cancellation cancellation = (Cancellation) listenableFuture;
                if (cancellation.wasInterrupted) {
                    listenableFuture = cancellation.cause;
                    listenableFuture = listenableFuture != null ? new Cancellation(false, listenableFuture) : Cancellation.CAUSELESS_CANCELLED;
                }
            }
            return listenableFuture;
        }
        boolean isCancelled = listenableFuture.isCancelled();
        if (((GENERATE_CANCELLATION_CAUSES ^ 1) & isCancelled) != 0) {
            return Cancellation.CAUSELESS_CANCELLED;
        }
        try {
            Object uninterruptibly = getUninterruptibly(listenableFuture);
            if (uninterruptibly == null) {
                uninterruptibly = NULL;
            }
            return uninterruptibly;
        } catch (ListenableFuture<?> listenableFuture2) {
            return new Failure(listenableFuture2.getCause());
        } catch (Throwable e) {
            if (isCancelled) {
                return new Cancellation(false, e);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("get() threw CancellationException, despite reporting isCancelled() == false: ");
            stringBuilder.append(listenableFuture2);
            return new Failure(new IllegalArgumentException(stringBuilder.toString(), e));
        } catch (ListenableFuture<?> listenableFuture22) {
            return new Failure(listenableFuture22);
        }
    }

    private static <V> V getUninterruptibly(java.util.concurrent.Future<V> r1) throws java.util.concurrent.ExecutionException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
    L_0x0001:
        r1 = r1.get();	 Catch:{ InterruptedException -> 0x001a, all -> 0x000f }
        if (r0 == 0) goto L_0x000e;
    L_0x0007:
        r0 = java.lang.Thread.currentThread();
        r0.interrupt();
    L_0x000e:
        return r1;
    L_0x000f:
        r1 = move-exception;
        if (r0 == 0) goto L_0x0019;
    L_0x0012:
        r0 = java.lang.Thread.currentThread();
        r0.interrupt();
    L_0x0019:
        throw r1;
    L_0x001a:
        r0 = 1;
        goto L_0x0001;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.concurrent.futures.AbstractResolvableFuture.getUninterruptibly(java.util.concurrent.Future):V");
    }

    static void complete(AbstractResolvableFuture<?> abstractResolvableFuture) {
        Listener listener = null;
        while (true) {
            abstractResolvableFuture.releaseWaiters();
            abstractResolvableFuture.afterDone();
            abstractResolvableFuture = abstractResolvableFuture.clearListeners(listener);
            while (abstractResolvableFuture != null) {
                listener = abstractResolvableFuture.next;
                Runnable runnable = abstractResolvableFuture.task;
                if (runnable instanceof SetFuture) {
                    SetFuture setFuture = (SetFuture) runnable;
                    abstractResolvableFuture = setFuture.owner;
                    if (abstractResolvableFuture.value == setFuture) {
                        if (ATOMIC_HELPER.casValue(abstractResolvableFuture, setFuture, getFutureValue(setFuture.future))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    executeListener(runnable, abstractResolvableFuture.executor);
                }
                Object obj = listener;
            }
            return;
        }
    }

    final void maybePropagateCancellationTo(@Nullable Future<?> future) {
        if (((future != null ? 1 : 0) & isCancelled()) != 0) {
            future.cancel(wasInterrupted());
        }
    }

    private void releaseWaiters() {
        Waiter waiter;
        do {
            waiter = this.waiters;
        } while (!ATOMIC_HELPER.casWaiters(this, waiter, Waiter.TOMBSTONE));
        while (waiter != null) {
            waiter.unpark();
            waiter = waiter.next;
        }
    }

    private Listener clearListeners(Listener listener) {
        Listener listener2;
        do {
            listener2 = this.listeners;
        } while (!ATOMIC_HELPER.casListeners(this, listener2, Listener.TOMBSTONE));
        Listener listener3 = listener2;
        listener2 = listener;
        listener = listener3;
        while (listener != null) {
            Listener listener4 = listener.next;
            listener.next = listener2;
            listener2 = listener;
            listener = listener4;
        }
        return listener2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append("[status=");
        String str = "]";
        if (isCancelled()) {
            stringBuilder.append("CANCELLED");
        } else if (isDone()) {
            addDoneString(stringBuilder);
        } else {
            String pendingToString;
            try {
                pendingToString = pendingToString();
            } catch (RuntimeException e) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Exception thrown from implementation: ");
                stringBuilder2.append(e.getClass());
                pendingToString = stringBuilder2.toString();
            }
            if (pendingToString != null && !pendingToString.isEmpty()) {
                stringBuilder.append("PENDING, info=[");
                stringBuilder.append(pendingToString);
                stringBuilder.append(str);
            } else if (isDone()) {
                addDoneString(stringBuilder);
            } else {
                stringBuilder.append("PENDING");
            }
        }
        stringBuilder.append(str);
        return stringBuilder.toString();
    }

    @Nullable
    protected String pendingToString() {
        Object obj = this.value;
        if (obj instanceof SetFuture) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("setFuture=[");
            stringBuilder.append(userObjectToString(((SetFuture) obj).future));
            stringBuilder.append("]");
            return stringBuilder.toString();
        } else if (!(this instanceof ScheduledFuture)) {
            return null;
        } else {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("remaining delay=[");
            stringBuilder2.append(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS));
            stringBuilder2.append(" ms]");
            return stringBuilder2.toString();
        }
    }

    private void addDoneString(java.lang.StringBuilder r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = "]";
        r1 = getUninterruptibly(r3);	 Catch:{ ExecutionException -> 0x002f, CancellationException -> 0x0029, RuntimeException -> 0x0016 }
        r2 = "SUCCESS, result=[";	 Catch:{ ExecutionException -> 0x002f, CancellationException -> 0x0029, RuntimeException -> 0x0016 }
        r4.append(r2);	 Catch:{ ExecutionException -> 0x002f, CancellationException -> 0x0029, RuntimeException -> 0x0016 }
        r1 = r3.userObjectToString(r1);	 Catch:{ ExecutionException -> 0x002f, CancellationException -> 0x0029, RuntimeException -> 0x0016 }
        r4.append(r1);	 Catch:{ ExecutionException -> 0x002f, CancellationException -> 0x0029, RuntimeException -> 0x0016 }
        r4.append(r0);	 Catch:{ ExecutionException -> 0x002f, CancellationException -> 0x0029, RuntimeException -> 0x0016 }
        goto L_0x003f;
    L_0x0016:
        r0 = move-exception;
        r1 = "UNKNOWN, cause=[";
        r4.append(r1);
        r0 = r0.getClass();
        r4.append(r0);
        r0 = " thrown from get()]";
        r4.append(r0);
        goto L_0x003f;
    L_0x0029:
        r0 = "CANCELLED";
        r4.append(r0);
        goto L_0x003f;
    L_0x002f:
        r1 = move-exception;
        r2 = "FAILURE, cause=[";
        r4.append(r2);
        r1 = r1.getCause();
        r4.append(r1);
        r4.append(r0);
    L_0x003f:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.concurrent.futures.AbstractResolvableFuture.addDoneString(java.lang.StringBuilder):void");
    }

    private String userObjectToString(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    private static void executeListener(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Throwable e) {
            Logger logger = log;
            Level level = Level.SEVERE;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("RuntimeException while executing runnable ");
            stringBuilder.append(runnable);
            stringBuilder.append(" with executor ");
            stringBuilder.append(executor);
            logger.log(level, stringBuilder.toString(), e);
        }
    }

    private static CancellationException cancellationExceptionWithCause(@Nullable String str, @Nullable Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    @NonNull
    static <T> T checkNotNull(@Nullable T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException();
    }
}
