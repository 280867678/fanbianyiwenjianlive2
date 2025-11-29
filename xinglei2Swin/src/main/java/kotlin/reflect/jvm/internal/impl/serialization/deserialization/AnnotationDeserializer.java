package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Value;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Value.Type;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ErrorValue;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

public final class AnnotationDeserializer {
    private final ModuleDescriptor module;
    private final NotFoundClasses notFoundClasses;

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[Type.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = new int[Type.values().length];

        static {
            $EnumSwitchMapping$0[Type.BYTE.ordinal()] = 1;
            $EnumSwitchMapping$0[Type.CHAR.ordinal()] = 2;
            $EnumSwitchMapping$0[Type.SHORT.ordinal()] = 3;
            $EnumSwitchMapping$0[Type.INT.ordinal()] = 4;
            $EnumSwitchMapping$0[Type.LONG.ordinal()] = 5;
            $EnumSwitchMapping$0[Type.FLOAT.ordinal()] = 6;
            $EnumSwitchMapping$0[Type.DOUBLE.ordinal()] = 7;
            $EnumSwitchMapping$0[Type.BOOLEAN.ordinal()] = 8;
            $EnumSwitchMapping$0[Type.STRING.ordinal()] = 9;
            $EnumSwitchMapping$0[Type.CLASS.ordinal()] = 10;
            $EnumSwitchMapping$0[Type.ENUM.ordinal()] = 11;
            $EnumSwitchMapping$0[Type.ANNOTATION.ordinal()] = 12;
            $EnumSwitchMapping$0[Type.ARRAY.ordinal()] = 13;
            $EnumSwitchMapping$1[Type.CLASS.ordinal()] = 1;
            $EnumSwitchMapping$1[Type.ARRAY.ordinal()] = 2;
        }
    }

