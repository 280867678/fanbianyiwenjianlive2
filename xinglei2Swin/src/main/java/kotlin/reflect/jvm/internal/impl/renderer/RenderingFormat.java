package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public enum RenderingFormat {
    ;

    static final class HTML extends RenderingFormat {
        HTML(String str, int i) {
            super(str, i);
        }

        @NotNull
        public String escape(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "string");
            return StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str, "<", "&lt;", false, 4, null), ">", "&gt;", false, 4, null);
        }
    }

    static final class PLAIN extends RenderingFormat {
        @NotNull
        public String escape(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "string");
            return str;
        }

        PLAIN(String str, int i) {
            super(str, i);
        }
    }

    @NotNull
    public abstract String escape(@NotNull String str);
}
