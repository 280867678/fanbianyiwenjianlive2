package androidx.camera.lifecycle;

import android.content.Context;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraInfoUnavailableException;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.CameraX;
import androidx.camera.core.CameraXConfig;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.core.util.Preconditions;
import androidx.lifecycle.LifecycleOwner;
import com.google.common.util.concurrent.ListenableFuture;

public final class ProcessCameraProvider implements LifecycleCameraProvider {
    private static final ProcessCameraProvider sAppInstance = new ProcessCameraProvider();

    @NonNull
    public static ListenableFuture<ProcessCameraProvider> getInstance(@NonNull Context context) {
        Preconditions.checkNotNull(context);
        return Futures.transform(CameraX.getOrCreateInstance(context), -$$Lambda$ProcessCameraProvider$TYjfluwv4_m1lcHTHHt4JLTu5vc.INSTANCE, CameraXExecutors.directExecutor());
    }

    @RestrictTo({Scope.TESTS})
    public static void initializeInstance(@NonNull Context context, @NonNull CameraXConfig cameraXConfig) {
        Futures.addCallback(CameraX.initialize(context, cameraXConfig), new FutureCallback<Void>() {
            public void onSuccess(@Nullable Void voidR) {
            }

            public void onFailure(Throwable th) {
                throw new RuntimeException(th);
            }
        }, CameraXExecutors.directExecutor());
    }

    @NonNull
    @RestrictTo({Scope.TESTS})
    public ListenableFuture<Void> shutdown() {
        return CameraX.shutdown();
    }

    @MainThread
    @NonNull
    public Camera bindToLifecycle(@NonNull LifecycleOwner lifecycleOwner, @NonNull CameraSelector cameraSelector, @NonNull UseCase... useCaseArr) {
        return CameraX.bindToLifecycle(lifecycleOwner, cameraSelector, useCaseArr);
    }

    public boolean isBound(@NonNull UseCase useCase) {
        return CameraX.isBound(useCase);
    }

    @MainThread
    public void unbind(@NonNull UseCase... useCaseArr) {
        CameraX.unbind(useCaseArr);
    }

    @MainThread
    public void unbindAll() {
        CameraX.unbindAll();
    }

    public boolean hasCamera(@NonNull CameraSelector cameraSelector) throws CameraInfoUnavailableException {
        return CameraX.hasCamera(cameraSelector);
    }

    private ProcessCameraProvider() {
    }
}
