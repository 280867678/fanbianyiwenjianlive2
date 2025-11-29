package androidx.camera.core.impl;

import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.camera.core.Camera;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.CameraStateRegistry;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final class CameraStateRegistry {
    @GuardedBy("mLock")
    private int mAvailableCameras;
    @GuardedBy("mLock")
    private final Map<Camera, CameraRegistration> mCameraStates;
    private StringBuilder mDebugString;
    private final Object mLock;
    private final int mMaxAllowedOpenedCameras;
    private static final String TAG = "CameraStateRegistry";
    private static final boolean DEBUG = Log.isLoggable(TAG, 3);

    /* loaded from: classes.dex */
    public interface OnOpenAvailableListener {
        void onOpenAvailable();
    }

    public CameraStateRegistry(int i) {
        this.mDebugString = DEBUG ? new StringBuilder() : null;
        this.mLock = new Object();
        this.mCameraStates = new HashMap();
        this.mMaxAllowedOpenedCameras = i;
        synchronized ("mLock") {
            this.mAvailableCameras = this.mMaxAllowedOpenedCameras;
        }
    }

    public void registerCamera(@NonNull Camera camera, @NonNull Executor executor, @NonNull OnOpenAvailableListener onOpenAvailableListener) {
        synchronized (this.mLock) {
            boolean z = !this.mCameraStates.containsKey(camera);
            Preconditions.checkState(z, "Camera is already registered: " + camera);
            this.mCameraStates.put(camera, new CameraRegistration(null, executor, onOpenAvailableListener));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0069 A[Catch: all -> 0x0093, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0019, B:7:0x004e, B:9:0x0052, B:13:0x005f, B:14:0x0065, B:16:0x0069, B:20:0x0078, B:22:0x008e, B:23:0x0091), top: B:28:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008e A[Catch: all -> 0x0093, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0019, B:7:0x004e, B:9:0x0052, B:13:0x005f, B:14:0x0065, B:16:0x0069, B:20:0x0078, B:22:0x008e, B:23:0x0091), top: B:28:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean tryOpenCamera(@androidx.annotation.NonNull androidx.camera.core.Camera r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.mLock
            monitor-enter(r0)
            java.util.Map<androidx.camera.core.Camera, androidx.camera.core.impl.CameraStateRegistry$CameraRegistration> r1 = r9.mCameraStates     // Catch: all -> 0x0093
            java.lang.Object r1 = r1.get(r10)     // Catch: all -> 0x0093
            androidx.camera.core.impl.CameraStateRegistry$CameraRegistration r1 = (androidx.camera.core.impl.CameraStateRegistry.CameraRegistration) r1     // Catch: all -> 0x0093
            java.lang.String r2 = "Camera must first be registered with registerCamera()"
            java.lang.Object r1 = androidx.core.util.Preconditions.checkNotNull(r1, r2)     // Catch: all -> 0x0093
            androidx.camera.core.impl.CameraStateRegistry$CameraRegistration r1 = (androidx.camera.core.impl.CameraStateRegistry.CameraRegistration) r1     // Catch: all -> 0x0093
            boolean r2 = androidx.camera.core.impl.CameraStateRegistry.DEBUG     // Catch: all -> 0x0093
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x004e
            java.lang.StringBuilder r2 = r9.mDebugString     // Catch: all -> 0x0093
            r2.setLength(r4)     // Catch: all -> 0x0093
            java.lang.StringBuilder r2 = r9.mDebugString     // Catch: all -> 0x0093
            java.util.Locale r5 = java.util.Locale.US     // Catch: all -> 0x0093
            java.lang.String r6 = "tryOpenCamera(%s) [Available Cameras: %d, Already Open: %b (Previous state: %s)]"
            r7 = 4
            java.lang.Object[] r7 = new java.lang.Object[r7]     // Catch: all -> 0x0093
            r7[r4] = r10     // Catch: all -> 0x0093
            int r10 = r9.mAvailableCameras     // Catch: all -> 0x0093
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: all -> 0x0093
            r7[r3] = r10     // Catch: all -> 0x0093
            r10 = 2
            androidx.camera.core.impl.CameraInternal$State r8 = r1.getState()     // Catch: all -> 0x0093
            boolean r8 = isOpen(r8)     // Catch: all -> 0x0093
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)     // Catch: all -> 0x0093
            r7[r10] = r8     // Catch: all -> 0x0093
            r10 = 3
            androidx.camera.core.impl.CameraInternal$State r8 = r1.getState()     // Catch: all -> 0x0093
            r7[r10] = r8     // Catch: all -> 0x0093
            java.lang.String r10 = java.lang.String.format(r5, r6, r7)     // Catch: all -> 0x0093
            r2.append(r10)     // Catch: all -> 0x0093
        L_0x004e:
            int r10 = r9.mAvailableCameras     // Catch: all -> 0x0093
            if (r10 > 0) goto L_0x005f
            androidx.camera.core.impl.CameraInternal$State r10 = r1.getState()     // Catch: all -> 0x0093
            boolean r10 = isOpen(r10)     // Catch: all -> 0x0093
            if (r10 == 0) goto L_0x005d
            goto L_0x005f
        L_0x005d:
            r10 = 0
            goto L_0x0065
        L_0x005f:
            androidx.camera.core.impl.CameraInternal$State r10 = androidx.camera.core.impl.CameraInternal.State.OPENING     // Catch: all -> 0x0093
            r1.setState(r10)     // Catch: all -> 0x0093
            r10 = 1
        L_0x0065:
            boolean r1 = androidx.camera.core.impl.CameraStateRegistry.DEBUG     // Catch: all -> 0x0093
            if (r1 == 0) goto L_0x008c
            java.lang.StringBuilder r1 = r9.mDebugString     // Catch: all -> 0x0093
            java.util.Locale r2 = java.util.Locale.US     // Catch: all -> 0x0093
            java.lang.String r5 = " --> %s"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: all -> 0x0093
            if (r10 == 0) goto L_0x0076
            java.lang.String r6 = "SUCCESS"
            goto L_0x0078
        L_0x0076:
            java.lang.String r6 = "FAIL"
        L_0x0078:
            r3[r4] = r6     // Catch: all -> 0x0093
            java.lang.String r2 = java.lang.String.format(r2, r5, r3)     // Catch: all -> 0x0093
            r1.append(r2)     // Catch: all -> 0x0093
            java.lang.String r1 = "CameraStateRegistry"
            java.lang.StringBuilder r2 = r9.mDebugString     // Catch: all -> 0x0093
            java.lang.String r2 = r2.toString()     // Catch: all -> 0x0093
            android.util.Log.d(r1, r2)     // Catch: all -> 0x0093
        L_0x008c:
            if (r10 == 0) goto L_0x0091
            r9.recalculateAvailableCameras()     // Catch: all -> 0x0093
        L_0x0091:
            monitor-exit(r0)     // Catch: all -> 0x0093
            return r10
        L_0x0093:
            r10 = move-exception
            monitor-exit(r0)     // Catch: all -> 0x0093
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.CameraStateRegistry.tryOpenCamera(androidx.camera.core.Camera):boolean");
    }

    public void markCameraState(@NonNull Camera camera, @NonNull CameraInternal.State state) {
        CameraInternal.State state2;
        List<CameraRegistration> list;
        synchronized (this.mLock) {
            int i = this.mAvailableCameras;
            if (state == CameraInternal.State.RELEASED) {
                state2 = unregisterCamera(camera);
            } else {
                state2 = updateAndVerifyState(camera, state);
            }
            if (state2 != state) {
                if (i >= 1 || this.mAvailableCameras <= 0) {
                    list = (state != CameraInternal.State.PENDING_OPEN || this.mAvailableCameras <= 0) ? null : Collections.singletonList(this.mCameraStates.get(camera));
                } else {
                    list = new ArrayList();
                    for (Map.Entry<Camera, CameraRegistration> entry : this.mCameraStates.entrySet()) {
                        if (entry.getValue().getState() == CameraInternal.State.PENDING_OPEN) {
                            list.add(entry.getValue());
                        }
                    }
                }
                if (list != null) {
                    for (CameraRegistration cameraRegistration : list) {
                        cameraRegistration.notifyListener();
                    }
                }
            }
        }
    }

    @Nullable
    @GuardedBy("mLock")
    private CameraInternal.State unregisterCamera(Camera camera) {
        CameraRegistration remove = this.mCameraStates.remove(camera);
        if (remove == null) {
            return null;
        }
        recalculateAvailableCameras();
        return remove.getState();
    }

    @Nullable
    @GuardedBy("mLock")
    private CameraInternal.State updateAndVerifyState(@NonNull Camera camera, @NonNull CameraInternal.State state) {
        CameraInternal.State state2 = ((CameraRegistration) Preconditions.checkNotNull(this.mCameraStates.get(camera), "Cannot update state of camera which has not yet been registered. Register with CameraAvailabilityRegistry.registerCamera()")).setState(state);
        if (state == CameraInternal.State.OPENING) {
            Preconditions.checkState(isOpen(state) || state2 == CameraInternal.State.OPENING, "Cannot mark camera as opening until camera was successful at calling CameraAvailabilityRegistry.tryOpen()");
        }
        if (state2 != state) {
            recalculateAvailableCameras();
        }
        return state2;
    }

    private static boolean isOpen(@Nullable CameraInternal.State state) {
        return state != null && state.holdsCameraSlot();
    }

    @GuardedBy("mLock")
    @WorkerThread
    private void recalculateAvailableCameras() {
        if (DEBUG) {
            this.mDebugString.setLength(0);
            this.mDebugString.append("Recalculating open cameras:\n");
            this.mDebugString.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            this.mDebugString.append("-------------------------------------------------------------------\n");
        }
        int i = 0;
        for (Map.Entry<Camera, CameraRegistration> entry : this.mCameraStates.entrySet()) {
            if (DEBUG) {
                this.mDebugString.append(String.format(Locale.US, "%-45s%-22s\n", entry.getKey().toString(), entry.getValue().getState() != null ? entry.getValue().getState().toString() : "UNKNOWN"));
            }
            if (isOpen(entry.getValue().getState())) {
                i++;
            }
        }
        if (DEBUG) {
            this.mDebugString.append("-------------------------------------------------------------------\n");
            this.mDebugString.append(String.format(Locale.US, "Open count: %d (Max allowed: %d)", Integer.valueOf(i), Integer.valueOf(this.mMaxAllowedOpenedCameras)));
            Log.d(TAG, this.mDebugString.toString());
        }
        this.mAvailableCameras = Math.max(this.mMaxAllowedOpenedCameras - i, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class CameraRegistration {
        private final OnOpenAvailableListener mCameraAvailableListener;
        private final Executor mNotifyExecutor;
        private CameraInternal.State mState;

        CameraRegistration(@Nullable CameraInternal.State state, @NonNull Executor executor, @NonNull OnOpenAvailableListener onOpenAvailableListener) {
            this.mState = state;
            this.mNotifyExecutor = executor;
            this.mCameraAvailableListener = onOpenAvailableListener;
        }

        CameraInternal.State setState(@Nullable CameraInternal.State state) {
            CameraInternal.State state2 = this.mState;
            this.mState = state;
            return state2;
        }

        CameraInternal.State getState() {
            return this.mState;
        }

        void notifyListener() {
            try {
                Executor executor = this.mNotifyExecutor;
                final OnOpenAvailableListener onOpenAvailableListener = this.mCameraAvailableListener;
                Objects.requireNonNull(onOpenAvailableListener);
                executor.execute(new Runnable() { // from class: androidx.camera.core.impl.-$$Lambda$q0-737uiXXnVhEez-6fh5OPQDB0
                    @Override // java.lang.Runnable
                    public final void run() {
                        CameraStateRegistry.OnOpenAvailableListener.this.onOpenAvailable();
                    }
                });
            } catch (RejectedExecutionException e) {
                Log.e(CameraStateRegistry.TAG, "Unable to notify camera.", e);
            }
        }
    }
}
