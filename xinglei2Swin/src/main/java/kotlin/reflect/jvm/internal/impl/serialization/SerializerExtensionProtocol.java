package kotlin.reflect.jvm.internal.impl.serialization;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Value;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.GeneratedExtension;
import org.jetbrains.annotations.NotNull;

public class SerializerExtensionProtocol {
    @NotNull
    private final GeneratedExtension<ProtoBuf$Class, List<Annotation>> classAnnotation;
    @NotNull
    private final GeneratedExtension<ProtoBuf$Property, Value> compileTimeValue;
    @NotNull
    private final GeneratedExtension<ProtoBuf$Constructor, List<Annotation>> constructorAnnotation;
    @NotNull
    private final GeneratedExtension<ProtoBuf$EnumEntry, List<Annotation>> enumEntryAnnotation;
    @NotNull
    private final ExtensionRegistryLite extensionRegistry;
    @NotNull
    private final GeneratedExtension<ProtoBuf$Function, List<Annotation>> functionAnnotation;
    @NotNull
    private final GeneratedExtension<ProtoBuf$Package, Integer> packageFqName;
    @NotNull
    private final GeneratedExtension<ProtoBuf$ValueParameter, List<Annotation>> parameterAnnotation;
    @NotNull
    private final GeneratedExtension<ProtoBuf$Property, List<Annotation>> propertyAnnotation;
    @NotNull
    private final GeneratedExtension<ProtoBuf$Property, List<Annotation>> propertyGetterAnnotation;
    @NotNull
    private final GeneratedExtension<ProtoBuf$Property, List<Annotation>> propertySetterAnnotation;
    @NotNull
    private final GeneratedExtension<ProtoBuf$Type, List<Annotation>> typeAnnotation;
    @NotNull
    private final GeneratedExtension<ProtoBuf$TypeParameter, List<Annotation>> typeParameterAnnotation;

    public SerializerExtensionProtocol(@NotNull ExtensionRegistryLite extensionRegistryLite, @NotNull GeneratedExtension<ProtoBuf$Package, Integer> generatedExtension, @NotNull GeneratedExtension<ProtoBuf$Constructor, List<Annotation>> generatedExtension2, @NotNull GeneratedExtension<ProtoBuf$Class, List<Annotation>> generatedExtension3, @NotNull GeneratedExtension<ProtoBuf$Function, List<Annotation>> generatedExtension4, @NotNull GeneratedExtension<ProtoBuf$Property, List<Annotation>> generatedExtension5, @NotNull GeneratedExtension<ProtoBuf$Property, List<Annotation>> generatedExtension6, @NotNull GeneratedExtension<ProtoBuf$Property, List<Annotation>> generatedExtension7, @NotNull GeneratedExtension<ProtoBuf$EnumEntry, List<Annotation>> generatedExtension8, @NotNull GeneratedExtension<ProtoBuf$Property, Value> generatedExtension9, @NotNull GeneratedExtension<ProtoBuf$ValueParameter, List<Annotation>> generatedExtension10, @NotNull GeneratedExtension<ProtoBuf$Type, List<Annotation>> generatedExtension11, @NotNull GeneratedExtension<ProtoBuf$TypeParameter, List<Annotation>> generatedExtension12) {
        Intrinsics.checkNotNullParameter(extensionRegistryLite, "extensionRegistry");
        Intrinsics.checkNotNullParameter(generatedExtension, "packageFqName");
        Intrinsics.checkNotNullParameter(generatedExtension2, "constructorAnnotation");
        Intrinsics.checkNotNullParameter(generatedExtension3, "classAnnotation");
        Intrinsics.checkNotNullParameter(generatedExtension4, "functionAnnotation");
        Intrinsics.checkNotNullParameter(generatedExtension5, "propertyAnnotation");
        Intrinsics.checkNotNullParameter(generatedExtension6, "propertyGetterAnnotation");
        Intrinsics.checkNotNullParameter(generatedExtension7, "propertySetterAnnotation");
        Intrinsics.checkNotNullParameter(generatedExtension8, "enumEntryAnnotation");
        Intrinsics.checkNotNullParameter(generatedExtension9, "compileTimeValue");
        Intrinsics.checkNotNullParameter(generatedExtension10, "parameterAnnotation");
        Intrinsics.checkNotNullParameter(generatedExtension11, "typeAnnotation");
        Intrinsics.checkNotNullParameter(generatedExtension12, "typeParameterAnnotation");
        this.extensionRegistry = extensionRegistryLite;
        this.packageFqName = generatedExtension;
        this.constructorAnnotation = generatedExtension2;
        this.classAnnotation = generatedExtension3;
        this.functionAnnotation = generatedExtension4;
        this.propertyAnnotation = generatedExtension5;
        this.propertyGetterAnnotation = generatedExtension6;
        this.propertySetterAnnotation = generatedExtension7;
        this.enumEntryAnnotation = generatedExtension8;
        this.compileTimeValue = generatedExtension9;
        this.parameterAnnotation = generatedExtension10;
        this.typeAnnotation = generatedExtension11;
        this.typeParameterAnnotation = generatedExtension12;
    }

    @NotNull
    public final ExtensionRegistryLite getExtensionRegistry() {
        return this.extensionRegistry;
    }

    @NotNull
    public final GeneratedExtension<ProtoBuf$Constructor, List<Annotation>> getConstructorAnnotation() {
        return this.constructorAnnotation;
    }

    @NotNull
    public final GeneratedExtension<ProtoBuf$Class, List<Annotation>> getClassAnnotation() {
        return this.classAnnotation;
    }

    @NotNull
    public final GeneratedExtension<ProtoBuf$Function, List<Annotation>> getFunctionAnnotation() {
        return this.functionAnnotation;
    }

    @NotNull
    public final GeneratedExtension<ProtoBuf$Property, List<Annotation>> getPropertyAnnotation() {
        return this.propertyAnnotation;
    }

    @NotNull
    public final GeneratedExtension<ProtoBuf$Property, List<Annotation>> getPropertyGetterAnnotation() {
        return this.propertyGetterAnnotation;
    }

    @NotNull
    public final GeneratedExtension<ProtoBuf$Property, List<Annotation>> getPropertySetterAnnotation() {
        return this.propertySetterAnnotation;
    }

    @NotNull
    public final GeneratedExtension<ProtoBuf$EnumEntry, List<Annotation>> getEnumEntryAnnotation() {
        return this.enumEntryAnnotation;
    }

    @NotNull
    public final GeneratedExtension<ProtoBuf$Property, Value> getCompileTimeValue() {
        return this.compileTimeValue;
    }

    @NotNull
    public final GeneratedExtension<ProtoBuf$ValueParameter, List<Annotation>> getParameterAnnotation() {
        return this.parameterAnnotation;
    }

    @NotNull
    public final GeneratedExtension<ProtoBuf$Type, List<Annotation>> getTypeAnnotation() {
        return this.typeAnnotation;
    }

    @NotNull
    public final GeneratedExtension<ProtoBuf$TypeParameter, List<Annotation>> getTypeParameterAnnotation() {
        return this.typeParameterAnnotation;
    }
}
