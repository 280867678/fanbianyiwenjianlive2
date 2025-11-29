package androidx.camera.core.impl;

import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.camera.core.Camera;
import androidx.camera.core.impl.CameraInternal.State;
import androidx.core.util.Preconditions;
import com.alipay.security.mobile.module.http.model.c;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.concurrent.Executor;

public final class CameraStateRegistry {
    private static final boolean DEBUG = Log.isLoggable(TAG, 3);
    private static final String TAG = "CameraStateRegistry";
    @GuardedBy("mLock")
    private int mAvailableCameras;
    @GuardedBy("mLock")
    private final Map<Camera, CameraRegistration> mCameraStates;
    private StringBuilder mDebugString;
    private final Object mLock;
    private final int mMaxAllowedOpenedCameras;

    private static class CameraRegistration {
        private final OnOpenAvailableListener mCameraAvailableListener;
        private final Executor mNotifyExecutor;
        private State mState;

        CameraRegistration(@Nullable State state, @NonNull Executor executor, @NonNull OnOpenAvailableListener onOpenAvailableListener) {
            this.mState = state;
            this.mNotifyExecutor = executor;
            this.mCameraAvailableListener = onOpenAvailableListener;
        }

        State setState(@Nullable State state) {
            State state2 = this.mState;
            this.mState = state;
            return state2;
        }

        State getState() {
            return this.mState;
        }

