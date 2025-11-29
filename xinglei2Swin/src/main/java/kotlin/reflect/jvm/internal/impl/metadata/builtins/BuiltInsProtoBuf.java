package kotlin.reflect.jvm.internal.impl.metadata.builtins;

import io.agora.rtc.Constants;
import java.util.List;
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
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.GeneratedExtension;
import kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType;

public final class BuiltInsProtoBuf {
    public static final GeneratedExtension<ProtoBuf$Class, List<Annotation>> classAnnotation = GeneratedMessageLite.newRepeatedGeneratedExtension(ProtoBuf$Class.getDefaultInstance(), Annotation.getDefaultInstance(), null, 150, FieldType.MESSAGE, false, Annotation.class);
    public static final GeneratedExtension<ProtoBuf$Property, Value> compileTimeValue = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf$Property.getDefaultInstance(), Value.getDefaultInstance(), Value.getDefaultInstance(), null, Constants.ERR_PUBLISH_STREAM_CDN_ERROR, FieldType.MESSAGE, Value.class);
    public static final GeneratedExtension<ProtoBuf$Constructor, List<Annotation>> constructorAnnotation = GeneratedMessageLite.newRepeatedGeneratedExtension(ProtoBuf$Constructor.getDefaultInstance(), Annotation.getDefaultInstance(), null, 150, FieldType.MESSAGE, false, Annotation.class);
    public static final GeneratedExtension<ProtoBuf$EnumEntry, List<Annotation>> enumEntryAnnotation = GeneratedMessageLite.newRepeatedGeneratedExtension(ProtoBuf$EnumEntry.getDefaultInstance(), Annotation.getDefaultInstance(), null, 150, FieldType.MESSAGE, false, Annotation.class);
    public static final GeneratedExtension<ProtoBuf$Function, List<Annotation>> functionAnnotation = GeneratedMessageLite.newRepeatedGeneratedExtension(ProtoBuf$Function.getDefaultInstance(), Annotation.getDefaultInstance(), null, 150, FieldType.MESSAGE, false, Annotation.class);
    public static final GeneratedExtension<ProtoBuf$Package, Integer> packageFqName = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf$Package.getDefaultInstance(), Integer.valueOf(0), null, null, Constants.ERR_PUBLISH_STREAM_CDN_ERROR, FieldType.INT32, Integer.class);
    public static final GeneratedExtension<ProtoBuf$ValueParameter, List<Annotation>> parameterAnnotation = GeneratedMessageLite.newRepeatedGeneratedExtension(ProtoBuf$ValueParameter.getDefaultInstance(), Annotation.getDefaultInstance(), null, 150, FieldType.MESSAGE, false, Annotation.class);
    public static final GeneratedExtension<ProtoBuf$Property, List<Annotation>> propertyAnnotation = GeneratedMessageLite.newRepeatedGeneratedExtension(ProtoBuf$Property.getDefaultInstance(), Annotation.getDefaultInstance(), null, 150, FieldType.MESSAGE, false, Annotation.class);
    public static final GeneratedExtension<ProtoBuf$Property, List<Annotation>> propertyGetterAnnotation = GeneratedMessageLite.newRepeatedGeneratedExtension(ProtoBuf$Property.getDefaultInstance(), Annotation.getDefaultInstance(), null, Constants.ERR_PUBLISH_STREAM_NUM_REACH_LIMIT, FieldType.MESSAGE, false, Annotation.class);
    public static final GeneratedExtension<ProtoBuf$Property, List<Annotation>> propertySetterAnnotation = GeneratedMessageLite.newRepeatedGeneratedExtension(ProtoBuf$Property.getDefaultInstance(), Annotation.getDefaultInstance(), null, Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, FieldType.MESSAGE, false, Annotation.class);
    public static final GeneratedExtension<ProtoBuf$Type, List<Annotation>> typeAnnotation = GeneratedMessageLite.newRepeatedGeneratedExtension(ProtoBuf$Type.getDefaultInstance(), Annotation.getDefaultInstance(), null, 150, FieldType.MESSAGE, false, Annotation.class);
    public static final GeneratedExtension<ProtoBuf$TypeParameter, List<Annotation>> typeParameterAnnotation = GeneratedMessageLite.newRepeatedGeneratedExtension(ProtoBuf$TypeParameter.getDefaultInstance(), Annotation.getDefaultInstance(), null, 150, FieldType.MESSAGE, false, Annotation.class);

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
        extensionRegistryLite.add(packageFqName);
        extensionRegistryLite.add(classAnnotation);
        extensionRegistryLite.add(constructorAnnotation);
        extensionRegistryLite.add(functionAnnotation);
        extensionRegistryLite.add(propertyAnnotation);
        extensionRegistryLite.add(propertyGetterAnnotation);
        extensionRegistryLite.add(propertySetterAnnotation);
        extensionRegistryLite.add(compileTimeValue);
        extensionRegistryLite.add(enumEntryAnnotation);
        extensionRegistryLite.add(parameterAnnotation);
        extensionRegistryLite.add(typeAnnotation);
        extensionRegistryLite.add(typeParameterAnnotation);
    }
}
