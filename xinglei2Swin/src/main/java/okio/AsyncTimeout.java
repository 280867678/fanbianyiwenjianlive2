package okio;

import com.slzhibo.library.utils.LogConstants;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001b\u001cB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u0004J\u0012\u0010\u000e\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0002J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\fH\u0014J\"\u0010\u0016\u001a\u0002H\u0017\"\u0004\b\u0000\u0010\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00170\u0019H\b¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0000X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lokio/AsyncTimeout;", "Lokio/Timeout;", "()V", "inQueue", "", "next", "timeoutAt", "", "access$newTimeoutException", "Ljava/io/IOException;", "cause", "enter", "", "exit", "newTimeoutException", "remainingNanos", "now", "sink", "Lokio/Sink;", "source", "Lokio/Source;", "timedOut", "withTimeout", "T", "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Companion", "Watchdog", "okio"}, k = 1, mv = {1, 1, 16})
public class AsyncTimeout extends Timeout {
    public static final Companion Companion = new Companion();
    private static final long IDLE_TIMEOUT_MILLIS = TimeUnit.SECONDS.toMillis(60);
    private static final long IDLE_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(IDLE_TIMEOUT_MILLIS);
    private static final int TIMEOUT_WRITE_SIZE = 65536;
    private static AsyncTimeout head;
    private boolean inQueue;
    private AsyncTimeout next;
    private long timeoutAt;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\b\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tH\u0002J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\rH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lokio/AsyncTimeout$Companion;", "", "()V", "IDLE_TIMEOUT_MILLIS", "", "IDLE_TIMEOUT_NANOS", "TIMEOUT_WRITE_SIZE", "", "head", "Lokio/AsyncTimeout;", "awaitTimeout", "awaitTimeout$okio", "cancelScheduledTimeout", "", "node", "scheduleTimeout", "", "timeoutNanos", "hasDeadline", "okio"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        private final void scheduleTimeout(AsyncTimeout asyncTimeout, long j, boolean z) {
            Class cls = AsyncTimeout.class;
            synchronized (cls) {
                if (AsyncTimeout.head == null) {
                    AsyncTimeout.head = new AsyncTimeout();
                    new Watchdog().start();
                }
                long nanoTime = System.nanoTime();
                if (j != 0 && z) {
                    asyncTimeout.timeoutAt = Math.min(j, asyncTimeout.deadlineNanoTime() - nanoTime) + nanoTime;
                } else if (j != 0) {
                    asyncTimeout.timeoutAt = j + nanoTime;
                } else if (z) {
                    asyncTimeout.timeoutAt = asyncTimeout.deadlineNanoTime();
                } else {
                    throw new AssertionError();
                }
                j = asyncTimeout.remainingNanos(nanoTime);
                z = AsyncTimeout.head;
                if (!z) {
                    Intrinsics.throwNpe();
                }
                while (z.next != null) {
                    AsyncTimeout access$getNext$p = z.next;
                    if (access$getNext$p == null) {
                        Intrinsics.throwNpe();
                    }
                    if (j < access$getNext$p.remainingNanos(nanoTime)) {
                        break;
                    }
                    z = z.next;
                    if (!z) {
                        Intrinsics.throwNpe();
                    }
                }
                asyncTimeout.next = z.next;
                z.next = asyncTimeout;
                if (z == AsyncTimeout.head) {
                    cls.notify();
                }
                asyncTimeout = Unit.INSTANCE;
            }
        }

        private final boolean cancelScheduledTimeout(AsyncTimeout asyncTimeout) {
            synchronized (AsyncTimeout.class) {
                for (AsyncTimeout access$getHead$cp = AsyncTimeout.head; access$getHead$cp != null; access$getHead$cp = access$getHead$cp.next) {
                    if (access$getHead$cp.next == asyncTimeout) {
                        access$getHead$cp.next = asyncTimeout.next;
                        asyncTimeout.next = null;
                        return null;
                    }
                }
                return true;
            }
        }

        @Nullable
        public final AsyncTimeout awaitTimeout$okio() throws InterruptedException {
            Class cls = AsyncTimeout.class;
            AsyncTimeout access$getHead$cp = AsyncTimeout.head;
            if (access$getHead$cp == null) {
                Intrinsics.throwNpe();
            }
            access$getHead$cp = access$getHead$cp.next;
            AsyncTimeout asyncTimeout = null;
            AsyncTimeout access$getHead$cp2;
            if (access$getHead$cp == null) {
                long nanoTime = System.nanoTime();
                cls.wait(AsyncTimeout.IDLE_TIMEOUT_MILLIS);
                access$getHead$cp2 = AsyncTimeout.head;
                if (access$getHead$cp2 == null) {
                    Intrinsics.throwNpe();
                }
                if (access$getHead$cp2.next == null && System.nanoTime() - nanoTime >= AsyncTimeout.IDLE_TIMEOUT_NANOS) {
                    asyncTimeout = AsyncTimeout.head;
                }
                return asyncTimeout;
            }
            nanoTime = access$getHead$cp.remainingNanos(System.nanoTime());
            if (nanoTime > 0) {
                long j = nanoTime / 1000000;
                cls.wait(j, (int) (nanoTime - (1000000 * j)));
                return null;
            }
            access$getHead$cp2 = AsyncTimeout.head;
            if (access$getHead$cp2 == null) {
                Intrinsics.throwNpe();
            }
            access$getHead$cp2.next = access$getHead$cp.next;
            access$getHead$cp.next = null;
            return access$getHead$cp;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lokio/AsyncTimeout$Watchdog;", "Ljava/lang/Thread;", "()V", "run", "", "okio"}, k = 1, mv = {1, 1, 16})
    private static final class Watchdog extends Thread {
        public Watchdog() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        public void run() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r3 = this;
        L_0x0000:
            r0 = okio.AsyncTimeout.class;	 Catch:{ InterruptedException -> 0x0000 }
            monitor-enter(r0);	 Catch:{ InterruptedException -> 0x0000 }
            r1 = okio.AsyncTimeout.Companion;	 Catch:{ all -> 0x001e }
            r1 = r1.awaitTimeout$okio();	 Catch:{ all -> 0x001e }
            r2 = okio.AsyncTimeout.head;	 Catch:{ all -> 0x001e }
            if (r1 != r2) goto L_0x0015;	 Catch:{ all -> 0x001e }
        L_0x000f:
            r1 = 0;	 Catch:{ all -> 0x001e }
            okio.AsyncTimeout.head = r1;	 Catch:{ all -> 0x001e }
            monitor-exit(r0);	 Catch:{ InterruptedException -> 0x0000 }
            return;
        L_0x0015:
            r2 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x001e }
            monitor-exit(r0);	 Catch:{ InterruptedException -> 0x0000 }
            if (r1 == 0) goto L_0x0000;	 Catch:{ InterruptedException -> 0x0000 }
        L_0x001a:
            r1.timedOut();	 Catch:{ InterruptedException -> 0x0000 }
            goto L_0x0000;	 Catch:{ InterruptedException -> 0x0000 }
        L_0x001e:
            r1 = move-exception;	 Catch:{ InterruptedException -> 0x0000 }
            monitor-exit(r0);	 Catch:{ InterruptedException -> 0x0000 }
            goto L_0x0022;	 Catch:{ InterruptedException -> 0x0000 }
        L_0x0021:
            throw r1;
        L_0x0022:
            goto L_0x0021;
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.AsyncTimeout.Watchdog.run():void");
        }
    }

    protected void timedOut() {
    }

    public final void enter() {
        if ((this.inQueue ^ 1) != 0) {
            long timeoutNanos = timeoutNanos();
            boolean hasDeadline = hasDeadline();
            if (timeoutNanos != 0 || hasDeadline) {
                this.inQueue = true;
                Companion.scheduleTimeout(this, timeoutNanos, hasDeadline);
                return;
            }
            return;
        }
        throw new IllegalStateException("Unbalanced enter/exit".toString());
    }

    public final boolean exit() {
        if (!this.inQueue) {
            return false;
        }
        this.inQueue = false;
        return Companion.cancelScheduledTimeout(this);
    }

    private final long remainingNanos(long j) {
        return this.timeoutAt - j;
    }

    @NotNull
    public final Sink sink(@NotNull Sink sink) {
        Intrinsics.checkParameterIsNotNull(sink, "sink");
        return new AsyncTimeout$sink$1(this, sink);
    }

    @NotNull
    public final Source source(@NotNull Source source) {
        Intrinsics.checkParameterIsNotNull(source, LogConstants.ENTER_SOURCE);
        return new AsyncTimeout$source$1(this, source);
    }

    public final <T> T withTimeout(@NotNull Function0<? extends T> function0) {
        Intrinsics.checkParameterIsNotNull(function0, "block");
        enter();
        try {
            function0 = function0.invoke();
            InlineMarker.finallyStart(1);
            if (exit()) {
                throw access$newTimeoutException(null);
            }
            InlineMarker.finallyEnd(1);
            return function0;
        } catch (IOException e) {
            function0 = e;
            if (exit()) {
                function0 = access$newTimeoutException(function0);
            }
            throw function0;
        } catch (Throwable th) {
            InlineMarker.finallyStart(1);
            boolean exit = exit();
            InlineMarker.finallyEnd(1);
        }
    }

    @NotNull
    @PublishedApi
    public final IOException access$newTimeoutException(@Nullable IOException iOException) {
        return newTimeoutException(iOException);
    }

    @NotNull
    protected IOException newTimeoutException(@Nullable IOException iOException) {
        IOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }
}
