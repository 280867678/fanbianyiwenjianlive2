package androidx.camera.core.impl;

import android.os.Build;
import android.os.Build.VERSION;
import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;

@AutoValue
public abstract class DeviceProperties {
    @NonNull
    public abstract String manufacturer();

    @NonNull
    public abstract String model();

    public abstract int sdkVersion();

    @NonNull
    public static DeviceProperties create() {
        return create(Build.MANUFACTURER, Build.MODEL, VERSION.SDK_INT);
    }

    @NonNull
    public static DeviceProperties create(@NonNull String str, @NonNull String str2, int i) {
        return new AutoValue_DeviceProperties(str, str2, i);
    }
}
