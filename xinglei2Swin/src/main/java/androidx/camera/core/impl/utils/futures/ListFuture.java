package androidx.camera.core.impl.utils.futures;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import androidx.concurrent.futures.CallbackToFutureAdapter.Resolver;
import androidx.core.util.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

class ListFuture<V> implements ListenableFuture<List<V>> {
    private final boolean mAllMustSucceed;
    @Nullable
    List<? extends ListenableFuture<? extends V>> mFutures;
    @NonNull
    private final AtomicInteger mRemaining;
    @NonNull
    private final ListenableFuture<List<V>> mResult = CallbackToFutureAdapter.getFuture(new Resolver<List<V>>() {
        public Object attachCompleter(@NonNull Completer<List<V>> completer) {
            Preconditions.checkState(ListFuture.this.mResultNotifier == null, "The result can only set once!");
            ListFuture.this.mResultNotifier = completer;
            completer = new StringBuilder();
            completer.append("ListFuture[");
            completer.append(this);
            completer.append("]");
            return completer.toString();
        }
    });
    Completer<List<V>> mResultNotifier;
    @Nullable
    List<V> mValues;

    ListFuture(@NonNull List<? extends ListenableFuture<? extends V>> list, boolean z, @NonNull Executor executor) {
        this.mFutures = (List) Preconditions.checkNotNull(list);
        this.mValues = new ArrayList(list.size());
        this.mAllMustSucceed = z;
        this.mRemaining = new AtomicInteger(list.size());
        init(executor);
    }

    private void init(@NonNull Executor executor) {
        addListener(new Runnable() {
            public void run() {
                ListFuture listFuture = ListFuture.this;
                listFuture.mValues = null;
                listFuture.mFutures = null;
            }
        }, CameraXExecutors.directExecutor());
        if (this.mFutures.isEmpty()) {
            this.mResultNotifier.set(new ArrayList(this.mValues));
            return;
        }
        for (int i = 0; i < this.mFutures.size(); i++) {
            this.mValues.add(null);
        }
        List list = this.mFutures;
        for (int i2 = 0; i2 < list.size(); i2++) {
            final ListenableFuture listenableFuture = (ListenableFuture) list.get(i2);
            listenableFuture.addListener(new Runnable() {
                public void run() {
                    ListFuture.this.setOneValue(i2, listenableFuture);
                }
            }, executor);
        }
    }

