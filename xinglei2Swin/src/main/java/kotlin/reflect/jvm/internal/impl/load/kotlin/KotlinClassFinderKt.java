package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class KotlinClassFinderKt {
    @Nullable
    public static final KotlinJvmBinaryClass findKotlinClass(@NotNull KotlinClassFinder kotlinClassFinder, @NotNull ClassId classId) {
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "$this$findKotlinClass");
        Intrinsics.checkNotNullParameter(classId, "classId");
        kotlinClassFinder = kotlinClassFinder.findKotlinClassOrContent(classId);
        return kotlinClassFinder != null ? kotlinClassFinder.toKotlinJvmBinaryClass() : null;
    }

    @Nullable
    public static final KotlinJvmBinaryClass findKotlinClass(@NotNull KotlinClassFinder kotlinClassFinder, @NotNull JavaClass javaClass) {
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "$this$findKotlinClass");
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        kotlinClassFinder = kotlinClassFinder.findKotlinClassOrContent(javaClass);
        return kotlinClassFinder != null ? kotlinClassFinder.toKotlinJvmBinaryClass() : null;
    }
}
