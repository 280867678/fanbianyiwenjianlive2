package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class SignatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$1 extends Lambda implements Function2<List<? extends FqName>, T, T> {
    final /* synthetic */ Annotations $composedAnnotation;

    SignatureEnhancement$SignatureParts$extractQualifiersFromAnnotations$1(Annotations annotations) {
        this.$composedAnnotation = annotations;
        super(2);
    }

    @Nullable
    public final <T> T invoke(@NotNull List<FqName> list, @NotNull T t) {
        Intrinsics.checkNotNullParameter(list, "$this$ifPresent");
        Intrinsics.checkNotNullParameter(t, "qualifier");
        Object obj = null;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (FqName findAnnotation : list) {
                Object obj2;
                if (this.$composedAnnotation.findAnnotation(findAnnotation) != null) {
                    obj2 = 1;
                    continue;
                } else {
                    obj2 = null;
                    continue;
                }
                if (obj2 != null) {
                    obj = 1;
                    break;
                }
            }
        }
        return obj != null ? t : null;
    }
}
