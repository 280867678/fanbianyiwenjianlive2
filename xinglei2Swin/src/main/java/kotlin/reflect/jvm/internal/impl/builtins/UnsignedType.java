package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

public enum UnsignedType {
    ;
    
    @NotNull
    private final ClassId arrayClassId;
    @NotNull
    private final ClassId classId;
    @NotNull
    private final Name typeName;

    private UnsignedType(ClassId classId) {
        this.classId = classId;
        r2 = this.classId.getShortClassName();
        Intrinsics.checkNotNullExpressionValue(r2, "classId.shortClassName");
        this.typeName = r2;
        r3 = this.classId.getPackageFqName();
        classId = new StringBuilder();
        classId.append(this.typeName.asString());
        classId.append("Array");
        this.arrayClassId = new ClassId(r3, Name.identifier(classId.toString()));
    }

    @NotNull
    public final ClassId getClassId() {
        return this.classId;
    }

    @NotNull
    public final Name getTypeName() {
        return this.typeName;
    }

    @NotNull
    public final ClassId getArrayClassId() {
        return this.arrayClassId;
    }
}
