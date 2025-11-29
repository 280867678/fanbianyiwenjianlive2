package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import com.seven.movie.common.utils.IOUtils;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.builtins.BuiltInsProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.GeneratedExtension;
import kotlin.reflect.jvm.internal.impl.serialization.SerializerExtensionProtocol;
import org.jetbrains.annotations.NotNull;

public final class BuiltInSerializerProtocol extends SerializerExtensionProtocol {
    public static final BuiltInSerializerProtocol INSTANCE = new BuiltInSerializerProtocol();

    private BuiltInSerializerProtocol() {
        ExtensionRegistryLite newInstance = ExtensionRegistryLite.newInstance();
        BuiltInsProtoBuf.registerAllExtensions(newInstance);
        Unit unit = Unit.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(newInstance, "ExtensionRegistryLite.ne…f::registerAllExtensions)");
        GeneratedExtension generatedExtension = BuiltInsProtoBuf.packageFqName;
        Intrinsics.checkNotNullExpressionValue(generatedExtension, "BuiltInsProtoBuf.packageFqName");
        GeneratedExtension generatedExtension2 = BuiltInsProtoBuf.constructorAnnotation;
        Intrinsics.checkNotNullExpressionValue(generatedExtension2, "BuiltInsProtoBuf.constructorAnnotation");
        GeneratedExtension generatedExtension3 = BuiltInsProtoBuf.classAnnotation;
        Intrinsics.checkNotNullExpressionValue(generatedExtension3, "BuiltInsProtoBuf.classAnnotation");
        GeneratedExtension generatedExtension4 = BuiltInsProtoBuf.functionAnnotation;
        Intrinsics.checkNotNullExpressionValue(generatedExtension4, "BuiltInsProtoBuf.functionAnnotation");
        GeneratedExtension generatedExtension5 = BuiltInsProtoBuf.propertyAnnotation;
        Intrinsics.checkNotNullExpressionValue(generatedExtension5, "BuiltInsProtoBuf.propertyAnnotation");
        GeneratedExtension generatedExtension6 = BuiltInsProtoBuf.propertyGetterAnnotation;
        Intrinsics.checkNotNullExpressionValue(generatedExtension6, "BuiltInsProtoBuf.propertyGetterAnnotation");
        GeneratedExtension generatedExtension7 = BuiltInsProtoBuf.propertySetterAnnotation;
        Intrinsics.checkNotNullExpressionValue(generatedExtension7, "BuiltInsProtoBuf.propertySetterAnnotation");
        GeneratedExtension generatedExtension8 = BuiltInsProtoBuf.enumEntryAnnotation;
        Intrinsics.checkNotNullExpressionValue(generatedExtension8, "BuiltInsProtoBuf.enumEntryAnnotation");
        GeneratedExtension generatedExtension9 = BuiltInsProtoBuf.compileTimeValue;
        Intrinsics.checkNotNullExpressionValue(generatedExtension9, "BuiltInsProtoBuf.compileTimeValue");
        GeneratedExtension generatedExtension10 = BuiltInsProtoBuf.parameterAnnotation;
        Intrinsics.checkNotNullExpressionValue(generatedExtension10, "BuiltInsProtoBuf.parameterAnnotation");
        GeneratedExtension generatedExtension11 = BuiltInsProtoBuf.typeAnnotation;
        Intrinsics.checkNotNullExpressionValue(generatedExtension11, "BuiltInsProtoBuf.typeAnnotation");
        GeneratedExtension generatedExtension12 = BuiltInsProtoBuf.typeParameterAnnotation;
        Intrinsics.checkNotNullExpressionValue(generatedExtension12, "BuiltInsProtoBuf.typeParameterAnnotation");
        super(newInstance, generatedExtension, generatedExtension2, generatedExtension3, generatedExtension4, generatedExtension5, generatedExtension6, generatedExtension7, generatedExtension8, generatedExtension9, generatedExtension10, generatedExtension11, generatedExtension12);
    }

    @NotNull
    public final String getBuiltInsFilePath(@NotNull FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        StringBuilder stringBuilder = new StringBuilder();
        String asString = fqName.asString();
        Intrinsics.checkNotNullExpressionValue(asString, "fqName.asString()");
        stringBuilder.append(StringsKt__StringsJVMKt.replace$default(asString, '.', (char) IOUtils.DIR_SEPARATOR_UNIX, false, 4, null));
        stringBuilder.append("/");
        stringBuilder.append(getBuiltInsFileName(fqName));
        return stringBuilder.toString();
    }

    @NotNull
    public final String getBuiltInsFileName(@NotNull FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(shortName(fqName));
        stringBuilder.append(".");
        stringBuilder.append("kotlin_builtins");
        return stringBuilder.toString();
    }

    private final String shortName(FqName fqName) {
        if (fqName.isRoot()) {
            return "default-package";
        }
        fqName = fqName.shortName().asString();
        Intrinsics.checkNotNullExpressionValue(fqName, "fqName.shortName().asString()");
        return fqName;
    }
}
