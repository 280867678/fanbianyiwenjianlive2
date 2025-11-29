package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

final class TypeIntersector$intersectTypesWithoutIntersectionType$errorMessage$1 extends Lambda implements Function0<String> {
    final /* synthetic */ Set $inputTypes;

    TypeIntersector$intersectTypesWithoutIntersectionType$errorMessage$1(Set set) {
        this.$inputTypes = set;
        super(0);
    }

    @NotNull
    public final String invoke() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("This collections cannot be empty! input types: ");
        stringBuilder.append(CollectionsKt___CollectionsKt.joinToString$default(this.$inputTypes, null, null, null, 0, null, null, 63, null));
        return stringBuilder.toString();
    }
}
