package kotlin.reflect.jvm.internal.impl.incremental;

import com.seven.movie.commonservice.api.ApiConstant;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker.DO_NOTHING;
import kotlin.reflect.jvm.internal.impl.incremental.components.Position;
import kotlin.reflect.jvm.internal.impl.incremental.components.ScopeKind;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import org.jetbrains.annotations.NotNull;

public final class UtilsKt {
    public static final void record(@NotNull LookupTracker lookupTracker, @NotNull LookupLocation lookupLocation, @NotNull ClassDescriptor classDescriptor, @NotNull Name name) {
        Intrinsics.checkNotNullParameter(lookupTracker, "$this$record");
        Intrinsics.checkNotNullParameter(lookupLocation, ApiConstant.FROM);
        Intrinsics.checkNotNullParameter(classDescriptor, "scopeOwner");
        Intrinsics.checkNotNullParameter(name, "name");
        if (lookupTracker != DO_NOTHING.INSTANCE) {
            lookupLocation = lookupLocation.getLocation();
            if (lookupLocation != null) {
                Position position = lookupTracker.getRequiresPosition() ? lookupLocation.getPosition() : Position.Companion.getNO_POSITION();
                String filePath = lookupLocation.getFilePath();
                String asString = DescriptorUtils.getFqName(classDescriptor).asString();
                Intrinsics.checkNotNullExpressionValue(asString, "DescriptorUtils.getFqName(scopeOwner).asString()");
                ScopeKind scopeKind = ScopeKind.CLASSIFIER;
                String asString2 = name.asString();
                Intrinsics.checkNotNullExpressionValue(asString2, "name.asString()");
                lookupTracker.record(filePath, position, asString, scopeKind, asString2);
            }
        }
    }

    public static final void record(@NotNull LookupTracker lookupTracker, @NotNull LookupLocation lookupLocation, @NotNull PackageFragmentDescriptor packageFragmentDescriptor, @NotNull Name name) {
        Intrinsics.checkNotNullParameter(lookupTracker, "$this$record");
        Intrinsics.checkNotNullParameter(lookupLocation, ApiConstant.FROM);
        Intrinsics.checkNotNullParameter(packageFragmentDescriptor, "scopeOwner");
        Intrinsics.checkNotNullParameter(name, "name");
        packageFragmentDescriptor = packageFragmentDescriptor.getFqName().asString();
        Intrinsics.checkNotNullExpressionValue(packageFragmentDescriptor, "scopeOwner.fqName.asString()");
        name = name.asString();
        Intrinsics.checkNotNullExpressionValue(name, "name.asString()");
        recordPackageLookup(lookupTracker, lookupLocation, packageFragmentDescriptor, name);
    }

    public static final void recordPackageLookup(@NotNull LookupTracker lookupTracker, @NotNull LookupLocation lookupLocation, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(lookupTracker, "$this$recordPackageLookup");
        Intrinsics.checkNotNullParameter(lookupLocation, ApiConstant.FROM);
        Intrinsics.checkNotNullParameter(str, "packageFqName");
        Intrinsics.checkNotNullParameter(str2, "name");
        if (lookupTracker != DO_NOTHING.INSTANCE) {
            lookupLocation = lookupLocation.getLocation();
            if (lookupLocation != null) {
                lookupTracker.record(lookupLocation.getFilePath(), lookupTracker.getRequiresPosition() ? lookupLocation.getPosition() : Position.Companion.getNO_POSITION(), str, ScopeKind.PACKAGE, str2);
            }
        }
    }
}
