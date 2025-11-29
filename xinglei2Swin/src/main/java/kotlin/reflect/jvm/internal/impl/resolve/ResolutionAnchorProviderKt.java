package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor.Capability;
import org.jetbrains.annotations.NotNull;

public final class ResolutionAnchorProviderKt {
    @NotNull
    private static final Capability<ResolutionAnchorProvider> RESOLUTION_ANCHOR_PROVIDER_CAPABILITY = new Capability("ResolutionAnchorProvider");

    @NotNull
    public static final Capability<ResolutionAnchorProvider> getRESOLUTION_ANCHOR_PROVIDER_CAPABILITY() {
        return RESOLUTION_ANCHOR_PROVIDER_CAPABILITY;
    }
}
