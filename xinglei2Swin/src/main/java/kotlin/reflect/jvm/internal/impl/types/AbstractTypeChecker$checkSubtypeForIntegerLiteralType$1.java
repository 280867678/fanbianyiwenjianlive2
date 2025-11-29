package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import org.jetbrains.annotations.NotNull;

final class AbstractTypeChecker$checkSubtypeForIntegerLiteralType$1 extends Lambda implements Function3<SimpleTypeMarker, SimpleTypeMarker, Boolean, Boolean> {
    final /* synthetic */ AbstractTypeCheckerContext $this_checkSubtypeForIntegerLiteralType;

    AbstractTypeChecker$checkSubtypeForIntegerLiteralType$1(AbstractTypeCheckerContext abstractTypeCheckerContext) {
        this.$this_checkSubtypeForIntegerLiteralType = abstractTypeCheckerContext;
        super(3);
    }

    public final boolean invoke(@NotNull SimpleTypeMarker simpleTypeMarker, @NotNull SimpleTypeMarker simpleTypeMarker2, boolean z) {
        Intrinsics.checkNotNullParameter(simpleTypeMarker, "integerLiteralType");
        Intrinsics.checkNotNullParameter(simpleTypeMarker2, "type");
        SimpleTypeMarker<KotlinTypeMarker> possibleIntegerTypes = this.$this_checkSubtypeForIntegerLiteralType.possibleIntegerTypes(simpleTypeMarker);
        if ((possibleIntegerTypes instanceof Collection) && possibleIntegerTypes.isEmpty()) {
            return false;
        }
        for (KotlinTypeMarker kotlinTypeMarker : possibleIntegerTypes) {
            Object obj;
            if (!Intrinsics.areEqual(this.$this_checkSubtypeForIntegerLiteralType.typeConstructor(kotlinTypeMarker), this.$this_checkSubtypeForIntegerLiteralType.typeConstructor(simpleTypeMarker2))) {
                if (!z || !AbstractTypeChecker.isSubtypeOf$default(AbstractTypeChecker.INSTANCE, this.$this_checkSubtypeForIntegerLiteralType, simpleTypeMarker2, kotlinTypeMarker, false, 8, null)) {
                    obj = null;
                    continue;
                    if (obj != null) {
                        return true;
                    }
                }
            }
            obj = 1;
            continue;
            if (obj != null) {
                return true;
            }
        }
        return false;
    }
}
