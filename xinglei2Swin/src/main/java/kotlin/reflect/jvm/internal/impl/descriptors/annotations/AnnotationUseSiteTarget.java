package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public enum AnnotationUseSiteTarget {
    ;
    
    @NotNull
    private final String renderName;

    private AnnotationUseSiteTarget(String str) {
        if (str == null) {
            r1 = name();
            if (r1 != null) {
                str = r1.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(str, "(this as java.lang.String).toLowerCase()");
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        }
        this.renderName = str;
    }

    @NotNull
    public final String getRenderName() {
        return this.renderName;
    }
}
