package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsSettings;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider.None;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter.NoPlatformDependent;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolverImpl;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ContractDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.FlexibleTypeDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.LocalClassifierTypeSettings;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.LocalClassifierTypeSettings.Default;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker;
import org.jetbrains.annotations.NotNull;

public final class DeserializationComponentsForJava {
    @NotNull
    private final DeserializationComponents components;

    public DeserializationComponentsForJava(@NotNull StorageManager storageManager, @NotNull ModuleDescriptor moduleDescriptor, @NotNull DeserializationConfiguration deserializationConfiguration, @NotNull JavaClassDataFinder javaClassDataFinder, @NotNull BinaryClassAnnotationAndConstantLoaderImpl binaryClassAnnotationAndConstantLoaderImpl, @NotNull LazyJavaPackageFragmentProvider lazyJavaPackageFragmentProvider, @NotNull NotFoundClasses notFoundClasses, @NotNull ErrorReporter errorReporter, @NotNull LookupTracker lookupTracker, @NotNull ContractDeserializer contractDeserializer, @NotNull NewKotlinTypeChecker newKotlinTypeChecker) {
        JvmBuiltInsSettings settings;
        JvmBuiltInsSettings jvmBuiltInsSettings;
        JvmBuiltInsSettings settings2;
        JvmBuiltInsSettings jvmBuiltInsSettings2;
        ExtensionRegistryLite extension_registry;
        SamConversionResolverImpl samConversionResolverImpl;
        SamConversionResolverImpl samConversionResolverImpl2;
        DeserializationComponents deserializationComponents;
        DeserializationComponents deserializationComponents2;
        StorageManager storageManager2 = storageManager;
        Intrinsics.checkNotNullParameter(storageManager2, "storageManager");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(deserializationConfiguration, "configuration");
        Intrinsics.checkNotNullParameter(javaClassDataFinder, "classDataFinder");
        Intrinsics.checkNotNullParameter(binaryClassAnnotationAndConstantLoaderImpl, "annotationAndConstantLoader");
        Intrinsics.checkNotNullParameter(lazyJavaPackageFragmentProvider, "packageFragmentProvider");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
        Intrinsics.checkNotNullParameter(lookupTracker, "lookupTracker");
        Intrinsics.checkNotNullParameter(contractDeserializer, "contractDeserializer");
        Intrinsics.checkNotNullParameter(newKotlinTypeChecker, "kotlinTypeChecker");
        KotlinBuiltIns builtIns = moduleDescriptor.getBuiltIns();
        if (!(builtIns instanceof JvmBuiltIns)) {
            builtIns = null;
        }
        JvmBuiltIns jvmBuiltIns = (JvmBuiltIns) builtIns;
        LocalClassifierTypeSettings localClassifierTypeSettings = Default.INSTANCE;
        FlexibleTypeDeserializer flexibleTypeDeserializer = JavaFlexibleTypeDeserializer.INSTANCE;
        Iterable emptyList = CollectionsKt__CollectionsKt.emptyList();
        if (jvmBuiltIns != null) {
            settings = jvmBuiltIns.getSettings();
            if (settings != null) {
                jvmBuiltInsSettings = settings;
                if (jvmBuiltIns != null) {
                    settings2 = jvmBuiltIns.getSettings();
                    if (settings2 != null) {
                        jvmBuiltInsSettings2 = settings2;
                        extension_registry = JvmProtoBufUtil.INSTANCE.getEXTENSION_REGISTRY();
                        samConversionResolverImpl = samConversionResolverImpl2;
                        samConversionResolverImpl2 = new SamConversionResolverImpl(storageManager2, CollectionsKt__CollectionsKt.emptyList());
                        deserializationComponents = deserializationComponents2;
                        deserializationComponents2 = new DeserializationComponents(storageManager, moduleDescriptor, deserializationConfiguration, javaClassDataFinder, binaryClassAnnotationAndConstantLoaderImpl, lazyJavaPackageFragmentProvider, localClassifierTypeSettings, errorReporter, lookupTracker, flexibleTypeDeserializer, emptyList, notFoundClasses, contractDeserializer, jvmBuiltInsSettings, jvmBuiltInsSettings2, extension_registry, newKotlinTypeChecker, samConversionResolverImpl, null, 262144, null);
                        this.components = deserializationComponents;
                    }
                }
                settings2 = NoPlatformDependent.INSTANCE;
                jvmBuiltInsSettings2 = settings2;
                extension_registry = JvmProtoBufUtil.INSTANCE.getEXTENSION_REGISTRY();
                samConversionResolverImpl = samConversionResolverImpl2;
                samConversionResolverImpl2 = new SamConversionResolverImpl(storageManager2, CollectionsKt__CollectionsKt.emptyList());
                deserializationComponents = deserializationComponents2;
                deserializationComponents2 = new DeserializationComponents(storageManager, moduleDescriptor, deserializationConfiguration, javaClassDataFinder, binaryClassAnnotationAndConstantLoaderImpl, lazyJavaPackageFragmentProvider, localClassifierTypeSettings, errorReporter, lookupTracker, flexibleTypeDeserializer, emptyList, notFoundClasses, contractDeserializer, jvmBuiltInsSettings, jvmBuiltInsSettings2, extension_registry, newKotlinTypeChecker, samConversionResolverImpl, null, 262144, null);
                this.components = deserializationComponents;
            }
        }
        settings = None.INSTANCE;
        jvmBuiltInsSettings = settings;
        if (jvmBuiltIns != null) {
            settings2 = jvmBuiltIns.getSettings();
            if (settings2 != null) {
                jvmBuiltInsSettings2 = settings2;
                extension_registry = JvmProtoBufUtil.INSTANCE.getEXTENSION_REGISTRY();
                samConversionResolverImpl = samConversionResolverImpl2;
                samConversionResolverImpl2 = new SamConversionResolverImpl(storageManager2, CollectionsKt__CollectionsKt.emptyList());
                deserializationComponents = deserializationComponents2;
                deserializationComponents2 = new DeserializationComponents(storageManager, moduleDescriptor, deserializationConfiguration, javaClassDataFinder, binaryClassAnnotationAndConstantLoaderImpl, lazyJavaPackageFragmentProvider, localClassifierTypeSettings, errorReporter, lookupTracker, flexibleTypeDeserializer, emptyList, notFoundClasses, contractDeserializer, jvmBuiltInsSettings, jvmBuiltInsSettings2, extension_registry, newKotlinTypeChecker, samConversionResolverImpl, null, 262144, null);
                this.components = deserializationComponents;
            }
        }
        settings2 = NoPlatformDependent.INSTANCE;
        jvmBuiltInsSettings2 = settings2;
        extension_registry = JvmProtoBufUtil.INSTANCE.getEXTENSION_REGISTRY();
        samConversionResolverImpl = samConversionResolverImpl2;
        samConversionResolverImpl2 = new SamConversionResolverImpl(storageManager2, CollectionsKt__CollectionsKt.emptyList());
        deserializationComponents = deserializationComponents2;
        deserializationComponents2 = new DeserializationComponents(storageManager, moduleDescriptor, deserializationConfiguration, javaClassDataFinder, binaryClassAnnotationAndConstantLoaderImpl, lazyJavaPackageFragmentProvider, localClassifierTypeSettings, errorReporter, lookupTracker, flexibleTypeDeserializer, emptyList, notFoundClasses, contractDeserializer, jvmBuiltInsSettings, jvmBuiltInsSettings2, extension_registry, newKotlinTypeChecker, samConversionResolverImpl, null, 262144, null);
        this.components = deserializationComponents;
    }

    @NotNull
    public final DeserializationComponents getComponents() {
        return this.components;
    }
}
