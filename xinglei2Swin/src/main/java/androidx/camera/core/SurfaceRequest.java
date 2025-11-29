package androidx.camera.core;

import android.annotation.SuppressLint;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.DeferrableSurface.SurfaceUnavailableException;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import androidx.core.util.Preconditions;
import com.google.auto.value.AutoValue;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

public final class SurfaceRequest {
    private DeferrableSurface mInternalDeferrableSurface = new DeferrableSurface() {
        @NonNull
        protected ListenableFuture<Surface> provideSurface() {
            return SurfaceRequest.this.mSurfaceFuture;
        }
    };
    private final Completer<Void> mRequestCancellationCompleter;
    private final Size mResolution;
    private final ListenableFuture<Void> mSessionStatusFuture;
    private final Completer<Surface> mSurfaceCompleter;
    final ListenableFuture<Surface> mSurfaceFuture;

    @AutoValue
    public static abstract class Result {
        public static final int RESULT_INVALID_SURFACE = 2;
        public static final int RESULT_REQUEST_CANCELLED = 1;
        public static final int RESULT_SURFACE_ALREADY_PROVIDED = 3;
        public static final int RESULT_SURFACE_USED_SUCCESSFULLY = 0;
        public static final int RESULT_WILL_NOT_PROVIDE_SURFACE = 4;

