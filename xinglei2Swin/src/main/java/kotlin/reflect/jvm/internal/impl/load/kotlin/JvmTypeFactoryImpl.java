package kotlin.reflect.jvm.internal.impl.load.kotlin;

import androidx.exifinterface.media.ExifInterface;
import com.alipay.sdk.util.i;
import kotlin.NoWhenBranchMatchedException;
import kotlin._Assertions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.kotlin.JvmType.Array;
import kotlin.reflect.jvm.internal.impl.load.kotlin.JvmType.Object;
import kotlin.reflect.jvm.internal.impl.load.kotlin.JvmType.Primitive;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.jetbrains.annotations.NotNull;

final class JvmTypeFactoryImpl implements JvmTypeFactory<JvmType> {
    public static final JvmTypeFactoryImpl INSTANCE = new JvmTypeFactoryImpl();

    private JvmTypeFactoryImpl() {
    }

    @NotNull
    public JvmType boxType(@NotNull JvmType jvmType) {
        Intrinsics.checkNotNullParameter(jvmType, "possiblyPrimitiveType");
        if (!(jvmType instanceof Primitive)) {
            return jvmType;
        }
        Primitive primitive = (Primitive) jvmType;
        if (primitive.getJvmPrimitiveType() == null) {
            return jvmType;
        }
        jvmType = JvmClassName.byFqNameWithoutInnerClasses(primitive.getJvmPrimitiveType().getWrapperFqName());
        Intrinsics.checkNotNullExpressionValue(jvmType, "JvmClassName.byFqNameWit…mitiveType.wrapperFqName)");
        String internalName = jvmType.getInternalName();
        Intrinsics.checkNotNullExpressionValue(internalName, "JvmClassName.byFqNameWit…apperFqName).internalName");
        return createObjectType(internalName);
    }

    @NotNull
    public JvmType createFromString(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "representation");
        boolean z = false;
        Object obj = str.length() > 0 ? 1 : null;
        if (_Assertions.ENABLED) {
            if (obj == null) {
                throw new AssertionError("empty string as JvmType");
            }
        }
        char charAt = str.charAt(0);
        for (JvmPrimitiveType jvmPrimitiveType : JvmPrimitiveType.values()) {
            if ((jvmPrimitiveType.getDesc().charAt(0) == charAt ? 1 : null) != null) {
                break;
            }
        }
        JvmPrimitiveType jvmPrimitiveType2 = null;
        if (jvmPrimitiveType2 != null) {
            return new Primitive(jvmPrimitiveType2);
        }
        JvmType primitive;
        if (charAt == 'V') {
            primitive = new Primitive(null);
        } else if (charAt != '[') {
            if (charAt == Matrix.MATRIX_TYPE_RANDOM_LT && StringsKt__StringsKt.endsWith$default((CharSequence) str, ';', false, 2, null)) {
                z = true;
            }
            if (_Assertions.ENABLED) {
                if (!z) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Type that is not primitive nor array should be Object, but '");
                    stringBuilder.append(str);
                    stringBuilder.append("' was found");
                    throw new AssertionError(stringBuilder.toString());
                }
            }
            str = str.substring(1, str.length() - 1);
            Intrinsics.checkNotNullExpressionValue(str, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            primitive = new Object(str);
        } else {
            str = str.substring(1);
            Intrinsics.checkNotNullExpressionValue(str, "(this as java.lang.String).substring(startIndex)");
            primitive = new Array(createFromString(str));
        }
        return primitive;
    }

    @NotNull
    public Object createObjectType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "internalName");
        return new Object(str);
    }

    @NotNull
    public String toString(@NotNull JvmType jvmType) {
        Intrinsics.checkNotNullParameter(jvmType, "type");
        StringBuilder stringBuilder;
        if (jvmType instanceof Array) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("[");
            stringBuilder.append(toString(((Array) jvmType).getElementType()));
            return stringBuilder.toString();
        } else if (jvmType instanceof Primitive) {
            jvmType = ((Primitive) jvmType).getJvmPrimitiveType();
            if (jvmType != null) {
                jvmType = jvmType.getDesc();
                if (jvmType != null) {
                    Intrinsics.checkNotNullExpressionValue(jvmType, "type.jvmPrimitiveType?.desc ?: \"V\"");
                    return jvmType;
                }
            }
            jvmType = ExifInterface.GPS_MEASUREMENT_INTERRUPTED;
            Intrinsics.checkNotNullExpressionValue(jvmType, "type.jvmPrimitiveType?.desc ?: \"V\"");
            return jvmType;
        } else if (jvmType instanceof Object) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("L");
            stringBuilder.append(((Object) jvmType).getInternalName());
            stringBuilder.append(i.b);
            return stringBuilder.toString();
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public JvmType getJavaLangClassType() {
        return createObjectType("java/lang/Class");
    }
}
