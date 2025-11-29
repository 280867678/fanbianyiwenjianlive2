package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import com.seven.movie.commonsdk.core.EventBusHub.RED;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import org.jetbrains.annotations.NotNull;

public final class AnnotationUtilKt {
    private static final Name DEPRECATED_LEVEL_NAME;
    private static final Name DEPRECATED_MESSAGE_NAME;
    private static final Name DEPRECATED_REPLACE_WITH_NAME;
    private static final Name REPLACE_WITH_EXPRESSION_NAME;
    private static final Name REPLACE_WITH_IMPORTS_NAME;

    public static /* synthetic */ AnnotationDescriptor createDeprecatedAnnotation$default(KotlinBuiltIns kotlinBuiltIns, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != null) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            str3 = "WARNING";
        }
        return createDeprecatedAnnotation(kotlinBuiltIns, str, str2, str3);
    }

    @NotNull
    public static final AnnotationDescriptor createDeprecatedAnnotation(@NotNull KotlinBuiltIns kotlinBuiltIns, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(kotlinBuiltIns, "$this$createDeprecatedAnnotation");
        Intrinsics.checkNotNullParameter(str, RED.MESSAGE);
        Intrinsics.checkNotNullParameter(str2, "replaceWith");
        Intrinsics.checkNotNullParameter(str3, "level");
        FqName fqName = KotlinBuiltIns.FQ_NAMES.replaceWith;
        Intrinsics.checkNotNullExpressionValue(fqName, "KotlinBuiltIns.FQ_NAMES.replaceWith");
        AnnotationDescriptor builtInAnnotationDescriptor = new BuiltInAnnotationDescriptor(kotlinBuiltIns, fqName, MapsKt__MapsKt.mapOf(new Pair[]{TuplesKt.to(REPLACE_WITH_EXPRESSION_NAME, new StringValue(str2)), TuplesKt.to(REPLACE_WITH_IMPORTS_NAME, new ArrayValue(CollectionsKt__CollectionsKt.emptyList(), new AnnotationUtilKt$createDeprecatedAnnotation$replaceWithAnnotation$1(kotlinBuiltIns)))}));
        fqName = KotlinBuiltIns.FQ_NAMES.deprecated;
        Intrinsics.checkNotNullExpressionValue(fqName, "KotlinBuiltIns.FQ_NAMES.deprecated");
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to(DEPRECATED_MESSAGE_NAME, new StringValue(str));
        pairArr[1] = TuplesKt.to(DEPRECATED_REPLACE_WITH_NAME, new AnnotationValue(builtInAnnotationDescriptor));
        str = DEPRECATED_LEVEL_NAME;
        ClassId topLevel = ClassId.topLevel(KotlinBuiltIns.FQ_NAMES.deprecationLevel);
        Intrinsics.checkNotNullExpressionValue(topLevel, "ClassId.topLevel(KotlinB…Q_NAMES.deprecationLevel)");
        str3 = Name.identifier(str3);
        Intrinsics.checkNotNullExpressionValue(str3, "Name.identifier(level)");
        pairArr[2] = TuplesKt.to(str, new EnumValue(topLevel, str3));
        return new BuiltInAnnotationDescriptor(kotlinBuiltIns, fqName, MapsKt__MapsKt.mapOf(pairArr));
    }

    static {
        Name identifier = Name.identifier(RED.MESSAGE);
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"message\")");
        DEPRECATED_MESSAGE_NAME = identifier;
        identifier = Name.identifier("replaceWith");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"replaceWith\")");
        DEPRECATED_REPLACE_WITH_NAME = identifier;
        identifier = Name.identifier("level");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"level\")");
        DEPRECATED_LEVEL_NAME = identifier;
        identifier = Name.identifier("expression");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"expression\")");
        REPLACE_WITH_EXPRESSION_NAME = identifier;
        identifier = Name.identifier("imports");
        Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(\"imports\")");
        REPLACE_WITH_IMPORTS_NAME = identifier;
    }
}
