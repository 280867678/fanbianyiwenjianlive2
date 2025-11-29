package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

final class SignatureEnhancement$SignatureParts$computeIndexedQualifiersForOverride$1 extends Lambda implements Function1<Integer, JavaTypeQualifiers> {
    final /* synthetic */ JavaTypeQualifiers[] $computedResult;

    SignatureEnhancement$SignatureParts$computeIndexedQualifiersForOverride$1(JavaTypeQualifiers[] javaTypeQualifiersArr) {
        this.$computedResult = javaTypeQualifiersArr;
        super(1);
    }

    @NotNull
    public final JavaTypeQualifiers invoke(int i) {
        Object[] objArr = this.$computedResult;
        return (i < 0 || i > ArraysKt___ArraysKt.getLastIndex(objArr)) ? JavaTypeQualifiers.Companion.getNONE() : objArr[i];
    }
}
