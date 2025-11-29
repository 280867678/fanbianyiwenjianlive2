package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.NumberWithRadix;
import kotlin.reflect.jvm.internal.impl.utils.NumbersKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt___StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes12.dex */
public final class UtilsKt {
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b8, code lost:
        if (kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns.isString(r4) != false) goto L_0x00bc;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00bb -> B:40:0x00bc). Please submit an issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final JavaDefaultValue lexicalCastFrom(@NotNull KotlinType lexicalCastFrom, @NotNull String value) {
        Object obj;
        Object doubleOrNull;
        Object floatOrNull;
        Object longOrNull;
        Object intOrNull;
        Object shortOrNull;
        Object byteOrNull;
        Object singleOrNull;
        Intrinsics.checkNotNullParameter(lexicalCastFrom, "$this$lexicalCastFrom");
        Intrinsics.checkNotNullParameter(value, "value");
        ClassifierDescriptor declarationDescriptor = lexicalCastFrom.getConstructor().getDeclarationDescriptor();
        if (declarationDescriptor instanceof ClassDescriptor) {
            ClassDescriptor classDescriptor = (ClassDescriptor) declarationDescriptor;
            if (classDescriptor.getKind() == ClassKind.ENUM_CLASS) {
                MemberScope unsubstitutedInnerClassesScope = classDescriptor.getUnsubstitutedInnerClassesScope();
                Name identifier = Name.identifier(value);
                Intrinsics.checkNotNullExpressionValue(identifier, "Name.identifier(value)");
                ClassifierDescriptor contributedClassifier = unsubstitutedInnerClassesScope.getContributedClassifier(identifier, NoLookupLocation.FROM_BACKEND);
                if (!(contributedClassifier instanceof ClassDescriptor)) {
                    return null;
                }
                ClassDescriptor classDescriptor2 = (ClassDescriptor) contributedClassifier;
                if (classDescriptor2.getKind() == ClassKind.ENUM_ENTRY) {
                    return new EnumEntry(classDescriptor2);
                }
                return null;
            }
        }
        KotlinType makeNotNullable = TypeUtilsKt.makeNotNullable(lexicalCastFrom);
        NumberWithRadix extractRadix = NumbersKt.extractRadix(value);
        String component1 = extractRadix.component1();
        int component2 = extractRadix.component2();
        try {
            if (KotlinBuiltIns.isBoolean(makeNotNullable)) {
                obj = Boolean.valueOf(Boolean.parseBoolean(value));
            } else if (KotlinBuiltIns.isChar(makeNotNullable)) {
                singleOrNull = StringsKt___StringsKt.singleOrNull(value);
                obj = singleOrNull;
            } else if (KotlinBuiltIns.isByte(makeNotNullable)) {
                byteOrNull = StringsKt__StringNumberConversionsKt.toByteOrNull(component1, component2);
                obj = byteOrNull;
            } else if (KotlinBuiltIns.isShort(makeNotNullable)) {
                shortOrNull = StringsKt__StringNumberConversionsKt.toShortOrNull(component1, component2);
                obj = shortOrNull;
            } else if (KotlinBuiltIns.isInt(makeNotNullable)) {
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(component1, component2);
                obj = intOrNull;
            } else if (KotlinBuiltIns.isLong(makeNotNullable)) {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(component1, component2);
                obj = longOrNull;
            } else if (KotlinBuiltIns.isFloat(makeNotNullable)) {
                floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(value);
                obj = floatOrNull;
            } else if (KotlinBuiltIns.isDouble(makeNotNullable)) {
                doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(value);
                obj = doubleOrNull;
            } else {
                obj = value;
            }
        } catch (IllegalArgumentException unused) {
        }
        if (obj == null) {
            return new Constant(obj);
        }
        return null;
        obj = null;
        if (obj == null) {
        }
    }
}
