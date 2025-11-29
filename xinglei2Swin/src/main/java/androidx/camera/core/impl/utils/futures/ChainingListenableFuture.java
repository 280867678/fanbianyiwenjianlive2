package androidx.camera.core.impl.utils.futures;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

class ChainingListenableFuture<I, O> extends FutureChain<O> implements Runnable {
    @Nullable
    private AsyncFunction<? super I, ? extends O> mFunction;
    @Nullable
    private ListenableFuture<? extends I> mInputFuture;
    private final BlockingQueue<Boolean> mMayInterruptIfRunningChannel = new LinkedBlockingQueue(1);
    private final CountDownLatch mOutputCreated = new CountDownLatch(1);
    @Nullable
    volatile ListenableFuture<? extends O> mOutputFuture;

    ChainingListenableFuture(@NonNull AsyncFunction<? super I, ? extends O> asyncFunction, @NonNull ListenableFuture<? extends I> listenableFuture) {
        this.mFunction = (AsyncFunction) Preconditions.checkNotNull(asyncFunction);
        this.mInputFuture = (ListenableFuture) Preconditions.checkNotNull(listenableFuture);
    }

    @Nullable
    public O get() throws InterruptedException, ExecutionException {
        if (!isDone()) {
            Future future = this.mInputFuture;
            if (future != null) {
                future.get();
            }
            this.mOutputCreated.await();
            future = this.mOutputFuture;
            if (future != null) {
                future.get();
            }
        }
        return super.get();
    }

