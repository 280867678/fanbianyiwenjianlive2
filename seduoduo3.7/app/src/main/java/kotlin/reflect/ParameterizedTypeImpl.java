package kotlin.reflect;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.ExperimentalStdlibApi;
import kotlin.collections._Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TypesJVM.kt */
@ExperimentalStdlibApi
/* loaded from: classes.dex */
public final class ParameterizedTypeImpl implements ParameterizedType, TypeImpl {

    /* renamed from: a */
    public final Type[] f40696a;

    /* renamed from: b */
    public final Class<?> f40697b;

    /* renamed from: c */
    public final Type f40698c;

    public ParameterizedTypeImpl(@NotNull Class<?> rawType, @Nullable Type type, @NotNull List<? extends Type> typeArguments) {
        Intrinsics.m3923c(rawType, "rawType");
        Intrinsics.m3923c(typeArguments, "typeArguments");
        this.f40697b = rawType;
        this.f40698c = type;
        Object[] array = typeArguments.toArray(new Type[0]);
        if (array != null) {
            this.f40696a = (Type[]) array;
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) obj;
            if (Intrinsics.m3933a(this.f40697b, parameterizedType.getRawType()) && Intrinsics.m3933a(this.f40698c, parameterizedType.getOwnerType()) && Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.ParameterizedType
    @NotNull
    public Type[] getActualTypeArguments() {
        return this.f40696a;
    }

    @Override // java.lang.reflect.ParameterizedType
    @Nullable
    public Type getOwnerType() {
        return this.f40698c;
    }

    @Override // java.lang.reflect.ParameterizedType
    @NotNull
    public Type getRawType() {
        return this.f40697b;
    }

    @Override // java.lang.reflect.Type
    @NotNull
    public String getTypeName() {
        String b;
        String b2;
        StringBuilder sb = new StringBuilder();
        Type type = this.f40698c;
        if (type != null) {
            b2 = TypesJVMKt.m3811b(type);
            sb.append(b2);
            sb.append("$");
            sb.append(this.f40697b.getSimpleName());
        } else {
            b = TypesJVMKt.m3811b(this.f40697b);
            sb.append(b);
        }
        if (!(this.f40696a.length == 0)) {
            _Arrays.m4238a(this.f40696a, sb, null, "<", ">", 0, null, ParameterizedTypeImpl$getTypeName$1$1.f40699j, 50, null);
        }
        String sb2 = sb.toString();
        Intrinsics.m3926b(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    public int hashCode() {
        int hashCode = this.f40697b.hashCode();
        Type type = this.f40698c;
        return (hashCode ^ (type != null ? type.hashCode() : 0)) ^ Arrays.hashCode(getActualTypeArguments());
    }

    @NotNull
    public String toString() {
        return getTypeName();
    }
}
