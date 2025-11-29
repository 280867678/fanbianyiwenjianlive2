package androidx.camera.core;

import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;

final class CameraClosedException extends RuntimeException {
    @RestrictTo({Scope.LIBRARY_GROUP})
    CameraClosedException(String str, Throwable th) {
        super(str, th);
    }

    @RestrictTo({Scope.LIBRARY_GROUP})
    CameraClosedException(String str) {
        super(str);
    }
}
