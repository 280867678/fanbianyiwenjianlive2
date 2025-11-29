package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaEnumValueAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ReflectJavaEnumValueAnnotationArgument extends ReflectJavaAnnotationArgument implements JavaEnumValueAnnotationArgument {
    private final Enum<?> value;

    public ReflectJavaEnumValueAnnotationArgument(@Nullable Name name, @NotNull Enum<?> enumR) {
        Intrinsics.checkNotNullParameter(enumR, "value");
        super(name);
        this.value = enumR;
    }

    @Nullable
    public ClassId getEnumClassId() {
        Class cls = this.value.getClass();
        if (!cls.isEnum()) {
            cls = cls.getEnclosingClass();
            Intrinsics.checkNotNullExpressionValue(cls, "clazz.enclosingClass");
        }
        return ReflectClassUtilKt.getClassId(cls);
    }

    @Nullable
    public Name getEntryName() {
        return Name.identifier(this.value.name());
    }
}
