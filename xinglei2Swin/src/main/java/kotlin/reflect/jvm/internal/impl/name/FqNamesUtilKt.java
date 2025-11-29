package kotlin.reflect.jvm.internal.impl.name;

import com.slzhibo.library.utils.ConstantUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FqNamesUtilKt {

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[State.values().length];

        static {
            $EnumSwitchMapping$0[State.BEGINNING.ordinal()] = 1;
            $EnumSwitchMapping$0[State.AFTER_DOT.ordinal()] = 2;
            $EnumSwitchMapping$0[State.MIDDLE.ordinal()] = 3;
        }
    }

    public static final boolean isSubpackageOf(@NotNull FqName fqName, @NotNull FqName fqName2) {
        Intrinsics.checkNotNullParameter(fqName, "$this$isSubpackageOf");
        Intrinsics.checkNotNullParameter(fqName2, ConstantUtils.APP_PACKAGE_NAME);
        if (Intrinsics.areEqual((Object) fqName, (Object) fqName2)) {
            return true;
        }
        if (fqName2.isRoot()) {
            return true;
        }
        String asString = fqName.asString();
        Intrinsics.checkNotNullExpressionValue(asString, "this.asString()");
        String asString2 = fqName2.asString();
        Intrinsics.checkNotNullExpressionValue(asString2, "packageName.asString()");
        return isSubpackageOf(asString, asString2);
    }

    private static final boolean isSubpackageOf(String str, String str2) {
        return StringsKt__StringsJVMKt.startsWith$default(str, str2, false, 2, null) && str.charAt(str2.length()) == 46;
    }

    @NotNull
    public static final FqName tail(@NotNull FqName fqName, @NotNull FqName fqName2) {
        Intrinsics.checkNotNullParameter(fqName, "$this$tail");
        Intrinsics.checkNotNullParameter(fqName2, "prefix");
        if (!isSubpackageOf(fqName, fqName2)) {
            return fqName;
        }
        if (fqName2.isRoot()) {
            return fqName;
        }
        if (Intrinsics.areEqual((Object) fqName, (Object) fqName2)) {
            fqName = FqName.ROOT;
            Intrinsics.checkNotNullExpressionValue(fqName, "FqName.ROOT");
            return fqName;
        }
        fqName = fqName.asString();
        Intrinsics.checkNotNullExpressionValue(fqName, "asString()");
        fqName2 = fqName2.asString().length() + 1;
        if (fqName != null) {
            String substring = fqName.substring(fqName2);
            Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.String).substring(startIndex)");
            return new FqName(substring);
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public static final boolean isValidJavaFqName(@Nullable String str) {
        boolean z = false;
        if (str == null) {
            return false;
        }
        Enum enumR = State.BEGINNING;
        int length = str.length();
        Enum enumR2 = enumR;
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            int i2 = WhenMappings.$EnumSwitchMapping$0[enumR2.ordinal()];
            if (i2 == 1 || i2 == 2) {
                if (!Character.isJavaIdentifierPart(charAt)) {
                    return false;
                }
                enumR2 = State.MIDDLE;
            } else if (i2 == 3) {
                if (charAt == '.') {
                    enumR2 = State.AFTER_DOT;
                } else if (!Character.isJavaIdentifierPart(charAt)) {
                    return false;
                }
            }
        }
        if (enumR2 != State.AFTER_DOT) {
            z = true;
        }
        return z;
    }
}