    public AnnotationDeserializer(@NotNull ModuleDescriptor moduleDescriptor, @NotNull NotFoundClasses notFoundClasses) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "module");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        this.module = moduleDescriptor;
        this.notFoundClasses = notFoundClasses;
    }

    private final KotlinBuiltIns getBuiltIns() {
        return this.module.getBuiltIns();
    }

    @NotNull
    public final AnnotationDescriptor deserializeAnnotation(@NotNull Annotation annotation, @NotNull NameResolver nameResolver) {
        Intrinsics.checkNotNullParameter(annotation, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        ClassDescriptor resolveClass = resolveClass(NameResolverUtilKt.getClassId(nameResolver, annotation.getId()));
        Map emptyMap = MapsKt__MapsKt.emptyMap();
        if (!(annotation.getArgumentCount() == 0 || ErrorUtils.isError(resolveClass) || !DescriptorUtils.isAnnotationClass(resolveClass))) {
            Iterable constructors = resolveClass.getConstructors();
            Intrinsics.checkNotNullExpressionValue(constructors, "annotationClass.constructors");
            ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor) CollectionsKt___CollectionsKt.singleOrNull(constructors);
            if (classConstructorDescriptor != null) {
                String str;
                Iterable valueParameters = classConstructorDescriptor.getValueParameters();
                Intrinsics.checkNotNullExpressionValue(valueParameters, "constructor.valueParameters");
                Map linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(valueParameters, 10)), 16));
                Iterator it = valueParameters.iterator();
                while (true) {
                    str = "it";
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) next;
                    Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor, str);
                    linkedHashMap.put(valueParameterDescriptor.getName(), next);
                }
                Annotation<Argument> argumentList = annotation.getArgumentList();
                Intrinsics.checkNotNullExpressionValue(argumentList, "proto.argumentList");
                valueParameters = new ArrayList();
                for (Argument argument : argumentList) {
                    Intrinsics.checkNotNullExpressionValue(argument, str);
                    Pair resolveArgument = resolveArgument(argument, linkedHashMap, nameResolver);
                    if (resolveArgument != null) {
                        valueParameters.add(resolveArgument);
                    }
                }
                emptyMap = MapsKt__MapsKt.toMap(valueParameters);
            }
        }
        return new AnnotationDescriptorImpl(resolveClass.getDefaultType(), emptyMap, SourceElement.NO_SOURCE);
    }

    private final Pair<Name, ConstantValue<?>> resolveArgument(Argument argument, Map<Name, ? extends ValueParameterDescriptor> map, NameResolver nameResolver) {
        ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) map.get(NameResolverUtilKt.getName(nameResolver, argument.getNameId()));
        if (valueParameterDescriptor == null) {
            return null;
        }
        Name name = NameResolverUtilKt.getName(nameResolver, argument.getNameId());
        map = valueParameterDescriptor.getType();
        Intrinsics.checkNotNullExpressionValue(map, "parameter.type");
        argument = argument.getValue();
        Intrinsics.checkNotNullExpressionValue(argument, "proto.value");
        return new Pair(name, resolveValueAndCheckExpectedType(map, argument, nameResolver));
    }

    private final ConstantValue<?> resolveValueAndCheckExpectedType(KotlinType kotlinType, Value value, NameResolver nameResolver) {
        nameResolver = resolveValue(kotlinType, value, nameResolver);
        if (!doesValueConformToExpectedType(nameResolver, kotlinType, value)) {
            nameResolver = null;
        }
        if (nameResolver != null) {
            return nameResolver;
        }
        nameResolver = ErrorValue.Companion;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unexpected argument value: actual type ");
        stringBuilder.append(value.getType());
        stringBuilder.append(" != expected type ");
        stringBuilder.append(kotlinType);
        return nameResolver.create(stringBuilder.toString());
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.NotNull
    public final kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue<?> resolveValue(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.types.KotlinType r6, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Value r7, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver r8) {
        /*
        r5 = this;
        r0 = "expectedType";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0);
        r0 = "value";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0);
        r0 = "nameResolver";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0);
        r0 = kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags.IS_UNSIGNED;
        r1 = r7.getFlags();
        r0 = r0.get(r1);
        r1 = "Flags.IS_UNSIGNED.get(value.flags)";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1);
        r0 = r0.booleanValue();
        r1 = r7.getType();
        if (r1 == 0) goto L_0x014d;
    L_0x0028:
        r2 = kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationDeserializer.WhenMappings.$EnumSwitchMapping$0;
        r1 = r1.ordinal();
        r1 = r2[r1];
        switch(r1) {
            case 1: goto L_0x0138;
            case 2: goto L_0x012c;
            case 3: goto L_0x0117;
            case 4: goto L_0x0104;
            case 5: goto L_0x00f1;
            case 6: goto L_0x00e7;
            case 7: goto L_0x00dc;
            case 8: goto L_0x00c8;
            case 9: goto L_0x00b9;
            case 10: goto L_0x00a6;
            case 11: goto L_0x008f;
            case 12: goto L_0x007b;
            case 13: goto L_0x0035;
            default: goto L_0x0033;
        };
    L_0x0033:
        goto L_0x014d;
    L_0x0035:
        r0 = kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValueFactory.INSTANCE;
        r7 = r7.getArrayElementList();
        r1 = "value.arrayElementList";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r1);
        r1 = new java.util.ArrayList;
        r2 = 10;
        r2 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r7, r2);
        r1.<init>(r2);
        r7 = r7.iterator();
    L_0x004f:
        r2 = r7.hasNext();
        if (r2 == 0) goto L_0x0075;
    L_0x0055:
        r2 = r7.next();
        r2 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Value) r2;
        r3 = r5.getBuiltIns();
        r3 = r3.getAnyType();
        r4 = "builtIns.anyType";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4);
        r4 = "it";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4);
        r2 = r5.resolveValue(r3, r2, r8);
        r1.add(r2);
        goto L_0x004f;
    L_0x0075:
        r6 = r0.createArrayValue(r1, r6);
        goto L_0x014c;
    L_0x007b:
        r6 = new kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
        r7 = r7.getAnnotation();
        r0 = "value.annotation";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0);
        r7 = r5.deserializeAnnotation(r7, r8);
        r6.<init>(r7);
        goto L_0x014c;
    L_0x008f:
        r6 = new kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
        r0 = r7.getClassId();
        r0 = kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt.getClassId(r8, r0);
        r7 = r7.getEnumValueId();
        r7 = kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt.getName(r8, r7);
        r6.<init>(r0, r7);
        goto L_0x014c;
    L_0x00a6:
        r6 = new kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
        r0 = r7.getClassId();
        r8 = kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt.getClassId(r8, r0);
        r7 = r7.getArrayDimensionCount();
        r6.<init>(r8, r7);
        goto L_0x014c;
    L_0x00b9:
        r6 = new kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
        r7 = r7.getStringValue();
        r7 = r8.getString(r7);
        r6.<init>(r7);
        goto L_0x014c;
    L_0x00c8:
        r6 = new kotlin.reflect.jvm.internal.impl.resolve.constants.BooleanValue;
        r7 = r7.getIntValue();
        r0 = 0;
        r2 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1));
        if (r2 == 0) goto L_0x00d6;
    L_0x00d4:
        r7 = 1;
        goto L_0x00d7;
    L_0x00d6:
        r7 = 0;
    L_0x00d7:
        r6.<init>(r7);
        goto L_0x014c;
    L_0x00dc:
        r6 = new kotlin.reflect.jvm.internal.impl.resolve.constants.DoubleValue;
        r7 = r7.getDoubleValue();
        r6.<init>(r7);
        goto L_0x014c;
    L_0x00e7:
        r6 = new kotlin.reflect.jvm.internal.impl.resolve.constants.FloatValue;
        r7 = r7.getFloatValue();
        r6.<init>(r7);
        goto L_0x014c;
    L_0x00f1:
        r6 = r7.getIntValue();
        if (r0 == 0) goto L_0x00fd;
    L_0x00f7:
        r8 = new kotlin.reflect.jvm.internal.impl.resolve.constants.ULongValue;
        r8.<init>(r6);
        goto L_0x0102;
    L_0x00fd:
        r8 = new kotlin.reflect.jvm.internal.impl.resolve.constants.LongValue;
        r8.<init>(r6);
    L_0x0102:
        r6 = r8;
        goto L_0x014c;
    L_0x0104:
        r6 = r7.getIntValue();
        r7 = (int) r6;
        if (r0 == 0) goto L_0x0111;
    L_0x010b:
        r6 = new kotlin.reflect.jvm.internal.impl.resolve.constants.UIntValue;
        r6.<init>(r7);
        goto L_0x014c;
    L_0x0111:
        r6 = new kotlin.reflect.jvm.internal.impl.resolve.constants.IntValue;
        r6.<init>(r7);
        goto L_0x014c;
    L_0x0117:
        r6 = r7.getIntValue();
        r7 = (int) r6;
        r6 = (short) r7;
        if (r0 == 0) goto L_0x0125;
    L_0x011f:
        r7 = new kotlin.reflect.jvm.internal.impl.resolve.constants.UShortValue;
        r7.<init>(r6);
        goto L_0x012a;
    L_0x0125:
        r7 = new kotlin.reflect.jvm.internal.impl.resolve.constants.ShortValue;
        r7.<init>(r6);
    L_0x012a:
        r6 = r7;
        goto L_0x014c;
    L_0x012c:
        r6 = new kotlin.reflect.jvm.internal.impl.resolve.constants.CharValue;
        r7 = r7.getIntValue();
        r8 = (int) r7;
        r7 = (char) r8;
        r6.<init>(r7);
        goto L_0x014c;
    L_0x0138:
        r6 = r7.getIntValue();
        r7 = (int) r6;
        r6 = (byte) r7;
        if (r0 == 0) goto L_0x0146;
    L_0x0140:
        r7 = new kotlin.reflect.jvm.internal.impl.resolve.constants.UByteValue;
        r7.<init>(r6);
        goto L_0x012a;
    L_0x0146:
        r7 = new kotlin.reflect.jvm.internal.impl.resolve.constants.ByteValue;
        r7.<init>(r6);
        goto L_0x012a;
    L_0x014c:
        return r6;
    L_0x014d:
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r0 = "Unsupported annotation argument type: ";
        r8.append(r0);
        r7 = r7.getType();
        r8.append(r7);
        r7 = " (expected ";
        r8.append(r7);
        r8.append(r6);
        r6 = 41;
        r8.append(r6);
        r6 = r8.toString();
        r7 = new java.lang.IllegalStateException;
        r6 = r6.toString();
        r7.<init>(r6);
        goto L_0x017a;
    L_0x0179:
        throw r7;
    L_0x017a:
        goto L_0x0179;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationDeserializer.resolveValue(kotlin.reflect.jvm.internal.impl.types.KotlinType, kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation$Argument$Value, kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver):kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue<?>");
    }

    private final boolean doesValueConformToExpectedType(ConstantValue<?> constantValue, KotlinType kotlinType, Value value) {
        Enum type = value.getType();
        if (type != null) {
            int i = WhenMappings.$EnumSwitchMapping$1[type.ordinal()];
            if (i == 1) {
                constantValue = kotlinType.getConstructor().getDeclarationDescriptor();
                if ((constantValue instanceof ClassDescriptor) == null) {
                    constantValue = null;
                }
                ClassDescriptor classDescriptor = (ClassDescriptor) constantValue;
                if (classDescriptor != null && KotlinBuiltIns.isKClass(classDescriptor) == null) {
                    return false;
                }
            } else if (i == 2) {
                Object obj = ((constantValue instanceof ArrayValue) && ((List) ((ArrayValue) constantValue).getValue()).size() == value.getArrayElementList().size()) ? 1 : null;
                if (obj != null) {
                    kotlinType = getBuiltIns().getArrayElementType(kotlinType);
                    Intrinsics.checkNotNullExpressionValue(kotlinType, "builtIns.getArrayElementType(expectedType)");
                    ArrayValue arrayValue = (ArrayValue) constantValue;
                    Iterable indices = CollectionsKt__CollectionsKt.getIndices((Collection) arrayValue.getValue());
                    if (!(indices instanceof Collection) || !((Collection) indices).isEmpty()) {
                        Iterator it = indices.iterator();
                        while (it.hasNext()) {
                            int nextInt = ((IntIterator) it).nextInt();
                            ConstantValue constantValue2 = (ConstantValue) ((List) arrayValue.getValue()).get(nextInt);
                            Value arrayElement = value.getArrayElement(nextInt);
                            Intrinsics.checkNotNullExpressionValue(arrayElement, "value.getArrayElement(i)");
                            if (!doesValueConformToExpectedType(constantValue2, kotlinType, arrayElement)) {
                                return false;
                            }
                        }
                    }
                } else {
                    kotlinType = new StringBuilder();
                    kotlinType.append("Deserialized ArrayValue should have the same number of elements as the original array value: ");
                    kotlinType.append(constantValue);
                    throw new IllegalStateException(kotlinType.toString().toString());
                }
            }
            return true;
        }
        return Intrinsics.areEqual(constantValue.getType(this.module), (Object) kotlinType);
    }

    private final ClassDescriptor resolveClass(ClassId classId) {
        return FindClassInModuleKt.findNonGenericClassAcrossDependencies(this.module, classId, this.notFoundClasses);
    }
}
