package kotlin.reflect;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import kotlin.ExperimentalStdlibApi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TypesJVM.kt */
@ExperimentalStdlibApi
/* loaded from: classes.dex */
public final class WildcardTypeImpl implements WildcardType, TypeImpl {

    /* renamed from: c */
    public final Type f40706c;

    /* renamed from: d */
    public final Type f40707d;
    @NotNull

    /* renamed from: b */
    public static final Companion f40705b = new Companion(null);
    @NotNull

    /* renamed from: a */
    public static final WildcardTypeImpl f40704a = new WildcardTypeImpl(null, null);

    /* compiled from: TypesJVM.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        /* renamed from: a */
        public final WildcardTypeImpl m3807a() {
            return WildcardTypeImpl.f40704a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public WildcardTypeImpl(@Nullable Type type, @Nullable Type type2) {
        this.f40706c = type;
        this.f40707d = type2;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) obj;
            if (Arrays.equals(getUpperBounds(), wildcardType.getUpperBounds()) && Arrays.equals(getLowerBounds(), wildcardType.getLowerBounds())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.WildcardType
    @NotNull
    public Type[] getLowerBounds() {
        Type type = this.f40707d;
        return type == null ? new Type[0] : new Type[]{type};
    }

    @Override // java.lang.reflect.Type
    @NotNull
    public String getTypeName() {
        String b;
        String b2;
        if (this.f40707d != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("? super ");
            b2 = TypesJVMKt.m3811b(this.f40707d);
            sb.append(b2);
            return sb.toString();
        }
        Type type = this.f40706c;
        if (type == null || !(!Intrinsics.m3933a(type, Object.class))) {
            return "?";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("? extends ");
        b = TypesJVMKt.m3811b(this.f40706c);
        sb2.append(b);
        return sb2.toString();
    }

    @Override // java.lang.reflect.WildcardType
    @NotNull
    public Type[] getUpperBounds() {
        Type[] typeArr = new Type[1];
        Type type = this.f40706c;
        if (type == null) {
            type = Object.class;
        }
        typeArr[0] = type;
        return typeArr;
    }

    public int hashCode() {
        return Arrays.hashCode(getUpperBounds()) ^ Arrays.hashCode(getLowerBounds());
    }

    @NotNull
    public String toString() {
        return getTypeName();
    }
}
