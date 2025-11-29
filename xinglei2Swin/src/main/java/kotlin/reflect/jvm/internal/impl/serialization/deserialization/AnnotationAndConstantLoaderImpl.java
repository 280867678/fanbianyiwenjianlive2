package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Value;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.serialization.SerializerExtensionProtocol;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer.Class;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AnnotationAndConstantLoaderImpl implements AnnotationAndConstantLoader<AnnotationDescriptor, ConstantValue<?>> {
    private final AnnotationDeserializer deserializer;
    private final SerializerExtensionProtocol protocol;

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[AnnotatedCallableKind.values().length];

        static {
            $EnumSwitchMapping$0[AnnotatedCallableKind.PROPERTY.ordinal()] = 1;
            $EnumSwitchMapping$0[AnnotatedCallableKind.PROPERTY_GETTER.ordinal()] = 2;
            $EnumSwitchMapping$0[AnnotatedCallableKind.PROPERTY_SETTER.ordinal()] = 3;
        }
    }

    public AnnotationAndConstantLoaderImpl(@NotNull ModuleDescriptor moduleDescriptor, @NotNull NotFoundClasses notFoundClasses, @NotNull SerializerExtensionProtocol serializerExtensionProtocol) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "module");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(serializerExtensionProtocol, "protocol");
        this.protocol = serializerExtensionProtocol;
        this.deserializer = new AnnotationDeserializer(moduleDescriptor, notFoundClasses);
    }

    @NotNull
    public List<AnnotationDescriptor> loadClassAnnotations(@NotNull Class classR) {
        Intrinsics.checkNotNullParameter(classR, "container");
        Iterable iterable = (List) classR.getClassProto().getExtension(this.protocol.getClassAnnotation());
        if (iterable == null) {
            iterable = CollectionsKt__CollectionsKt.emptyList();
        }
        Object arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(r0, 10));
        for (Annotation deserializeAnnotation : r0) {
            arrayList.add(this.deserializer.deserializeAnnotation(deserializeAnnotation, classR.getNameResolver()));
        }
        return arrayList;
    }

    @NotNull
    public List<AnnotationDescriptor> loadCallableAnnotations(@NotNull ProtoContainer protoContainer, @NotNull MessageLite messageLite, @NotNull AnnotatedCallableKind annotatedCallableKind) {
        Intrinsics.checkNotNullParameter(protoContainer, "container");
        Intrinsics.checkNotNullParameter(messageLite, "proto");
        Intrinsics.checkNotNullParameter(annotatedCallableKind, "kind");
        if (messageLite instanceof ProtoBuf$Constructor) {
            messageLite = (List) ((ProtoBuf$Constructor) messageLite).getExtension(this.protocol.getConstructorAnnotation());
        } else if (messageLite instanceof ProtoBuf$Function) {
            messageLite = (List) ((ProtoBuf$Function) messageLite).getExtension(this.protocol.getFunctionAnnotation());
        } else if (messageLite instanceof ProtoBuf$Property) {
            annotatedCallableKind = WhenMappings.$EnumSwitchMapping$0[annotatedCallableKind.ordinal()];
            if (annotatedCallableKind == 1) {
                messageLite = (List) ((ProtoBuf$Property) messageLite).getExtension(this.protocol.getPropertyAnnotation());
            } else if (annotatedCallableKind == 2) {
                messageLite = (List) ((ProtoBuf$Property) messageLite).getExtension(this.protocol.getPropertyGetterAnnotation());
            } else if (annotatedCallableKind == 3) {
                messageLite = (List) ((ProtoBuf$Property) messageLite).getExtension(this.protocol.getPropertySetterAnnotation());
            } else {
                throw new IllegalStateException("Unsupported callable kind with property proto".toString());
            }
        } else {
            protoContainer = new StringBuilder();
            protoContainer.append("Unknown message: ");
            protoContainer.append(messageLite);
            throw new IllegalStateException(protoContainer.toString().toString());
        }
        if (messageLite == null) {
            messageLite = CollectionsKt__CollectionsKt.emptyList();
        }
        annotatedCallableKind = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(r5, 10));
        for (Annotation deserializeAnnotation : r5) {
            annotatedCallableKind.add(this.deserializer.deserializeAnnotation(deserializeAnnotation, protoContainer.getNameResolver()));
        }
        return annotatedCallableKind;
    }

    @NotNull
    public List<AnnotationDescriptor> loadPropertyBackingFieldAnnotations(@NotNull ProtoContainer protoContainer, @NotNull ProtoBuf$Property protoBuf$Property) {
        Intrinsics.checkNotNullParameter(protoContainer, "container");
        Intrinsics.checkNotNullParameter(protoBuf$Property, "proto");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @NotNull
    public List<AnnotationDescriptor> loadPropertyDelegateFieldAnnotations(@NotNull ProtoContainer protoContainer, @NotNull ProtoBuf$Property protoBuf$Property) {
        Intrinsics.checkNotNullParameter(protoContainer, "container");
        Intrinsics.checkNotNullParameter(protoBuf$Property, "proto");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @NotNull
    public List<AnnotationDescriptor> loadEnumEntryAnnotations(@NotNull ProtoContainer protoContainer, @NotNull ProtoBuf$EnumEntry protoBuf$EnumEntry) {
        Intrinsics.checkNotNullParameter(protoContainer, "container");
        Intrinsics.checkNotNullParameter(protoBuf$EnumEntry, "proto");
        protoBuf$EnumEntry = (List) protoBuf$EnumEntry.getExtension(this.protocol.getEnumEntryAnnotation());
        if (protoBuf$EnumEntry == null) {
            protoBuf$EnumEntry = CollectionsKt__CollectionsKt.emptyList();
        }
        Object arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(r6, 10));
        for (Annotation deserializeAnnotation : r6) {
            arrayList.add(this.deserializer.deserializeAnnotation(deserializeAnnotation, protoContainer.getNameResolver()));
        }
        return arrayList;
    }

    @NotNull
    public List<AnnotationDescriptor> loadValueParameterAnnotations(@NotNull ProtoContainer protoContainer, @NotNull MessageLite messageLite, @NotNull AnnotatedCallableKind annotatedCallableKind, int i, @NotNull ProtoBuf$ValueParameter protoBuf$ValueParameter) {
        Intrinsics.checkNotNullParameter(protoContainer, "container");
        Intrinsics.checkNotNullParameter(messageLite, "callableProto");
        Intrinsics.checkNotNullParameter(annotatedCallableKind, "kind");
        Intrinsics.checkNotNullParameter(protoBuf$ValueParameter, "proto");
        messageLite = (List) protoBuf$ValueParameter.getExtension(this.protocol.getParameterAnnotation());
        if (messageLite == null) {
            messageLite = CollectionsKt__CollectionsKt.emptyList();
        }
        annotatedCallableKind = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(r3, 10));
        for (Annotation deserializeAnnotation : r3) {
            annotatedCallableKind.add(this.deserializer.deserializeAnnotation(deserializeAnnotation, protoContainer.getNameResolver()));
        }
        return annotatedCallableKind;
    }

    @NotNull
    public List<AnnotationDescriptor> loadExtensionReceiverParameterAnnotations(@NotNull ProtoContainer protoContainer, @NotNull MessageLite messageLite, @NotNull AnnotatedCallableKind annotatedCallableKind) {
        Intrinsics.checkNotNullParameter(protoContainer, "container");
        Intrinsics.checkNotNullParameter(messageLite, "proto");
        Intrinsics.checkNotNullParameter(annotatedCallableKind, "kind");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @NotNull
    public List<AnnotationDescriptor> loadTypeAnnotations(@NotNull ProtoBuf$Type protoBuf$Type, @NotNull NameResolver nameResolver) {
        Intrinsics.checkNotNullParameter(protoBuf$Type, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        protoBuf$Type = (List) protoBuf$Type.getExtension(this.protocol.getTypeAnnotation());
        if (protoBuf$Type == null) {
            protoBuf$Type = CollectionsKt__CollectionsKt.emptyList();
        }
        Object arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(r4, 10));
        for (Annotation deserializeAnnotation : r4) {
            arrayList.add(this.deserializer.deserializeAnnotation(deserializeAnnotation, nameResolver));
        }
        return arrayList;
    }

    @NotNull
    public List<AnnotationDescriptor> loadTypeParameterAnnotations(@NotNull ProtoBuf$TypeParameter protoBuf$TypeParameter, @NotNull NameResolver nameResolver) {
        Intrinsics.checkNotNullParameter(protoBuf$TypeParameter, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        protoBuf$TypeParameter = (List) protoBuf$TypeParameter.getExtension(this.protocol.getTypeParameterAnnotation());
        if (protoBuf$TypeParameter == null) {
            protoBuf$TypeParameter = CollectionsKt__CollectionsKt.emptyList();
        }
        Object arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(r4, 10));
        for (Annotation deserializeAnnotation : r4) {
            arrayList.add(this.deserializer.deserializeAnnotation(deserializeAnnotation, nameResolver));
        }
        return arrayList;
    }

    @Nullable
    public ConstantValue<?> loadPropertyConstant(@NotNull ProtoContainer protoContainer, @NotNull ProtoBuf$Property protoBuf$Property, @NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(protoContainer, "container");
        Intrinsics.checkNotNullParameter(protoBuf$Property, "proto");
        Intrinsics.checkNotNullParameter(kotlinType, "expectedType");
        Value value = (Value) ProtoBufUtilKt.getExtensionOrNull(protoBuf$Property, this.protocol.getCompileTimeValue());
        return value != null ? this.deserializer.resolveValue(kotlinType, value, protoContainer.getNameResolver()) : null;
    }
}