    void setOneValue(int r7, @androidx.annotation.NonNull java.util.concurrent.Future<? extends V> r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = "Less than 0 remaining futures";
        r1 = r6.mValues;
        r2 = r6.isDone();
        if (r2 != 0) goto L_0x0104;
    L_0x000a:
        if (r1 != 0) goto L_0x000e;
    L_0x000c:
        goto L_0x0104;
    L_0x000e:
        r2 = 1;
        r3 = 0;
        r4 = r8.isDone();	 Catch:{ CancellationException -> 0x00ba, ExecutionException -> 0x0091, RuntimeException -> 0x006c, Error -> 0x004b }
        r5 = "Tried to set value from future which is not done";	 Catch:{ CancellationException -> 0x00ba, ExecutionException -> 0x0091, RuntimeException -> 0x006c, Error -> 0x004b }
        androidx.core.util.Preconditions.checkState(r4, r5);	 Catch:{ CancellationException -> 0x00ba, ExecutionException -> 0x0091, RuntimeException -> 0x006c, Error -> 0x004b }
        r8 = androidx.camera.core.impl.utils.futures.Futures.getUninterruptibly(r8);	 Catch:{ CancellationException -> 0x00ba, ExecutionException -> 0x0091, RuntimeException -> 0x006c, Error -> 0x004b }
        r1.set(r7, r8);	 Catch:{ CancellationException -> 0x00ba, ExecutionException -> 0x0091, RuntimeException -> 0x006c, Error -> 0x004b }
        r7 = r6.mRemaining;
        r7 = r7.decrementAndGet();
        if (r7 < 0) goto L_0x0029;
    L_0x0028:
        goto L_0x002a;
    L_0x0029:
        r2 = 0;
    L_0x002a:
        androidx.core.util.Preconditions.checkState(r2, r0);
        if (r7 != 0) goto L_0x00dd;
    L_0x002f:
        r7 = r6.mValues;
        if (r7 == 0) goto L_0x003f;
    L_0x0033:
        r8 = r6.mResultNotifier;
        r0 = new java.util.ArrayList;
        r0.<init>(r7);
    L_0x003a:
        r8.set(r0);
        goto L_0x00dd;
    L_0x003f:
        r7 = r6.isDone();
        androidx.core.util.Preconditions.checkState(r7);
        goto L_0x00dd;
    L_0x0048:
        r7 = move-exception;
        goto L_0x00de;
    L_0x004b:
        r7 = move-exception;
        r8 = r6.mResultNotifier;	 Catch:{ all -> 0x0048 }
        r8.setException(r7);	 Catch:{ all -> 0x0048 }
        r7 = r6.mRemaining;
        r7 = r7.decrementAndGet();
        if (r7 < 0) goto L_0x005a;
    L_0x0059:
        goto L_0x005b;
    L_0x005a:
        r2 = 0;
    L_0x005b:
        androidx.core.util.Preconditions.checkState(r2, r0);
        if (r7 != 0) goto L_0x00dd;
    L_0x0060:
        r7 = r6.mValues;
        if (r7 == 0) goto L_0x003f;
    L_0x0064:
        r8 = r6.mResultNotifier;
        r0 = new java.util.ArrayList;
        r0.<init>(r7);
        goto L_0x003a;
    L_0x006c:
        r7 = move-exception;
        r8 = r6.mAllMustSucceed;	 Catch:{ all -> 0x0048 }
        if (r8 == 0) goto L_0x0076;	 Catch:{ all -> 0x0048 }
    L_0x0071:
        r8 = r6.mResultNotifier;	 Catch:{ all -> 0x0048 }
        r8.setException(r7);	 Catch:{ all -> 0x0048 }
    L_0x0076:
        r7 = r6.mRemaining;
        r7 = r7.decrementAndGet();
        if (r7 < 0) goto L_0x007f;
    L_0x007e:
        goto L_0x0080;
    L_0x007f:
        r2 = 0;
    L_0x0080:
        androidx.core.util.Preconditions.checkState(r2, r0);
        if (r7 != 0) goto L_0x00dd;
    L_0x0085:
        r7 = r6.mValues;
        if (r7 == 0) goto L_0x003f;
    L_0x0089:
        r8 = r6.mResultNotifier;
        r0 = new java.util.ArrayList;
        r0.<init>(r7);
        goto L_0x003a;
    L_0x0091:
        r7 = move-exception;
        r8 = r6.mAllMustSucceed;	 Catch:{ all -> 0x0048 }
        if (r8 == 0) goto L_0x009f;	 Catch:{ all -> 0x0048 }
    L_0x0096:
        r8 = r6.mResultNotifier;	 Catch:{ all -> 0x0048 }
        r7 = r7.getCause();	 Catch:{ all -> 0x0048 }
        r8.setException(r7);	 Catch:{ all -> 0x0048 }
    L_0x009f:
        r7 = r6.mRemaining;
        r7 = r7.decrementAndGet();
        if (r7 < 0) goto L_0x00a8;
    L_0x00a7:
        goto L_0x00a9;
    L_0x00a8:
        r2 = 0;
    L_0x00a9:
        androidx.core.util.Preconditions.checkState(r2, r0);
        if (r7 != 0) goto L_0x00dd;
    L_0x00ae:
        r7 = r6.mValues;
        if (r7 == 0) goto L_0x003f;
    L_0x00b2:
        r8 = r6.mResultNotifier;
        r0 = new java.util.ArrayList;
        r0.<init>(r7);
        goto L_0x003a;
    L_0x00ba:
        r7 = r6.mAllMustSucceed;	 Catch:{ all -> 0x0048 }
        if (r7 == 0) goto L_0x00c1;	 Catch:{ all -> 0x0048 }
    L_0x00be:
        r6.cancel(r3);	 Catch:{ all -> 0x0048 }
    L_0x00c1:
        r7 = r6.mRemaining;
        r7 = r7.decrementAndGet();
        if (r7 < 0) goto L_0x00ca;
    L_0x00c9:
        goto L_0x00cb;
    L_0x00ca:
        r2 = 0;
    L_0x00cb:
        androidx.core.util.Preconditions.checkState(r2, r0);
        if (r7 != 0) goto L_0x00dd;
    L_0x00d0:
        r7 = r6.mValues;
        if (r7 == 0) goto L_0x003f;
    L_0x00d4:
        r8 = r6.mResultNotifier;
        r0 = new java.util.ArrayList;
        r0.<init>(r7);
        goto L_0x003a;
    L_0x00dd:
        return;
    L_0x00de:
        r8 = r6.mRemaining;
        r8 = r8.decrementAndGet();
        if (r8 < 0) goto L_0x00e7;
    L_0x00e6:
        goto L_0x00e8;
    L_0x00e7:
        r2 = 0;
    L_0x00e8:
        androidx.core.util.Preconditions.checkState(r2, r0);
        if (r8 != 0) goto L_0x0103;
    L_0x00ed:
        r8 = r6.mValues;
        if (r8 == 0) goto L_0x00fc;
    L_0x00f1:
        r0 = r6.mResultNotifier;
        r1 = new java.util.ArrayList;
        r1.<init>(r8);
        r0.set(r1);
        goto L_0x0103;
    L_0x00fc:
        r8 = r6.isDone();
        androidx.core.util.Preconditions.checkState(r8);
    L_0x0103:
        throw r7;
    L_0x0104:
        r7 = r6.mAllMustSucceed;
        r8 = "Future was done before all dependencies completed";
        androidx.core.util.Preconditions.checkState(r7, r8);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.futures.ListFuture.setOneValue(int, java.util.concurrent.Future):void");
    }

