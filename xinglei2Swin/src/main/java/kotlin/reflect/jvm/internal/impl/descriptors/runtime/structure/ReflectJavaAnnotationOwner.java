package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.AnnotatedElement;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ReflectJavaAnnotationOwner extends JavaAnnotationOwner {

    public static final class DefaultImpls {
        public static boolean isDeprecatedInJavaDoc(@NotNull ReflectJavaAnnotationOwner reflectJavaAnnotationOwner) {
            return false;
        }

        @NotNull
        public static List<ReflectJavaAnnotation> getAnnotations(@NotNull ReflectJavaAnnotationOwner reflectJavaAnnotationOwner) {
            reflectJavaAnnotationOwner = reflectJavaAnnotationOwner.getElement();
            if (reflectJavaAnnotationOwner != null) {
                reflectJavaAnnotationOwner = reflectJavaAnnotationOwner.getDeclaredAnnotations();
                if (reflectJavaAnnotationOwner != null) {
                    reflectJavaAnnotationOwner = ReflectJavaAnnotationOwnerKt.getAnnotations(reflectJavaAnnotationOwner);
                    if (reflectJavaAnnotationOwner != null) {
                        return reflectJavaAnnotationOwner;
                    }
                }
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }

        @Nullable
        public static ReflectJavaAnnotation findAnnotation(@NotNull ReflectJavaAnnotationOwner reflectJavaAnnotationOwner, @NotNull FqName fqName) {
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            reflectJavaAnnotationOwner = reflectJavaAnnotationOwner.getElement();
            if (reflectJavaAnnotationOwner != null) {
                reflectJavaAnnotationOwner = reflectJavaAnnotationOwner.getDeclaredAnnotations();
                if (reflectJavaAnnotationOwner != null) {
                    return ReflectJavaAnnotationOwnerKt.findAnnotation(reflectJavaAnnotationOwner, fqName);
                }
            }
            return null;
        }
    }

    @Nullable
    AnnotatedElement getElement();
}
