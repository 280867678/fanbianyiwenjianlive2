package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DescriptorUtilKt {
    @Nullable
    public static final ClassDescriptor resolveClassByFqName(@NotNull ModuleDescriptor moduleDescriptor, @NotNull FqName fqName, @NotNull LookupLocation lookupLocation) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "$this$resolveClassByFqName");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(lookupLocation, "lookupLocation");
        if (fqName.isRoot()) {
            return null;
        }
        FqName parent = fqName.parent();
        String str = "fqName.parent()";
        Intrinsics.checkNotNullExpressionValue(parent, str);
        ResolutionScope memberScope = moduleDescriptor.getPackage(parent).getMemberScope();
        Name shortName = fqName.shortName();
        String str2 = "fqName.shortName()";
        Intrinsics.checkNotNullExpressionValue(shortName, str2);
        ClassifierDescriptor contributedClassifier = memberScope.getContributedClassifier(shortName, lookupLocation);
        if (!(contributedClassifier instanceof ClassDescriptor)) {
            contributedClassifier = null;
        }
        ClassDescriptor classDescriptor = (ClassDescriptor) contributedClassifier;
        if (classDescriptor != null) {
            return classDescriptor;
        }
        parent = fqName.parent();
        Intrinsics.checkNotNullExpressionValue(parent, str);
        moduleDescriptor = resolveClassByFqName(moduleDescriptor, parent, lookupLocation);
        if (moduleDescriptor != null) {
            moduleDescriptor = moduleDescriptor.getUnsubstitutedInnerClassesScope();
            if (moduleDescriptor != null) {
                fqName = fqName.shortName();
                Intrinsics.checkNotNullExpressionValue(fqName, str2);
                moduleDescriptor = moduleDescriptor.getContributedClassifier(fqName, lookupLocation);
                if ((moduleDescriptor instanceof ClassDescriptor) == null) {
                    moduleDescriptor = null;
                }
                return (ClassDescriptor) moduleDescriptor;
            }
        }
        moduleDescriptor = null;
        if ((moduleDescriptor instanceof ClassDescriptor) == null) {
            moduleDescriptor = null;
        }
        return (ClassDescriptor) moduleDescriptor;
    }
}