    public void addListener(@NonNull Runnable runnable, @NonNull Executor executor) {
        this.mResult.addListener(runnable, executor);
    }

    public boolean cancel(boolean z) {
        List<ListenableFuture> list = this.mFutures;
        if (list != null) {
            for (ListenableFuture cancel : list) {
                cancel.cancel(z);
            }
        }
        return this.mResult.cancel(z);
    }

    public boolean isCancelled() {
        return this.mResult.isCancelled();
    }

    public boolean isDone() {
        return this.mResult.isDone();
    }

    @Nullable
    public List<V> get() throws InterruptedException, ExecutionException {
        callAllGets();
        return (List) this.mResult.get();
    }

    public List<V> get(long j, @NonNull TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        return (List) this.mResult.get(j, timeUnit);
    }

    private void callAllGets() throws java.lang.InterruptedException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r3.mFutures;
        if (r0 == 0) goto L_0x002d;
    L_0x0004:
        r1 = r3.isDone();
        if (r1 != 0) goto L_0x002d;
    L_0x000a:
        r0 = r0.iterator();
    L_0x000e:
        r1 = r0.hasNext();
        if (r1 == 0) goto L_0x002d;
    L_0x0014:
        r1 = r0.next();
        r1 = (com.google.common.util.concurrent.ListenableFuture) r1;
    L_0x001a:
        r2 = r1.isDone();
        if (r2 != 0) goto L_0x000e;
    L_0x0020:
        r1.get();	 Catch:{ Error -> 0x002b, InterruptedException -> 0x0029, all -> 0x0024 }
        goto L_0x001a;
    L_0x0024:
        r2 = r3.mAllMustSucceed;
        if (r2 == 0) goto L_0x001a;
    L_0x0028:
        return;
    L_0x0029:
        r0 = move-exception;
        throw r0;
    L_0x002b:
        r0 = move-exception;
        throw r0;
    L_0x002d:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.futures.ListFuture.callAllGets():void");
    }
}
