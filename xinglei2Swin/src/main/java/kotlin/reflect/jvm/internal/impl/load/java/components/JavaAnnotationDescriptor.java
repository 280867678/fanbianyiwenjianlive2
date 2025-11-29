package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class JavaAnnotationDescriptor implements AnnotationDescriptor, PossiblyExternalAnnotationDescriptor {
    static final /* synthetic */ KProperty[] $$delegatedProperties = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(JavaAnnotationDescriptor.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;"))};
    @Nullable
    private final JavaAnnotationArgument firstArgument;
    @NotNull
    private final FqName fqName;
    private final boolean isIdeExternalAnnotation;
    @NotNull
    private final SourceElement source;
    @NotNull
    private final NotNullLazyValue type$delegate;

    @NotNull
    public SimpleType getType() {
        return (SimpleType) StorageKt.getValue(this.type$delegate, (Object) this, $$delegatedProperties[0]);
    }

    public JavaAnnotationDescriptor(@NotNull LazyJavaResolverContext lazyJavaResolverContext, @Nullable JavaAnnotation javaAnnotation, @NotNull FqName fqName) {
        Iterable arguments;
        Intrinsics.checkNotNullParameter(lazyJavaResolverContext, "c");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.fqName = fqName;
        if (javaAnnotation != null) {
            fqName = lazyJavaResolverContext.getComponents().getSourceElementFactory().source(javaAnnotation);
            if (fqName != null) {
                this.source = fqName;
                this.type$delegate = lazyJavaResolverContext.getStorageManager().createLazyValue(new JavaAnnotationDescriptor$type$2(this, lazyJavaResolverContext));
                if (javaAnnotation != null) {
                    arguments = javaAnnotation.getArguments();
                    if (arguments != null) {
                        lazyJavaResolverContext = (JavaAnnotationArgument) CollectionsKt___CollectionsKt.firstOrNull(arguments);
                        this.firstArgument = lazyJavaResolverContext;
                        lazyJavaResolverContext = true;
                        if (javaAnnotation != null || javaAnnotation.isIdeExternalAnnotation() != 1) {
                            lazyJavaResolverContext = null;
                        }
                        this.isIdeExternalAnnotation = lazyJavaResolverContext;
                    }
                }
                lazyJavaResolverContext = null;
                this.firstArgument = lazyJavaResolverContext;
                lazyJavaResolverContext = true;
                if (javaAnnotation != null) {
                }
                lazyJavaResolverContext = null;
                this.isIdeExternalAnnotation = lazyJavaResolverContext;
            }
        }
        fqName = SourceElement.NO_SOURCE;
        Intrinsics.checkNotNullExpressionValue(fqName, "SourceElement.NO_SOURCE");
        this.source = fqName;
        this.type$delegate = lazyJavaResolverContext.getStorageManager().createLazyValue(new JavaAnnotationDescriptor$type$2(this, lazyJavaResolverContext));
        if (javaAnnotation != null) {
            arguments = javaAnnotation.getArguments();
            if (arguments != null) {
                lazyJavaResolverContext = (JavaAnnotationArgument) CollectionsKt___CollectionsKt.firstOrNull(arguments);
                this.firstArgument = lazyJavaResolverContext;
                lazyJavaResolverContext = true;
                if (javaAnnotation != null) {
                }
                lazyJavaResolverContext = null;
                this.isIdeExternalAnnotation = lazyJavaResolverContext;
            }
        }
        lazyJavaResolverContext = null;
        this.firstArgument = lazyJavaResolverContext;
        lazyJavaResolverContext = true;
        if (javaAnnotation != null) {
        }
        lazyJavaResolverContext = null;
        this.isIdeExternalAnnotation = lazyJavaResolverContext;
    }

    @NotNull
    public FqName getFqName() {
        return this.fqName;
    }

    @NotNull
    public SourceElement getSource() {
        return this.source;
    }

    @Nullable
    protected final JavaAnnotationArgument getFirstArgument() {
        return this.firstArgument;
    }

    @NotNull
    public Map<Name, ConstantValue<?>> getAllValueArguments() {
        return MapsKt__MapsKt.emptyMap();
    }

    public boolean isIdeExternalAnnotation() {
        return this.isIdeExternalAnnotation;
    }
}
