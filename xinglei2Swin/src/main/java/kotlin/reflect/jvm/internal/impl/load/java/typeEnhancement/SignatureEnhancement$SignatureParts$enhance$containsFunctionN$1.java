package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;

final class SignatureEnhancement$SignatureParts$enhance$containsFunctionN$1 extends Lambda implements Function1<UnwrappedType, Boolean> {
    public static final SignatureEnhancement$SignatureParts$enhance$containsFunctionN$1 INSTANCE = new SignatureEnhancement$SignatureParts$enhance$containsFunctionN$1();

    SignatureEnhancement$SignatureParts$enhance$containsFunctionN$1() {
        super(1);
    }

    public final Boolean invoke(UnwrappedType unwrappedType) {
        unwrappedType = unwrappedType.getConstructor().getDeclarationDescriptor();
        boolean z = false;
        if (unwrappedType == null) {
            return Boolean.valueOf(false);
        }
        Intrinsics.checkNotNullExpressionValue(unwrappedType, "it.constructor.declarati… ?: return@contains false");
        if (Intrinsics.areEqual(unwrappedType.getName(), JavaToKotlinClassMap.INSTANCE.getFUNCTION_N_FQ_NAME().shortName()) && Intrinsics.areEqual(DescriptorUtilsKt.fqNameOrNull(unwrappedType), JavaToKotlinClassMap.INSTANCE.getFUNCTION_N_FQ_NAME()) != null) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
