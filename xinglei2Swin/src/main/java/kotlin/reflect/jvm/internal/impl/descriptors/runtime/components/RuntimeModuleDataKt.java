package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker.EMPTY;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker.DO_NOTHING;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassesTracker.Default;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaPropertyInitializerEvaluator;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaPropertyInitializerEvaluator.DoNothing;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverComponents;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverSettings;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ModuleClassResolver;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElementFactory;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.BinaryClassAnnotationAndConstantLoaderImpl;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializationComponentsForJava;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver;
import kotlin.reflect.jvm.internal.impl.load.kotlin.JavaClassDataFinder;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder;
import kotlin.reflect.jvm.internal.impl.load.kotlin.PackagePartProvider;
import kotlin.reflect.jvm.internal.impl.load.kotlin.PackagePartProvider.Empty;
import kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolverImpl;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ContractDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.utils.Jsr305State;
import org.jetbrains.annotations.NotNull;

public final class RuntimeModuleDataKt {
    public static /* synthetic */ LazyJavaPackageFragmentProvider makeLazyJavaPackageFragmentFromClassLoaderProvider$default(ClassLoader classLoader, ModuleDescriptor moduleDescriptor, StorageManager storageManager, NotFoundClasses notFoundClasses, KotlinClassFinder kotlinClassFinder, DeserializedDescriptorResolver deserializedDescriptorResolver, ModuleClassResolver moduleClassResolver, PackagePartProvider packagePartProvider, int i, Object obj) {
        return makeLazyJavaPackageFragmentFromClassLoaderProvider(classLoader, moduleDescriptor, storageManager, notFoundClasses, kotlinClassFinder, deserializedDescriptorResolver, moduleClassResolver, (i & 128) != 0 ? Empty.INSTANCE : packagePartProvider);
    }

    @NotNull
    public static final LazyJavaPackageFragmentProvider makeLazyJavaPackageFragmentFromClassLoaderProvider(@NotNull ClassLoader classLoader, @NotNull ModuleDescriptor moduleDescriptor, @NotNull StorageManager storageManager, @NotNull NotFoundClasses notFoundClasses, @NotNull KotlinClassFinder kotlinClassFinder, @NotNull DeserializedDescriptorResolver deserializedDescriptorResolver, @NotNull ModuleClassResolver moduleClassResolver, @NotNull PackagePartProvider packagePartProvider) {
        ClassLoader classLoader2 = classLoader;
        ModuleDescriptor moduleDescriptor2 = moduleDescriptor;
        StorageManager storageManager2 = storageManager;
        NotFoundClasses notFoundClasses2 = notFoundClasses;
        ModuleDescriptor moduleDescriptor3 = moduleDescriptor;
        StorageManager storageManager3 = storageManager;
        KotlinClassFinder kotlinClassFinder2 = kotlinClassFinder;
        DeserializedDescriptorResolver deserializedDescriptorResolver2 = deserializedDescriptorResolver;
        ModuleClassResolver moduleClassResolver2 = moduleClassResolver;
        PackagePartProvider packagePartProvider2 = packagePartProvider;
        Intrinsics.checkNotNullParameter(classLoader2, "classLoader");
        Intrinsics.checkNotNullParameter(moduleDescriptor2, "module");
        Intrinsics.checkNotNullParameter(storageManager2, "storageManager");
        Intrinsics.checkNotNullParameter(notFoundClasses2, "notFoundClasses");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "reflectKotlinClassFinder");
        Intrinsics.checkNotNullParameter(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        Intrinsics.checkNotNullParameter(moduleClassResolver, "singleModuleClassResolver");
        Intrinsics.checkNotNullParameter(packagePartProvider, "packagePartProvider");
        AnnotationTypeQualifierResolver annotationTypeQualifierResolver = r10;
        AnnotationTypeQualifierResolver annotationTypeQualifierResolver2 = new AnnotationTypeQualifierResolver(storageManager2, Jsr305State.DISABLED);
        ReflectJavaClassFinder reflectJavaClassFinder = r6;
        ReflectJavaClassFinder reflectJavaClassFinder2 = new ReflectJavaClassFinder(classLoader2);
        SignaturePropagator signaturePropagator = SignaturePropagator.DO_NOTHING;
        SignaturePropagator signaturePropagator2 = signaturePropagator;
        Intrinsics.checkNotNullExpressionValue(signaturePropagator, "SignaturePropagator.DO_NOTHING");
        ErrorReporter errorReporter = RuntimeErrorReporter.INSTANCE;
        JavaResolverCache javaResolverCache = JavaResolverCache.EMPTY;
        JavaResolverCache javaResolverCache2 = javaResolverCache;
        JavaResolverComponents javaResolverComponents = r1;
        Intrinsics.checkNotNullExpressionValue(javaResolverCache, "JavaResolverCache.EMPTY");
        JavaPropertyInitializerEvaluator javaPropertyInitializerEvaluator = DoNothing.INSTANCE;
        JavaResolverComponents javaResolverComponents2 = javaResolverComponents;
        AnnotationTypeQualifierResolver annotationTypeQualifierResolver3 = annotationTypeQualifierResolver2;
        SamConversionResolverImpl samConversionResolverImpl = r14;
        SamConversionResolverImpl samConversionResolverImpl2 = new SamConversionResolverImpl(storageManager2, CollectionsKt__CollectionsKt.emptyList());
        JavaSourceElementFactory javaSourceElementFactory = RuntimeSourceElementFactory.INSTANCE;
        SupertypeLoopChecker supertypeLoopChecker = EMPTY.INSTANCE;
        StorageManager storageManager4 = storageManager3;
        NotFoundClasses notFoundClasses3 = notFoundClasses;
        DO_NOTHING do_nothing = DO_NOTHING.INSTANCE;
        JavaClassFinder javaClassFinder = reflectJavaClassFinder;
        ReflectionTypes reflectionTypes = r3;
        ReflectionTypes reflectionTypes2 = new ReflectionTypes(moduleDescriptor, notFoundClasses3);
        SignatureEnhancement signatureEnhancement = r1;
        SignatureEnhancement signatureEnhancement2 = new SignatureEnhancement(annotationTypeQualifierResolver3, Jsr305State.DISABLED);
        storageManager3 = storageManager4;
        JavaResolverComponents javaResolverComponents3 = new JavaResolverComponents(storageManager3, javaClassFinder, kotlinClassFinder2, deserializedDescriptorResolver2, signaturePropagator2, errorReporter, javaResolverCache2, javaPropertyInitializerEvaluator, samConversionResolverImpl, javaSourceElementFactory, moduleClassResolver2, packagePartProvider2, supertypeLoopChecker, do_nothing, moduleDescriptor3, reflectionTypes, annotationTypeQualifierResolver, signatureEnhancement, Default.INSTANCE, JavaResolverSettings.Default.INSTANCE, NewKotlinTypeChecker.Companion.getDefault());
        return new LazyJavaPackageFragmentProvider(javaResolverComponents);
    }

