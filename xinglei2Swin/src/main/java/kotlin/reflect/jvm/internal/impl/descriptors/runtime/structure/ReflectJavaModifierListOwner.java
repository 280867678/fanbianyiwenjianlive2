package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Modifier;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.load.java.JavaVisibilities;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaModifierListOwner;
import org.jetbrains.annotations.NotNull;

public interface ReflectJavaModifierListOwner extends JavaModifierListOwner {

    public static final class DefaultImpls {
        public static boolean isAbstract(@NotNull ReflectJavaModifierListOwner reflectJavaModifierListOwner) {
            return Modifier.isAbstract(reflectJavaModifierListOwner.getModifiers());
        }

        public static boolean isStatic(@NotNull ReflectJavaModifierListOwner reflectJavaModifierListOwner) {
            return Modifier.isStatic(reflectJavaModifierListOwner.getModifiers());
        }

        public static boolean isFinal(@NotNull ReflectJavaModifierListOwner reflectJavaModifierListOwner) {
            return Modifier.isFinal(reflectJavaModifierListOwner.getModifiers());
        }

        @NotNull
        public static Visibility getVisibility(@NotNull ReflectJavaModifierListOwner reflectJavaModifierListOwner) {
            reflectJavaModifierListOwner = reflectJavaModifierListOwner.getModifiers();
            if (Modifier.isPublic(reflectJavaModifierListOwner)) {
                reflectJavaModifierListOwner = Visibilities.PUBLIC;
            } else if (Modifier.isPrivate(reflectJavaModifierListOwner)) {
                reflectJavaModifierListOwner = Visibilities.PRIVATE;
            } else if (!Modifier.isProtected(reflectJavaModifierListOwner)) {
                reflectJavaModifierListOwner = JavaVisibilities.PACKAGE_VISIBILITY;
            } else if (Modifier.isStatic(reflectJavaModifierListOwner) != null) {
                reflectJavaModifierListOwner = JavaVisibilities.PROTECTED_STATIC_VISIBILITY;
            } else {
                reflectJavaModifierListOwner = JavaVisibilities.PROTECTED_AND_PACKAGE;
            }
            Intrinsics.checkNotNullExpressionValue(reflectJavaModifierListOwner, "modifiers.let { modifier…Y\n            }\n        }");
            return reflectJavaModifierListOwner;
        }
    }

    int getModifiers();
}
