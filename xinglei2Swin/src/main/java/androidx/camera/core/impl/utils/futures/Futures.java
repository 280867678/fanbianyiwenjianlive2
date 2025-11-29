package androidx.camera.core.impl.utils.futures;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.arch.core.util.Function;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import androidx.core.util.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;

public final class Futures {
    private static final Function<?, ?> IDENTITY_FUNCTION = new Function<Object, Object>() {
        public Object apply(Object obj) {
            return obj;
        }
    };

    /* renamed from: androidx.camera.core.impl.utils.futures.Futures$1 */
    class AnonymousClass1 implements AsyncFunction<I, O> {
        final /* synthetic */ Function val$function;

        AnonymousClass1(Function function) {
            this.val$function = function;
        }

        public ListenableFuture<O> apply(I i) {
            return Futures.immediateFuture(this.val$function.apply(i));
        }
    }

    /* renamed from: androidx.camera.core.impl.utils.futures.Futures$3 */
    class AnonymousClass3 implements FutureCallback<I> {
        final /* synthetic */ Completer val$completer;
        final /* synthetic */ Function val$function;

        AnonymousClass3(Completer completer, Function function) {
            this.val$completer = completer;
            this.val$function = function;
        }

        public void onSuccess(@Nullable I i) {
            try {
                this.val$completer.set(this.val$function.apply(i));
            } catch (I i2) {
                this.val$completer.setException(i2);
            }
        }

        public void onFailure(Throwable th) {
            this.val$completer.setException(th);
        }
    }

    /* renamed from: androidx.camera.core.impl.utils.futures.Futures$4 */
    class AnonymousClass4 implements Runnable {
        final /* synthetic */ ListenableFuture val$input;

        AnonymousClass4(ListenableFuture listenableFuture) {
            this.val$input = listenableFuture;
        }

        public void run() {
            this.val$input.cancel(true);
        }
    }

    private static final class CallbackListener<V> implements Runnable {
        final FutureCallback<? super V> mCallback;
        final Future<V> mFuture;

        CallbackListener(Future<V> future, FutureCallback<? super V> futureCallback) {
            this.mFuture = future;
            this.mCallback = futureCallback;
        }

        public void run() {
            Throwable e;
            try {
                this.mCallback.onSuccess(Futures.getDone(this.mFuture));
            } catch (ExecutionException e2) {
                this.mCallback.onFailure(e2.getCause());
            } catch (RuntimeException e3) {
                e = e3;
                this.mCallback.onFailure(e);
            } catch (Error e4) {
                e = e4;
                this.mCallback.onFailure(e);
            }
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(CallbackListener.class.getSimpleName());
            stringBuilder.append(",");
            stringBuilder.append(this.mCallback);
            return stringBuilder.toString();
        }
    }

    @NonNull
    public static <V> ListenableFuture<V> immediateFuture(@Nullable V v) {
        if (v == null) {
            return ImmediateFuture.nullFuture();
        }
        return new ImmediateSuccessfulFuture(v);
    }

    @NonNull
    public static <V> ListenableFuture<V> immediateFailedFuture(@NonNull Throwable th) {
        return new ImmediateFailedFuture(th);
    }

    @NonNull
    public static <V> ScheduledFuture<V> immediateFailedScheduledFuture(@NonNull Throwable th) {
        return new ImmediateFailedScheduledFuture(th);
    }

    @NonNull
    public static <I, O> ListenableFuture<O> transformAsync(@NonNull ListenableFuture<I> listenableFuture, @NonNull AsyncFunction<? super I, ? extends O> asyncFunction, @NonNull Executor executor) {
        Object chainingListenableFuture = new ChainingListenableFuture(asyncFunction, listenableFuture);
        listenableFuture.addListener(chainingListenableFuture, executor);
        return chainingListenableFuture;
    }

    @NonNull
    public static <I, O> ListenableFuture<O> transform(@NonNull ListenableFuture<I> listenableFuture, @NonNull Function<? super I, ? extends O> function, @NonNull Executor executor) {
        Preconditions.checkNotNull(function);
        return transformAsync(listenableFuture, new AnonymousClass1(function), executor);
    }

    public static <V> void propagate(@NonNull ListenableFuture<V> listenableFuture, @NonNull Completer<V> completer) {
        propagateTransform(listenableFuture, IDENTITY_FUNCTION, completer, CameraXExecutors.directExecutor());
    }

    public static <I, O> void propagateTransform(@NonNull ListenableFuture<I> listenableFuture, @NonNull Function<? super I, ? extends O> function, @NonNull Completer<O> completer, @NonNull Executor executor) {
        propagateTransform(true, listenableFuture, function, completer, executor);
    }

    private static <I, O> void propagateTransform(boolean z, @NonNull ListenableFuture<I> listenableFuture, @NonNull Function<? super I, ? extends O> function, @NonNull Completer<O> completer, @NonNull Executor executor) {
        Preconditions.checkNotNull(listenableFuture);
        Preconditions.checkNotNull(function);
        Preconditions.checkNotNull(completer);
        Preconditions.checkNotNull(executor);
        addCallback(listenableFuture, new AnonymousClass3(completer, function), executor);
        if (z) {
            completer.addCancellationListener(new AnonymousClass4(listenableFuture), CameraXExecutors.directExecutor());
        }
    }

    @NonNull
    public static <V> ListenableFuture<V> nonCancellationPropagating(@NonNull ListenableFuture<V> listenableFuture) {
        Preconditions.checkNotNull(listenableFuture);
        if (listenableFuture.isDone()) {
            return listenableFuture;
        }
        return CallbackToFutureAdapter.getFuture(new -$$Lambda$Futures$BFJU90gKHywJ5fHtASrMxI3JslQ(listenableFuture));
    }

    static /* synthetic */ Object lambda$nonCancellationPropagating$0(ListenableFuture listenableFuture, Completer completer) throws Exception {
        propagateTransform(false, listenableFuture, IDENTITY_FUNCTION, completer, CameraXExecutors.directExecutor());
        completer = new StringBuilder();
        completer.append("nonCancellationPropagating[");
        completer.append(listenableFuture);
        completer.append("]");
        return completer.toString();
    }

    @NonNull
    public static <V> ListenableFuture<List<V>> successfulAsList(@NonNull Collection<? extends ListenableFuture<? extends V>> collection) {
        return new ListFuture(new ArrayList(collection), false, CameraXExecutors.directExecutor());
    }

    @NonNull
    public static <V> ListenableFuture<List<V>> allAsList(@NonNull Collection<? extends ListenableFuture<? extends V>> collection) {
        return new ListFuture(new ArrayList(collection), true, CameraXExecutors.directExecutor());
    }

    public static <V> void addCallback(@NonNull ListenableFuture<V> listenableFuture, @NonNull FutureCallback<? super V> futureCallback, @NonNull Executor executor) {
        Preconditions.checkNotNull(futureCallback);
        listenableFuture.addListener(new CallbackListener(listenableFuture, futureCallback), executor);
    }

    @Nullable
    public static <V> V getDone(@NonNull Future<V> future) throws ExecutionException {
        boolean isDone = future.isDone();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Future was expected to be done, ");
        stringBuilder.append(future);
        Preconditions.checkState(isDone, stringBuilder.toString());
        return getUninterruptibly(future);
    }

    @androidx.annotation.Nullable
    public static <V> V getUninterruptibly(@androidx.annotation.NonNull java.util.concurrent.Future<V> r1) throws java.util.concurrent.ExecutionException {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.futures.Futures.getUninterruptibly(java.util.concurrent.Future):V");
    }

    private Futures() {
    }
}
