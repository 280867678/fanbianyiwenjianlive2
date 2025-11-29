package kotlin.reflect.jvm.internal.impl.platform;

import org.jetbrains.annotations.NotNull;

public abstract class SimplePlatform {
    @NotNull
    private final String platformName;
    @NotNull
    private final TargetPlatformVersion targetPlatformVersion;

    @NotNull
    public String toString() {
        Object targetName = getTargetName();
        if ((targetName.length() > 0 ? 1 : null) == null) {
            return this.platformName;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.platformName);
        stringBuilder.append(" (");
        stringBuilder.append(targetName);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }

    @NotNull
    public String getTargetName() {
        return getTargetPlatformVersion().getDescription();
    }

    @NotNull
    public TargetPlatformVersion getTargetPlatformVersion() {
        return this.targetPlatformVersion;
    }
}