    @Nullable
    public O get(long j, @NonNull TimeUnit timeUnit) throws TimeoutException, ExecutionException, InterruptedException {
        if (!isDone()) {
            long nanoTime;
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j = timeUnit2.convert(j, timeUnit);
                timeUnit = TimeUnit.NANOSECONDS;
            }
            Future future = this.mInputFuture;
            if (future != null) {
                nanoTime = System.nanoTime();
                future.get(j, timeUnit);
                j -= Math.max(0, System.nanoTime() - nanoTime);
            }
            nanoTime = System.nanoTime();
            if (this.mOutputCreated.await(j, timeUnit)) {
                j -= Math.max(0, System.nanoTime() - nanoTime);
                future = this.mOutputFuture;
                if (future != null) {
                    future.get(j, timeUnit);
                }
            } else {
                throw new TimeoutException();
            }
        }
        return super.get(j, timeUnit);
    }

    public boolean cancel(boolean z) {
        if (!super.cancel(z)) {
            return false;
        }
        putUninterruptibly(this.mMayInterruptIfRunningChannel, Boolean.valueOf(z));
        cancel(this.mInputFuture, z);
        cancel(this.mOutputFuture, z);
        return true;
    }

    private void cancel(@Nullable Future<?> future, boolean z) {
        if (future != null) {
            future.cancel(z);
        }
    }

    public void run() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = 0;
        r1 = r4.mInputFuture;	 Catch:{ CancellationException -> 0x004e, ExecutionException -> 0x0045 }
        r1 = androidx.camera.core.impl.utils.futures.Futures.getUninterruptibly(r1);	 Catch:{ CancellationException -> 0x004e, ExecutionException -> 0x0045 }
        r2 = r4.mFunction;	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
        r1 = r2.apply(r1);	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
        r4.mOutputFuture = r1;	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
        r2 = r4.isCancelled();	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
        if (r2 == 0) goto L_0x0030;	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
    L_0x0015:
        r2 = r4.mMayInterruptIfRunningChannel;	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
        r2 = r4.takeUninterruptibly(r2);	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
        r2 = (java.lang.Boolean) r2;	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
        r2 = r2.booleanValue();	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
        r1.cancel(r2);	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
        r4.mOutputFuture = r0;	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
    L_0x0026:
        r4.mFunction = r0;
        r4.mInputFuture = r0;
        r0 = r4.mOutputCreated;
        r0.countDown();
        return;
    L_0x0030:
        r2 = new androidx.camera.core.impl.utils.futures.ChainingListenableFuture$1;	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
        r2.<init>(r1);	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
        r3 = androidx.camera.core.impl.utils.executor.CameraXExecutors.directExecutor();	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
        r1.addListener(r2, r3);	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
        goto L_0x005a;	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
    L_0x003d:
        r1 = move-exception;	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
        goto L_0x006d;	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
    L_0x003f:
        r1 = move-exception;	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
        goto L_0x0053;	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
    L_0x0041:
        r1 = move-exception;	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
        goto L_0x0057;	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
    L_0x0043:
        r1 = move-exception;	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
        goto L_0x0064;	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
    L_0x0045:
        r1 = move-exception;	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
        r1 = r1.getCause();	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
        r4.setException(r1);	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
        goto L_0x0026;	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
    L_0x004e:
        r1 = 0;	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
        r4.cancel(r1);	 Catch:{ UndeclaredThrowableException -> 0x0043, Exception -> 0x0041, Error -> 0x003f }
        goto L_0x0026;
    L_0x0053:
        r4.setException(r1);	 Catch:{ all -> 0x003d }
        goto L_0x005a;	 Catch:{ all -> 0x003d }
    L_0x0057:
        r4.setException(r1);	 Catch:{ all -> 0x003d }
    L_0x005a:
        r4.mFunction = r0;
        r4.mInputFuture = r0;
        r0 = r4.mOutputCreated;
        r0.countDown();
        goto L_0x006c;
    L_0x0064:
        r1 = r1.getCause();	 Catch:{ all -> 0x003d }
        r4.setException(r1);	 Catch:{ all -> 0x003d }
        goto L_0x005a;
    L_0x006c:
        return;
    L_0x006d:
        r4.mFunction = r0;
        r4.mInputFuture = r0;
        r0 = r4.mOutputCreated;
        r0.countDown();
        goto L_0x0078;
    L_0x0077:
        throw r1;
    L_0x0078:
        goto L_0x0077;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.futures.ChainingListenableFuture.run():void");
    }

    private <E> E takeUninterruptibly(@androidx.annotation.NonNull java.util.concurrent.BlockingQueue<E> r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = 0;
    L_0x0001:
        r2 = r2.take();	 Catch:{ InterruptedException -> 0x001a, all -> 0x000f }
        if (r0 == 0) goto L_0x000e;
    L_0x0007:
        r0 = java.lang.Thread.currentThread();
        r0.interrupt();
    L_0x000e:
        return r2;
    L_0x000f:
        r2 = move-exception;
        if (r0 == 0) goto L_0x0019;
    L_0x0012:
        r0 = java.lang.Thread.currentThread();
        r0.interrupt();
    L_0x0019:
        throw r2;
    L_0x001a:
        r0 = 1;
        goto L_0x0001;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.futures.ChainingListenableFuture.takeUninterruptibly(java.util.concurrent.BlockingQueue):E");
    }

    private <E> void putUninterruptibly(@androidx.annotation.NonNull java.util.concurrent.BlockingQueue<E> r2, @androidx.annotation.NonNull E r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = 0;
    L_0x0001:
        r2.put(r3);	 Catch:{ InterruptedException -> 0x0019, all -> 0x000e }
        if (r0 == 0) goto L_0x000d;
    L_0x0006:
        r2 = java.lang.Thread.currentThread();
        r2.interrupt();
    L_0x000d:
        return;
    L_0x000e:
        r2 = move-exception;
        if (r0 == 0) goto L_0x0018;
    L_0x0011:
        r3 = java.lang.Thread.currentThread();
        r3.interrupt();
    L_0x0018:
        throw r2;
    L_0x0019:
        r0 = 1;
        goto L_0x0001;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.futures.ChainingListenableFuture.putUninterruptibly(java.util.concurrent.BlockingQueue, java.lang.Object):void");
    }
}
