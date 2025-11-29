package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaType.Factory;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifier;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ReflectJavaClassifierType extends ReflectJavaType implements JavaClassifierType {
    @NotNull
    private final JavaClassifier classifier;
    @NotNull
    private final Type reflectType;

    @Nullable
    public JavaAnnotation findAnnotation(@NotNull FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return null;
    }

    public boolean isDeprecatedInJavaDoc() {
        return false;
    }

    public ReflectJavaClassifierType(@NotNull Type type) {
        JavaClassifier reflectJavaClass;
        Intrinsics.checkNotNullParameter(type, "reflectType");
        this.reflectType = type;
        type = getReflectType();
        if (type instanceof Class) {
            reflectJavaClass = new ReflectJavaClass((Class) type);
        } else if (type instanceof TypeVariable) {
            reflectJavaClass = new ReflectJavaTypeParameter((TypeVariable) type);
        } else if (type instanceof ParameterizedType) {
            type = ((ParameterizedType) type).getRawType();
            if (type != null) {
                reflectJavaClass = new ReflectJavaClass((Class) type);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<*>");
            }
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Not a classifier type (");
            stringBuilder.append(type.getClass());
            stringBuilder.append("): ");
            stringBuilder.append(type);
            throw new IllegalStateException(stringBuilder.toString());
        }
        this.classifier = reflectJavaClass;
    }

    @NotNull
    public Type getReflectType() {
        return this.reflectType;
    }

    @NotNull
    public JavaClassifier getClassifier() {
        return this.classifier;
    }

    @NotNull
    public String getClassifierQualifiedName() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Type not found: ");
        stringBuilder.append(getReflectType());
        throw new UnsupportedOperationException(stringBuilder.toString());
    }

    @NotNull
    public String getPresentableText() {
        return getReflectType().toString();
    }

    public boolean isRaw() {
        Type reflectType = getReflectType();
        if (!(reflectType instanceof Class)) {
            return false;
        }
        return ((((Class) reflectType).getTypeParameters().length == 0 ? 1 : 0) ^ 1) != 0;
    }

    @NotNull
    public List<JavaType> getTypeArguments() {
        Iterable<Type> parameterizedTypeArguments = ReflectClassUtilKt.getParameterizedTypeArguments(getReflectType());
        Factory factory = ReflectJavaType.Factory;
        Object arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(parameterizedTypeArguments, 10));
        for (Type create : parameterizedTypeArguments) {
            arrayList.add(factory.create(create));
        }
        return arrayList;
    }

    @NotNull
    public Collection<JavaAnnotation> getAnnotations() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