        @RestrictTo({Scope.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface ResultCode {
        }

        public abstract int getResultCode();

        @NonNull
        public abstract Surface getSurface();

        @NonNull
        static Result of(int i, @NonNull Surface surface) {
            return new AutoValue_SurfaceRequest_Result(i, surface);
        }

        Result() {
        }
    }

    private static final class RequestCancelledException extends RuntimeException {
        RequestCancelledException(@NonNull String str, @NonNull Throwable th) {
            super(str, th);
        }
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    public SurfaceRequest(@NonNull Size size) {
        this.mResolution = size;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SurfaceRequest[size: ");
        stringBuilder.append(size);
        stringBuilder.append(", id: ");
        stringBuilder.append(hashCode());
        stringBuilder.append("]");
        size = stringBuilder.toString();
        AtomicReference atomicReference = new AtomicReference(null);
        final ListenableFuture future = CallbackToFutureAdapter.getFuture(new -$$Lambda$SurfaceRequest$odG17THPHlbCF8n40ySxsMVBMjU(atomicReference, size));
        final Completer completer = (Completer) Preconditions.checkNotNull((Completer) atomicReference.get());
        this.mRequestCancellationCompleter = completer;
        AtomicReference atomicReference2 = new AtomicReference(null);
        this.mSessionStatusFuture = CallbackToFutureAdapter.getFuture(new -$$Lambda$SurfaceRequest$sEXLWXS66apbUecgY06U3wMjup4(atomicReference2, size));
        Futures.addCallback(this.mSessionStatusFuture, new FutureCallback<Void>() {
            public void onSuccess(@Nullable Void voidR) {
                Preconditions.checkState(completer.set(null));
            }

            public void onFailure(Throwable th) {
                if ((th instanceof RequestCancelledException) != null) {
                    Preconditions.checkState(future.cancel(false));
                } else {
                    Preconditions.checkState(completer.set(null));
                }
            }
        }, CameraXExecutors.directExecutor());
        completer = (Completer) Preconditions.checkNotNull((Completer) atomicReference2.get());
        AtomicReference atomicReference3 = new AtomicReference(null);
        this.mSurfaceFuture = CallbackToFutureAdapter.getFuture(new -$$Lambda$SurfaceRequest$izJhW7Kwab2vgiWRDUyBSJPuRwo(atomicReference3, size));
        this.mSurfaceCompleter = (Completer) Preconditions.checkNotNull((Completer) atomicReference3.get());
        final ListenableFuture terminationFuture = this.mInternalDeferrableSurface.getTerminationFuture();
        Futures.addCallback(this.mSurfaceFuture, new FutureCallback<Surface>() {
            public void onSuccess(@Nullable Surface surface) {
                Futures.propagate(terminationFuture, completer);
            }

            public void onFailure(Throwable th) {
                if (th instanceof CancellationException) {
                    Completer completer = completer;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(size);
                    stringBuilder.append(" cancelled.");
                    Preconditions.checkState(completer.setException(new RequestCancelledException(stringBuilder.toString(), th)));
                    return;
                }
                completer.set(null);
            }
        }, CameraXExecutors.directExecutor());
        terminationFuture.addListener(new -$$Lambda$SurfaceRequest$ngtA0g5dJH3w7teLIgUUOnvVWD4(), CameraXExecutors.directExecutor());
    }

    static /* synthetic */ Object lambda$new$0(AtomicReference atomicReference, String str, Completer completer) throws Exception {
        atomicReference.set(completer);
        atomicReference = new StringBuilder();
        atomicReference.append(str);
        atomicReference.append("-cancellation");
        return atomicReference.toString();
    }

    static /* synthetic */ Object lambda$new$1(AtomicReference atomicReference, String str, Completer completer) throws Exception {
        atomicReference.set(completer);
        atomicReference = new StringBuilder();
        atomicReference.append(str);
        atomicReference.append("-status");
        return atomicReference.toString();
    }

    static /* synthetic */ Object lambda$new$2(AtomicReference atomicReference, String str, Completer completer) throws Exception {
        atomicReference.set(completer);
        atomicReference = new StringBuilder();
        atomicReference.append(str);
        atomicReference.append("-Surface");
        return atomicReference.toString();
    }

    public /* synthetic */ void lambda$new$3$SurfaceRequest() {
        this.mSurfaceFuture.cancel(true);
    }

    @NonNull
    @RestrictTo({Scope.LIBRARY_GROUP})
    public DeferrableSurface getDeferrableSurface() {
        return this.mInternalDeferrableSurface;
    }

    @NonNull
    public Size getResolution() {
        return this.mResolution;
    }

    public void provideSurface(@androidx.annotation.NonNull final android.view.Surface r3, @androidx.annotation.NonNull java.util.concurrent.Executor r4, @androidx.annotation.NonNull final androidx.core.util.Consumer<androidx.camera.core.SurfaceRequest.Result> r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.mSurfaceCompleter;
        r0 = r0.set(r3);
        if (r0 != 0) goto L_0x0031;
    L_0x0008:
        r0 = r2.mSurfaceFuture;
        r0 = r0.isCancelled();
        if (r0 == 0) goto L_0x0011;
    L_0x0010:
        goto L_0x0031;
    L_0x0011:
        r0 = r2.mSurfaceFuture;
        r0 = r0.isDone();
        androidx.core.util.Preconditions.checkState(r0);
        r0 = r2.mSurfaceFuture;	 Catch:{ InterruptedException -> 0x0028, InterruptedException -> 0x0028 }
        r0.get();	 Catch:{ InterruptedException -> 0x0028, InterruptedException -> 0x0028 }
        r0 = new androidx.camera.core.-$$Lambda$SurfaceRequest$aC9bT1pfUxuJxiP2CHR2nby0fcw;	 Catch:{ InterruptedException -> 0x0028, InterruptedException -> 0x0028 }
        r0.<init>(r5, r3);	 Catch:{ InterruptedException -> 0x0028, InterruptedException -> 0x0028 }
        r4.execute(r0);	 Catch:{ InterruptedException -> 0x0028, InterruptedException -> 0x0028 }
        goto L_0x003b;
    L_0x0028:
        r0 = new androidx.camera.core.-$$Lambda$SurfaceRequest$1B-FEIX2iizhnKAclUlsKNJ3zuM;
        r0.<init>(r5, r3);
        r4.execute(r0);
        goto L_0x003b;
    L_0x0031:
        r0 = r2.mSessionStatusFuture;
        r1 = new androidx.camera.core.SurfaceRequest$4;
        r1.<init>(r5, r3);
        androidx.camera.core.impl.utils.futures.Futures.addCallback(r0, r1, r4);
    L_0x003b:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.SurfaceRequest.provideSurface(android.view.Surface, java.util.concurrent.Executor, androidx.core.util.Consumer):void");
    }

    public boolean willNotProvideSurface() {
        return this.mSurfaceCompleter.setException(new SurfaceUnavailableException("Surface request will not complete."));
    }

    @SuppressLint({"PairedRegistration"})
    public void addRequestCancellationListener(@NonNull Executor executor, @NonNull Runnable runnable) {
        this.mRequestCancellationCompleter.addCancellationListener(runnable, executor);
    }
}
