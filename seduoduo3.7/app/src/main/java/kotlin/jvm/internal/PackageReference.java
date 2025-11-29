package kotlin.jvm.internal;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PackageReference.kt */
/* loaded from: classes.dex */
public final class PackageReference implements ClassBasedDeclarationContainer {
    @NotNull

    /* renamed from: a */
    public final Class<?> f40572a;

    /* renamed from: b */
    public final String f40573b;

    public PackageReference(@NotNull Class<?> jClass, @NotNull String moduleName) {
        Intrinsics.m3923c(jClass, "jClass");
        Intrinsics.m3923c(moduleName, "moduleName");
        this.f40572a = jClass;
        this.f40573b = moduleName;
    }

    @Override // kotlin.jvm.internal.ClassBasedDeclarationContainer
    @NotNull
    /* renamed from: a */
    public Class<?> mo3913a() {
        return this.f40572a;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof PackageReference) && Intrinsics.m3933a(mo3913a(), ((PackageReference) obj).mo3913a());
    }

    public int hashCode() {
        return mo3913a().hashCode();
    }

    @NotNull
    public String toString() {
        return mo3913a().toString() + " (Kotlin reflection is not available)";
    }
}
