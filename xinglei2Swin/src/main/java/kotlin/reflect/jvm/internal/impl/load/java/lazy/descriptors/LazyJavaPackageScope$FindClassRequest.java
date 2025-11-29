package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class LazyJavaPackageScope$FindClassRequest {
    @Nullable
    private final JavaClass javaClass;
    @NotNull
    private final Name name;

    public LazyJavaPackageScope$FindClassRequest(@NotNull Name name, @Nullable JavaClass javaClass) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.javaClass = javaClass;
    }

    @Nullable
    public final JavaClass getJavaClass() {
        return this.javaClass;
    }

    @NotNull
    public final Name getName() {
        return this.name;
    }

    public boolean equals(@Nullable Object obj) {
        return (!(obj instanceof LazyJavaPackageScope$FindClassRequest) || Intrinsics.areEqual(this.name, ((LazyJavaPackageScope$FindClassRequest) obj).name) == null) ? null : true;
    }

    public int hashCode() {
        return this.name.hashCode();
    }
}