    @NotNull
    public static final DeserializationComponentsForJava makeDeserializationComponentsForJava(@NotNull ModuleDescriptor moduleDescriptor, @NotNull StorageManager storageManager, @NotNull NotFoundClasses notFoundClasses, @NotNull LazyJavaPackageFragmentProvider lazyJavaPackageFragmentProvider, @NotNull KotlinClassFinder kotlinClassFinder, @NotNull DeserializedDescriptorResolver deserializedDescriptorResolver) {
        ModuleDescriptor moduleDescriptor2 = moduleDescriptor;
        StorageManager storageManager2 = storageManager;
        NotFoundClasses notFoundClasses2 = notFoundClasses;
        KotlinClassFinder kotlinClassFinder2 = kotlinClassFinder;
        DeserializedDescriptorResolver deserializedDescriptorResolver2 = deserializedDescriptorResolver;
        Intrinsics.checkNotNullParameter(moduleDescriptor, "module");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        LazyJavaPackageFragmentProvider lazyJavaPackageFragmentProvider2 = lazyJavaPackageFragmentProvider;
        Intrinsics.checkNotNullParameter(lazyJavaPackageFragmentProvider2, "lazyJavaPackageFragmentProvider");
        Intrinsics.checkNotNullParameter(kotlinClassFinder2, "reflectKotlinClassFinder");
        Intrinsics.checkNotNullParameter(deserializedDescriptorResolver2, "deserializedDescriptorResolver");
        return new DeserializationComponentsForJava(storageManager2, moduleDescriptor2, DeserializationConfiguration.Default.INSTANCE, new JavaClassDataFinder(kotlinClassFinder2, deserializedDescriptorResolver2), new BinaryClassAnnotationAndConstantLoaderImpl(moduleDescriptor, notFoundClasses, storageManager, kotlinClassFinder2), lazyJavaPackageFragmentProvider2, notFoundClasses2, RuntimeErrorReporter.INSTANCE, DO_NOTHING.INSTANCE, ContractDeserializer.Companion.getDEFAULT(), NewKotlinTypeChecker.Companion.getDefault());
    }
}
