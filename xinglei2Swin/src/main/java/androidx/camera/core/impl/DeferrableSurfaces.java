package androidx.camera.core.impl;

import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.DeferrableSurface.SurfaceClosedException;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class DeferrableSurfaces {

    /* renamed from: androidx.camera.core.impl.DeferrableSurfaces$1 */
    class AnonymousClass1 implements FutureCallback<List<Surface>> {
        final /* synthetic */ Completer val$completer;
        final /* synthetic */ boolean val$removeNullSurfaces;
        final /* synthetic */ ScheduledFuture val$scheduledFuture;

        AnonymousClass1(boolean z, Completer completer, ScheduledFuture scheduledFuture) {
            this.val$removeNullSurfaces = z;
            this.val$completer = completer;
            this.val$scheduledFuture = scheduledFuture;
        }

        public void onSuccess(@Nullable List<Surface> list) {
            List arrayList = new ArrayList(list);
            if (this.val$removeNullSurfaces != null) {
                arrayList.removeAll(Collections.singleton(null));
            }
            this.val$completer.set(arrayList);
            this.val$scheduledFuture.cancel(true);
        }

        public void onFailure(Throwable th) {
            this.val$completer.set(Collections.unmodifiableList(Collections.emptyList()));
            this.val$scheduledFuture.cancel(true);
        }
    }

    private DeferrableSurfaces() {
    }

    @NonNull
    public static ListenableFuture<List<Surface>> surfaceListWithTimeout(@NonNull Collection<DeferrableSurface> collection, boolean z, long j, @NonNull Executor executor, @NonNull ScheduledExecutorService scheduledExecutorService) {
        List arrayList = new ArrayList();
        for (DeferrableSurface surface : collection) {
            arrayList.add(surface.getSurface());
        }
        return CallbackToFutureAdapter.getFuture(new -$$Lambda$DeferrableSurfaces$_eJ7iY3oHlcbhnrK9kAok8keF3w(arrayList, scheduledExecutorService, executor, j, z));
    }

    static /* synthetic */ Object lambda$surfaceListWithTimeout$3(List list, ScheduledExecutorService scheduledExecutorService, Executor executor, long j, boolean z, Completer completer) throws Exception {
        list = Futures.successfulAsList(list);
        scheduledExecutorService = scheduledExecutorService.schedule(new -$$Lambda$DeferrableSurfaces$1M8fKlBzTzms6mhVK_pmWAC05CU(executor, list, completer, j), j, TimeUnit.MILLISECONDS);
        completer.addCancellationListener(new -$$Lambda$DeferrableSurfaces$pmCedm8iLOMS-IHrIv-Uw2AJ038(list), executor);
        Futures.addCallback(list, new AnonymousClass1(z, completer, scheduledExecutorService), executor);
        return "surfaceList";
    }

    static /* synthetic */ void lambda$surfaceListWithTimeout$0(ListenableFuture listenableFuture, Completer completer, long j) {
        if (!listenableFuture.isDone()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot complete surfaceList within ");
            stringBuilder.append(j);
            completer.setException(new TimeoutException(stringBuilder.toString()));
            listenableFuture.cancel(true);
        }
    }

    public static boolean tryIncrementAll(@androidx.annotation.NonNull java.util.List<androidx.camera.core.impl.DeferrableSurface> r0) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        incrementAll(r0);	 Catch:{ SurfaceClosedException -> 0x0005 }
        r0 = 1;
        return r0;
    L_0x0005:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.DeferrableSurfaces.tryIncrementAll(java.util.List):boolean");
    }

    public static void incrementAll(@NonNull List<DeferrableSurface> list) throws SurfaceClosedException {
        if (!list.isEmpty()) {
            int i = 0;
            do {
                try {
                    ((DeferrableSurface) list.get(i)).incrementUseCount();
                    i++;
                } catch (SurfaceClosedException e) {
                    for (i--; i >= 0; i--) {
                        ((DeferrableSurface) list.get(i)).decrementUseCount();
                    }
                    throw e;
                }
            } while (i < list.size());
        }
    }

    public static void decrementAll(@NonNull List<DeferrableSurface> list) {
        for (DeferrableSurface decrementUseCount : list) {
            decrementUseCount.decrementUseCount();
        }
    }
}
