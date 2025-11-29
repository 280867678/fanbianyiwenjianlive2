package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.camera.core.impl.SurfaceConfig.ConfigSize;
import androidx.camera.core.impl.SurfaceConfig.ConfigType;
import com.alipay.sdk.util.i;

final class AutoValue_SurfaceConfig extends SurfaceConfig {
    private final ConfigSize configSize;
    private final ConfigType configType;

    AutoValue_SurfaceConfig(ConfigType configType, ConfigSize configSize) {
        if (configType != null) {
            this.configType = configType;
            if (configSize != null) {
                this.configSize = configSize;
                return;
            }
            throw new NullPointerException("Null configSize");
        }
        throw new NullPointerException("Null configType");
    }

    @NonNull
    public ConfigType getConfigType() {
        return this.configType;
    }

    @NonNull
    public ConfigSize getConfigSize() {
        return this.configSize;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SurfaceConfig{configType=");
        stringBuilder.append(this.configType);
        stringBuilder.append(", configSize=");
        stringBuilder.append(this.configSize);
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SurfaceConfig)) {
            return false;
        }
        SurfaceConfig surfaceConfig = (SurfaceConfig) obj;
        if (!this.configType.equals(surfaceConfig.getConfigType()) || this.configSize.equals(surfaceConfig.getConfigSize()) == null) {
            z = false;
        }
        return z;
    }

    public int hashCode() {
        return ((this.configType.hashCode() ^ 1000003) * 1000003) ^ this.configSize.hashCode();
    }
}
