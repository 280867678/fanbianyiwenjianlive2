package androidx.camera.core;

import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.camera.core.SurfaceRequest.Result;
import com.alipay.sdk.util.i;

final class AutoValue_SurfaceRequest_Result extends Result {
    private final int resultCode;
    private final Surface surface;

    AutoValue_SurfaceRequest_Result(int i, Surface surface) {
        this.resultCode = i;
        if (surface != null) {
            this.surface = surface;
            return;
        }
        throw new NullPointerException("Null surface");
    }

    public int getResultCode() {
        return this.resultCode;
    }

    @NonNull
    public Surface getSurface() {
        return this.surface;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Result{resultCode=");
        stringBuilder.append(this.resultCode);
        stringBuilder.append(", surface=");
        stringBuilder.append(this.surface);
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Result)) {
            return false;
        }
        Result result = (Result) obj;
        if (this.resultCode != result.getResultCode() || this.surface.equals(result.getSurface()) == null) {
            z = false;
        }
        return z;
    }

    public int hashCode() {
        return ((this.resultCode ^ 1000003) * 1000003) ^ this.surface.hashCode();
    }
}
