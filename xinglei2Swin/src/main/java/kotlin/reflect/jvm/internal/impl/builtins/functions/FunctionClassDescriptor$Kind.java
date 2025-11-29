package kotlin.reflect.jvm.internal.impl.builtins.functions;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public enum FunctionClassDescriptor$Kind {
    ;
    
    public static final Companion Companion = null;
    @NotNull
    private final String classNamePrefix;
    @NotNull
    private final FqName packageFqName;

    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final FunctionClassDescriptor$Kind byClassNamePrefix(@NotNull FqName fqName, @NotNull String str) {
            Intrinsics.checkNotNullParameter(fqName, "packageFqName");
            Intrinsics.checkNotNullParameter(str, "className");
            for (FunctionClassDescriptor$Kind functionClassDescriptor$Kind : FunctionClassDescriptor$Kind.values()) {
                Object obj = (Intrinsics.areEqual(functionClassDescriptor$Kind.getPackageFqName(), (Object) fqName) && StringsKt__StringsJVMKt.startsWith$default(str, functionClassDescriptor$Kind.getClassNamePrefix(), false, 2, null)) ? 1 : null;
                if (obj != null) {
                    return functionClassDescriptor$Kind;
                }
            }
            return null;
        }
    }

    private FunctionClassDescriptor$Kind(FqName fqName, String str) {
        this.packageFqName = fqName;
        this.classNamePrefix = str;
    }

    @NotNull
    public final String getClassNamePrefix() {
        return this.classNamePrefix;
    }

    @NotNull
    public final FqName getPackageFqName() {
        return this.packageFqName;
    }

    static {
        Companion = new Companion();
    }

    @NotNull
    public final Name numberedClassName(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.classNamePrefix);
        stringBuilder.append(i);
        i = Name.identifier(stringBuilder.toString());
        Intrinsics.checkNotNullExpressionValue(i, "Name.identifier(\"$classNamePrefix$arity\")");
        return i;
    }
}
