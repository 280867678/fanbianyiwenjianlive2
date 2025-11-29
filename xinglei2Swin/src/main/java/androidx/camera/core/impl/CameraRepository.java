package androidx.camera.core.impl;

import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.UseCaseGroup.StateChangeCallback;
import androidx.concurrent.futures.CallbackToFutureAdapter.Completer;
import androidx.core.util.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public final class CameraRepository implements StateChangeCallback {
    private static final String TAG = "CameraRepository";
    @GuardedBy("mCamerasLock")
    private final Map<String, CameraInternal> mCameras = new HashMap();
    private final Object mCamerasLock = new Object();
    @GuardedBy("mCamerasLock")
    private Completer<Void> mDeinitCompleter;
    @GuardedBy("mCamerasLock")
    private ListenableFuture<Void> mDeinitFuture;
    @GuardedBy("mCamerasLock")
    private final Set<CameraInternal> mReleasingCameras = new HashSet();

    public void init(@NonNull CameraFactory cameraFactory) {
        synchronized (this.mCamerasLock) {
            try {
                for (String str : cameraFactory.getAvailableCameraIds()) {
                    String str2 = TAG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Added camera: ");
                    stringBuilder.append(str);
                    Log.d(str2, stringBuilder.toString());
                    this.mCameras.put(str, cameraFactory.getCamera(str));
                }
            } catch (CameraFactory cameraFactory2) {
                throw new IllegalStateException("Unable to enumerate cameras", cameraFactory2);
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @androidx.annotation.NonNull
    public com.google.common.util.concurrent.ListenableFuture<java.lang.Void> deinit() {
        /*
        r6 = this;
        r0 = r6.mCamerasLock;
        monitor-enter(r0);
        r1 = r6.mCameras;	 Catch:{ all -> 0x0061 }
        r1 = r1.isEmpty();	 Catch:{ all -> 0x0061 }
        if (r1 == 0) goto L_0x0019;
    L_0x000b:
        r1 = r6.mDeinitFuture;	 Catch:{ all -> 0x0061 }
        if (r1 != 0) goto L_0x0015;
    L_0x000f:
        r1 = 0;
        r1 = androidx.camera.core.impl.utils.futures.Futures.immediateFuture(r1);	 Catch:{ all -> 0x0061 }
        goto L_0x0017;
    L_0x0015:
        r1 = r6.mDeinitFuture;	 Catch:{ all -> 0x0061 }
    L_0x0017:
        monitor-exit(r0);	 Catch:{ all -> 0x0061 }
        return r1;
    L_0x0019:
        r1 = r6.mDeinitFuture;	 Catch:{ all -> 0x0061 }
        if (r1 != 0) goto L_0x0028;
    L_0x001d:
        r1 = new androidx.camera.core.impl.-$$Lambda$CameraRepository$GfCuwjwqCywAr4DgCn1JSOYgBEg;	 Catch:{ all -> 0x0061 }
        r1.<init>(r6);	 Catch:{ all -> 0x0061 }
        r1 = androidx.concurrent.futures.CallbackToFutureAdapter.getFuture(r1);	 Catch:{ all -> 0x0061 }
        r6.mDeinitFuture = r1;	 Catch:{ all -> 0x0061 }
    L_0x0028:
        r2 = r6.mReleasingCameras;	 Catch:{ all -> 0x0061 }
        r3 = r6.mCameras;	 Catch:{ all -> 0x0061 }
        r3 = r3.values();	 Catch:{ all -> 0x0061 }
        r2.addAll(r3);	 Catch:{ all -> 0x0061 }
        r2 = r6.mCameras;	 Catch:{ all -> 0x0061 }
        r2 = r2.values();	 Catch:{ all -> 0x0061 }
        r2 = r2.iterator();	 Catch:{ all -> 0x0061 }
    L_0x003d:
        r3 = r2.hasNext();	 Catch:{ all -> 0x0061 }
        if (r3 == 0) goto L_0x005a;
    L_0x0043:
        r3 = r2.next();	 Catch:{ all -> 0x0061 }
        r3 = (androidx.camera.core.impl.CameraInternal) r3;	 Catch:{ all -> 0x0061 }
        r4 = r3.release();	 Catch:{ all -> 0x0061 }
        r5 = new androidx.camera.core.impl.-$$Lambda$CameraRepository$vZy2hmnvCLGH5kuV_-iaqXOZ0ng;	 Catch:{ all -> 0x0061 }
        r5.<init>(r6, r3);	 Catch:{ all -> 0x0061 }
        r3 = androidx.camera.core.impl.utils.executor.CameraXExecutors.directExecutor();	 Catch:{ all -> 0x0061 }
        r4.addListener(r5, r3);	 Catch:{ all -> 0x0061 }
        goto L_0x003d;
    L_0x005a:
        r2 = r6.mCameras;	 Catch:{ all -> 0x0061 }
        r2.clear();	 Catch:{ all -> 0x0061 }
        monitor-exit(r0);	 Catch:{ all -> 0x0061 }
        return r1;
    L_0x0061:
        r1 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x0061 }
        goto L_0x0065;
    L_0x0064:
        throw r1;
    L_0x0065:
        goto L_0x0064;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.CameraRepository.deinit():com.google.common.util.concurrent.ListenableFuture<java.lang.Void>");
    }

    public /* synthetic */ Object lambda$deinit$0$CameraRepository(Completer completer) throws Exception {
        Preconditions.checkState(Thread.holdsLock(this.mCamerasLock));
        this.mDeinitCompleter = completer;
        return "CameraRepository-deinit";
    }

    public /* synthetic */ void lambda$deinit$1$CameraRepository(CameraInternal cameraInternal) {
        synchronized (this.mCamerasLock) {
            this.mReleasingCameras.remove(cameraInternal);
            if (this.mReleasingCameras.isEmpty() != null) {
                Preconditions.checkNotNull(this.mDeinitCompleter);
                this.mDeinitCompleter.set(null);
                this.mDeinitCompleter = null;
                this.mDeinitFuture = null;
            }
        }
    }

    @NonNull
    public CameraInternal getCamera(@NonNull String str) {
        CameraInternal cameraInternal;
        synchronized (this.mCamerasLock) {
            cameraInternal = (CameraInternal) this.mCameras.get(str);
            if (cameraInternal != null) {
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Invalid camera: ");
                stringBuilder.append(str);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        return cameraInternal;
    }

    @NonNull
    public Set<CameraInternal> getCameras() {
        Set hashSet;
        synchronized (this.mCamerasLock) {
            hashSet = new HashSet(this.mCameras.values());
        }
        return hashSet;
    }

    @NonNull
    Set<String> getCameraIds() {
        Set hashSet;
        synchronized (this.mCamerasLock) {
            hashSet = new HashSet(this.mCameras.keySet());
        }
        return hashSet;
    }

    public void onGroupActive(@NonNull UseCaseGroup useCaseGroup) {
        synchronized (this.mCamerasLock) {
            for (Entry entry : useCaseGroup.getCameraIdToUseCaseMap().entrySet()) {
                attachUseCasesToCamera(getCamera((String) entry.getKey()), (Set) entry.getValue());
            }
        }
    }

    @GuardedBy("mCamerasLock")
    private void attachUseCasesToCamera(CameraInternal cameraInternal, Set<UseCase> set) {
        cameraInternal.addOnlineUseCase(set);
    }

    public void onGroupInactive(@NonNull UseCaseGroup useCaseGroup) {
        synchronized (this.mCamerasLock) {
            for (Entry entry : useCaseGroup.getCameraIdToUseCaseMap().entrySet()) {
                detachUseCasesFromCamera(getCamera((String) entry.getKey()), (Set) entry.getValue());
            }
        }
    }

    @GuardedBy("mCamerasLock")
    private void detachUseCasesFromCamera(CameraInternal cameraInternal, Set<UseCase> set) {
        cameraInternal.removeOnlineUseCase(set);
    }
}