        void notifyListener() {
            try {
                Executor executor = this.mNotifyExecutor;
                OnOpenAvailableListener onOpenAvailableListener = this.mCameraAvailableListener;
                Objects.requireNonNull(onOpenAvailableListener);
                executor.execute(new -$$Lambda$q0-737uiXXnVhEez-6fh5OPQDB0(onOpenAvailableListener));
            } catch (Throwable e) {
                Log.e(CameraStateRegistry.TAG, "Unable to notify camera.", e);
            }
        }
    }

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
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Camera is already registered: ");
            stringBuilder.append(camera);
            Preconditions.checkState(z, stringBuilder.toString());
            this.mCameraStates.put(camera, new CameraRegistration(null, executor, onOpenAvailableListener));
        }
    }

    public boolean tryOpenCamera(@NonNull Camera camera) {
        synchronized (this.mLock) {
            CameraRegistration cameraRegistration = (CameraRegistration) Preconditions.checkNotNull((CameraRegistration) this.mCameraStates.get(camera), "Camera must first be registered with registerCamera()");
            if (DEBUG) {
                this.mDebugString.setLength(0);
                this.mDebugString.append(String.format(Locale.US, "tryOpenCamera(%s) [Available Cameras: %d, Already Open: %b (Previous state: %s)]", new Object[]{camera, Integer.valueOf(this.mAvailableCameras), Boolean.valueOf(isOpen(cameraRegistration.getState())), cameraRegistration.getState()}));
            }
            if (this.mAvailableCameras <= null) {
                if (isOpen(cameraRegistration.getState()) == null) {
                    camera = null;
                    if (DEBUG) {
                        StringBuilder stringBuilder = this.mDebugString;
                        Locale locale = Locale.US;
                        String str = " --> %s";
                        Object[] objArr = new Object[1];
                        objArr[0] = camera == null ? c.g : "FAIL";
                        stringBuilder.append(String.format(locale, str, objArr));
                        Log.d(TAG, this.mDebugString.toString());
                    }
                    if (camera != null) {
                        recalculateAvailableCameras();
                    }
                }
            }
            cameraRegistration.setState(State.OPENING);
            camera = true;
            if (DEBUG) {
                StringBuilder stringBuilder2 = this.mDebugString;
                Locale locale2 = Locale.US;
                String str2 = " --> %s";
                Object[] objArr2 = new Object[1];
                if (camera == null) {
                }
                objArr2[0] = camera == null ? c.g : "FAIL";
                stringBuilder2.append(String.format(locale2, str2, objArr2));
                Log.d(TAG, this.mDebugString.toString());
            }
            if (camera != null) {
                recalculateAvailableCameras();
            }
        }
        return camera;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void markCameraState(@androidx.annotation.NonNull androidx.camera.core.Camera r5, @androidx.annotation.NonNull androidx.camera.core.impl.CameraInternal.State r6) {
        /*
        r4 = this;
        r0 = r4.mLock;
        monitor-enter(r0);
        r1 = r4.mAvailableCameras;	 Catch:{ all -> 0x007e }
        r2 = androidx.camera.core.impl.CameraInternal.State.RELEASED;	 Catch:{ all -> 0x007e }
        if (r6 != r2) goto L_0x000e;
    L_0x0009:
        r2 = r4.unregisterCamera(r5);	 Catch:{ all -> 0x007e }
        goto L_0x0012;
    L_0x000e:
        r2 = r4.updateAndVerifyState(r5, r6);	 Catch:{ all -> 0x007e }
    L_0x0012:
        if (r2 != r6) goto L_0x0016;
    L_0x0014:
        monitor-exit(r0);	 Catch:{ all -> 0x007e }
        return;
    L_0x0016:
        r2 = 1;
        if (r1 >= r2) goto L_0x0050;
    L_0x0019:
        r1 = r4.mAvailableCameras;	 Catch:{ all -> 0x007e }
        if (r1 <= 0) goto L_0x0050;
    L_0x001d:
        r5 = new java.util.ArrayList;	 Catch:{ all -> 0x007e }
        r5.<init>();	 Catch:{ all -> 0x007e }
        r6 = r4.mCameraStates;	 Catch:{ all -> 0x007e }
        r6 = r6.entrySet();	 Catch:{ all -> 0x007e }
        r6 = r6.iterator();	 Catch:{ all -> 0x007e }
    L_0x002c:
        r1 = r6.hasNext();	 Catch:{ all -> 0x007e }
        if (r1 == 0) goto L_0x0066;
    L_0x0032:
        r1 = r6.next();	 Catch:{ all -> 0x007e }
        r1 = (java.util.Map.Entry) r1;	 Catch:{ all -> 0x007e }
        r2 = r1.getValue();	 Catch:{ all -> 0x007e }
        r2 = (androidx.camera.core.impl.CameraStateRegistry.CameraRegistration) r2;	 Catch:{ all -> 0x007e }
        r2 = r2.getState();	 Catch:{ all -> 0x007e }
        r3 = androidx.camera.core.impl.CameraInternal.State.PENDING_OPEN;	 Catch:{ all -> 0x007e }
        if (r2 != r3) goto L_0x002c;
    L_0x0046:
        r1 = r1.getValue();	 Catch:{ all -> 0x007e }
        r1 = (androidx.camera.core.impl.CameraStateRegistry.CameraRegistration) r1;	 Catch:{ all -> 0x007e }
        r5.add(r1);	 Catch:{ all -> 0x007e }
        goto L_0x002c;
    L_0x0050:
        r1 = androidx.camera.core.impl.CameraInternal.State.PENDING_OPEN;	 Catch:{ all -> 0x007e }
        if (r6 != r1) goto L_0x0065;
    L_0x0054:
        r6 = r4.mAvailableCameras;	 Catch:{ all -> 0x007e }
        if (r6 <= 0) goto L_0x0065;
    L_0x0058:
        r6 = r4.mCameraStates;	 Catch:{ all -> 0x007e }
        r5 = r6.get(r5);	 Catch:{ all -> 0x007e }
        r5 = (androidx.camera.core.impl.CameraStateRegistry.CameraRegistration) r5;	 Catch:{ all -> 0x007e }
        r5 = java.util.Collections.singletonList(r5);	 Catch:{ all -> 0x007e }
        goto L_0x0066;
    L_0x0065:
        r5 = 0;
    L_0x0066:
        monitor-exit(r0);	 Catch:{ all -> 0x007e }
        if (r5 == 0) goto L_0x007d;
    L_0x0069:
        r5 = r5.iterator();
    L_0x006d:
        r6 = r5.hasNext();
        if (r6 == 0) goto L_0x007d;
    L_0x0073:
        r6 = r5.next();
        r6 = (androidx.camera.core.impl.CameraStateRegistry.CameraRegistration) r6;
        r6.notifyListener();
        goto L_0x006d;
    L_0x007d:
        return;
    L_0x007e:
        r5 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x007e }
        goto L_0x0082;
    L_0x0081:
        throw r5;
    L_0x0082:
        goto L_0x0081;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.CameraStateRegistry.markCameraState(androidx.camera.core.Camera, androidx.camera.core.impl.CameraInternal$State):void");
    }

    @GuardedBy("mLock")
    @Nullable
    private State unregisterCamera(Camera camera) {
        CameraRegistration cameraRegistration = (CameraRegistration) this.mCameraStates.remove(camera);
        if (cameraRegistration == null) {
            return null;
        }
        recalculateAvailableCameras();
        return cameraRegistration.getState();
    }

    @GuardedBy("mLock")
    @Nullable
    private State updateAndVerifyState(@NonNull Camera camera, @NonNull State state) {
        State state2 = ((CameraRegistration) Preconditions.checkNotNull((CameraRegistration) this.mCameraStates.get(camera), "Cannot update state of camera which has not yet been registered. Register with CameraAvailabilityRegistry.registerCamera()")).setState(state);
        if (state == State.OPENING) {
            boolean z;
            if (!isOpen(state)) {
                if (state2 != State.OPENING) {
                    z = false;
                    Preconditions.checkState(z, "Cannot mark camera as opening until camera was successful at calling CameraAvailabilityRegistry.tryOpen()");
                }
            }
            z = true;
            Preconditions.checkState(z, "Cannot mark camera as opening until camera was successful at calling CameraAvailabilityRegistry.tryOpen()");
        }
        if (state2 != state) {
            recalculateAvailableCameras();
        }
        return state2;
    }

    private static boolean isOpen(@Nullable State state) {
        return (state == null || state.holdsCameraSlot() == null) ? null : true;
    }

    @WorkerThread
    @GuardedBy("mLock")
    private void recalculateAvailableCameras() {
        String str = "-------------------------------------------------------------------\n";
        String str2 = "%-45s%-22s\n";
        if (DEBUG) {
            this.mDebugString.setLength(0);
            this.mDebugString.append("Recalculating open cameras:\n");
            this.mDebugString.append(String.format(Locale.US, str2, new Object[]{"Camera", "State"}));
            this.mDebugString.append(str);
        }
        int i = 0;
        for (Entry entry : this.mCameraStates.entrySet()) {
            if (DEBUG) {
                String str3 = ((CameraRegistration) entry.getValue()).getState() != null ? ((CameraRegistration) entry.getValue()).getState().toString() : "UNKNOWN";
                this.mDebugString.append(String.format(Locale.US, str2, new Object[]{((Camera) entry.getKey()).toString(), str3}));
            }
            if (isOpen(((CameraRegistration) entry.getValue()).getState())) {
                i++;
            }
        }
        if (DEBUG) {
            this.mDebugString.append(str);
            this.mDebugString.append(String.format(Locale.US, "Open count: %d (Max allowed: %d)", new Object[]{Integer.valueOf(i), Integer.valueOf(this.mMaxAllowedOpenedCameras)}));
            Log.d(TAG, this.mDebugString.toString());
        }
        this.mAvailableCameras = Math.max(this.mMaxAllowedOpenedCameras - i, 0);
    }
}
