package androidx.camera.core.internal;

import com.alipay.sdk.util.i;

final class AutoValue_ImmutableZoomState extends ImmutableZoomState {
    private final float linearZoom;
    private final float maxZoomRatio;
    private final float minZoomRatio;
    private final float zoomRatio;

    AutoValue_ImmutableZoomState(float f, float f2, float f3, float f4) {
        this.zoomRatio = f;
        this.maxZoomRatio = f2;
        this.minZoomRatio = f3;
        this.linearZoom = f4;
    }

    public float getZoomRatio() {
        return this.zoomRatio;
    }

    public float getMaxZoomRatio() {
        return this.maxZoomRatio;
    }

    public float getMinZoomRatio() {
        return this.minZoomRatio;
    }

    public float getLinearZoom() {
        return this.linearZoom;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ImmutableZoomState{zoomRatio=");
        stringBuilder.append(this.zoomRatio);
        stringBuilder.append(", maxZoomRatio=");
        stringBuilder.append(this.maxZoomRatio);
        stringBuilder.append(", minZoomRatio=");
        stringBuilder.append(this.minZoomRatio);
        stringBuilder.append(", linearZoom=");
        stringBuilder.append(this.linearZoom);
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableZoomState)) {
            return false;
        }
        ImmutableZoomState immutableZoomState = (ImmutableZoomState) obj;
        if (Float.floatToIntBits(this.zoomRatio) != Float.floatToIntBits(immutableZoomState.getZoomRatio()) || Float.floatToIntBits(this.maxZoomRatio) != Float.floatToIntBits(immutableZoomState.getMaxZoomRatio()) || Float.floatToIntBits(this.minZoomRatio) != Float.floatToIntBits(immutableZoomState.getMinZoomRatio()) || Float.floatToIntBits(this.linearZoom) != Float.floatToIntBits(immutableZoomState.getLinearZoom())) {
            z = false;
        }
        return z;
    }

    public int hashCode() {
        return ((((((Float.floatToIntBits(this.zoomRatio) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.maxZoomRatio)) * 1000003) ^ Float.floatToIntBits(this.minZoomRatio)) * 1000003) ^ Float.floatToIntBits(this.linearZoom);
    }
}
