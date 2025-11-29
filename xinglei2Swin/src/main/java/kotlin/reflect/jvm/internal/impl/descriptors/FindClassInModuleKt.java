package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.ResolutionAnchorProvider;
import kotlin.reflect.jvm.internal.impl.resolve.ResolutionAnchorProviderKt;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FindClassInModuleKt {
    @Nullable
    public static final ClassDescriptor findClassAcrossModuleDependencies(@NotNull ModuleDescriptor moduleDescriptor, @NotNull ClassId classId) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "$this$findClassAcrossModuleDependencies");
        Intrinsics.checkNotNullParameter(classId, "classId");
        moduleDescriptor = findClassifierAcrossModuleDependencies(moduleDescriptor, classId);
        if ((moduleDescriptor instanceof ClassDescriptor) == null) {
            moduleDescriptor = null;
        }
        return (ClassDescriptor) moduleDescriptor;
    }

    @NotNull
    public static final ClassDescriptor findNonGenericClassAcrossDependencies(@NotNull ModuleDescriptor moduleDescriptor, @NotNull ClassId classId, @NotNull NotFoundClasses notFoundClasses) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "$this$findNonGenericClassAcrossDependencies");
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        moduleDescriptor = findClassAcrossModuleDependencies(moduleDescriptor, classId);
        if (moduleDescriptor != null) {
            return moduleDescriptor;
        }
        return notFoundClasses.getClass(classId, SequencesKt.toList(SequencesKt.map(SequencesKt.generateSequence(classId, FindClassInModuleKt$findNonGenericClassAcrossDependencies$typeParametersCount$1.INSTANCE), FindClassInModuleKt$findNonGenericClassAcrossDependencies$typeParametersCount$2.INSTANCE)));
    }

    @Nullable
    public static final TypeAliasDescriptor findTypeAliasAcrossModuleDependencies(@NotNull ModuleDescriptor moduleDescriptor, @NotNull ClassId classId) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "$this$findTypeAliasAcrossModuleDependencies");
        Intrinsics.checkNotNullParameter(classId, "classId");
        moduleDescriptor = findClassifierAcrossModuleDependencies(moduleDescriptor, classId);
        if ((moduleDescriptor instanceof TypeAliasDescriptor) == null) {
            moduleDescriptor = null;
        }
        return (TypeAliasDescriptor) moduleDescriptor;
    }

    @Nullable
    public static final ClassifierDescriptor findClassifierAcrossModuleDependencies(@NotNull ModuleDescriptor moduleDescriptor, @NotNull ClassId classId) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "$this$findClassifierAcrossModuleDependencies");
        Intrinsics.checkNotNullParameter(classId, "classId");
        ResolutionAnchorProvider resolutionAnchorProvider = (ResolutionAnchorProvider) moduleDescriptor.getCapability(ResolutionAnchorProviderKt.getRESOLUTION_ANCHOR_PROVIDER_CAPABILITY());
        ModuleDescriptor resolutionAnchor = resolutionAnchorProvider != null ? resolutionAnchorProvider.getResolutionAnchor(moduleDescriptor) : null;
        String str = "name";
        String str2 = "segments.first()";
        String str3 = "classId.relativeClassName.pathSegments()";
        String str4 = "classId.packageFqName";
        List pathSegments;
        Object first;
        ClassDescriptor classDescriptor;
        if (resolutionAnchor == null) {
            FqName packageFqName = classId.getPackageFqName();
            Intrinsics.checkNotNullExpressionValue(packageFqName, str4);
            moduleDescriptor = moduleDescriptor.getPackage(packageFqName);
            pathSegments = classId.getRelativeClassName().pathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, str3);
            moduleDescriptor = moduleDescriptor.getMemberScope();
            first = CollectionsKt___CollectionsKt.first(pathSegments);
            Intrinsics.checkNotNullExpressionValue(first, str2);
            moduleDescriptor = moduleDescriptor.getContributedClassifier((Name) first, NoLookupLocation.FROM_DESERIALIZATION);
            if (moduleDescriptor == null) {
                return null;
            }
            for (Name name : pathSegments.subList(1, pathSegments.size())) {
                if (!(moduleDescriptor instanceof ClassDescriptor)) {
                    return null;
                }
                moduleDescriptor = ((ClassDescriptor) moduleDescriptor).getUnsubstitutedInnerClassesScope();
                Intrinsics.checkNotNullExpressionValue(name, str);
                moduleDescriptor = moduleDescriptor.getContributedClassifier(name, NoLookupLocation.FROM_DESERIALIZATION);
                if (!(moduleDescriptor instanceof ClassDescriptor)) {
                    moduleDescriptor = null;
                }
                classDescriptor = (ClassDescriptor) moduleDescriptor;
                if (classDescriptor == null) {
                    return null;
                }
            }
        } else {
            FqName packageFqName2 = classId.getPackageFqName();
            Intrinsics.checkNotNullExpressionValue(packageFqName2, str4);
            moduleDescriptor = moduleDescriptor.getPackage(packageFqName2);
            List pathSegments2 = classId.getRelativeClassName().pathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments2, str3);
            moduleDescriptor = moduleDescriptor.getMemberScope();
            Object first2 = CollectionsKt___CollectionsKt.first(pathSegments2);
            Intrinsics.checkNotNullExpressionValue(first2, str2);
            moduleDescriptor = moduleDescriptor.getContributedClassifier((Name) first2, NoLookupLocation.FROM_DESERIALIZATION);
            if (moduleDescriptor != null) {
                for (Name name2 : pathSegments2.subList(1, pathSegments2.size())) {
                    if (moduleDescriptor instanceof ClassDescriptor) {
                        moduleDescriptor = ((ClassDescriptor) moduleDescriptor).getUnsubstitutedInnerClassesScope();
                        Intrinsics.checkNotNullExpressionValue(name2, str);
                        moduleDescriptor = moduleDescriptor.getContributedClassifier(name2, NoLookupLocation.FROM_DESERIALIZATION);
                        if (!(moduleDescriptor instanceof ClassDescriptor)) {
                            moduleDescriptor = null;
                        }
                        classDescriptor = (ClassDescriptor) moduleDescriptor;
                        if (classDescriptor != null) {
                        }
                    }
                }
                if (moduleDescriptor == null) {
                    moduleDescriptor = classId.getPackageFqName();
                    Intrinsics.checkNotNullExpressionValue(moduleDescriptor, str4);
                    moduleDescriptor = resolutionAnchor.getPackage(moduleDescriptor);
                    pathSegments = classId.getRelativeClassName().pathSegments();
                    Intrinsics.checkNotNullExpressionValue(pathSegments, str3);
                    moduleDescriptor = moduleDescriptor.getMemberScope();
                    first = CollectionsKt___CollectionsKt.first(pathSegments);
                    Intrinsics.checkNotNullExpressionValue(first, str2);
                    moduleDescriptor = moduleDescriptor.getContributedClassifier((Name) first, NoLookupLocation.FROM_DESERIALIZATION);
                    if (moduleDescriptor != null) {
                        return null;
                    }
                    for (Name name3 : pathSegments.subList(1, pathSegments.size())) {
                        if (!(moduleDescriptor instanceof ClassDescriptor)) {
                            return null;
                        }
                        moduleDescriptor = ((ClassDescriptor) moduleDescriptor).getUnsubstitutedInnerClassesScope();
                        Intrinsics.checkNotNullExpressionValue(name3, str);
                        moduleDescriptor = moduleDescriptor.getContributedClassifier(name3, NoLookupLocation.FROM_DESERIALIZATION);
                        if (!(moduleDescriptor instanceof ClassDescriptor)) {
                            moduleDescriptor = null;
                        }
                        classDescriptor = (ClassDescriptor) moduleDescriptor;
                        if (classDescriptor != null) {
                            return null;
                        }
                    }
                }
            }
            moduleDescriptor = null;
            if (moduleDescriptor == null) {
                moduleDescriptor = classId.getPackageFqName();
                Intrinsics.checkNotNullExpressionValue(moduleDescriptor, str4);
                moduleDescriptor = resolutionAnchor.getPackage(moduleDescriptor);
                pathSegments = classId.getRelativeClassName().pathSegments();
                Intrinsics.checkNotNullExpressionValue(pathSegments, str3);
                moduleDescriptor = moduleDescriptor.getMemberScope();
                first = CollectionsKt___CollectionsKt.first(pathSegments);
                Intrinsics.checkNotNullExpressionValue(first, str2);
                moduleDescriptor = moduleDescriptor.getContributedClassifier((Name) first, NoLookupLocation.FROM_DESERIALIZATION);
                if (moduleDescriptor != null) {
                    return null;
                }
                for (Name name32 : pathSegments.subList(1, pathSegments.size())) {
                    if (!(moduleDescriptor instanceof ClassDescriptor)) {
                        return null;
                    }
                    moduleDescriptor = ((ClassDescriptor) moduleDescriptor).getUnsubstitutedInnerClassesScope();
                    Intrinsics.checkNotNullExpressionValue(name32, str);
                    moduleDescriptor = moduleDescriptor.getContributedClassifier(name32, NoLookupLocation.FROM_DESERIALIZATION);
                    if (moduleDescriptor instanceof ClassDescriptor) {
                        moduleDescriptor = null;
                    }
                    classDescriptor = (ClassDescriptor) moduleDescriptor;
                    if (classDescriptor != null) {
                        return null;
                    }
                }
            }
        }
        return moduleDescriptor;
    }
}
