package kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize;

import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.jetbrains.annotations.NotNull;

public final class CapitalizeDecapitalizeKt {
    @NotNull
    public static final String decapitalizeSmartForCompiler(@NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "$this$decapitalizeSmartForCompiler");
        if ((str.length() == 0 ? 1 : null) == null) {
            if (isUpperCaseCharAt(str, 0, z)) {
                if (str.length() != 1) {
                    if (isUpperCaseCharAt(str, 1, z)) {
                        for (Object next : StringsKt__StringsKt.getIndices(str)) {
                            if ((isUpperCaseCharAt(str, ((Number) next).intValue(), z) ^ 1) != 0) {
                                break;
                            }
                        }
                        Object next2 = null;
                        Integer num = (Integer) next2;
                        if (num == null) {
                            return toLowerCase(str, z);
                        }
                        int intValue = num.intValue() - 1;
                        StringBuilder stringBuilder = new StringBuilder();
                        String substring = str.substring(0, intValue);
                        Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        stringBuilder.append(toLowerCase(substring, z));
                        str = str.substring(intValue);
                        Intrinsics.checkNotNullExpressionValue(str, "(this as java.lang.String).substring(startIndex)");
                        stringBuilder.append(str);
                        return stringBuilder.toString();
                    }
                }
                str = z ? decapitalizeAsciiOnly(str) : StringsKt__StringsJVMKt.decapitalize(str);
            }
        }
        return str;
    }

    private static final boolean isUpperCaseCharAt(String str, int i, boolean z) {
        str = str.charAt(i);
        if (!z) {
            return Character.isUpperCase(str);
        }
        if (true <= str) {
            if (90 >= str) {
                return true;
            }
        }
        return null;
    }

    private static final String toLowerCase(String str, boolean z) {
        if (z) {
            return toLowerCaseAsciiOnly(str);
        }
        if (str != null) {
            str = str.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(str, "(this as java.lang.String).toLowerCase()");
            return str;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    @NotNull
    public static final String capitalizeAsciiOnly(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "$this$capitalizeAsciiOnly");
        if ((str.length() == 0 ? 1 : null) != null) {
            return str;
        }
        char charAt = str.charAt(0);
        if ('a' <= charAt) {
            if ('z' >= charAt) {
                charAt = Character.toUpperCase(charAt);
                str = str.substring(1);
                Intrinsics.checkNotNullExpressionValue(str, "(this as java.lang.String).substring(startIndex)");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(String.valueOf(charAt));
                stringBuilder.append(str);
                str = stringBuilder.toString();
            }
        }
        return str;
    }

    @NotNull
    public static final String decapitalizeAsciiOnly(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "$this$decapitalizeAsciiOnly");
        if ((str.length() == 0 ? 1 : null) != null) {
            return str;
        }
        char charAt = str.charAt(0);
        if ('A' <= charAt) {
            if (Matrix.MATRIX_TYPE_ZERO >= charAt) {
                charAt = Character.toLowerCase(charAt);
                str = str.substring(1);
                Intrinsics.checkNotNullExpressionValue(str, "(this as java.lang.String).substring(startIndex)");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(String.valueOf(charAt));
                stringBuilder.append(str);
                str = stringBuilder.toString();
            }
        }
        return str;
    }

    @NotNull
    public static final String toLowerCaseAsciiOnly(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "$this$toLowerCaseAsciiOnly");
        StringBuilder stringBuilder = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if ('A' <= charAt) {
                if (Matrix.MATRIX_TYPE_ZERO >= charAt) {
                    charAt = Character.toLowerCase(charAt);
                }
            }
            stringBuilder.append(charAt);
        }
        str = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(str, "builder.toString()");
        return str;
    }
}
